package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.serviceImpl;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.ComponentBatchOrder;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.DispatchOrder;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.Order;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.WorkShop;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.SplitOrderService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.JSONUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.StringUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.StringUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo.UserData;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

public class SplitOrderServiceImpl implements SplitOrderService {
    private Logger logger = LoggerFactory.getLogger(SplitOrderServiceImpl.class);

    @Override
    public void splitOrder(String dataId) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            logger.error("拆分工序流程结束参数  dataId = " + dataId );

//            splitOrderApproval(dataId);

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            List<DispatchOrder> insertList = new ArrayList<>();
            CafSession curSession = CAFContext.current.getCurrentSession();
            WorkShop workShop = getWokShopIdBySysId(conn,curSession.getSysOrgId());

            //根据data查询数据插入到派工单表
            String queryBatchOrderSql = " select BATCHCOMPONENTORDERID as ID from DGMOMPTDGMOMGLLXGXCFLJXQ where parentid = ? ";
            List<ComponentBatchOrder> batchOrderList = JDBCUtils.getForList(conn,ComponentBatchOrder.class,queryBatchOrderSql,dataId);
            String batchOrderIds = batchOrderList.stream().map(ComponentBatchOrder::getId).collect(Collectors.joining(","));

            String queryDetailSql = "select DJGS,HJGS,MOMGZ,MOMGZTH,MOMSB,MOMZCWJANDHC,OLDPROCESSSERIALNUMBER,PARENTID,PROCESSCONTENT,PROCESSNAME,PROCESSSERIALNUMBER,QTY,WELDNO,WELDSNUMBER,ZJGS" +
                    "  from DGMOMPTDGMOMGLLXGXCFSPXQB  where parentid = ? ";
            List<Order> orderList = JDBCUtils.getForList(conn,Order.class,queryDetailSql,dataId);
            //每道工序拆分的派工单
            Map<String,List<Order>> serialnumberMap = orderList.stream().collect(Collectors.groupingBy(t -> t.getOldprocessserialnumber()));
            String processserialnumber = orderList.stream().map(Order::getOldprocessserialnumber).collect(Collectors.joining(","));
            //筛选有派工单id的数据 BEGINDATE,ENDDATE,
            //BALANCESTATUS,COMPONENTGID,DISPATCHTYPE,FINISHEDNUM,JOBNUMBER,MATERIALID,PARTSDRAWINGNAME,PARTSDRAWINGNUMBER,PROJECTNAME,ROUTINGDETAILID,QCTASKSTATUS,MOMGZ,CANSTARTSTATUS,INSPECTIONTIME
            StringBuilder queryOrderSql = new StringBuilder(" select ID,BATCHNO,XFJK,MOMSTOCKDEMAND,PARTORDERPLANID,JOBNUMBER," +
                    "PARTSDRAWINGNUMBER,PROCESSSERIALNUMBER,MRL,COMPONENTDRAWINGNUMBER,COMPONENTDRAWINGNAME,PROJECTNAME,PARTSDRAWINGNAME,MOMWORKSHOPLD," +
                    "QTY,BATCHCOMPONENTORDERID,PROCESSNAME,PROCESSNO,PROCESSCONTENT,QCPOINTTYPE,SINGLEMANHOUR,QUASIMANHOUR,PRODUCTIONSTATUS,PLANSTATUS,BASETOTALMANHOUR,REMARK," +
                    "BALANCESTATUS,COMPONENTGID,DISPATCHTYPE,FINISHEDNUM,MATERIALID,ROUTINGDETAILID,QCTASKSTATUS,MOMGZ,CANSTARTSTATUS,INSPECTIONTIME," +
                    "TO_CHAR(BEGINDATE, 'YYYY-MM-DD HH24:MI:SS') BEGINDATE,TO_CHAR(ENDDATE, 'YYYY-MM-DD HH24:MI:SS') ENDDATE from DGMOMPTDISPATCHORDER ");
            queryOrderSql.append(" where BATCHCOMPONENTORDERID in (" + StringUtil.conversionDataForIn(batchOrderIds)+ ")");
            queryOrderSql.append(" and PROCESSSERIALNUMBER in (" + StringUtil.conversionDataForIn(processserialnumber)+ ")");
            List<DispatchOrder> existOrderList = JDBCUtils.getForList(conn,DispatchOrder.class,queryOrderSql.toString());
            logger.error("拆分工序流程拆分sql " + queryOrderSql.toString() );
            logger.error("拆分工序流程拆分数据 " + JSONUtils.list2Json(existOrderList) );
            Map<String,List<DispatchOrder>> existOrderMap = existOrderList.stream().collect(Collectors.groupingBy(t -> t.getProcessSerialNumber()));

            List<DispatchOrder> updateOrdeList = new ArrayList<>();
            for (String key : serialnumberMap.keySet()) {
                List<Order> splitList = serialnumberMap.get(key);
                for(Order split:splitList){
                    List<DispatchOrder> existList = existOrderMap.get(key);
                    if(StringUtil.isNotEmpty(existList) && existList.size() > 0){
                        for(DispatchOrder exist:existList){
                            DispatchOrder insert = new DispatchOrder();
                            BeanUtils.copyProperties(exist, insert);

                            //小时转分钟
                            if(StringUtils.isNotEmpty(split.getDjgs())){
                                split.setSinglemanhour(new BigDecimal(convertTimeToMinute(split.getDjgs())));
                            }
                            if(StringUtils.isNotEmpty(split.getHjgs())){
                                split.setBasetotalmanhour(new BigDecimal(convertTimeToMinute(split.getHjgs())));
                            }
                            if(StringUtils.isNotEmpty(split.getZjgs())){
                                split.setQuasimanhour(new BigDecimal(convertTimeToMinute(split.getZjgs())));
                            }
                            //拆分序号
                            String serialnumber = split.getProcessserialnumber();
                            serialnumber = serialnumber.replace(split.getOldprocessserialnumber() + "-","");

                            insert.setSingleManHour(split.getSinglemanhour());
                            insert.setBaseTotalManHour(split.getBasetotalmanhour());
                            insert.setQuasiManHour(split.getQuasimanhour());
                            //原始序号
                            insert.setProcessSerialNumber(split.getOldprocessserialnumber());
                            insert.setWeldsNumber(split.getWeldsNumber());
                            insert.setWeldNo(split.getWeldNo());
                            insert.setMomby4(serialnumber);

                            insertList.add(insert);

                            exist.setMomby7("1");
                            updateOrdeList.add(exist);
                        }
                    }
                }
            }

            logger.error("拆分工序流程拆分数据 " + JSONUtils.list2Json(insertList) );
            String insertDispatchOrderSql = "INSERT INTO DGMOMPTDISPATCHORDER(ID,BATCHNO,XFJK,MOMSTOCKDEMAND,PARTORDERPLANID,JOBNUMBER," +
                    "PARTSDRAWINGNUMBER,PROCESSSERIALNUMBER,MRL,COMPONENTDRAWINGNUMBER,COMPONENTDRAWINGNAME,PROJECTNAME,PARTSDRAWINGNAME,MOMWORKSHOPLD," +
                    "QTY,BATCHCOMPONENTORDERID,PROCESSNAME,PROCESSNO,PROCESSCONTENT,QCPOINTTYPE,SINGLEMANHOUR,QUASIMANHOUR,PRODUCTIONSTATUS,PLANSTATUS,BEGINDATE,ENDDATE," +
                    "HASDELETED,VERSION,MOMCREATEEDIT_CREATEDON,MOMCREATEEDIT_CREATEDBY,BASETOTALMANHOUR,REMARK,WELDSNUMBER,WELDNO," +
                    "BALANCESTATUS,COMPONENTGID,DISPATCHTYPE,FINISHEDNUM,MATERIALID,ROUTINGDETAILID,QCTASKSTATUS,MOMGZ,CANSTARTSTATUS,INSPECTIONTIME,MOMBY4)" +
                    " VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement ps = null;
            //新增派工单
            ps = conn.prepareStatement(insertDispatchOrderSql);
            for (DispatchOrder insert : insertList) {

                ps.setObject(1, UUID.randomUUID().toString());
                ps.setObject(2, insert.getBatchNo());
                ps.setObject(3, insert.getXfjk());
                ps.setObject(4, insert.getMomStockDemand());
                ps.setObject(5, insert.getPartOrderPlanId());
                ps.setObject(6, insert.getJobNumber());
                ps.setObject(7, insert.getPartsDrawingNumber());
                ps.setObject(8, insert.getProcessSerialNumber());
                ps.setObject(9, insert.getMrl());
                ps.setObject(10, insert.getComponentDrawingNumber());
                ps.setObject(11, insert.getComponentDrawingName());
                ps.setObject(12, insert.getProjectName());
                ps.setObject(13, insert.getPartsDrawingName());
                ps.setObject(14, workShop.getMOMWORKSHOPLD());
                ps.setObject(15, insert.getQty());
                ps.setObject(16, insert.getBatchComponentOrderId());
                ps.setObject(17, insert.getProcessName());
                ps.setObject(18, insert.getProcessNo());
                ps.setObject(19, insert.getProcessContent());
                ps.setObject(20, insert.getQcPointType());
                ps.setObject(21, insert.getSingleManHour());
                ps.setObject(22, insert.getQuasiManHour());
                ps.setObject(23, insert.getProductionStatus());
                ps.setObject(24, insert.getPlanStatus());
                ps.setObject(25, new Timestamp(sdf.parse(insert.getBeginDate()).getTime()));
                ps.setObject(26, new Timestamp(sdf.parse(insert.getEndDate()).getTime()));
                ps.setObject(27, "0");
                ps.setObject(28, new Timestamp(new Date().getTime()));
                ps.setObject(29, new Timestamp(new Date().getTime()));
                ps.setObject(30, curSession.getUserName());
                ps.setObject(31, insert.getBaseTotalManHour());
                ps.setObject(32, insert.getRemark());
                ps.setObject(33, insert.getWeldsNumber());
                ps.setObject(34, insert.getWeldNo());
                ps.setObject(35, insert.getBalancestatus());
                ps.setObject(36, insert.getComponentgid());
                ps.setObject(37, insert.getDispatchtype());
                ps.setObject(38, insert.getFinishedNum());
                ps.setObject(39, insert.getMaterialid());
                ps.setObject(40, insert.getRoutingdetailid());
                ps.setObject(41, insert.getQctaskstatus());
                ps.setObject(42, insert.getMomgz());
                ps.setObject(43, insert.getCanstartstatus());
                ps.setObject(44, insert.getInspectiontime());
                ps.setObject(45, insert.getMomby4());


                ps.addBatch();
            }
            ps.executeBatch();

            String updateDispatchOrderSql = "UPDATE DGMOMPTDISPATCHORDER set MOMBY7=? where ID=?";
            //新增切法
            ps = conn.prepareStatement(updateDispatchOrderSql);
            for (DispatchOrder update : updateOrdeList) {

                ps.setObject(1, update.getMomby7());
                ps.setObject(2, update.getId());
                ps.addBatch();
            }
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

    public Integer convertTimeToMinute(String time) {

        if(StringUtil.isEmpty(time) || !time.contains(":")){
            return 0;
        }
        Integer min = 0;

        String[] split = time.split(":");
        if (Integer.valueOf(split[0]) > 0) {

            min = min + Integer.valueOf(split[0]) * 60;
        }

        if (Integer.valueOf(split[1]) > 0) {

            min = min + Integer.valueOf(split[1]);
        }
        return min;
    }

    public WorkShop getWokShopIdBySysId(Connection conn,String sysId) throws Exception {

        WorkShop workShop = JDBCUtils.getInstance(conn, WorkShop.class, new UserData().getWokShopIdBySysIdSql(), sysId);
        if(StringUtil.isEmpty(workShop)){
            throw new RuntimeException("根据用户关联的组织未找到车间信息！");
        }

        return workShop;
    }
}
