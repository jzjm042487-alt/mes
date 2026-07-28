package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljlyvo.voactions;

import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

public class CloseApplicationVOAction extends AbstractFSAction<VoidActionResult> {

    private String[] childIds;

    public CloseApplicationVOAction(String[] childIds) {

        this.childIds = childIds;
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
        if (childIds.length == 0) {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "请选择需要关闭的数据!", null,
                    ExceptionLevel.Warning, true);
        }
        JpaTransaction tran = JpaTransaction.getTransaction();
        String userName = CAFContext.current.getCurrentSession().getUserName();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            for (String id : childIds) {
                String sql = " UPDATE DGMOMPTDGMOMLJCRKMXSYM  " +
                        " SET MOMCREATEEDIT_LASTCHANGEDBY = '" + userName + "',  " +
                        "    MOMCREATEEDIT_LASTCHANGEDON = SYSDATE,  " +
                        "    MOMDISTRIBUTIONSTATUS       = '2'  " +
                        " WHERE ID = '" + id + "' ";
                int i = getBqlExecuter().executeBqlStatement(sql);
                if (i == 0) {
                    throw new Exception("更新失败！");
                }
            }
            tran.commit();
        } catch (Throwable e) {
            e.printStackTrace();
            tran.rollback();
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "关闭失败!" + e.getLocalizedMessage(), null,
                    ExceptionLevel.Warning, true);
        }
    }
}
