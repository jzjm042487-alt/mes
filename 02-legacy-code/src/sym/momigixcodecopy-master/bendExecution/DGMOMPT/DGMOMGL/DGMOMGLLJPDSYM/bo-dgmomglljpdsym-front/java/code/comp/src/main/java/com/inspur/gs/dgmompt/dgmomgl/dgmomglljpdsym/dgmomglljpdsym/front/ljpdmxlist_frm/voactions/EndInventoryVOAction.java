package com.inspur.gs.dgmompt.dgmomgl.dgmomglljpdsym.dgmomglljpdsym.front.ljpdmxlist_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cdp.coderule.api.CodeRuleBEAssignService;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.commons.utils.StringUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import javassist.expr.NewExpr;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;

public class EndInventoryVOAction extends AbstractFSAction<VoidActionResult> {

    private String mainId;
    private String[] reportingLosses;
    private String[] reportOverflow;
    private String[] wclIds;

    public EndInventoryVOAction(String mainId, String[] reportingLosses, String[] reportOverflow, String[] wclIds) {

        this.mainId = mainId;
        this.reportingLosses = reportingLosses;
        this.reportOverflow = reportOverflow;
        this.wclIds = wclIds;
    }

    @Override
    public synchronized void execute() {
        if (StringUtils.isEmpty(mainId)) {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "参数不合法，请确认传参！", null,
                    ExceptionLevel.Warning, true);
        }
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //盘点明细
        IStandardLcp pdLcp = iLcpFactory.createLcpByBEId("e0957614-9649-4666-8736-1e292e3a4ee7");
        IStandardLcp pdMXLcp = iLcpFactory.createLcpByBEId("3591f67a-ac47-4502-9ddb-62c3da529720");
        IStandardLcp ljcrkLcp = iLcpFactory.createLcpByBEId("e390cc79-b7f3-4c7e-b2d7-55f66cdafef8");
        IStandardLcp ljBBLcp = iLcpFactory.createLcpByBEId("7f251ff8-84a7-406c-ac43-7276aad701ae");
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            IEntityData data = pdLcp.retrieve(mainId).getData();
            String inventoryProgress = data.getValue("InventoryProgress").toString();
            ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
            String s = inventoryProgress.split("/")[1];
            mainChange.getPropertyChanges().put("InventoryProgress", s + "/" + s);
            mainChange.getPropertyChanges().put("MomInventoryState", "2");
            pdLcp.modify(mainChange);
            pdLcp.save();
            if (wclIds.length !=0){
                for (String mxId : wclIds) {
                    IEntityData mxData = pdMXLcp.retrieve(mxId).getData();
                    String bbId = ((AssociationInfo) mxData.getValue("MomBBId")).getValue("MomBBId").toString();
                    IEntityData bbData = ljBBLcp.retrieve(bbId).getData();
                    ModifyChangeDetail detail = new ModifyChangeDetail(mxId);
                    detail.getPropertyChanges().put("MomNumber",bbData.getValue("CurrentInventory"));
                    detail.getPropertyChanges().put("MomYKNumber", BigDecimal.ZERO);
                    pdMXLcp.modify(detail);
                }
            }
            pdMXLcp.save();
            //报损
            for (String pdMXId : reportingLosses) {
                IEntityData mxData = pdMXLcp.retrieve(pdMXId).getData();
                BigDecimal ykNumber = mxData.getValue("MomYKNumber") == null ? BigDecimal.ZERO : new BigDecimal(mxData.getValue("MomYKNumber").toString()).abs();
                String bbId = ((AssociationInfo) mxData.getValue("MomBBId")).getValue("MomBBId").toString();
                IEntityData bbData = ljBBLcp.retrieve(bbId).getData();
                BigDecimal currentInventory = new BigDecimal(bbData.getValue("CurrentInventory").toString());
                ModifyChangeDetail ljMainChange =  FormattingObject(bbData,"1",ykNumber,ljcrkLcp);
                ljcrkLcp.modify(ljMainChange);
                ModifyChangeDetail bbChange = new ModifyChangeDetail(bbId);
                bbChange.getPropertyChanges().put("CurrentInventory",currentInventory.subtract(ykNumber));
                ljBBLcp.modify(bbChange);
            }
            //报溢
            for (String pdMXId : reportOverflow) {
                IEntityData mxData = pdMXLcp.retrieve(pdMXId).getData();
                BigDecimal ykNumber = mxData.getValue("MomYKNumber") == null ? BigDecimal.ZERO : new BigDecimal(mxData.getValue("MomYKNumber").toString()).abs();
                String bbId = ((AssociationInfo) mxData.getValue("MomBBId")).getValue("MomBBId").toString();
                IEntityData bbData = ljBBLcp.retrieve(bbId).getData();
                ModifyChangeDetail ljMainChange =  FormattingObject(bbData,"2",ykNumber,ljcrkLcp);
                ljcrkLcp.modify(ljMainChange);
                BigDecimal currentInventory = new BigDecimal(bbData.getValue("CurrentInventory").toString());
                ModifyChangeDetail bbChange = new ModifyChangeDetail(bbId);
                bbChange.getPropertyChanges().put("CurrentInventory",currentInventory.add(ykNumber));
                ljBBLcp.modify(bbChange);
            }
            ljcrkLcp.save();
            ljBBLcp.save();
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", e.getLocalizedMessage(), null,
                    ExceptionLevel.Warning, true);
        }
    }

    private ModifyChangeDetail FormattingObject(IEntityData bbData, String type, BigDecimal ykNumber,IStandardLcp ljcrkLcp) throws Exception {
        IEntityData ljcrkData = ljcrkLcp.retrieveDefault();
        ModifyChangeDetail ljMainChange = new ModifyChangeDetail(ljcrkData.getID());
        ArrayList<String> nodeCodes = new ArrayList<>();
        nodeCodes.add("DGMOMLJCRKMXSYM");
        try {
            String bsFiled = "MomReportLossesCode";
            String bsDefaultCodeRuleId = "4d6c0eca-eb0f-4dd2-9111-46daf57ed0b3";
            String byFiled = "MomReportOverflowCode";
            String byDefaultCodeRuleId = "287aab1c-7b3e-4eb0-9764-fcb32e1a65d1";
            String userId = CAFContext.current.getCurrentSession().getUserId();
            String ckId = ((AssociationInfo) bbData.getValue("MomWarehouseId")).getValue("MomWarehouseId").toString();
            String kqId = ((AssociationInfo) bbData.getValue("MomReservoirArea")).getValue("MomReservoirArea").toString();
            String hwId = ((AssociationInfo) bbData.getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation").toString();
            String scjhId = ((AssociationInfo) bbData.getValue("MomProductionPlan")).getValue("MomProductionPlan").toString();
            String ljqdId = ((AssociationInfo) bbData.getValue("MomPartList")).getValue("MomPartList").toString();
            String jobNumber = bbData.getValue("MomJobNumber").toString();
            String momPartDrawingNo = bbData.getValue("MomPartDrawingNo").toString();
            String bjguid = bbData.getValue("MomBJGUID").toString();
            String wlId = bbData.getValue("MomMaterialId").toString();
            String wlCode = (String)bbData.getValue("MomMaterialCode");
            String momBoxNo = (String)bbData.getValue("MomBoxNo");
            if (type.equals("1")){
                String bsCode = generateCode("e390cc79-b7f3-4c7e-b2d7-55f66cdafef8",bsFiled,ljcrkData,bsDefaultCodeRuleId);
                ljMainChange.getPropertyChanges().put(bsFiled, bsCode);
                ljMainChange.getPropertyChanges().put("MomDocumentType", "4");
            }
            if (type.equals("2")){
                String byCode = generateCode("e390cc79-b7f3-4c7e-b2d7-55f66cdafef8",byFiled,ljcrkData,byDefaultCodeRuleId);
                ljMainChange.getPropertyChanges().put(byFiled, byCode);
                ljMainChange.getPropertyChanges().put("MomDocumentType", "5");
            }
            AssociationInfo ckAss = new AssociationInfo();
            ckAss.setValue("MomWarehouseId",ckId);
            ljMainChange.getPropertyChanges().put("MomWarehouseId", ckAss);
            ljMainChange.getPropertyChanges().put("MomDocumentTime", new Date());
            AssociationInfo ryAss = new AssociationInfo();
            ryAss.setValue("MomHandledBy",userId);
            ljMainChange.getPropertyChanges().put("MomHandledBy",ryAss);
            AssociationInfo scjhAss = new AssociationInfo();
            scjhAss.setValue("MomProductionPlan",scjhId);
            ljMainChange.getPropertyChanges().put("MomProductionPlan",scjhAss);
            ljMainChange.getPropertyChanges().put("MomDocumentState","0");
            ljMainChange.getPropertyChanges().put("MomTotalNumber",ykNumber);
            ljMainChange.getPropertyChanges().put("MomJobNumber",jobNumber);
            ljMainChange.getPropertyChanges().put("MomPartDrawingNo",momPartDrawingNo);
            ArrayList<String> list = new ArrayList<>();
            list.add(ljcrkData.getID());
            IEntityData newChildData = ljcrkLcp.retrieveDefaultChild(nodeCodes, list);
            ModifyChangeDetail newChildDataChange = new ModifyChangeDetail(newChildData.getID());
            AssociationInfo ljqdAss = new AssociationInfo();
            ljqdAss.setValue("MomPartList",ljqdId);
            newChildDataChange.getPropertyChanges().put("MomPartList",ljqdAss);
            newChildDataChange.getPropertyChanges().put("MomCurrentInventory",ykNumber);
            AssociationInfo hwAss = new AssociationInfo();
            hwAss.setValue("MomGoodsAllocation",hwId);
            newChildDataChange.getPropertyChanges().put("MomGoodsAllocation",hwAss);
            AssociationInfo kqAss = new AssociationInfo();
            kqAss.setValue("MomReservoirArea",kqId);
            newChildDataChange.getPropertyChanges().put("MomReservoirArea",kqAss);
            newChildDataChange.getPropertyChanges().put("MomNumber",ykNumber);
            newChildDataChange.getPropertyChanges().put("MomBoxNo",momBoxNo);
            newChildDataChange.getPropertyChanges().put("MomlnOrOutBoundTime", new Date());
            newChildDataChange.getPropertyChanges().put("MomMaterialCode", wlCode);
            newChildDataChange.getPropertyChanges().put("MomMaterialId", wlId);
            newChildDataChange.getPropertyChanges().put("MomBJGUID", bjguid);
            ljMainChange.addChildChangeSet("DGMOMLJCRKMXSYM", newChildDataChange);
        }catch (Throwable e){
            throw new Exception(e.getLocalizedMessage());
        }
       return ljMainChange;
    }

    private String generateCode(String beID, String beFieldLabel, IEntityData ljcrkData, String defaultCodeRuleId) {
        CodeRuleBEAssignService codeRuleBEAssignService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
        String momCode = codeRuleBEAssignService.generate(beID, beFieldLabel, ljcrkData, defaultCodeRuleId);
        return momCode;
    }
}
