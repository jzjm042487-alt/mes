package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.serviceImpl;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.WithdrawInspectionService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.JDBCUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;

public class WithdrawInspectionServiceImpl implements WithdrawInspectionService {

    private Logger logger = LoggerFactory.getLogger(WithdrawInspectionServiceImpl.class);

    @Override
    public void withdrawInspection(String dataId,String orderId) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            logger.error("报检撤回流程结束参数  dataId = " + dataId + " orderId = " + orderId);

            //修改报检状态Map
            //更新派工单状态
            String updateDispatchOrderSql = "update DGMOMPTDISPATCHORDERDETAIL set REPORTSTATUS = ?  where ID = ?";
            int updateCount = JDBCUtils.update(conn, updateDispatchOrderSql,"2",orderId);
            if (updateCount == 0) {
                throw new RuntimeException("更新派工单明细状态sql失败！！");
            }

            conn.commit();
        } catch (RuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }
}
