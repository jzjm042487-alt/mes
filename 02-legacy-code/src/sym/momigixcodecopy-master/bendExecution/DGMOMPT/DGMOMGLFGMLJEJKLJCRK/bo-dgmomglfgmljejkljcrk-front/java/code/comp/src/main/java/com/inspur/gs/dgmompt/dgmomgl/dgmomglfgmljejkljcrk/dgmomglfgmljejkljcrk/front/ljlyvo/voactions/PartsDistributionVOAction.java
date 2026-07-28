package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljlyvo.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljlyvo.vo.PartsDistributionVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.util.ObjectToEntityConverter;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;

/**
 * 零件发放
 */
public class PartsDistributionVOAction extends AbstractFSAction<VoidActionResult> {

    private Object[] data;

    public PartsDistributionVOAction(Object[] data) {

        this.data = data;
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
        if (data.length == 0) {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "对象为空,请填写数据后在操作!", null,
                    ExceptionLevel.Warning, true);
        }
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp ljcrkLcp = iLcpFactory.createLcpByBEId("e390cc79-b7f3-4c7e-b2d7-55f66cdafef8");
        JpaTransaction tran = JpaTransaction.getTransaction();
        String userName = CAFContext.current.getCurrentSession().getUserName();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            for (Object obj : data) {
                LinkedHashMap<String, Object> dataMap = (LinkedHashMap<String, Object>) obj;
                PartsDistributionVo dataEntity = ObjectToEntityConverter.convertToEntity(dataMap, PartsDistributionVo.class);
                String getNumberSql = getPartsDistributionNumSql(dataEntity.getId());
                //已发放数量
                Object o = getBqlExecuter().executeScalar(getNumberSql);
                BigDecimal sum = new BigDecimal(dataEntity.getMomGrantNumber()).add(o == null ? BigDecimal.ZERO : new BigDecimal(o.toString()));
                String updateMXBSql = "";
                BigDecimal applyNumber = new BigDecimal(dataEntity.getApplyNumber());
                if (applyNumber.compareTo(sum) > 0) {
                    updateMXBSql = updateMXBSql(dataEntity.getId(), userName, sum, "3");
                } else {
                    updateMXBSql = updateMXBSql(dataEntity.getId(), userName, sum, "1");
                }
                int i = getBqlExecuter().executeBqlStatement(updateMXBSql);
                if (i == 0) {
                    throw new Exception("更新失败！");
                }
                String queryStateSql = queryStateSql(dataEntity.getMainId());
                List<DynamicResultRow> dynamicResultRows = getBqlExecuter().executeSelectStatement(queryStateSql);
                Integer total = Integer.valueOf(dynamicResultRows.get(0).get("total").toString());
                Integer result = Integer.valueOf(dynamicResultRows.get(1).get("total").toString());
                if (result == 0) {
                    ModifyChangeDetail mainChange = new ModifyChangeDetail(dataEntity.getMainId());
                    mainChange.getPropertyChanges().put("MomDocumentState", "0");
                    ljcrkLcp.modify(mainChange);
                    ljcrkLcp.save();
                }
                String getBBkcNumber = getBBKCNumberSql(dataEntity.getBbId());
                Object bbKc = getBqlExecuter().executeScalar(getBBkcNumber);
                BigDecimal res = (bbKc == null ? BigDecimal.ZERO : new BigDecimal(bbKc.toString()).subtract(new BigDecimal(dataEntity.getMomGrantNumber())));
                String updateBBSql = updateBBSql(dataEntity.getBbId(), userName, res);
                int j = getBqlExecuter().executeBqlStatement(updateBBSql);
                if (j == 0) {
                    throw new Exception("更新报表失败！");
                }
            }
            tran.commit();
        } catch (Throwable e) {
            e.printStackTrace();
            tran.rollback();
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "发放失败!" + e.getLocalizedMessage(), null,
                    ExceptionLevel.Warning, true);
        }
    }

    private String queryStateSql(String mainId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT COUNT(1) TOTAL " +
                " FROM DGMOMPTDGMOMLJCRKMXSYM " +
                " WHERE PARENTID = '" + mainId + "' " +
                " UNION ALL( " +
                "    SELECT COUNT(1) TOTAL " +
                "    FROM DGMOMPTDGMOMLJCRKMXSYM " +
                "    WHERE PARENTID = '" + mainId + "' " +
                "    AND (MOMDISTRIBUTIONSTATUS IN ('0','3')) " +
                ") ");
        return sb.toString();
    }

    private String updateBBSql(String bbId, String userName, BigDecimal res) {
        StringBuilder sb = new StringBuilder();
        sb.append(" UPDATE DGMOMPTDGMOMGLSYMLJCRKBB " +
                " SET MOMCREATEEDIT_LASTCHANGEDBY  = '" + userName + "' , " +
                "    MOMCREATEEDIT_LASTCHANGEDON = SYSDATE , " +
                "    CURRENTINVENTORY = " + res + " " +
                " WHERE ID = '" + bbId + "' ");
        return sb.toString();
    }

    private String getBBKCNumberSql(String bbId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT CURRENTINVENTORY " +
                " FROM DGMOMPTDGMOMGLSYMLJCRKBB " +
                " WHERE ID = '" + bbId + "' ");
        return sb.toString();
    }

    private String updateMXBSql(String id, String userName, BigDecimal sum, String status) {
        StringBuilder sb = new StringBuilder();
        sb.append(" UPDATE DGMOMPTDGMOMLJCRKMXSYM " +
                " SET MOMCREATEEDIT_LASTCHANGEDBY  = '" + userName + "' , " +
                "    MOMCREATEEDIT_LASTCHANGEDON = SYSDATE , " +
                "    MOMDISTRIBUTIONSTATUS = '" + status + "' , " +
                "    MOMNUMBER = " + sum + " " +
                " WHERE ID = '" + id + "' ");
        return sb.toString();
    }


    private String getPartsDistributionNumSql(String id) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT MOMNUMBER " +
                " FROM DGMOMPTDGMOMLJCRKMXSYM " +
                " WHERE ID = '" + id + "' ");
        return sb.toString();
    }
}
