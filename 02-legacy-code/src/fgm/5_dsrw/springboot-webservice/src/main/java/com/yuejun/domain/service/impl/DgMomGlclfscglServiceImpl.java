package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomGlclfscgl;
import com.yuejun.dgwebservice.bean.DgMomPartType;
import com.yuejun.dgwebservice.bean.DgMomPtdgyjyPartMate;
import com.yuejun.domain.dto.PartTypeUpdateItem;
import com.yuejun.domain.mapper.DgMomGlclfscglMapper;
import com.yuejun.domain.mapper.DgMomptPartTypeMapper;
import com.yuejun.domain.service.DgMomGlclfscglService;
import com.yuejun.domain.service.DgMomptDgyjyPartMateService;
import com.yuejun.util.StringUtilPlus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 部件计划实现层
 *
 * @author 王杰
 * @date 2023-10-13 12:00
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomGlclfscglServiceImpl extends ServiceImpl<DgMomGlclfscglMapper, DgMomGlclfscgl> implements DgMomGlclfscglService {

    @Autowired
    private DgMomGlclfscglMapper dgMomGlclfscglMapper;

    @Autowired
    private DgMomptDgyjyPartMateService dgMomptDgyjyPartMateService;

    @Autowired
    private DgMomptPartTypeMapper dgMomptPartTypeMapper;

    private static final Logger log = LoggerFactory.getLogger(DgMomGlclfscglServiceImpl.class);

    /** Oracle IN 列表建议不超过 1000 */
    private static final int BATCH_SIZE = 1000;

    /**
     * 补充部件计划表中的生产和质量的部件类型。
     * 只查需要补充的记录（未删除且生产类型为空）；循环内根据 BOM/类型表解析出质量、生产类型并收集；
     * 最后用 Oracle CASE WHEN 批量更新，每批最多 1000 条。
     */
    @Override
    public void momSupplementalPartType() {
        long start = System.currentTimeMillis();

        // 1. 只查需要补充类型的记录：未删除、生产类型为空
        Wrapper<DgMomGlclfscgl> wrapper = Wrappers.<DgMomGlclfscgl>lambdaQuery()
                .eq(DgMomGlclfscgl::getHASDELETED, "0")
                .and(w -> w.isNull(DgMomGlclfscgl::getPARTPRODUCTIONTYPE).or().eq(DgMomGlclfscgl::getPARTPRODUCTIONTYPE, ""));
        List<DgMomGlclfscgl> dgMomPtDgMomGlclfscglList = dgMomGlclfscglMapper.selectList(wrapper);
        log.info("【补充部件类型】待处理计划数={}, 查询耗时={}ms", dgMomPtDgMomGlclfscglList.size(), System.currentTimeMillis() - start);

        List<PartTypeUpdateItem> qualityList = new ArrayList<>();
        List<PartTypeUpdateItem> produceList = new ArrayList<>();

        // 2. 遍历每条计划：按部件图号查 BOM 关联、再查类型表，取「质量」「生产」各一个并加入待更新列表
        for (DgMomGlclfscgl bjmc : dgMomPtDgMomGlclfscglList) {
            String partsDrawingName = bjmc.getMOMPARTSDRAWINGNAME();
            if (StringUtils.isBlank(partsDrawingName)) {
                continue;
            }
            List<DgMomPtdgyjyPartMate> partMateList = dgMomptDgyjyPartMateService.selectByName(partsDrawingName);
            List<String> pidList = partMateList.stream()
                    .map(DgMomPtdgyjyPartMate::getPARENTID)
                    .filter(StringUtils::isNotBlank)
                    .distinct()
                    .collect(Collectors.toList());
            if (CollectionUtils.isEmpty(pidList)) {
                continue;
            }
            Wrapper<DgMomPartType> queryWrapper = Wrappers.<DgMomPartType>lambdaQuery().in(DgMomPartType::getId, pidList);
            List<DgMomPartType> partTypeList = dgMomptPartTypeMapper.selectList(queryWrapper);
            if (CollectionUtils.isEmpty(partTypeList)) {
                continue;
            }
            // 从类型列表中取一个「质量」、一个「生产」（后者覆盖前者，等价于取最后一个）
            String qualityType = null;
            String produceType = null;
            for (DgMomPartType pt : partTypeList) {
                if ("质量".equals(pt.getMOMDATATYPE())) {
                    qualityType = pt.getMOMPARTTYPE();
                } else if ("生产".equals(pt.getMOMDATATYPE())) {
                    produceType = pt.getMOMPARTTYPE();
                }
            }
            if (qualityType != null) {
                qualityList.add(new PartTypeUpdateItem(partsDrawingName, qualityType));
            }
            if (produceType != null) {
                produceList.add(new PartTypeUpdateItem(partsDrawingName, produceType));
            }
        }

        log.info("【补充部件类型】解析完成: 质量待更新={}条, 生产待更新={}条", qualityList.size(), produceList.size());

        // 3. 批量更新（Oracle IN 建议每批不超过 1000）
        long updateStart = System.currentTimeMillis();
        for (int from = 0; from < qualityList.size(); from += BATCH_SIZE) {
            int to = Math.min(from + BATCH_SIZE, qualityList.size());
            dgMomGlclfscglMapper.batchUpdateQualityType(qualityList.subList(from, to));
        }
        for (int from = 0; from < produceList.size(); from += BATCH_SIZE) {
            int to = Math.min(from + BATCH_SIZE, produceList.size());
            dgMomGlclfscglMapper.batchUpdateProduceType(produceList.subList(from, to));
        }
        long totalCost = System.currentTimeMillis() - start;
        log.info("【补充部件类型】批量更新完成, 更新耗时={}ms, 总耗时={}ms", System.currentTimeMillis() - updateStart, totalCost);
    }

    @Override
    public List<DgMomGlclfscgl> findScglData(String materialparsestatus,String drawing) {
        StringBuilder sql = new StringBuilder(" select distinct " +
                "  scgl.ssbjid,  " +
                "  scgl.mompartsdrawingnumber  " +
                " from " +
                "  dgmomptdgmomglclfscgl scgl  " +
                " where " +
                "  scgl.hasdeleted = 0  " +
                "  and scgl.mompartsdrawingnumber is not null  " +
                "  and scgl.ssbjid is not null " +
                "  and scgl.materialparsestatus != 2   ");

        if(StringUtilPlus.isNotEmpty(drawing)){
            sql.append(" and scgl.mompartsdrawingnumber " +
                    "    in ("+StringUtilPlus.conversionDataForIn(drawing)+") ");
        }

        return dgMomGlclfscglMapper.findScglData(sql.toString());
    }

    @Override
    public List<DgMomGlclfscgl> findScglData111(String materialparsestatus,String drawing) {
        StringBuilder sql = new StringBuilder(" select " +
                "  distinct " +
                "  scgl.mompartsdrawingnumber  " +
                " from " +
                "  dgmomptdgmomglclfscgl scgl  " +
                " where " +
                "  scgl.hasdeleted = 0  " +
                "  and scgl.mompartsdrawingnumber is not null  " +
                "  and scgl.ssbjid is null ");

        if(StringUtilPlus.isNotEmpty(drawing)){
            sql.append(" and scgl.mompartsdrawingnumber " +
                    "    in ("+StringUtilPlus.conversionDataForIn(drawing)+") ");
        }

        return dgMomGlclfscglMapper.findScglData(sql.toString());
    }




    @Override
    public List<DgMomGlclfscgl> findScglData222() {
        StringBuilder sql = new StringBuilder(" select " +
                "  distinct " +
                "  scgl.mompartsdrawingnumber  " +
                " from " +
                "  dgmomptdgmomglclfscgl scgl  " +
                " where " +
                "  scgl.hasdeleted = 0  " +
                "  and scgl.momby15 is null " +
                "  and scgl.mompartsdrawingnumber is not null " +
                "  and ROWNUM <= 500  " +
                "  ");
//      momby16 :当前生产使用版本
//      momby15 :初始化版本
        return dgMomGlclfscglMapper.findScglData(sql.toString());
    }






    @Override
    public List<DgMomGlclfscgl> findScglData333() {
        StringBuilder sql = new StringBuilder(" select " +
                "  id,ssbjid " +
                " from " +
                "  dgmomptdgmomglclfscgl scgl  " +
                " where " +
                "  scgl.hasdeleted = 0  " +
                "  and scgl.momby16 is null " +
                "  and scgl.mompartsdrawingnumber is not null " +
                "  and scgl.SSBJID is not null  " +
                "  and ROWNUM <= 500  " +
                "  ");
        return dgMomGlclfscglMapper.findScglData(sql.toString());
    }






    @Override
    public void updateScglMaterialparseStatus(String sql) {
        dgMomGlclfscglMapper.updateScglMaterialparseStatus(sql);
    }


    @Override
    public void cdpJy() {
        //查询103的部件订单；
        StringBuilder scglSql = new StringBuilder(" SELECT  " +
                "  ID   " +
                " FROM  " +
                "  DGMOMPTDGMOMGLCLFSCGL   " +
                " WHERE  " +
                "  MOMWORKSHOPLD = ( SELECT gcgl.ID FROM DGMOMPTGCJMSYMGCGL gcgl WHERE gcgl.MOMFACTORYNAME_CHS LIKE '%103%' )   " +
                "  AND HASDELETED = 0 ");
        List<DgMomGlclfscgl> scglData = dgMomGlclfscglMapper.findScglData(scglSql.toString());
        if(scglData != null && scglData.size() > 0){
            for (DgMomGlclfscgl scglDatum : scglData) {
                String id = scglDatum.getId();




            }
        }


    }


}
