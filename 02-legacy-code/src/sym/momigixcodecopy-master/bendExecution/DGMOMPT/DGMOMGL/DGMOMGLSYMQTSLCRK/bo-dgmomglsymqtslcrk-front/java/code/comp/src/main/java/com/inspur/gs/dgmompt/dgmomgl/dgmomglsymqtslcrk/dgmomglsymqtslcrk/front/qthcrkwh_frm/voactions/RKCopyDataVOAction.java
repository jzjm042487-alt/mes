package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymqtslcrk.dgmomglsymqtslcrk.front.qthcrkwh_frm.voactions;

import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cdp.coderule.api.CodeRuleBEAssignService;
import com.inspur.edp.cef.entity.changeset.DeleteChangeDetail;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IValuesContainer;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglsymqtslcrk.dgmomglsymqtslcrk.front.util.BaseConvertToList;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class RKCopyDataVOAction extends AbstractFSAction<String> {

    private String id;
    private String copyid;
    private String flag;

    public RKCopyDataVOAction(String id, String copyid, String flag) {

        this.id = id;
        this.copyid = copyid;
        this.flag = flag;
    }

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        return bqlExecuter;
    }

    @Override
    public void execute() {
        String userName = CAFContext.current.getCurrentSession().getUserName();
        CodeRuleBEAssignService codeRuleBEAssignService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
        //原始数据
        IEntityData data = getLcp().retrieve(id).getData();
        //新数据
//        IEntityData newData = this.getLcp().clone(data.getID(), copyid, null);
        IEntityData newData = this.getLcp().retrieve(copyid).getData();
        //新增数据默认变更集
        ModifyChangeDetail changeDetail = new ModifyChangeDetail(copyid);
        String rkDefaultCodeRuleId = "3e0c0329-1bea-40d5-a426-e6547207eaaf";
        String ckDefaultCodeRuleId = "2f36e841-2ad8-4e99-830c-56e0847099dc";
        String beID = "e9f11515-8d28-41c0-b152-5ae1d87826cf";
        //业务实体字段标签
        String beFieldLabel = "MomNumber";
        String momCode = "";
        if (flag.equals("0")) {
            momCode = codeRuleBEAssignService.generate(beID, beFieldLabel, newData, rkDefaultCodeRuleId);
        } else {
            momCode = codeRuleBEAssignService.generate(beID, beFieldLabel, newData, ckDefaultCodeRuleId);
        }
        //入库单据编号
        changeDetail.getPropertyChanges().put("MomNumber", momCode);
        changeDetail.getPropertyChanges().put("MomHandledBy", userName);
        changeDetail.getPropertyChanges().put("Version", new Date());
        /*for (IEntityData child : newData.getChilds().get("LJSLCRKMX")) {
            if (child.getValue("MomRedRush").equals("2")) {
                DeleteChangeDetail childChange = new DeleteChangeDetail(child.getID());
                changeDetail.addChildChangeSet("LJSLCRKMX", childChange);
            }
        }*/
        changeDetail.getPropertyChanges().put("MomDocumentTime", data.getValue("MomDocumentTime"));
        AssociationInfo ckAss = new AssociationInfo();
        ckAss.setValue("MomWarehouse", ((AssociationInfo) data.getValue("MomWarehouse")).getValue("MomWarehouse"));
        ckAss.setValue("MomWarehouse_MomWarehouseName", ((AssociationInfo) data.getValue("MomWarehouse")).getValue("MomWarehouse_MomWarehouseName"));
        changeDetail.getPropertyChanges().put("MomWarehouse", ckAss);
        changeDetail.getPropertyChanges().put("MomJobNumber", data.getValue("MomJobNumber"));
        changeDetail.getPropertyChanges().put("MomApplicant", data.getValue("MomApplicant"));
        changeDetail.getPropertyChanges().put("MomAssignmentGroup", data.getValue("MomAssignmentGroup"));
        changeDetail.getPropertyChanges().put("MomDocumentType", data.getValue("MomDocumentType"));
        changeDetail.getPropertyChanges().put("MomComponentDrawing", data.getValue("MomComponentDrawing"));
        changeDetail.getPropertyChanges().put("MomProcessName", data.getValue("MomProcessName"));
        changeDetail.getPropertyChanges().put("Workshopld", data.getValue("Workshopld"));
        changeDetail.getPropertyChanges().put("MomNotes", data.getValue("MomNotes"));
        changeDetail.getPropertyChanges().put("MomIssuedBy", data.getValue("MomIssuedBy"));
        changeDetail.getPropertyChanges().put("MomWarehouseName", data.getValue("MomWarehouseName"));
        changeDetail.getPropertyChanges().put("MomBorrowAndLendUnits", data.getValue("MomBorrowAndLendUnits"));
        changeDetail.getPropertyChanges().put("MomBorrowAndLendUnitsName", data.getValue("MomBorrowAndLendUnitsName"));
        //子表数据
        String sql = getChildSql(id);
        List<ChildVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<ChildVo>() {
        });
       for (ChildVo child : mainDataList) {
            //如果状态为已红冲就不复制数据
            if (child.getMOMREDRUSH().equals("2")) {
                continue;
            }
            ArrayList<String> nodeCodes = new ArrayList<>();
            nodeCodes.add("LJSLCRKMX");
            ArrayList<String> list = new ArrayList<>();
            list.add(newData.getID());
            IEntityData newChildData = this.getLcp().retrieveDefaultChild(nodeCodes, list);
            ModifyChangeDetail newDetail = new ModifyChangeDetail(newChildData.getID());
            AssociationInfo wlAss = new AssociationInfo();
            wlAss.setValue("MomMaterialId", child.getWLID());
            wlAss.setValue("MomMaterialId_MomMaterialCode", child.getMOMMATERIALCODE());
            wlAss.setValue("MomMaterialId_MomMaterialName", child.getMOMMATERIALNAME());
            wlAss.setValue("MomMaterialId_MomMark", child.getMOMMARK());
            wlAss.setValue("MomMaterialId_MomSpecifications", child.getMOMSPECIFICATIONS());
            wlAss.setValue("MomMaterialId_MomUnit", child.getMOMUNIT());
            newDetail.getPropertyChanges().put("MomMaterialId", wlAss);
            newDetail.getPropertyChanges().put("MomQuantity", child.getMOMQUANTITY());
            newDetail.getPropertyChanges().put("MomIsSpecialUse", child.getMOMISSPECIALUSE());
            AssociationInfo hwAss = new AssociationInfo();
            hwAss.setValue("MomGoodsAllocation", child.getHWID());
            hwAss.setValue("MomGoodsAllocation_MomGoodsAllocation", child.getMOMGOODSALLOCATION());
            newDetail.getPropertyChanges().put("MomGoodsAllocation", hwAss);
            newDetail.getPropertyChanges().put("MomGoodsAllocationName", child.getMOMGOODSALLOCATION());
            newDetail.getPropertyChanges().put("MomWorkOrderRemarks", child.getMOMWORKORDERREMARKS());
            AssociationInfo kqAss = new AssociationInfo();
            kqAss.setValue("MomReservoirArea", child.getKQID());
            kqAss.setValue("MomReservoirArea_MomReservoirAreaName", child.getMOMRESERVOIRAREANAME());
            newDetail.getPropertyChanges().put("MomReservoirArea", kqAss);
            newDetail.getPropertyChanges().put("MomReservoirAreaName", child.getMOMRESERVOIRAREANAME());
            newDetail.getPropertyChanges().put("MomInspectionCode", child.getMOMINSPECTIONCODE());
            try {
                newDetail.getPropertyChanges().put("MomPeriodValidity", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(child.getMOMPERIODVALIDITY()));
            } catch (ParseException e) {
                e.printStackTrace();
            }
            newDetail.getPropertyChanges().put("MomIsSpecialUse", child.getMOMISSPECIALUSE());
            newDetail.getPropertyChanges().put("MomBakingCount", child.getMOMBAKINGCOUNT());
            newDetail.getPropertyChanges().put("MomJobNumber", child.getMOMJOBNUMBER());
            newDetail.getPropertyChanges().put("MomComponentDrawing", child.getMOMCOMPONENTDRAWING());
            changeDetail.addChildChangeSet("LJSLCRKMX", newDetail);
        }
        getLcp().modify(changeDetail);
        setResult(newData.getID());
    }

    private String getChildSql(String id) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT m.ID, " +
                "       J.ID WLID, " +
                "       J.MOMMATERIALCODE, " +
                "       J.MOMMATERIALNAME, " +
                "       J.MOMMARK, " +
                "       J.MOMUNIT, " +
                "       J.MOMSPECIFICATIONS, " +
                "       K.ID KQID, " +
                "       K.MOMRESERVOIRAREANAME, " +
                "       H.ID HWID, " +
                "       H.MOMGOODSALLOCATION," +
                "       m.MOMQUANTITY," +
                "       m.MOMWORKORDERREMARKS," +
                "       m.MOMINSPECTIONCODE," +
                "       TO_CHAR(m.MOMPERIODVALIDITY,'YYYY-MM-DD HH24:MI:SS') MOMPERIODVALIDITY," +
                "       m.MOMBAKINGCOUNT," +
                "       m.MOMISSPECIALUSE, " +
                "       m.MOMJOBNUMBER, " +
                "       m.MOMCOMPONENTDRAWING, " +
                "       m.MOMREDRUSH" +
                " FROM DGMOMPTDGMOMGLLJJCKGLSLCRK S " +
                "         LEFT JOIN DGMOMPTLJSLCRKMX M ON S.ID = M.PARENTID " +
                "         LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX K ON K.ID = M.MOMRESERVOIRAREA " +
                "         LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX H ON H.ID = M.MOMGOODSALLOCATION " +
                "         LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH J ON J.ID = M.MOMMATERIALID " +
                " WHERE S.MOMDATASTATE = 0 " +
                "  AND M.MOMDATASTATE = '0' " +
                "  AND m.PARENTID = '" + id + "' ");
        return sb.toString();
    }
}
