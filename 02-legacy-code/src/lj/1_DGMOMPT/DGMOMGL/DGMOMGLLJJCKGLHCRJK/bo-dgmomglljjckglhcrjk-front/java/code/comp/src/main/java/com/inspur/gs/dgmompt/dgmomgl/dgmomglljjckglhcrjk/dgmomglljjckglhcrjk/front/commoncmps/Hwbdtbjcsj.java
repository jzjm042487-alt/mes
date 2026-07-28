package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglhcrjk.dgmomglljjckglhcrjk.front.commoncmps;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglhcrjk.dgmomglljjckglhcrjk.front.util.BaseConvertToList;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;


import java.sql.Connection;
import java.util.Arrays;
import java.util.List;


public class Hwbdtbjcsj extends BaseServiceImpl {

    public void hwbdtbjcsj() {
        Connection conn = null;
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //库存预警lcp
        IStandardLcp kcyjLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.KCYJMETAID.getMetaId());
        //物料信息lcp
        IStandardLcp wlxxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.WLXXMETAID.getMetaId());
        //货位绑定lcp
        IStandardLcp hwbdLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.HWBDMETAID.getMetaId());
        List<String> refIds = Arrays.asList(EntityIdEnum.WLXXMETAID.getMetaId(), EntityIdEnum.KCYJMETAID.getMetaId(), EntityIdEnum.HWBDMETAID.getMetaId());
        //sql执行
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                //查询物料信息前100行，获取物料id
                List<MaterialData> data = getBqlExecuter().executeSelectStatement(getSyncDataSql, refIds, new BaseConvertToList<MaterialData>() {
                });
                if (data != null && data.size() > 0)
                    for (MaterialData material : data) {
                        //货位绑定新增物料id
                        IEntityData hWentityData = hwbdLcp.retrieveDefault();
                        ModifyChangeDetail hWchangeDetail = new ModifyChangeDetail(hWentityData.getID());
                        AssociationInfo hWassociationInfo = new AssociationInfo();
                        hWassociationInfo.setValue("MomMaterialId", material.getID());
                        hWchangeDetail.getPropertyChanges().put("MomMaterialId", hWassociationInfo);
                        //修改变更集
                        hwbdLcp.modify(hWchangeDetail);
                        //更新物料信息表issync字段
                        String updateDataSql = "update DGMOMPTDGMOMGLLJJCKGLJCSJWH set momissync='1' where id='"+material.getID()+"'";
                        getBqlExecuter().executeBqlStatement(updateDataSql, refIds);
                        //库存预警新增物料id
                        IEntityData entityData = kcyjLcp.retrieveDefault();
                        ModifyChangeDetail changeDetail = new ModifyChangeDetail(entityData.getID());
                        AssociationInfo associationInfo = new AssociationInfo();
                        associationInfo.setValue("MomMaterialId", material.getID());
                        changeDetail.getPropertyChanges().put("MomMaterialId", associationInfo);
                        kcyjLcp.modify(changeDetail);

                    }
                //保存
                hwbdLcp.save();
                kcyjLcp.save();

            }
        });
    }

    private static final String getSyncDataSql = "select ID from (select id,rownum r from DGMOMPTDGMOMGLLJJCKGLJCSJWH where (momissync='0' or momissync is null) and momdatastate='0') where r<=100";

}