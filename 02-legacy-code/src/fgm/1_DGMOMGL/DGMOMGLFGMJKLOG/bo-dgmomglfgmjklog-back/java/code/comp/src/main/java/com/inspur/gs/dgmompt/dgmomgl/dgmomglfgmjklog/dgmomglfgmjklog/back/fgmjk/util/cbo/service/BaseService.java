package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.cbo.service;

import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author guozy
 * @title: BaseService
 * @projectName code
 * @Description TODO
 * @date 2023年09月05日 10:25
 */
public class BaseService {
    private Logger logger = LoggerFactory.getLogger(BaseService.class);
    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

   public void syncTransaction(CallBack callBack) {
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            callBack.execute();
            tran.commit();
        } catch (Exception e) {
            tran.rollback();
            logger.error("BaseService: " + e.getMessage());
            throw e;
        }
    }

   public interface CallBack {
        void execute() ;
    }
}
