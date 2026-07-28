package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMombtEjkglLjhcjcsjwh;
import com.yuejun.dgwebservice.bean.HanCaiErJiKuMessage;
import com.yuejun.dgwebservice.bean.HanCaiErJiKuMessageTmp;
import com.yuejun.dgwebservice.bean.HancaiBaseTempInfo;
import com.yuejun.domain.mapper.*;
import com.yuejun.domain.service.DgMomLjHancaiBaseInfoService;
import com.yuejun.domain.service.DgMomLjHancaiBaseInfoTempService;
import com.yuejun.domain.service.HanCaiErJiKuMessageService;
import com.yuejun.domain.service.HanCaiErJiKuMessageTempService;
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
public class HanCaiErJiKuMessageTempServiceImpl extends ServiceImpl<HanCaiErJiKuMessageTempMapper, HanCaiErJiKuMessageTmp> implements HanCaiErJiKuMessageTempService {
    @Autowired
    private HanCaiErJiKuMessageMapper hanCaiErJiKuMessageMapper;
    @Autowired
    private HanCaiErJiKuMessageTempMapper hanCaiErJiKuMessageTempMapper;


    @Override
    public void extractHancaiBaseTempInfo() {
        StringBuilder sql = new StringBuilder(" SELECT " +
                " DISTINCT id " +
                " FROM " +
                "DGMOMPTDGMOMGLLJJCKGLJCSJWH where MomDataState='0' ");
        List<HanCaiErJiKuMessageTmp> tempLists = hanCaiErJiKuMessageTempMapper.findHancaiBaseInfoTempLists(sql.toString());
        if(tempLists.size()>0 && tempLists != null){
            String gid = tempLists.stream().map(HanCaiErJiKuMessageTmp::getID).collect((Collectors.joining(",")));
        StringBuilder sql1 = new StringBuilder("SELECT " +
                "il.ORDER_NO_DETAIL_ID id," +
                "sku MomMaterialCode," +
                "substr( il.SKU_DESCR, 0, instr( il.SKU_DESCR, '\\', 1, 1 ) - 1 ) MomMaterialName," +
                "SUBSTR(substr( il.SKU_DESCR, instr( il.SKU_DESCR, '\\', 1, 1 ) + 1, length( il.SKU_DESCR ) ),0,instr(substr( il.SKU_DESCR, instr( il.SKU_DESCR, '\\', 1, 1 ) + 1 ),'\\',1,1 ) - 1) MomMark" +
                ",SUBSTR(substr( il.SKU_DESCR, instr( il.SKU_DESCR, '\\', 1, 1 ) + 1, length( il.SKU_DESCR ) ),instr(substr( il.SKU_DESCR, instr( il.SKU_DESCR, '\\', 1, 1 ) + 1 ),'\\',1,1 ) + 1 ) MomSpecifications," +
                "substr( JOB_NO, 0, instr( JOB_NO, '.', 1, 1 ) - 1 ) MomJobNumber" +
                ",to_date( UDF04, 'YYYY-MM-DD' ) MomPeriodValidity, " +
                "WEIGHT MomWeigth," +
                "QC_NO MomInspectionCode," +
                "SHIP_TIME MomDistributionTime " +
                "FROM MOM_OUT_ORDER er," +
                "MOM_OUT_ORDER_DETAIL il " +
                "WHERE il.ORDER_NO_ID = er.ORDER_NO_ID " +
                "AND il.SKU_DESCR NOT LIKE '%销钉%' " +
                "AND er.STATUS = '0'" +
                " and ORDER_NO_DETAIL_ID not in ("+ StringUtilPlus.conversionDataForIn(gid)+")");
        List<HanCaiErJiKuMessageTmp> ljhcjcsjwhList = hanCaiErJiKuMessageTempMapper.findHancaiBaseInfoTempLists(sql1.toString());
        saveBatch(ljhcjcsjwhList);
        }else {
            StringBuilder sql1 = new StringBuilder(" SELECT " +
                    " DISTINCT * " +
                    " FROM " +"(SELECT " +
                    "il.ORDER_NO_DETAIL_ID id," +
                    "sku MomMaterialCode," +
                    "substr( il.SKU_DESCR, 0, instr( il.SKU_DESCR, '\\', 1, 1 ) - 1 ) MomMaterialName," +
                    "SUBSTR(substr( il.SKU_DESCR, instr( il.SKU_DESCR, '\\', 1, 1 ) + 1, length( il.SKU_DESCR ) ),0,instr(substr( il.SKU_DESCR, instr( il.SKU_DESCR, '\\', 1, 1 ) + 1 ),'\\',1,1 ) - 1) MomMark" +
                    ",SUBSTR(substr( il.SKU_DESCR, instr( il.SKU_DESCR, '\\', 1, 1 ) + 1, length( il.SKU_DESCR ) ),instr(substr( il.SKU_DESCR, instr( il.SKU_DESCR, '\\', 1, 1 ) + 1 ),'\\',1,1 ) + 1 ) MomSpecifications," +
                    "substr( JOB_NO, 0, instr( JOB_NO, '.', 1, 1 ) - 1 ) MomJobNumber" +
                    ",to_date( UDF04, 'YYYY-MM-DD' ) MomPeriodValidity, " +
                    "WEIGHT MomWeigth," +
                    "QC_NO MomInspectionCode," +
                    "SHIP_TIME MomDistributionTime " +
                    "FROM MOM_OUT_ORDER er," +
                    "MOM_OUT_ORDER_DETAIL il " +
                    "WHERE il.ORDER_NO_ID = er.ORDER_NO_ID " +
                    "AND il.SKU_DESCR NOT LIKE '%销钉%' " +
                    "AND er.STATUS = '0') where ROWNUM <= 100");
            List<HanCaiErJiKuMessageTmp> ljhcjcsjwhList = hanCaiErJiKuMessageTempMapper.findHancaiBaseInfoTempLists(sql1.toString());
            saveOrUpdateBatch(ljhcjcsjwhList);
        }
    }


}
