package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.serviceImpl;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.ParallelSqeService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.SplitOrderService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo.UserData;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

public class ParallelSqeServiceImpl implements ParallelSqeService {
    private Logger logger = LoggerFactory.getLogger(ParallelSqeServiceImpl.class);

    @Override
    public void parallelSqe(String dataId) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            logger.error("合并工序流程结束参数  dataId = " + dataId );

            //查询需要调序的 数据
            String sql = "select batchComponentorderId,PARALLELSERIALNUMBER from DGMOMPTDGMOMGLLXBXSPB where id = ? ";
            ParallelSqeApproval approval = JDBCUtils.getInstance(conn,ParallelSqeApproval.class,sql,dataId);
            String parallelSerialNumber = approval.getParallelSerialNumber();

            StringBuilder queryOrderListSql = new StringBuilder( "select ID,PROCESSSERIALNUMBER,MOMBY4,canStartStatus from DGMOMPTDISPATCHORDER " +
                    "where HASDELETED = '0'  and BATCHCOMPONENTORDERID = '" + approval.getBatchComponentorderId() + "'" );

            String[] serialNumbers = parallelSerialNumber.split(",");
            if (serialNumbers.length > 0) {
                queryOrderListSql.append(" and (");
                for (int i = 0; i < serialNumbers.length; i++) {
                    if (i > 0) {
                        queryOrderListSql.append(" or ");
                    }
                    String sn = serialNumbers[i].trim();
                    if (sn.contains("-")) {
                        String[] parts = sn.split("-", 2);
                        queryOrderListSql.append("(PROCESSSERIALNUMBER = '").append(parts[0])
                                .append("' and MOMBY4 = '").append(parts[1]).append("')");
                    } else {
                        queryOrderListSql.append("(PROCESSSERIALNUMBER = '").append(sn)
                                .append("' and MOMBY4 is null)");
                    }
                }
                queryOrderListSql.append(")");
            }
            List<Order> orderList = JDBCUtils.getForList(conn,Order.class,queryOrderListSql.toString());

            String updateDispatchOrderSql = "update DGMOMPTDISPATCHORDER set canStartStatus=?,IsFreeze=? where ID =? ";
//            String updateDispatchOrderSql = "update DGMOMPTDISPATCHORDER set canStartStatus=? where ID =? ";
            PreparedStatement ps = null;
            ps = conn.prepareStatement(updateDispatchOrderSql);
            List<Map<String,Object>> mapList = new ArrayList<>();
            for(Order order:orderList){

                order.setIsFreeze("0");
                order.setCanStartStatus("1");
                ps.setObject(1, order.getCanStartStatus());
                ps.setObject(2, order.getIsFreeze());
                ps.setObject(3, order.getId());
                ps.addBatch();

                Map<String,Object> map = new HashMap<>();
                map.put("id",order.getId());
                map.put("canStartStatus",order.getCanStartStatus());
                map.put("isFreeze",order.getIsFreeze());
                mapList.add(map);
            }

            syncEditDispatchingOrder(JSON.toJSONString(mapList));
            ps.executeBatch();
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


    /**
     * 派工单变更日志
     *
     * @param
     * @throws UnsupportedEncodingException
     */
    public void syncEditDispatchingOrder(String info) throws Exception {
        System.out.println(info);
        String url = "http://" + IpConfig.getRealIp() + ":5200/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/dispatchOrder/edit";
//        String url = "http://10.81.132.32:5200/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/dispatchOrder/edit";
        String str = HttpRequest
                .post(url)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer 547160f6-b1c3-b2ba-c404-8cf118de5288")
                .header("Accept-Language", "zh-CHS")
                .header("X-ECC-Current-Tenant", "921184")
                .header("Connection", "keep-alive")
                .header("Accept-Encoding", "gzip,deflate,br")
                .header("Accept", "*/*")
                .body(info)
                .execute()
                .body();
        JSONObject data = JSON.parseObject(str);
        System.out.println("派工单变更日志信息结果===" + data);
        logger.error("派工单变更日志信息结果===" + data);
    }

}
