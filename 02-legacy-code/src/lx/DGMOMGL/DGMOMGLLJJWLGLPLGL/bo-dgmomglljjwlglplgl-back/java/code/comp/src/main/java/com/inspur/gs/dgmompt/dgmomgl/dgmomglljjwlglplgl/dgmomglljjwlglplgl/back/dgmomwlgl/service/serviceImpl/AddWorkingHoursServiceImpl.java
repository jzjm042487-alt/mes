package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.serviceImpl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.AddWorkingHoursApprovalDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.Order;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.OrderAdjustSqeApproval;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.AddWorkingHoursService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.AdjustSeqService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.IpConfig;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.StringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AddWorkingHoursServiceImpl implements AddWorkingHoursService {

    private Logger logger = LoggerFactory.getLogger(AddWorkingHoursServiceImpl.class);


    public void addWorkingHours(String dataId,String approvalComment){
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            String updateOrderSql = "update DGMOMPTDISPATCHORDER set additionalmanhour=?,TotalManHours=? where ID=? ";

            String selectBjgsspMxSql = "select ID,orderid, productionstatus,jobnumber,partsdrawingnumber,partsdrawingname,componentdrawingnumber,componentdrawingname,mrl,specification," +
                    "processinfo,len,BASETOTALMANHOUR,ADDMANHOUR,ADDITIONALMANHOUR FROM DGMOMPTDGMOMGLLXBJGSSPMXB where MOMDATASTATE = '0' ";
            //查询补加工时的派工单
            StringBuilder querySql = new StringBuilder(selectBjgsspMxSql);
            querySql.append(" and PARENTID = '" + dataId + "'");
            List<AddWorkingHoursApprovalDetail> dataList = JDBCUtils.getForList(conn,AddWorkingHoursApprovalDetail.class,querySql.toString());
            if(StringUtil.isNotEmpty(dataList) && dataList.size() >= 0){
                for(AddWorkingHoursApprovalDetail data:dataList){
                    String queryOrderSql = "select ID,NVL(BASETOTALMANHOUR,0) BASETOTALMANHOUR,NVL(additionalmanhour,0) additionalmanhour,NVL(TotalManHours,0) TotalManHours from DGMOMPTDISPATCHORDER where ID=? ";
                    Order order = JDBCUtils.getInstance(conn, Order.class, queryOrderSql, data.getOrderid());
                    if (StringUtil.isNotEmpty(order)) {
                        //已补加工时
                        order.setAdditionalmanhour(order.getAdditionalmanhour().add(data.getAddmanhour()));
                        //总工时 = 合计工时 + 已补加工时
                        order.setTotalmanhours(order.getBasetotalmanhour().add(order.getAdditionalmanhour()));
                    }
                    //更新派工单已补加工时和总工时
                    JDBCUtils.update(conn,updateOrderSql,order.getAdditionalmanhour(),order.getTotalmanhours(),data.getOrderid());
                }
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

    @Override
    public void rejectAddWorkingHours(String dataId, String approvalComment) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //更新驳回原因
            String updateSql = "update DGMOMPTDGMOMGLLXBJGSSPB set REJECTIONREASON = ?  where ID = ? ";
            JDBCUtils.update(conn,updateSql,approvalComment,dataId);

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

    public String convertMinuteToTime(Integer min) {

        String time = "";

        Integer hour = min / 60;

        Integer minute = min % 60;

        if (minute < 10) {
            time = hour + ":0" + minute;
        } else {
            time = hour + ":" + minute;
        }

        return time;
    }
}
