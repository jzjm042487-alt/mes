package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils;

import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

public class SessionUtils {

    public interface Action {
        Result<?> execute() throws Exception;
    }

    /**
     * 封装带有创建和关闭 session 的通用逻辑
     *
     * @param action 执行的业务逻辑
     * @return 执行结果
     */
    public static Result<?> executeMethod(Action action) {
        // 创建 session
        IBefSessionManager sessionManager = SpringBeanUtils.getBean(IBefSessionManager.class);
        sessionManager.createSession();
        try {
            // 执行业务逻辑
            return action.execute();
        } catch (Throwable e) {
            return Result.error(e.getLocalizedMessage() + "," + e.getCause());
        } finally {
            // 关闭 session
            sessionManager.closeCurrentSession();
        }
    }

    /**
     * 封装带有创建和关闭 session 的通用逻辑
     *
     * @param action 执行的业务逻辑
     * @return 执行结果
     */
    public static Result<?> executeMethodWithSW(Action action) {
        // 创建 session
        IBefSessionManager sessionManager = SpringBeanUtils.getBean(IBefSessionManager.class);
        sessionManager.createSession();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            Result<?> result = action.execute();
            tran.commit();
            return result;
        } catch (Throwable e) {
            tran.rollback();
            return Result.error(e.getLocalizedMessage());
        } finally {
            // 关闭 session
            sessionManager.closeCurrentSession();
        }
    }

}
