package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.publicMethod;

import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/11$
 * @see
 */
public class PublicMethod {
    /**
     * 在事务中执行业务逻辑
     */
    public static void executeInTransaction(Runnable operation) {
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            operation.run();
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", e.getLocalizedMessage(), null, ExceptionLevel.Warning, true);
        }
    }
}
