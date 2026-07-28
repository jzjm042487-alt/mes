package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dgmomglhqywtqdfklist_frm.voactions;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bff.spi.AbstractFSAction;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.IpConfig;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.ArrayUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.LogUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.SendHttpUtil;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.Arrays;
import java.util.List;

/**
 * 批量撤回
 */
public class batchRevokeVOAction extends AbstractFSAction<Object> {

    private String[] MomProblemNumbers;

    public batchRevokeVOAction(String[] MomProblemNumbers) {

        this.MomProblemNumbers = MomProblemNumbers;
    }

    public static final String BATCH_REVOKE_CS_URL = "http://10.81.132.3:9292/com.dec.rnd.nplm.rest.taskboardBatchRevoke";
    public static final String BATCH_REVOKE_ZS_URL = "http://10.81.132.80:9292/com.dec.rnd.nplm.rest.taskboardBatchRevoke";
    public static final String UPDATE_SYN_STATUS_SQL = " update DGMOMPTDGMOMGLSYMWTQDFK\n" +
            " set SYNSTATUS = '2'," +
            " Version = sysdate,\n" +
            " FailureReason = '%s'\n" +
            " where MomProblemNumber = '%s' ";

    private IBqlExecuter bqlExecuter;


    private IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
            bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        }
        return bqlExecuter;
    }

    @Override
    public void execute() {
        if (ArrayUtil.isEmpty(MomProblemNumbers)) {
            throw new CAFRuntimeException("serviceUnitCode", "500", "参数不能为空，请选择需要撤回的数据！", null, ExceptionLevel.Warning, true);
        }
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            List<String> list = Arrays.asList(MomProblemNumbers);
            LogUtil.error(String.format("batchRevokeVOAction==========================批量撤回开始...,请求参数：%s", JSONObject.toJSONString(list)));
            String responseStr = SendHttpUtil.sendHttpPost(IpConfig.IsFormalEnvironment() ? BATCH_REVOKE_ZS_URL : BATCH_REVOKE_CS_URL, list, null, null);
            JSONObject responseJson = JSONObject.parseObject(responseStr);
            LogUtil.error(String.format("batchRevokeVOAction==========================批量撤回接收返回结果：%s", responseJson));
            Boolean res = responseJson.getBoolean("success");
            if (res) {
                Object o = responseJson.get("data");
                JSONObject data = JSONObject.parseObject(JSONObject.toJSONString(o));
                JSONArray revoked = data.getJSONArray("revoked");
                updateSyncStatus(revoked);
                JSONArray failList = data.getJSONArray("notFound");
                for (Object obj : failList) {
                    String updateSql = String.format(UPDATE_SYN_STATUS_SQL, "notFound", obj.toString());
                    getBqlExecuter().executeBqlStatement(updateSql);
                }
            }
            tran.commit();
        } catch (Exception e) {
            tran.rollback();
            throw new CAFRuntimeException("serviceUnitCode", "500", "撤回过程发生异常：" + e.getMessage(), e, ExceptionLevel.Error, true);
        }
    }


    private void updateSyncStatus(JSONArray successList) {
        for (Object obj : successList) {
            String updateSql = String.format(UPDATE_SYN_STATUS_SQL, "", obj.toString());
            getBqlExecuter().executeBqlStatement(updateSql);
        }
    }
}
