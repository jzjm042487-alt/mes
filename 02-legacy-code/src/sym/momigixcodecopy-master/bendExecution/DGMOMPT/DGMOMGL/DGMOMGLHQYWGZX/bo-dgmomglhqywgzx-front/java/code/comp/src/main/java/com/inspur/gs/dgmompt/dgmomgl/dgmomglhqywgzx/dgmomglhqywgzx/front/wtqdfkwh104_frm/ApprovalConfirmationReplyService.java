package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wtqdfkwh104_frm;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.cdp.coderule.api.CodeRuleBEAssignService;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.LcpUtil;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.util.Date;
import java.util.HashMap;

public class ApprovalConfirmationReplyService implements IApprovalConfirmationReplyService {

    public static final String WTQD_DEFAULT_CODE_RULE = "7a9a8735-5bdf-4fbf-98d4-0f8e209dae5e";
    public static final String WTQD_FILED = "MomCodeNumber";

    @Override
    public void writeBack(String dataId, String spjl, String beId) {
        //创建session
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
            IStandardLcp lcp = iLcpFactory.createLcpByBEId(beId);
            ModifyChangeDetail change = new ModifyChangeDetail(dataId);
            String userName = CAFContext.current.getCurrentSession().getUserName();
            change.getPropertyChanges().put("MomConfirmUser", userName);
            change.getPropertyChanges().put("MomConfirmTime", new Date());
            lcp.modify(change);
            lcp.save();
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            throw new CAFRuntimeException("serviceUnitCode", "500", String.format("确认人和时间回写失败,%s！！", e.getLocalizedMessage()), null, ExceptionLevel.Warning, true);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    @Override
    public void generateNumber(String dataId, String beId, HashMap<String, Object> wfContext) {
        //创建session
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            Object o = wfContext.get("conclusionValue");
            if (o != null && o.equals("Pass")) {
                IStandardLcp wtLcp = LcpUtil.getLcpByMetaId(beId);
                IEntityData data = wtLcp.retrieve(dataId).getData();
                /*String cjShortName = (String) data.getValue("CJShortName");
                String[] parts = code.split("--");
                String newStr = parts[0] + "-" + cjShortName + "-" + parts[1];*/
                if (data.getValue(WTQD_FILED) == null || "".equals(data.getValue(WTQD_DEFAULT_CODE_RULE))) {
                    String code = generateCode(beId, WTQD_FILED, data, WTQD_DEFAULT_CODE_RULE);
                    ModifyChangeDetail detail = new ModifyChangeDetail(dataId);
                    detail.getPropertyChanges().put(WTQD_FILED, code);
                    wtLcp.modify(detail);
                    
                }
                wtLcp.save();
            }
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            throw new CAFRuntimeException("serviceUnitCode", "500", String.format("编号生成失败,%s！", e.getLocalizedMessage()), null, ExceptionLevel.Warning, true);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * @param metaId
     * @param beFieldLabel
     * @param mainData
     * @param s
     * @return
     */
    private String generateCode(String metaId, String beFieldLabel, IEntityData mainData, String s) {
        CodeRuleBEAssignService codeRuleBEAssignService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
        String momCode = codeRuleBEAssignService.generate(metaId, beFieldLabel, mainData, s);
        return momCode;
    }
}
