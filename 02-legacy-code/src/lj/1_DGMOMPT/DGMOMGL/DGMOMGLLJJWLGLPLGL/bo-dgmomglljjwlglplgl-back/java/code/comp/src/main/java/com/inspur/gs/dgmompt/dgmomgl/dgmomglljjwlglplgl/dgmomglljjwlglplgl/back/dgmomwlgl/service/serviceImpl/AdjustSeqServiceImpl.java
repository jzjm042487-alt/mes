package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.serviceImpl;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.Order;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.OrderAdjustSqeApproval;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.AdjustSeqService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.IpConfig;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.JSONUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.UnsupportedEncodingException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.*;

public class AdjustSeqServiceImpl implements AdjustSeqService {

    private Logger logger = LoggerFactory.getLogger(AdjustSeqServiceImpl.class);


    public void updateProcessSerialNumber(String dataId){
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //查询需要调序的 数据
            String sql = "select batchComponentorderId,processserialnumber,adjustSerialNumber from DGMOMPTDGMOMGLLXTXSPB where id = ? ";
            OrderAdjustSqeApproval approval = JDBCUtils.getInstance(conn,OrderAdjustSqeApproval.class,sql,dataId);

            //解析所有要调序的工序序号
            String[] processserialnumberArray = approval.getProcessserialnumber().split(",");
            List<Integer> moveSerialNumbers = new ArrayList<>();
            for(String sn : processserialnumberArray){
                if(sn != null && !sn.trim().isEmpty()){
                    moveSerialNumbers.add(Integer.valueOf(sn.trim()));
                }
            }
            if(moveSerialNumbers.isEmpty()){
                throw new RuntimeException("要调序的工序序号不能为空！");
            }

            //排序并找到最小和最大序号
            Collections.sort(moveSerialNumbers);
            int minMoveSerialNumber = moveSerialNumbers.get(0);
            int maxMoveSerialNumber = moveSerialNumbers.get(moveSerialNumbers.size() - 1);
            int adjustSerialNumber = Integer.valueOf(approval.getAdjustSerialNumber());

            //查询所有相关派工单（包括要移动的工序和其他受影响的工序）
            StringBuilder queryOrderListSql = new StringBuilder( "select ID,PROCESSSERIALNUMBER,concat(CONCAT(PROCESSSERIALNUMBER, '/'),PROCESSNAME) as PROCESSINFO,canStartStatus,QCPOINTTYPE,IsFreeze from DGMOMPTDISPATCHORDER " +
                    "where HASDELETED = '0' and PRODUCTIONSTATUS in ('0','1') and  BALANCESTATUS = '2' " +
                    " and BATCHCOMPONENTORDERID = '" + approval.getBatchComponentorderId() + "'");

            //判断是往前还是往后调序
            boolean moveForward = adjustSerialNumber < minMoveSerialNumber; // 往前调序（目标序号小于最小要移动序号）

            int startRange, endRange;
            if(moveForward){
                //往前调序：目标序号 < 要移动的序号，需要查询从目标序号到最大要移动序号之间的所有工序
                startRange = adjustSerialNumber;
                endRange = maxMoveSerialNumber;
                queryOrderListSql.append(" and PROCESSSERIALNUMBER >=" + startRange  +
                        " and PROCESSSERIALNUMBER <=" + endRange + " order by CAST(PROCESSSERIALNUMBER as int) desc");
            } else {
                //往后调序：目标序号 > 要移动的序号，需要查询从最小要移动序号到目标序号之间的所有工序
                startRange = minMoveSerialNumber;
                endRange = adjustSerialNumber;
                queryOrderListSql.append(" and PROCESSSERIALNUMBER >=" + startRange  +
                        " and PROCESSSERIALNUMBER <=" + endRange + " order by CAST(PROCESSSERIALNUMBER as int) asc");
            }

            //查询所有需要调整的派工单
            List<Order> orderList = JDBCUtils.getForList(conn,Order.class,queryOrderListSql.toString());
            //创建一个Map来保存每个序号位置对应的原始开工状态（序号 -> 开工状态）
            //这样开工状态会跟随序号位置，而不是跟随工序对象
            //如果序号1原来是已开工，那么无论哪个工序调序到序号1，序号1这个位置都应该是已开工
            Map<Integer, String> serialNumberToCanStartStatusMap = new HashMap<>();
            for(Order order : orderList){
                int currentSn = Integer.valueOf(order.getProcessserialnumber());
                serialNumberToCanStartStatusMap.put(currentSn, order.getCanStartStatus());
            }


            String updateDispatchOrderSql = "update DGMOMPTDISPATCHORDER set PROCESSSERIALNUMBER =?,canStartStatus=?,IsFreeze=? where ID =? ";
            PreparedStatement ps = null;
            ps = conn.prepareStatement(updateDispatchOrderSql);

            //记录派工单变更日志
            List<Map<String,Object>> mapList = new ArrayList<>();

            //创建一个Set用于快速判断是否是待移动的序号
            Set<Integer> moveSerialNumberSet = new HashSet<>(moveSerialNumbers);

            //按序号顺序对orderList进行排序，确保按正确的顺序处理
            orderList.sort((o1, o2) -> {
                int sn1 = Integer.valueOf(o1.getProcessserialnumber());
                int sn2 = Integer.valueOf(o2.getProcessserialnumber());
                return sn1 - sn2; // 按序号从小到大排序
            });

            //计算新的序号分配：先构建所有需要调整的序号的映射关系
            Map<Integer, Integer> serialNumberMap = new HashMap<>();

            if(moveForward){
                //往前调序：目标序号 < 最小要移动序号
                //例如：移动5,6,7到2之后，原：1,2,3,4,5,6,7 -> 新：1,2,5,6,7,3,4
                //所有要移动的工序都放到目标序号之后，其他工序相应后移

                int nextNewSerialNumber = adjustSerialNumber + 1; // 从目标序号之后开始

                //首先，处理目标序号本身（如果它在查询结果中且不在要移动的序号中）
                for(Order order : orderList){
                    int currentSn = Integer.valueOf(order.getProcessserialnumber());
                    if(currentSn == adjustSerialNumber && !moveSerialNumberSet.contains(currentSn)){
                        serialNumberMap.put(currentSn, currentSn); // 目标序号本身保持不变
                        break;
                    }
                }

                //然后，分配要移动的工序（都放到目标序号之后）
                for(int moveSn : moveSerialNumbers){
                    serialNumberMap.put(moveSn, nextNewSerialNumber);
                    nextNewSerialNumber++;
                }

                //最后，处理其他受影响的工序（在目标序号和要移动序号之间的，以及要移动序号之后的）
                for(Order order : orderList){
                    int currentSn = Integer.valueOf(order.getProcessserialnumber());
                    if(!moveSerialNumberSet.contains(currentSn)){
                        if(currentSn > adjustSerialNumber && currentSn < minMoveSerialNumber){
                            //在目标序号和要移动序号之间的工序，需要后移
                            serialNumberMap.put(currentSn, nextNewSerialNumber);
                            nextNewSerialNumber++;
                        } else if(currentSn > maxMoveSerialNumber){
                            //要移动序号之后的工序，需要后移
                            serialNumberMap.put(currentSn, nextNewSerialNumber);
                            nextNewSerialNumber++;
                        }
                    }
                }
            } else {
                //往后调序：目标序号 > 最大要移动序号
                //例如：移动2,3,4到6之前，原：1,2,3,4,5,6,7 -> 新：1,5,2,3,4,6,7
                //所有要移动的工序都放到目标序号之前，其他工序相应前移

                int nextNewSerialNumber = minMoveSerialNumber;

                //首先，处理在要移动序号和目标序号之间的其他工序（这些需要前移）
                for(Order order : orderList){
                    int currentSn = Integer.valueOf(order.getProcessserialnumber());
                    if(!moveSerialNumberSet.contains(currentSn) && currentSn >= minMoveSerialNumber && currentSn < adjustSerialNumber){
                        serialNumberMap.put(currentSn, nextNewSerialNumber);
                        nextNewSerialNumber++;
                    }
                }

                //然后，分配要移动的工序（放到目标序号之前，紧接在前移工序之后）
                int moveStartNumber = nextNewSerialNumber;
                for(int moveSn : moveSerialNumbers){
                    serialNumberMap.put(moveSn, moveStartNumber);
                    moveStartNumber++;
                }

                //最后，处理目标序号本身（如果它在查询结果中且不在要移动的序号中）
                for(Order order : orderList){
                    int currentSn = Integer.valueOf(order.getProcessserialnumber());
                    if(currentSn == adjustSerialNumber && !moveSerialNumberSet.contains(currentSn)){
                        serialNumberMap.put(currentSn, adjustSerialNumber); // 目标序号本身保持不变
                        break;
                    }
                }
            }
            //处理所有派工单的序号更新、开工状态和更新数据库
            for(Order order : orderList){
                //不能越过H点调序
                if("0".equals(order.getQcpointtype())){
                    throw new RuntimeException("不能越过控制点为H的派工单进行调序！");
                }
                order.setIsFreeze("0");

                int originalSerialNumber = Integer.valueOf(order.getProcessserialnumber());
                Integer newSerialNumber = serialNumberMap.get(originalSerialNumber);

                if(newSerialNumber != null){
                    order.setProcessserialnumber(String.valueOf(newSerialNumber));
                    //开工状态跟随序号位置：根据新序号从映射中获取对应的原始开工状态
                    //如果序号1原来是已开工，那么无论哪个工序调序到序号1，序号1这个位置都应该是已开工
                    String canStartStatus = serialNumberToCanStartStatusMap.get(newSerialNumber);
                    order.setCanStartStatus(canStartStatus);
                }
                //如果序号不在映射中，说明这个工序不受影响，序号和开工状态都保持不变

                ps.setObject(1, order.getProcessserialnumber());
                ps.setObject(2, order.getCanStartStatus());
                ps.setObject(3, order.getIsFreeze());
                ps.setObject(4, order.getId());
                ps.addBatch();

                Map<String,Object> map = new HashMap<>();
                map.put("id",order.getId());
                map.put("processserialnumber",order.getProcessserialnumber());
                map.put("canStartStatus",order.getCanStartStatus());
                map.put("isFreeze",order.getIsFreeze());
                mapList.add(map);
            }

            syncEditDispatchingOrder(JSON.toJSONString(mapList));
            ps.executeBatch();
            conn.commit();
        } catch (RuntimeException e) {
//            JS.put("info", e.getLocalizedMessage());
//            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
//            JS.put("info", e.getLocalizedMessage());
//            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
//        return JS;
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
