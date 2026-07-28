package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dgmomglhqywtqdfklist_frm.voactions;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bff.spi.AbstractFSAction;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bqlUtil.mappingHandle.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.IpConfig;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dgmomglhqywtqdfklist_frm.vo.BatchSynVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.ArrayUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.LogUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.SendHttpUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.StringConvertUtil;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.Arrays;
import java.util.List;

/**
 * 批量同步问题到一体化平台
 */
public class BatchSynVOAction extends AbstractFSAction<Object> {
    //测试环境
    public static final String BATCH_SYN_CS_URL = "http://10.81.132.3:9292/com.dec.rnd.nplm.rest.taskboardBatchSyn";
    //正式环境
    public static final String BATCH_SYN_ZS_URL = "http://10.81.132.80:9292/com.dec.rnd.nplm.rest.taskboardBatchSyn";

    public static final String UPDATE_SYN_STATUS_SQL = " update DGMOMPTDGMOMGLSYMWTQDFK\n" +
            " set SYNSTATUS = '%s'," +
            "  Version = sysdate," +
            " FailureReason = '%s'\n" +
            "where MomProblemNumber = '%s' ";
    public static final String SQL = " select MomProblemNumber    problemNumber,\n" +
            "        CASE \n" +
            "         WHEN MomPartNumber LIKE '%%MX' \n" +
            "         THEN SUBSTR(MomPartNumber, 1, LENGTH(MomPartNumber) - 2) \n" +
            "         ELSE MomPartNumber \n" +
            "       END AS        partNumber,\n" +
            "       PartName ,\n" +
            "       MomQuestion         question,\n" +
            "       MomDescription      description,\n" +
            "       SuggestedHandMethod suggestedMethod,\n" +
            "       ProposeWorkshop     workshop,\n" +
            "       Proposer            proposer,\n" +
            "       TO_CHAR(ProposeTime, 'YYYY-MM-DD HH24:MI:SS')         proposeTime\n" +
            " from DGMOMPTDGMOMGLSYMWTQDFK\n" +
            " where ID in (%s)";
    private String[] ids;

    private IBqlExecuter bqlExecuter;

    public BatchSynVOAction(String[] ids) {
        this.ids = ids;
    }

    private IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
            bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        }
        return bqlExecuter;
    }

    @Override
    public void execute() {
        if (ArrayUtil.isEmpty(ids)) {
            throw new CAFRuntimeException("serviceUnitCode", "500", "参数不能为空，请选择需要同步的数据！", null, ExceptionLevel.Warning, true);
        }
        List<BatchSynVo> batchList = fetchBatchData(Arrays.asList(ids));
        if (batchList.isEmpty()) {
            throw new CAFRuntimeException("serviceUnitCode", "500", "未找到需要同步的数据！", null, ExceptionLevel.Warning, true);
        }
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            LogUtil.error(String.format("BatchSynVOAction==========================批量同步开始...,请求参数：%s", JSONObject.toJSONString(batchList)));
            String responseStr = SendHttpUtil.sendHttpPost(IpConfig.IsFormalEnvironment() ? BATCH_SYN_ZS_URL : BATCH_SYN_CS_URL, batchList, null, null);
            JSONObject responseJson = JSONObject.parseObject(responseStr);
            LogUtil.error(String.format("BatchSynVOAction==========================批量同步接收参数：%s", responseJson));
            Boolean res = responseJson.getBoolean("success");
            if (res) {
                Object o = responseJson.get("data");
                JSONObject data = JSONObject.parseObject(JSONObject.toJSONString(o));
                JSONArray successList = data.getJSONArray("successList");
                JSONArray failList = data.getJSONArray("failList");
                for (Object vo : successList) {
                    String updateSql = String.format(UPDATE_SYN_STATUS_SQL, "1", "", vo.toString());
                    getBqlExecuter().executeBqlStatement(updateSql);
                }
                for (Object vo : failList) {
                    JSONObject failVo = JSONObject.parseObject(vo.toString());
                    Object reason = failVo.get("reason");
                    Object problemNumber = failVo.get("problemNumber");
                    String updateSql = String.format(UPDATE_SYN_STATUS_SQL, "3", reason, problemNumber);
                    getBqlExecuter().executeBqlStatement(updateSql);
                }
                setResult(failList);
            }
            tran.commit();
        } catch (Exception e) {
            tran.rollback();
            throw new CAFRuntimeException("serviceUnitCode", "500", "同步过程发生异常：" + e.getMessage(), e, ExceptionLevel.Error, true);
        }
    }

    private List<BatchSynVo> fetchBatchData(List<String> idList) {
        String inClause = StringConvertUtil.listConvertInString(idList);
        String sql = String.format(SQL, inClause);
        return getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<BatchSynVo>() {
        });
    }

    private void updateSyncStatus(JSONArray successList, String status) {
        for (Object obj : successList) {
            String updateSql = String.format(UPDATE_SYN_STATUS_SQL, status, obj.toString());
            getBqlExecuter().executeBqlStatement(updateSql);
        }
    }
}