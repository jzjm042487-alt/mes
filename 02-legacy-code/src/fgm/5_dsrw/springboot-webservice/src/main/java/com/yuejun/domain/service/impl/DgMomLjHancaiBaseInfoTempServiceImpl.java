package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomFgmProceFlowCardTemp;
import com.yuejun.dgwebservice.bean.DgMombtEjkglLjhcjcsjwh;
import com.yuejun.dgwebservice.bean.HancaiBaseInfo;
import com.yuejun.dgwebservice.bean.HancaiBaseTempInfo;
import com.yuejun.domain.mapper.DgMomLjHancaiBaseInfoMapper;
import com.yuejun.domain.mapper.DgMomLjHancaiBaseInfoTempMapper;
import com.yuejun.domain.mapper.WeldingMaterialsBaseDataMapper;
import com.yuejun.domain.mapper.WeldingMaterialsBaseDataTempMapper;
import com.yuejun.domain.service.DgMomLjHancaiBaseInfoService;
import com.yuejun.domain.service.DgMomLjHancaiBaseInfoTempService;
import com.yuejun.util.PageSqlUtil;
import com.yuejun.util.PageUtil;
import com.yuejun.util.StringUtilPlus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * @author fgm
 * @create 2023-06-13 9:55
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomLjHancaiBaseInfoTempServiceImpl extends ServiceImpl<DgMomLjHancaiBaseInfoMapper, HancaiBaseTempInfo> implements DgMomLjHancaiBaseInfoTempService {
    @Autowired
    private WeldingMaterialsBaseDataTempMapper weldingMaterialsBaseDataTempMapper;
    @Autowired
    private DgMomLjHancaiBaseInfoTempMapper hancaiBaseInfoTempMapper;
    @Autowired
    private DgMomLjHancaiBaseInfoService dgMomLjHancaiBaseInfoService;


    @Override
    public void extractHancaiBaseTempInfo() {
        StringBuilder sql1 = new StringBuilder(" SELECT " +
                " DISTINCT * " +
                " FROM " +
                " DGMOMPTEJKGLLJHCJCSJWH");
        List<DgMombtEjkglLjhcjcsjwh> ljhcjcsjwhList = hancaiBaseInfoTempMapper.findHancaiBaseInfoLists(sql1.toString());
        if(ljhcjcsjwhList.size()>0 && ljhcjcsjwhList != null){
        String gid = ljhcjcsjwhList.stream().map(DgMombtEjkglLjhcjcsjwh::getMOMWELDID).collect((Collectors.joining(",")));
        weldingMaterialsBaseDataTempMapper.batchUpdateZlStatue("0", StringUtilPlus.conversionDataForIn(gid));
        }
        StringBuilder sql = new StringBuilder(" SELECT " +
                " DISTINCT * " +
                " FROM " +
                " MOM_HANCAI_BASEINFOTEMP WHERE ISCOPY is null ");

        List<HancaiBaseTempInfo> routeFlowJKList = weldingMaterialsBaseDataTempMapper.findHancaiBaseInfoTempLists(sql.toString());
        if (routeFlowJKList.size() > 0||routeFlowJKList != null){
        List<DgMombtEjkglLjhcjcsjwh> dgMomFgmProceFlowCardTempList = new ArrayList<>();
        //字段转化
        ToColumn1(routeFlowJKList, dgMomFgmProceFlowCardTempList);
        String gids = routeFlowJKList.stream().map(HancaiBaseTempInfo::getHANCAIID).collect((Collectors.joining(",")));

        //批量插入数据库
        dgMomLjHancaiBaseInfoService.saveBatch(dgMomFgmProceFlowCardTempList);

          }
    }

    private void ToColumn1(List<HancaiBaseTempInfo> hancaiBaseTempInfoList, List<DgMombtEjkglLjhcjcsjwh> dgMombtEjkglLjhcjcsjwhList) {
        for (HancaiBaseTempInfo hancaiBaseInfo: hancaiBaseTempInfoList){
            DgMombtEjkglLjhcjcsjwh dgMombtEjkglLjhcjcsjwh=new DgMombtEjkglLjhcjcsjwh();
            dgMombtEjkglLjhcjcsjwh.setID(UUID.randomUUID().toString());
            dgMombtEjkglLjhcjcsjwh.setMOMLTEMNUMBER(hancaiBaseInfo.getWUPIN_CODE());
            dgMombtEjkglLjhcjcsjwh.setMOMWELDNAME(hancaiBaseInfo.getHANCAI_NAME());
            dgMombtEjkglLjhcjcsjwh.setMOMWELDMARK(hancaiBaseInfo.getHANCAI_MATERIAL());
            dgMombtEjkglLjhcjcsjwh.setMOMWELDSPECIFICATIONS(hancaiBaseInfo.getHANCAI_SPEC());
            dgMombtEjkglLjhcjcsjwh.setMOMCOMMONMAXBAKINGTIMES("3");
            dgMombtEjkglLjhcjcsjwh.setMOMNUCLEARPOWERMAXBAKINGTIMES("3");
            dgMombtEjkglLjhcjcsjwh.setMOMWELDID(hancaiBaseInfo.getHANCAIID());
            dgMombtEjkglLjhcjcsjwhList.add(dgMombtEjkglLjhcjcsjwh);

        }
    }
}
