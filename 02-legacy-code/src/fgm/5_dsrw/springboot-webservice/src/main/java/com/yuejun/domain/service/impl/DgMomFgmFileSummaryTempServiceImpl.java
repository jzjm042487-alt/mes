package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomFgmComponent;
import com.yuejun.dgwebservice.bean.DgMomFgmComponentTemp;
import com.yuejun.dgwebservice.bean.DgMomFgmFileSummary;
import com.yuejun.dgwebservice.bean.DgMomFgmFileSummaryTemp;
import com.yuejun.domain.mapper.DgMomFgmFileSummaryTempMapper;
import com.yuejun.domain.service.DgMomFgmFileSummaryService;
import com.yuejun.domain.service.DgMomFgmFileSummaryTempService;
import com.yuejun.util.StringUtilPlus;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author fgm
 * @create 2023-06-09 16:31
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomFgmFileSummaryTempServiceImpl extends ServiceImpl<DgMomFgmFileSummaryTempMapper, DgMomFgmFileSummaryTemp> implements DgMomFgmFileSummaryTempService {

    @Autowired
    private DgMomFgmFileSummaryTempMapper dgMomFgmFileSummaryTempMapper;


    @Autowired
    private DgMomFgmFileSummaryService dgMomFgmFileSummaryService;

    /**
     * 文件汇总临时数据转正式数据；
     */
    @Override
    public void tempFileSummaryToFileSummary() {
        //sql.append(" and PART_DRAWING_NUMBER in ('197N2415MX','185N2415MX')");
        //查询未转化的文件汇总临时数据
        StringBuilder sql = new StringBuilder(" SELECT  *  FROM " +
                "  ( SELECT SSBJGUID FROM DGMOMPTDGFGMFILESUMMARYTEMP WHERE ISDELETE = 0 " +
//                " and PARTDRAWINGNUMBER in ('197N2415MX','185N2415MX')  " +
                " AND ISZL = 1 " +
                " GROUP BY SSBJGUID ) aa  " +
                "   WHERE ROWNUM <= 1000 ");
        List<DgMomFgmFileSummaryTemp> dgMomFgmFileSummaryTempList = dgMomFgmFileSummaryTempMapper.findFileSummaryTempListWZL(sql.toString());
        if(!dgMomFgmFileSummaryTempList.isEmpty()){
            String ssbjguids = dgMomFgmFileSummaryTempList.stream().map(DgMomFgmFileSummaryTemp::getSSBJGUID).collect(Collectors.joining(","));
            System.out.println("本次要处理的文件汇总数据=========="+ssbjguids);
            StringBuilder sql11 = new StringBuilder(" SELECT *   " +
                    " FROM  DGMOMPTDGFGMFILESUMMARYTEMP   " +
                    " WHERE  " +
                    "  ISDELETE = 0   " +
                    "  AND ISZL = 1   " +
                    "  AND SSBJGUID IN ("+ StringUtilPlus.conversionDataForIn(ssbjguids) +")  " +
                    " ORDER BY  " +
                    "  SSBJGUID ");
            System.out.println("执行sql打印=========="+sql11);
            List<DgMomFgmFileSummaryTemp> dgMomFgmFileSummaryTempList11 = dgMomFgmFileSummaryTempMapper.findFileSummaryTempListWZL(sql11.toString());
            //0代表已整理数据
            int iszl = 0;
            //更新数据整理状态；
            dgMomFgmFileSummaryTempMapper.batchUpdateZlStatue(iszl,StringUtilPlus.conversionDataForIn(ssbjguids));
            if(!dgMomFgmFileSummaryTempList11.isEmpty()){
                List<DgMomFgmFileSummary> dgMomFgmFileSummaryList = new ArrayList<>();
                for (DgMomFgmFileSummaryTemp dgMomFgmFileSummaryTemp : dgMomFgmFileSummaryTempList11) {
                    DgMomFgmFileSummary dgMomFgmFileSummary = new DgMomFgmFileSummary();
                    BeanUtils.copyProperties(dgMomFgmFileSummaryTemp,dgMomFgmFileSummary);
                    dgMomFgmFileSummaryList.add(dgMomFgmFileSummary);
                }
                //保存到正式表中;
                if(!dgMomFgmFileSummaryList.isEmpty()){
                    dgMomFgmFileSummaryService.saveBatch(dgMomFgmFileSummaryList);
                }
            }
        }




    }
}
