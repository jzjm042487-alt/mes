package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.hqyreportwindow_frm.equipmentWorkReporting;

import cn.hutool.core.collection.ListUtil;
import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.common.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.common.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.common.PublicStatisticsMethods;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.common.StringConvertUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.digitalTwin.ComponentFinish;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.digitalTwin.LayoutReportStatisticsServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.hqyreportwindow_frm.equipmentWorkReporting.vo.CountVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.hqyreportwindow_frm.equipmentWorkReporting.vo.Ids;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.hqyreportwindow_frm.equipmentWorkReporting.vo.ReportResult;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.hqyreportwindow_frm.equipmentWorkReporting.vo.ReportWorkVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.utils.LogUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.zj.GenerateQcTaskServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.zj.conver.BaseConvertToList;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.commons.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 集控报工   (102和103报工业务都不需要调用零件统计接口和部件统计接口)
 */
@Slf4j
public class ThirdPartyServiceImp extends BaseService implements ThirdPartyService {

    private static final ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");


    /**
     * 101集控系统计划报工（短管线，大管线）
     *
     * @param
     * @return
     */
    @Override
    public synchronized ReturnInfo dispatchOrderReportForWork(List<MomDispatchOrderDetail> momDispatchOrderDetailList) {
        LogUtil.error("===========================101集控系统计划报工开始（短管线，大管线）"+ LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        //创建session
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ReturnInfo returninfo = new ReturnInfo(500, "系统异常");
        if (momDispatchOrderDetailList == null || momDispatchOrderDetailList.size() == 0) {
            returninfo.setError("请求参数不能为空");
            return returninfo;
        }
        for (MomDispatchOrderDetail momDispatchOrderDetail : momDispatchOrderDetailList) {
            if (momDispatchOrderDetail.getMomdispatchorderdetail() == null || momDispatchOrderDetail.getMomdispatchorderdetail().size() == 0) {
                returninfo.setError("派工单ID不能为空");
                return returninfo;
            }
            if (momDispatchOrderDetail.getMomcompletedquantno() == null || momDispatchOrderDetail.getMomcompletedquantno().equals("")) {
                returninfo.setError("报工数量不能为空");
                return returninfo;
            }
            if (momDispatchOrderDetail.getMomendtime() == null || momDispatchOrderDetail.getMomendtime().equals("")) {
                returninfo.setError("完工时间不能为空");
                return returninfo;
            }
            if (momDispatchOrderDetail.getPeportingworker() == null || momDispatchOrderDetail.getPeportingworker().equals("")) {
                momDispatchOrderDetail.setPeportingworker("SCADA");
            }
        }
        JpaTransaction tran = JpaTransaction.getTransaction();
        List<String> refIds = Arrays.asList(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId(), EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId());
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            //报工业务开始==========================================================================================================================================
            IStandardLcp lineLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.LINEMETAID.getMetaId());
            IStandardLcp reportWorkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.REPORTWORKMETAID.getMetaId());
            IStandardLcp dispatchOrderLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
            IStandardLcp dispatchDetailIdLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERDETIALMETAID.getMetaId());
            IStandardLcp componentBatchOrderLcp = iLcpFactory.createLcp(EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId());
            IStandardLcp componentOrderLcp = iLcpFactory.createLcp(EntityIdEnum.COMPONENTORDERMETAID.getMetaId());
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
            String date = format.format(new Date());
            List<ComponentFinish> res = new ArrayList<>();
            List<String> componentOrderIds = new ArrayList<>();
            if (momDispatchOrderDetailList.size() != 0) {
                for (MomDispatchOrderDetail momDispatchOrderDetail : momDispatchOrderDetailList) {
                    if (momDispatchOrderDetail.getMomdispatchorderdetail().size() != 0) {
                        for (String dispatchOrderDetailId : momDispatchOrderDetail.getMomdispatchorderdetail()) {
                            IEntityData dispatchOrderDetailData = dispatchDetailIdLcp.retrieve(dispatchOrderDetailId).getData();
                            if (dispatchOrderDetailData == null) {
                                throw new Exception("派工单明细表不存在此数据:" + dispatchOrderDetailId);
                            }
                            String momCompletedQuantNo = momDispatchOrderDetail.getMomcompletedquantno();
                            String momDispatchOrderId = (String) ((AssociationInfo) dispatchOrderDetailData.getValue("dispatchOrderId")).getValue("dispatchOrderId");
                            if (momDispatchOrderId == null || "".equals(momDispatchOrderId)) {
                                throw new Exception("派工单明细id父对象ID为空:" + dispatchOrderDetailId);
                            }
                            List<String> reportWorks = new ArrayList<>();
                            reportWorks.add(momDispatchOrderDetail.getPeportingworker());
                            String reportingWorkerString = StringConvertUtil.generateReportingWorkerString(reportWorks, date);
                            //执行保存到派工单报工记录表=============================================================
                            IEntityData reportWorkData = reportWorkLcp.retrieveDefault();
                            ModifyChangeDetail reportWorkChange = new ModifyChangeDetail(reportWorkData.getID());
                            //派工单明细id关联字段
                            AssociationInfo DispatchOrderDetailAssociationInfo = new AssociationInfo();
                            DispatchOrderDetailAssociationInfo.setValue("MomDispatchOrderDetail", dispatchOrderDetailId);
                            reportWorkChange.getPropertyChanges().put("MomDispatchOrderDetail", DispatchOrderDetailAssociationInfo);
                            //生产订单id关联字段
                            AssociationInfo PartOrderAssociationInfo = new AssociationInfo();
                            PartOrderAssociationInfo.setValue("MomPartOrder", momDispatchOrderDetail.getProductorderid());
                            reportWorkChange.getPropertyChanges().put("MomPartOrder", PartOrderAssociationInfo);
                            //报工数量
                            reportWorkChange.getPropertyChanges().put("MomCompletedQuantNo", momDispatchOrderDetail.getMomcompletedquantno());
                            //报工时间
                            reportWorkChange.getPropertyChanges().put("MomEndTime", new Date());
                            //派工单id关联字段
                            AssociationInfo DispatchOrderAssociationInfo = new AssociationInfo();
                            DispatchOrderAssociationInfo.setValue("MomDispatchOrder", ((AssociationInfo) dispatchOrderDetailData.getValue("dispatchOrderId")).getValue("dispatchOrderId").toString());
                            reportWorkChange.getPropertyChanges().put("MomDispatchOrder", DispatchOrderAssociationInfo);
                            //设备id关联字段
                            AssociationInfo deviceAssociationInfo = new AssociationInfo();
                            deviceAssociationInfo.setValue("MomDeviceId", momDispatchOrderDetail.getMomdeviceid());
                            reportWorkChange.getPropertyChanges().put("MomDeviceId", deviceAssociationInfo);
                            //报工人
                            reportWorkChange.getPropertyChanges().put("MomPeportingWorker", momDispatchOrderDetail.getPeportingworker());
                            reportWorkLcp.modify(reportWorkChange);
                            ModifyChangeDetail detailChange = new ModifyChangeDetail(dispatchOrderDetailData.getID());
                            BigDecimal reportQty = new BigDecimal(dispatchOrderDetailData.getValue("reportQty") == null ? "0" : dispatchOrderDetailData.getValue("reportQty").toString());
                            BigDecimal dispatchNumber = new BigDecimal(dispatchOrderDetailData.getValue("dispatchNumber") == null ? "0" : dispatchOrderDetailData.getValue("dispatchNumber").toString());
                            BigDecimal sum = reportQty.add(new BigDecimal(momCompletedQuantNo));
                            detailChange.getPropertyChanges().put("reportStatus", "1");
                            detailChange.getPropertyChanges().put("reportQty", sum);
                            if (dispatchNumber.compareTo(sum) <= 0) {
                                detailChange.getPropertyChanges().put("reportStatus", "2");
                                detailChange.getPropertyChanges().put("reportQty", dispatchNumber);
                            }
                            else if (dispatchNumber.compareTo(reportQty) == 0) {
                                throw new Exception(dispatchOrderDetailId + " 此工单已完工，不能报工！");
                            } else if (dispatchNumber.compareTo(sum) == -1) {
                                throw new Exception("报工数量大于可报工数量！");
                            }
                            dispatchDetailIdLcp.modify(detailChange);
                            dispatchDetailIdLcp.save();
                            log.error("===================================派工单明细保存成功=============================================================");
                            //派工单表计划数量
                            IEntityData dispatchOrderData = dispatchOrderLcp.retrieve(momDispatchOrderId).getData();
                            if (dispatchOrderData == null) {
                                throw new Exception("脏数据，不存在对应的派工单信息:" + momDispatchOrderId);
                            }
                            BigDecimal qty = new BigDecimal(dispatchOrderData.getValue("qty") == null ? "0" : dispatchOrderData.getValue("qty").toString());
                            BigDecimal finishedNum = new BigDecimal(dispatchOrderData.getValue("finishedNum") == null ? "0" : dispatchOrderData.getValue("finishedNum").toString());
                            BigDecimal total = finishedNum.add(new BigDecimal(momCompletedQuantNo));
                            ModifyChangeDetail dispatchOrderChange = new ModifyChangeDetail(momDispatchOrderId);
                            dispatchOrderChange.getPropertyChanges().put("productionStatus", "1");
                            dispatchOrderChange.getPropertyChanges().put("finishedNum", total);
                            dispatchOrderChange.getPropertyChanges().put("reportingWorker", reportingWorkerString);
                            if (qty.compareTo(total) <= 0) {
                                dispatchOrderChange.getPropertyChanges().put("productionStatus", "2");
                                dispatchOrderChange.getPropertyChanges().put("finishedNum", qty);
                            }
                            else if (qty.compareTo(finishedNum) == 0) {
                                throw new Exception(dispatchOrderDetailId + " 此工单已完工！");
                            } else if (qty.compareTo(total) == -1) {
                                throw new Exception("报工数量大于可报工数量！");
                            }
                            dispatchOrderLcp.modify(dispatchOrderChange);
                            dispatchOrderLcp.save();
                            String componentBatchOrderId = dispatchOrderData.getValue("batchComponentOrderId").toString();
                            String sql = getCountSql(1, componentBatchOrderId);
                            String sql1 = getCountSql(2, componentBatchOrderId);
                            Object count1 = getBqlExecuter().executeScalar(sql, refIds);
                            Object count2 = getBqlExecuter().executeScalar(sql1, refIds);
                            ModifyChangeDetail componentBatchOrderChange = new ModifyChangeDetail(componentBatchOrderId);
                            IEntityData componentBatchOrder = componentBatchOrderLcp.retrieve(componentBatchOrderId).getData();
                            String componentOrderId = ((AssociationInfo) componentBatchOrder.getValue("componentOrderId")).getValue("componentOrderId").toString();
                            Integer batchQty = Integer.valueOf(componentBatchOrder.getValue("QTY").toString());
                            componentBatchOrderChange.getPropertyChanges().put("orderStatus", "1");
                            if ((count1 == null ? 0 : Integer.valueOf(count1.toString())) == (count2 == null ? 0 : Integer.valueOf(count2.toString()))) {
                                componentBatchOrderChange.getPropertyChanges().put("orderStatus", "2");
                                componentBatchOrderChange.getPropertyChanges().put("finishQty", batchQty);
                            }
                            componentBatchOrderLcp.modify(componentBatchOrderChange);
                            componentBatchOrderLcp.save();
                            String sql2 = getCountSql(3, componentOrderId);
                            String sql3 = getCountSql(4, componentOrderId);
                            Object count3 = getBqlExecuter().executeScalar(sql2, refIds);
                            Object count4 = getBqlExecuter().executeScalar(sql3, refIds);
                            IEntityData componentOrderData = componentOrderLcp.retrieve(componentOrderId).getData();
                            ModifyChangeDetail componentOrderChange = new ModifyChangeDetail(componentOrderId);
                            componentOrderChange.getPropertyChanges().put("orderStatus", "1");
                            //如果所有工序的需求数量和已报工数量都相同，就可以更新零件订单分批表和零件订单表的报工数据
                            if ((count3 == null ? 0 : Integer.valueOf(count3.toString())) == (count4 == null ? 0 : Integer.valueOf(count4.toString()))) {
                                componentOrderChange.getPropertyChanges().put("orderStatus", "2");
                                componentOrderChange.getPropertyChanges().put("finishQty", componentOrderData.getValue("qty"));
                                componentOrderIds.add(componentOrderId + "/" + momDispatchOrderDetail.getMomdeviceid());
                                ComponentFinish componentFinish = new ComponentFinish();
                                componentFinish.setLine_id(momDispatchOrderDetail.getMomdeviceid());
                                componentFinish.setPlan(Integer.valueOf(componentOrderData.getValue("qty") == null ? "0" : componentOrderData.getValue("qty").toString()));
                                LocalDate currentDate = LocalDate.now();
                                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
                                String currentYearMonth = currentDate.format(formatter);
                                componentFinish.setYearmonth(currentYearMonth);
                                componentFinish.setReal(1);
                                IEntityData data = lineLcp.retrieve(momDispatchOrderDetail.getMomdeviceid()).getData();
                                if (data != null) {
                                    if (data.getValue("MomLineName").toString().contains("长管")) {
                                        componentFinish.setType("长管");
                                    } else if (data.getValue("MomLineName").toString().contains("短管")) {
                                        componentFinish.setType("短管");
                                    } else if (data.getValue("MomLineName").toString().contains("大管")) {
                                        componentFinish.setType("大管");
                                    }
                                }
                                res.add(componentFinish);
                            }
                            componentOrderLcp.modify(componentOrderChange);
                            componentOrderLcp.save();
                            //判断是否完工，调用质检接口
                            new GenerateQcTaskServiceImpl().generateQcTask(momDispatchOrderId, momDispatchOrderDetail.getMomcompletedquantno() == null || "".equals(momDispatchOrderDetail.getMomcompletedquantno()) ? 0 : Integer.valueOf(momDispatchOrderDetail.getMomcompletedquantno()));
                        }
                    }
                }
            }
            log.info("===================================生成质检任务完成，开始更新零件分批和零件订单=============================================================");
            //调用零件统计接口
            if (res.size() > 0) {
                LayoutReportStatisticsServiceImpl.getInstance().postPartStatistics(res);
            }
            //调用部件统计接口
            String bjCode = PublicStatisticsMethods.getInstance().postPartStatistics(componentOrderIds);
            if (bjCode.equals("500")) {
                throw new Exception("请求部件统计接口出错！");
            }
            reportWorkLcp.save();
            LogUtil.error("===========================101集控系统计划报工（短管线，大管线）报工结束"+ LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            tran.commit();
            returninfo.setCode(200);
            returninfo.setStatus(200);
            returninfo.setContent("操作成功");
        } catch (Throwable e) {
            tran.rollback();
            returninfo.setCode(500);
            returninfo.setStatus(500);
            returninfo.setContent("操作失败" + e.getMessage());
            e.printStackTrace();
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return returninfo;
    }
/*    @Override
    public ReturnInfo dispatchOrderReportForWork(List<MomDispatchOrderDetail> details) {
        ReturnInfo info = new ReturnInfo(500, "系统异常");
        if (CollectionUtils.isEmpty(details)) {
            info.setContent("请求参数不能为空");
            return info;
        }
        // session 初始化
        IBefSessionManager sessionManager = SpringBeanUtils.getBean(IBefSessionManager.class);
        sessionManager.createSession();

        try {
            List<ReportResult> results = reportDetailsConcurrently(details);
            if (results.stream().allMatch(ReportResult::isSuccess)) {
                info.setCode(200);
                info.setStatus(200);
                info.setContent("全部报工成功");
            } else {
                info.setCode(206);
                info.setStatus(206);
                info.setContent("部分成功，请查看失败明细");
                info.setData(results);
            }
        } catch (Exception e) {
            log.error("报工失败: ", e);
            info.setContent("报工失败: " + e.getMessage());
        } finally {
            sessionManager.closeCurrentSession();
        }

        return info;
    }

    private List<ReportResult> reportDetailsConcurrently(List<MomDispatchOrderDetail> details) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(10);
        List<Future<ReportResult>> futures = new ArrayList<>();

        for (MomDispatchOrderDetail detail : details) {
            futures.add(executor.submit(() -> processDetailWithNewTransaction(detail)));
        }

        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.MINUTES);

        List<ReportResult> results = new ArrayList<>();
        for (Future<ReportResult> future : futures) {
            try {
                results.add(future.get());
            } catch (Exception e) {
                results.add(new ReportResult(false, "线程异常: " + e.getMessage()));
            }
        }

        return results;
    }

    private ReportResult processDetailWithNewTransaction(MomDispatchOrderDetail detail) {
        JpaTransaction tx = JpaTransaction.getTransaction();
        try {
            tx.begin(TransactionPropagation.REQUIRES_NEW);
            processSingleDetail(detail);
            tx.commit();
            return new ReportResult(true, "成功");
        } catch (Throwable e) {
            tx.rollback();
            log.error("处理明细失败: {}", detail, e);
            return new ReportResult(false, "失败: " + e.getMessage());
        }
    }

    private void processSingleDetail(MomDispatchOrderDetail detail) {
        // 1. 校验数据
        validateDetail(detail);

        // 2. 查询派工明细实体
        IEntityData dispatchDetail = getDispatchDetail(detail);

        // 3. 写入报工记录
        insertReportRecord(dispatchDetail, detail);

        // 4. 更新各业务表
        updateDispatchDetail(dispatchDetail);
        updateDispatchOrder(dispatchDetail);
        updateComponentBatch(dispatchDetail);
        updateComponentOrder(dispatchDetail);

        // 5. 是否进入质检
        if (isLastStepFinished(dispatchDetail)) {
            triggerQc(dispatchDetail);
        }

        // 6. 发送统计数据（可优化为异步）
        sendToStatistics(dispatchDetail);
    }

    private void validateDetail(MomDispatchOrderDetail momDispatchOrderDetail) {
        if (momDispatchOrderDetail.getMomdispatchorderdetail() == null || momDispatchOrderDetail.getMomdispatchorderdetail().size() == 0) {
            throw new IllegalArgumentException("派工单ID不能为空");
        }
        if (momDispatchOrderDetail.getMomcompletedquantno() == null || momDispatchOrderDetail.getMomcompletedquantno().equals("")) {
            throw new IllegalArgumentException("报工数量不能为空");
        }
        if (momDispatchOrderDetail.getMomendtime() == null || momDispatchOrderDetail.getMomendtime().equals("")) {
            throw new IllegalArgumentException("完工时间不能为空");
        }
        if (momDispatchOrderDetail.getPeportingworker() == null || momDispatchOrderDetail.getPeportingworker().equals("")) {
            momDispatchOrderDetail.setPeportingworker("SCADA");
        }


    }

    private IEntityData getDispatchDetail(MomDispatchOrderDetail detail) {
        // TODO: 查询派工明细记录并返回
        return null;
    }

    private void insertReportRecord(IEntityData dispatchDetail, MomDispatchOrderDetail detail) {
        // TODO: 插入报工记录
    }

    private void updateDispatchDetail(IEntityData dispatchDetail) {
        // TODO: 更新派工明细状态
    }

    private void updateDispatchOrder(IEntityData dispatchDetail) {
        // TODO: 更新派工单状态
    }

    private void updateComponentBatch(IEntityData dispatchDetail) {
        // TODO: 更新组件批次状态
    }

    private void updateComponentOrder(IEntityData dispatchDetail) {
        // TODO: 更新组件订单状态
    }

    private boolean isLastStepFinished(IEntityData dispatchDetail) {
        // TODO: 判断是否为最后一道工序
        return true;
    }

    private void triggerQc(IEntityData dispatchDetail) {
        // TODO: 发起质检任务
    }

    private void sendToStatistics(IEntityData dispatchDetail) {
        // TODO: 推送统计数据（建议异步处理）
    }*/





    private String getCountSql(Integer flag, String componentBatchOrderId) {
        StringBuilder sb = new StringBuilder();
        if (flag == 1) {
            sb.append(" SELECT " +
                    " COUNT(1) TOTAL " +
                    " FROM DGMOMPTDISPATCHORDER  " +
                    " WHERE HASDELETED = 0 " +
                    " AND BATCHCOMPONENTORDERID = '" + componentBatchOrderId + "' ");
        }
        if (flag == 2) {
            sb.append(" SELECT  " +
                    " COUNT(1) FINISHEDNUM  " +
                    " FROM DGMOMPTDISPATCHORDER   " +
                    " WHERE HASDELETED = 0  " +
                    " AND BATCHCOMPONENTORDERID = '" + componentBatchOrderId + "'  " +
                    " AND QTY = FINISHEDNUM ");
        }
        if (flag == 3) {
            sb.append(" SELECT  " +
                    "  COUNT( 1 ) COUNT   " +
                    "FROM  " +
                    "  DGMOMPTCOMPONENTBATCHORDER   " +
                    "WHERE  " +
                    "  HASDELETED = 0   " +
                    "  AND COMPONENTORDERID = '" + componentBatchOrderId + "'");
        }
        if (flag == 4) {
            sb.append(" SELECT  " +
                    "  COUNT( 1 ) COUNT   " +
                    "FROM  " +
                    "  DGMOMPTCOMPONENTBATCHORDER   " +
                    "WHERE  " +
                    "  HASDELETED = 0   " +
                    "  AND QTY = FINISHQTY " +
                    "  AND COMPONENTORDERID = '" + componentBatchOrderId + "'");
        }
        if (flag == 5) {
            sb.append("  SELECT " +
                    " COUNT( 1 ) TOTAL, " +
                    " SUM( CASE WHEN FINISHEDNUM = QTY THEN 1 ELSE 0 END ) COMPLETECONT  " +
                    "FROM " +
                    " DGMOMPTDISPATCHORDER  " +
                    "WHERE " +
                    " HASDELETED = 0  " +
                    " AND BATCHCOMPONENTORDERID = '" + componentBatchOrderId + "' ");
        }
        if (flag == 6) {
            sb.append(" SELECT " +
                    " COUNT( 1 ) TOTAL, " +
                    " SUM( CASE WHEN FINISHQTY = QTY THEN 1 ELSE 0 END ) COMPLETECONT  " +
                    "FROM " +
                    " DGMOMPTCOMPONENTBATCHORDER  " +
                    "WHERE " +
                    " HASDELETED = 0  " +
                    " AND COMPONENTORDERID = '" + componentBatchOrderId + "' ");
        }
        return sb.toString();
    }

    /**
     * 备料跨自动线-长管1线和2线（101集控系统计划报工）
     *
     * @param reportWorkCGX
     * @return
     */
    @Override
    public synchronized JSONObject dispatchOrderReportForWorkCGX(ReportWorkCGX reportWorkCGX) throws UnsupportedEncodingException {
        LogUtil.error("===========================备料跨自动线-长管1线和2线（101集控系统计划报工）报工开始" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        //创建session
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询详情成功!");
        resJson.put("status", 200);
        resJson.put("data", "");
        if (reportWorkCGX == null) {
            resJson.put("info", "对象不能为空!");
            resJson.put("status", 500);
            return resJson;
        }
        if (reportWorkCGX.getPartNo() == null || "".equals(reportWorkCGX.getPartNo())) {
            resJson.put("info", "工号不能为空!");
            resJson.put("status", 500);
            return resJson;
        }
        if (reportWorkCGX.getReportingWorker() == null || "".equals(reportWorkCGX.getReportingWorker())) {
            resJson.put("info", "报工人不能为空!");
            resJson.put("status", 500);
            return resJson;
        }
        if (reportWorkCGX.getMomDeviceId() == null || "".equals(reportWorkCGX.getMomDeviceId())) {
            resJson.put("info", "设备id不能为空!");
            resJson.put("status", 500);
            return resJson;
        }
        if (reportWorkCGX.getComponentNo() == null || "".equals(reportWorkCGX.getComponentNo())) {
            resJson.put("info", "部件号不能为空!");
            resJson.put("status", 500);
            return resJson;
        }
        if (reportWorkCGX.getMomEndTime() == null || "".equals(reportWorkCGX.getMomEndTime())) {
            resJson.put("info", "完工时间不能为空!");
            resJson.put("status", 500);
            return resJson;
        }
        JpaTransaction tran = JpaTransaction.getTransaction();
        List<String> refIds = Arrays.asList(EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId(), EntityIdEnum.DISPATCHERORDERMETAID.getMetaId(),
                EntityIdEnum.DISPATCHERDETIALMETAID.getMetaId(), EntityIdEnum.SCGLMETAID.getMetaId());
        IStandardLcp reportWorkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.REPORTWORKMETAID.getMetaId());
        IStandardLcp dispatchOrderLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
        IStandardLcp dispatchDetailIdLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERDETIALMETAID.getMetaId());
        IStandardLcp lineLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.LINEMETAID.getMetaId());
        IStandardLcp componentBatchOrderLcp = iLcpFactory.createLcp(EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId());
        IStandardLcp componentOrderLcp = iLcpFactory.createLcp(EntityIdEnum.COMPONENTORDERMETAID.getMetaId());
        List<ComponentFinish> res = new ArrayList<>();
        List<String> componentOrderIds = new ArrayList<>();
        String mainSql = getDispatcherDetailIdByPartOrderPlanId(reportWorkCGX.getPartNo(), reportWorkCGX.getComponentNo(), reportWorkCGX.getMomDeviceId());
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        List<Ids> dispatcherDetailDataList = getBqlExecuter().executeSelectStatement(mainSql, refIds, new BaseConvertToList<Ids>() {
        });
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String date = format.format(new Date());
        log.error(dispatcherDetailDataList + "==================================================查询此部件订单下集控锁定任务成功=============================================================");
        if (dispatcherDetailDataList.size() == 0) {
            resJson.put("status", 500);
            resJson.put("info", "此订单下产线下没有派工单明细任务！");
            return resJson;
        }
        //所有的派工单
        List<String> dispatcherOrders = dispatcherDetailDataList.stream().map(Ids::getDISPATCHERORDERID).distinct().collect(Collectors.toList());
        //所有的零件分批
        List<String> batchIds = dispatcherDetailDataList.stream().map(Ids::getBATCHCOMPONENTID).distinct().collect(Collectors.toList());
        //所有的零件订单
        List<String> componentIds = dispatcherDetailDataList.stream().map(Ids::getCOMPONENTID).distinct().collect(Collectors.toList());
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            List<String> reportWorks = new ArrayList<>();
            reportWorks.add(reportWorkCGX.getReportingWorker());
            for (Ids dispatcherDetailData : dispatcherDetailDataList) {


                /*List<Object> list = PublicStatisticsMethods.getInstance().encapsulatingData(dispatcherDetailData.getDISPATCHERORDERID(), reportWorks);
                String codeNum = PublicStatisticsMethods.getInstance().pushReportWorkDataToGM(list);
                if (codeNum.equals("5000")) {
                    throw new Exception("调用统计报工人员接口失败！");
                }*/
                ModifyChangeDetail detailChange = new ModifyChangeDetail(dispatcherDetailData.getID());
                detailChange.getPropertyChanges().put("reportStatus", "2");
                detailChange.getPropertyChanges().put("reportQty", dispatcherDetailData.getDISPATCHNUMBER());
                dispatchDetailIdLcp.modify(detailChange);
                dispatchDetailIdLcp.save();
                IEntityData reportWorkData = reportWorkLcp.retrieveDefault();
                ModifyChangeDetail reportWorkChange = new ModifyChangeDetail(reportWorkData.getID());
                //派工单明细id关联字段
                AssociationInfo DispatchOrderDetailAssociationInfo = new AssociationInfo();
                DispatchOrderDetailAssociationInfo.setValue("MomDispatchOrderDetail", dispatcherDetailData.getID());
                reportWorkChange.getPropertyChanges().put("MomDispatchOrderDetail", DispatchOrderDetailAssociationInfo);
                AssociationInfo PartOrderAssociationInfo = new AssociationInfo();
                PartOrderAssociationInfo.setValue("MomPartOrder", dispatcherDetailData.getPARTORDERPLANID());
                reportWorkChange.getPropertyChanges().put("MomPartOrder", PartOrderAssociationInfo);
                //报工数量
                reportWorkChange.getPropertyChanges().put("MomCompletedQuantNo", String.valueOf(dispatcherDetailData.getDISPATCHNUMBER()));
                //报工时间
                reportWorkChange.getPropertyChanges().put("MomEndTime", new Date());
                //派工单id关联字段
                AssociationInfo DispatchOrderAssociationInfo = new AssociationInfo();
                DispatchOrderAssociationInfo.setValue("MomDispatchOrder", dispatcherDetailData.getDISPATCHERORDERID());
                reportWorkChange.getPropertyChanges().put("MomDispatchOrder", DispatchOrderAssociationInfo);
                //设备id关联字段
                AssociationInfo deviceAssociationInfo = new AssociationInfo();
                deviceAssociationInfo.setValue("MomDeviceId", reportWorkCGX.getMomDeviceId());
                reportWorkChange.getPropertyChanges().put("MomDeviceId", deviceAssociationInfo);
                //报工人
                reportWorkChange.getPropertyChanges().put("MomPeportingWorker", reportWorkCGX.getReportingWorker());
                reportWorkLcp.modify(reportWorkChange);
                IEntityData dispatchOrderData = dispatchOrderLcp.retrieve(dispatcherDetailData.getDISPATCHERORDERID()).getData();
                if (dispatchOrderData == null) {
                    throw new Exception("脏数据，不存在对应的派工单信息:" + dispatcherDetailData.getDISPATCHERORDERID());
                }
                BigDecimal qty = new BigDecimal(dispatchOrderData.getValue("qty") == null ? "0" : dispatchOrderData.getValue("qty").toString());
                BigDecimal finishedNum = new BigDecimal(dispatchOrderData.getValue("finishedNum") == null ? "0" : dispatchOrderData.getValue("finishedNum").toString());
                BigDecimal total = finishedNum.add(dispatcherDetailData.getDISPATCHNUMBER());
                ModifyChangeDetail dispatchOrderChange = new ModifyChangeDetail(dispatcherDetailData.getDISPATCHERORDERID());
                String reportingWorkerString = StringConvertUtil.generateReportingWorkerString(reportWorks, date);
                dispatchOrderChange.getPropertyChanges().put("reportingWorker", reportingWorkerString);
                dispatchOrderChange.getPropertyChanges().put("productionStatus", "1");
                dispatchOrderChange.getPropertyChanges().put("finishedNum", total);
                if (qty.compareTo(total) == 0) {
                    dispatchOrderChange.getPropertyChanges().put("productionStatus", "2");
                    dispatchOrderChange.getPropertyChanges().put("finishedNum", qty);
                } else if (qty.compareTo(finishedNum) == 0) {
                    throw new Exception("此工单已完工:" + dispatcherDetailData.getDISPATCHERORDERID());
                } else if (qty.compareTo(total) == -1) {
                    throw new Exception("报工数量大于可报工数量!");
                }
                dispatchOrderLcp.modify(dispatchOrderChange);
                dispatchOrderLcp.save();
                new GenerateQcTaskServiceImpl().generateQcTask(dispatcherDetailData.getDISPATCHERORDERID(), dispatcherDetailData.getDISPATCHNUMBER().intValue());
                log.error(dispatcherDetailData.getDISPATCHERORDERID() + "==================================================生成质检任务成功=============================================================");
            }
            for (String batchId : batchIds) {
                String getCompleteNumberSql = getCompleteNumberSql(1, dispatcherDetailDataList.get(0).getPARTORDERPLANID(), batchId);
                List<CountVo> countVoList = getBqlExecuter().executeSelectStatement(getCompleteNumberSql, refIds, new BaseConvertToList<CountVo>() {
                });
                BigDecimal completecont = countVoList.get(0).getCOMPLETECONT();
                BigDecimal total1 = countVoList.get(0).getTOTAL();
                //分批完成
                ModifyChangeDetail componentBatchOrderChange = new ModifyChangeDetail(batchId);
                IEntityData componentBatchOrder = componentBatchOrderLcp.retrieve(batchId).getData();
                Integer batchQty = Integer.valueOf(componentBatchOrder.getValue("QTY").toString());
                componentBatchOrderChange.getPropertyChanges().put("orderStatus", "1");
                if (completecont.compareTo(total1) == 0) {
                    componentBatchOrderChange.getPropertyChanges().put("orderStatus", "2");
                    componentBatchOrderChange.getPropertyChanges().put("finishQty", batchQty);
                }
                componentBatchOrderLcp.modify(componentBatchOrderChange);
            }
            componentBatchOrderLcp.save();
            for (String componentId : componentIds) {
                String getCompleteNumberSql = getCompleteNumberSql(2, dispatcherDetailDataList.get(0).getPARTORDERPLANID(), componentId);
                List<CountVo> countVoList = getBqlExecuter().executeSelectStatement(getCompleteNumberSql, refIds, new BaseConvertToList<CountVo>() {
                });
                BigDecimal completeCount = countVoList.get(0).getCOMPLETECONT();
                BigDecimal total1 = countVoList.get(0).getTOTAL();
                IEntityData componentOrderData = componentOrderLcp.retrieve(componentId).getData();
                ModifyChangeDetail componentOrderChange = new ModifyChangeDetail(componentId);
                componentOrderChange.getPropertyChanges().put("orderStatus", "1");
                if (completeCount.compareTo(total1) == 0) {
                    componentOrderChange.getPropertyChanges().put("orderStatus", "2");
                    componentOrderChange.getPropertyChanges().put("finishQty", componentOrderData.getValue("qty"));
                    componentOrderIds.add(componentId + "/" + reportWorkCGX.getMomDeviceId());
                    ComponentFinish componentFinish = new ComponentFinish();
                    componentFinish.setLine_id(reportWorkCGX.getMomDeviceId());
                    componentFinish.setPlan(Integer.valueOf(componentOrderData.getValue("qty") == null ? "0" : componentOrderData.getValue("qty").toString()));
                    LocalDate currentDate = LocalDate.now();
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
                    String currentYearMonth = currentDate.format(formatter);
                    componentFinish.setYearmonth(currentYearMonth);
                    componentFinish.setReal(1);
                    IEntityData data = lineLcp.retrieve(reportWorkCGX.getMomDeviceId()).getData();
                    if (data != null) {
                        if (data.getValue("MomLineName").toString().contains("长管")) {
                            componentFinish.setType("长管");
                        } else if (data.getValue("MomLineName").toString().contains("短管")) {
                            componentFinish.setType("短管");
                        } else if (data.getValue("MomLineName").toString().contains("大管")) {
                            componentFinish.setType("大管");
                        }
                    }
                    res.add(componentFinish);
                }
                componentOrderLcp.modify(componentOrderChange);
            }
            componentOrderLcp.save();
            //调用零件统计接口
            if (res.size() > 0) {
                LayoutReportStatisticsServiceImpl.getInstance().postPartStatistics(res);
            }
            //调用部件统计接口
            String bjCode = PublicStatisticsMethods.getInstance().postPartStatistics(componentOrderIds);
            if (bjCode.equals("500")) {
                throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "请求部件统计接口出错！", null,
                        ExceptionLevel.Warning, true);
            }
            LogUtil.error("===========================备料跨自动线-长管1线和2线（101集控系统计划报工）报工结束" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            tran.commit();
            resJson.put("info", "报工成功！");
            resJson.put("status", 200);
        } catch (Throwable e) {
            tran.rollback();
            resJson.put("info", e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    private String getCompleteNumberSql(int flag, String partOrderId, String componentOrderId) {
        StringBuilder sb = new StringBuilder();
        if (flag == 1) {
            sb.append(" SELECT " +
                    " count( 1 ) TOTAL, " +
                    " sum( CASE WHEN o.FINISHEDNUM = o.QTY THEN 1 ELSE 0 END ) COMPLETECONT  " +
                    "FROM " +
                    " DGMOMPTDISPATCHORDER o  " +
                    " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER b ON b.ID = o.BATCHCOMPONENTORDERID  " +
                    "WHERE " +
                    " o.HASDELETED = 0  " +
                    " AND b.HASDELETED = 0  " +
                    " AND b.PARTORDERPLANID = '" + partOrderId + "'  " +
                    " AND o.BATCHCOMPONENTORDERID = '" + componentOrderId + "' ");
        }
        if (flag == 2) {
            sb.append(" SELECT " +
                    " count( 1 ) TOTAL, " +
                    " sum( CASE WHEN b.FINISHQTY = b.QTY THEN 1 ELSE 0 END ) COMPLETECONT  " +
                    "FROM " +
                    " DGMOMPTCOMPONENTBATCHORDER b  " +
                    "WHERE " +
                    "  b.HASDELETED = 0  " +
                    " AND b.PARTORDERPLANID = '" + partOrderId + "'  " +
                    " AND b.COMPONENTORDERID = '" + componentOrderId + "' ");
        }
        return sb.toString();
    }

    private String getDispatcherDetailIdByPartOrderPlanId(String jobNumber, String partDrawingNumber, String lineId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT  " +
                " d.ID," +
                " o.ID DISPATCHERORDERID," +
                " b.ID BATCHCOMPONENTID," +
                " b.COMPONENTORDERID COMPONENTID," +
                " b.PARTORDERPLANID," +
                " d.REPORTQTY," +
                " d.DISPATCHNUMBER " +
                " FROM  " +
                " DGMOMPTDISPATCHORDERDETAIL d   " +
                " LEFT JOIN DGMOMPTDISPATCHORDER o ON d.DISPATCHORDERID = o.ID   " +
                " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER b ON b.ID = o.BATCHCOMPONENTORDERID   " +
                " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL s ON s.ID = b.PARTORDERPLANID  " +
                "WHERE  " +
                " d.HASDELETED = 0   " +
                " AND o.HASDELETED = 0   " +
                " AND b.HASDELETED = 0 " +
                " AND d.CENTRALIZEDLOCKING = 1 " +
                " AND s.MOMJOBNUMBER = '" + jobNumber + "' " +
                " AND s.MOMPARTSDRAWINGNUMBER = '" + partDrawingNumber + "'" +
                " AND d.PRODUCTIONLINEID = '" + lineId + "' ");
        return sb.toString();
    }

    /**
     * 102集控系统计划报工
     *
     * @param reportWorkVo
     * @return
     */
    @Override
    public synchronized ReturnInfo dispatchOrderReportForWork102(ReportWorkVo reportWorkVo) {
        LogUtil.error("===========================102集控系统计划报工开始" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        //创建session
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ReturnInfo returninfo = new ReturnInfo();
        returninfo.setCode(500);
        returninfo.setStatus(500);
        if (reportWorkVo == null) {
            returninfo.setError("请求参数不能为空！");
            return returninfo;
        }
        if (reportWorkVo.getTask_id() == null || reportWorkVo.getTask_id().equals("0")) {
            returninfo.setError("生产订单分批id不能为空！");
            return returninfo;
        }
        if (reportWorkVo.getTask_end() == 1) {
            returninfo.setError("任务已完工，本次不执行报工操作！");
            return returninfo;
        }
        if (reportWorkVo.getCompletedquantno() == null || reportWorkVo.getCompletedquantno() < 0) {
            returninfo.setError("报工数量不能为空或负数！");
            return returninfo;
        }
        if (reportWorkVo.getEndtime() == null || reportWorkVo.getEndtime().equals("")) {
            returninfo.setError("完工时间不能为空！");
            return returninfo;
        }
        if (reportWorkVo.getTask_order() == null || reportWorkVo.getTask_order().size() == 0) {
            returninfo.setError("派工单明细id不能为空！");
            return returninfo;
        }
        IStandardLcp reportWorkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.REPORTWORKMETAID.getMetaId());
        IStandardLcp dispatchDetailIdLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERDETIALMETAID.getMetaId());
        IStandardLcp dispatchOrderLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
        IStandardLcp componentBatchOrderLcp = iLcpFactory.createLcp(EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId());
        IStandardLcp componentOrderLcp = iLcpFactory.createLcp(EntityIdEnum.COMPONENTORDERMETAID.getMetaId());
        /*IStandardLcp lineLcp = iLcpFactory.createLcp(EntityIdEnum.LINEMETAID.getMetaId());
        IStandardLcp xbkLcp = iLcpFactory.createLcp(EntityIdEnum.ZZMETAID.getMetaId());
        IStandardLcp pljuLcp = iLcpFactory.createLcp(EntityIdEnum.PLJUMETAID.getMetaId());*/
        IStandardLcp qfLcp = iLcpFactory.createLcp(EntityIdEnum.QFBMETAID.getMetaId());
        List<String> refIds = Arrays.asList(EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId(), EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            String componentBatchOrderId = reportWorkVo.getTask_id().split("#")[0];
            IEntityData componentBatchOrderData = componentBatchOrderLcp.retrieve(componentBatchOrderId).getData();
            String componentOrderId = ((AssociationInfo) componentBatchOrderData.getValue("componentOrderId")).getValue("componentOrderId").toString();
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String date = format.format(new Date());
            List<String> list = new ArrayList<>();
            if (!CollectionUtils.isEmpty(reportWorkVo.getTask_order())) {
                //报工业务开始==========================================================================================================================================
                for (Map<String, String> taskOrder : reportWorkVo.getTask_order()) {
                    Collection<String> values = taskOrder.values();
                    //派工单明细id
                    String dispatchOrderDetailId = values.iterator().next();
                    if (dispatchOrderDetailId.equals("0")) {
                        continue;
                    }
                    IEntityData dispatchOrderDetailData = dispatchDetailIdLcp.retrieve(dispatchOrderDetailId).getData();
                    if (dispatchOrderDetailData == null) {
                        throw new Exception("派工单明细表不存在此数据:" + dispatchOrderDetailId);
                    }
                    String momDispatchOrderId = (String) ((AssociationInfo) dispatchOrderDetailData.getValue("dispatchOrderId")).getValue("dispatchOrderId");
                    if (momDispatchOrderId == null || "".equals(momDispatchOrderId)) {
                        throw new Exception(dispatchOrderDetailId + "派工单明细没有对应的派工单信息");
                    }
                    IEntityData dispatcherOrderData = dispatchOrderLcp.retrieve(momDispatchOrderId).getData();
                    if (dispatcherOrderData == null) {
                        throw new Exception("脏数据，不存在对应的派工单信息:" + momDispatchOrderId);
                    }
                    String reportingWorker = (String) dispatcherOrderData.getValue("reportingWorker");
                    if (reportingWorker != null && !"".equals(reportingWorker)) {
                        if (!reportingWorker.contains("SCADA" + "," + date)) {
                            reportingWorker = reportingWorker + ";" + "SCADA" + "," + date;
                        }
                    } else {
                        reportingWorker = "SCADA" + "," + date + ";";
                    }
                    BigDecimal reportQty1 = new BigDecimal(dispatchOrderDetailData.getValue("reportQty") == null ? "0" : dispatchOrderDetailData.getValue("reportQty").toString());
                    BigDecimal dispatchNumber = new BigDecimal(dispatchOrderDetailData.getValue("dispatchNumber") == null ? "0" : dispatchOrderDetailData.getValue("dispatchNumber").toString());
                    BigDecimal sum = reportQty1.add(new BigDecimal(reportWorkVo.getCompletedquantno().toString()));
                    String processname = (String) dispatcherOrderData.getValue("processName");
                    //切法明细ids
                    String cuttingWayDetailId = (String) dispatchOrderDetailData.getValue("cuttingWayDetailId");
                    //零件数量
                    BigDecimal partQuantity = new BigDecimal(dispatchOrderDetailData.getValue("partQuantity") == null ? "0" : dispatchOrderDetailData.getValue("partQuantity").toString());
                    if (processname != null && !"".equals(processname) && processname.contains("切管")) {
                        list.add(momDispatchOrderId);
                        //切法明细表ids
                        List<String> qfmxIds = cuttingWayDetailId.contains(",") ? Arrays.asList(cuttingWayDetailId.split(",")) : ListUtil.toList(cuttingWayDetailId);
                        EntityFilter entityFilter = new EntityFilter();
                        FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.In, qfmxIds, 0, ExpressRelationType.And, ExpressValueType.Value);
                        FilterCondition condition1 = new FilterCondition(0, "MomSegmentNumber", ExpressCompareType.Equal, "1", 0, ExpressRelationType.And, ExpressValueType.Value);
                        FilterCondition condition2 = new FilterCondition(0, "MomDataState", ExpressCompareType.Equal, "0", 0, ExpressRelationType.Empty, ExpressValueType.Value);
                        entityFilter.addFilterCondition(condition);
                        entityFilter.addFilterCondition(condition1);
                        entityFilter.addFilterCondition(condition2);
                        List<IEntityData> qfmxbList = qfLcp.query("MOMGLLJWLGLPLJGQFMXB", entityFilter);
                        if (qfmxbList.size() > 0) {
                            IEntityData childData = qfmxbList.get(0);
                            String mainId = childData.getValue("ParentID").toString();
                            IEntityData mainData = qfLcp.retrieve(mainId).getData();
                            BigDecimal momBy2 = new BigDecimal(mainData.getValue("MomBy2") == null ? "0" : (String) mainData.getValue("MomBy2"));
                            BigDecimal momBy3 = new BigDecimal(mainData.getValue("MomBy3") == null ? "0" : (String) mainData.getValue("MomBy3"));
                            //派工单完工 -----------更新MomBy3 同时数据同步给MomBy2
                            if (dispatchNumber.compareTo(sum) <= 0) {
                                ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
                                mainChange.getPropertyChanges().put("MomBy3", momBy3.add(partQuantity).toString());
                                mainChange.getPropertyChanges().put("MomBy2", momBy3.add(partQuantity).toString());
                                qfLcp.modify(mainChange);
                            }
                            if (dispatchNumber.compareTo(sum) > 0) {
                                //更新主表 MomBy2
                                ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
                                mainChange.getPropertyChanges().put("MomBy2", momBy2.add(BigDecimal.ONE.multiply(partQuantity.divide(dispatchNumber, 2, RoundingMode.HALF_UP))).toString());
                                qfLcp.modify(mainChange);
                            }
                        }
                    }
                    ModifyChangeDetail detailChange = new ModifyChangeDetail(dispatchOrderDetailId);
                    detailChange.getPropertyChanges().put("reportStatus", "1");
                    if (dispatchNumber.compareTo(sum) <= 0) {
                        detailChange.getPropertyChanges().put("reportStatus", "2");
                        detailChange.getPropertyChanges().put("reportQty", dispatchNumber);
                    } else if (dispatchNumber.compareTo(sum) == 0) {
                        throw new Exception(dispatchOrderDetailId + " 此工单已完工，不能报工！");
                    } else if (dispatchNumber.compareTo(sum) == -1) {
                        throw new Exception("报工数量大于可报工数量！");
                    }
                    dispatchDetailIdLcp.modify(detailChange);
                    //======================================================执行保存到派工单报工记录表=========================================================
                    IEntityData reportWorkData = reportWorkLcp.retrieveDefault();
                    ModifyChangeDetail reportWorkChange = new ModifyChangeDetail(reportWorkData.getID());
                    //派工单明细id关联字段
                    AssociationInfo DispatchOrderDetailAssociationInfo = new AssociationInfo();
                    DispatchOrderDetailAssociationInfo.setValue("MomDispatchOrderDetail", dispatchOrderDetailId);
                    reportWorkChange.getPropertyChanges().put("MomDispatchOrderDetail", DispatchOrderDetailAssociationInfo);
                    //派工单id关联字段
                    AssociationInfo DispatchOrderAssociationInfo = new AssociationInfo();
                    DispatchOrderAssociationInfo.setValue("MomDispatchOrder", momDispatchOrderId);
                    reportWorkChange.getPropertyChanges().put("MomDispatchOrder", DispatchOrderAssociationInfo);
                    //零件分批订单id关联字段
                    AssociationInfo batchAssociationInfo = new AssociationInfo();
                    batchAssociationInfo.setValue("MomPartOrder", componentBatchOrderId);
                    reportWorkChange.getPropertyChanges().put("MomPartOrder", batchAssociationInfo);
                    //零件订单id
                    AssociationInfo componentOrderAssociationInfo = new AssociationInfo();
                    componentOrderAssociationInfo.setValue("MomComponentOrderId", componentOrderId);
                    reportWorkChange.getPropertyChanges().put("MomComponentOrderId", componentOrderAssociationInfo);
                    //产线
                    AssociationInfo lineAssociationInfo = new AssociationInfo();
                    lineAssociationInfo.setValue("MomProductionLine", reportWorkVo.getLine_id());
                    reportWorkChange.getPropertyChanges().put("MomProductionLine", lineAssociationInfo);
                    //报工数量
                    reportWorkChange.getPropertyChanges().put("MomCompletedQuantNo", String.valueOf(reportWorkVo.getCompletedquantno()));
                    //报工时间
                    Date reportTime = formatter.parse(reportWorkVo.getEndtime());
                    reportWorkChange.getPropertyChanges().put("MomEndTime", reportTime);
                    //报工人
                    List<String> reportWorkers = reportWorkVo.getPeportingworkerid();
                    if (reportWorkers.size() > 0) {
                        ArrayList<String> childCode = new ArrayList<>();
                        childCode.add("DGMOMHQYBZBGDMX");
                        ArrayList<String> mainId = new ArrayList<>();
                        mainId.add(reportWorkData.getID());
                        for (String reportWorker : reportWorkers) {
                            //新增一条报工记录明细数据
                            mainId.add(reportWorkData.getValue("ID").toString());
                            IEntityData reportWorkMXData = reportWorkLcp.retrieveDefaultChild(childCode, mainId);
                            ModifyChangeDetail childChange = new ModifyChangeDetail(reportWorkMXData.getID());
                            //关联人员信息
                            AssociationInfo EmployeeAssociationInfo = new AssociationInfo();
                            EmployeeAssociationInfo.setValue("MomEmployeeId", reportWorker);
                            childChange.getPropertyChanges().put("MomEmployeeId", EmployeeAssociationInfo);
                            reportWorkChange.addChildChangeSet("DGMOMHQYBZBGDMX", childChange);
                            reportWorkLcp.modify(reportWorkChange);
                        }
                    }
                    //===========================================================报工数据回写到派工单表==============================================================
                    BigDecimal qty = new BigDecimal(dispatcherOrderData.getValue("qty") == null ? "0" : dispatcherOrderData.getValue("qty").toString());
                    BigDecimal finishedNum = new BigDecimal(dispatcherOrderData.getValue("finishedNum") == null ? "0" : dispatcherOrderData.getValue("finishedNum").toString());
                    BigDecimal total = finishedNum.add(new BigDecimal(reportWorkVo.getCompletedquantno().toString()));
                    ModifyChangeDetail dispatchOrderChange = new ModifyChangeDetail(momDispatchOrderId);
                    dispatchOrderChange.getPropertyChanges().put("reportingWorker", reportingWorker);
                    dispatchOrderChange.getPropertyChanges().put("productionStatus", "1");
                    dispatchOrderChange.getPropertyChanges().put("finishedNum", total);
                    if (qty.compareTo(total) <= 0) {
                        dispatchOrderChange.getPropertyChanges().put("productionStatus", "2");
                        dispatchOrderChange.getPropertyChanges().put("finishedNum", qty);
                    } else if (qty.compareTo(finishedNum) == 0) {
                        throw new Exception(dispatchOrderDetailId + " 此工单已完工！");
                    } else if (qty.compareTo(total) == -1) {
                        throw new Exception("报工数量大于可报工数量！");
                    }
                    dispatchOrderLcp.modify(dispatchOrderChange);
                }
            }
            //=====================================================更新零件订单表和零件分批订单的报工数量和状态=======================================================
            ModifyChangeDetail componentBatchOrderChange = new ModifyChangeDetail(componentBatchOrderId);
            String countSql = getCountSql(5, componentBatchOrderId);
            List<CountVo> countVoList = getBqlExecuter().executeSelectStatement(countSql, refIds, new BaseConvertToList<CountVo>() {
            });
            componentBatchOrderChange.getPropertyChanges().put("orderStatus", "1");
            if (countVoList.get(0).getTOTAL().compareTo(countVoList.get(0).getCOMPLETECONT()) == 0) {
                componentBatchOrderChange.getPropertyChanges().put("finishQty", componentBatchOrderData.getValue("qty"));
                componentBatchOrderChange.getPropertyChanges().put("orderStatus", "2");
            }
            componentBatchOrderLcp.modify(componentBatchOrderChange);
            IEntityData componentOrderData = componentOrderLcp.retrieve(componentOrderId).getData();
            ModifyChangeDetail componentOrderChange = new ModifyChangeDetail(componentOrderId);
            String countSql1 = getCountSql(6, componentOrderId);
            List<CountVo> countVoList1 = getBqlExecuter().executeSelectStatement(countSql1, refIds, new BaseConvertToList<CountVo>() {
            });
            componentOrderChange.getPropertyChanges().put("orderStatus", "1");
            if (countVoList1.get(0).getTOTAL().compareTo(countVoList1.get(0).getCOMPLETECONT()) == 0) {
                componentOrderChange.getPropertyChanges().put("finishQty", componentOrderData.getValue("qty"));
                componentOrderChange.getPropertyChanges().put("orderStatus", "2");
            }
            componentOrderLcp.modify(componentOrderChange);
            /*log.error("更新派工单表成功，马上执行线边库库存更新或新增线边库数据==============================================================");
            IEntityData lineData = lineLcp.retrieve(reportWorkVo.getLine_id()).getData();
            if (lineData == null) {
                throw new Exception("根据产线ID未查询到产下信息，请检查！" + reportWorkVo.getLine_id());
            }
            String kqId = (String) ((AssociationInfo) lineData.getValue("MomStore")).getValue("MomStore");
            EntityFilter xbkFilter = new EntityFilter();
            if (kqId == null || "".equals(kqId)) {
                throw new Exception("产线未关联库区，请维护后再操作！" + reportWorkVo.getLine_id());
            }
            list = list.stream().distinct().collect(Collectors.toList());
            for (int i = 0; i < list.size(); i++) {
                FilterCondition xbkCondition = new FilterCondition(0, "MomReservoirId", ExpressCompareType.Equal, kqId, 0, ExpressRelationType.And, ExpressValueType.Value);
                xbkFilter.addFilterCondition(xbkCondition);
                FilterCondition xbkCondition1 = new FilterCondition(0, "MomBatchProductionOrderId", ExpressCompareType.Equal, componentBatchOrderId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                xbkFilter.addFilterCondition(xbkCondition1);
                List<IEntityData> xbkDataList = xbkLcp.query(xbkFilter);
                //新增在制表数据
                if (xbkDataList.size() == 0) {
                    IEntityData xbkData = xbkLcp.retrieveDefault();
                    ModifyChangeDetail xbkChange = new ModifyChangeDetail(xbkData.getID());
                    //工号(零件分批订单没有)
                    IEntityData componentData = componentBatchOrderLcp.retrieve(componentBatchOrderId).getData();
                    xbkChange.getPropertyChanges().put("MomReservoirId", kqId);
                    xbkChange.getPropertyChanges().put("MomBatchProductionOrderId", componentBatchOrderId);
                    xbkChange.getPropertyChanges().put("MomLength", componentBatchOrderData.getValue("lengthNum"));
                    //排料记录id
                    String pljlId = componentData.getValue("MomDischargeId").toString();
                    IEntityData pljlData = pljuLcp.retrieve(pljlId).getData();
                    if (pljlData == null) {
                        throw new Exception("不存在排料记录数据！");
                    }
                    String momJobNumber = pljlData.getValue("MomJobNumber").toString();
                    String componentDrawingNo = pljlData.getValue("MomComponentDrawingNo").toString();
                    xbkChange.getPropertyChanges().put("MomJobNumber", momJobNumber);
                    xbkChange.getPropertyChanges().put("MomComponentDrawingNo", componentDrawingNo);
                    //左倒角
                    xbkChange.getPropertyChanges().put("MomLeftChamfer", componentData.getValue("leftChamfer"));
                    //右倒角
                    xbkChange.getPropertyChanges().put("MomRightChamfer", componentData.getValue("rightChamfer"));
                    //材质
                    xbkChange.getPropertyChanges().put("MomMaterialQuality", componentData.getValue("material"));
                    //规格
                    xbkChange.getPropertyChanges().put("MomSpecifications", componentData.getValue("specification"));
                    //左内镗
                    xbkChange.getPropertyChanges().put("MomLeftInsideBoring", componentData.getValue("leftInsideBoring"));
                    //左磨光
                    xbkChange.getPropertyChanges().put("MomLeftPolish", componentData.getValue("leftPolish"));
                    //右内镗
                    xbkChange.getPropertyChanges().put("MomRightInsideBoring", componentData.getValue("rightInsideBoring"));
                    //右磨光
                    xbkChange.getPropertyChanges().put("MomRightPolish", componentData.getValue("rightPolish"));
                    //批次号
                    xbkChange.getPropertyChanges().put("MomBatchNo", componentData.getValue("batchNo"));
                    //数量
                    xbkChange.getPropertyChanges().put("MomNumber", reportWorkVo.getCompletedquantno());
                    //物料形式
                    xbkChange.getPropertyChanges().put("MomMaterialForm", "6");
                    //物料状态
                    xbkChange.getPropertyChanges().put("MomMaterialState", "0");
                    xbkLcp.modify(xbkChange);
                }
                //直接加库存
                else {
                    IEntityData xbkData = xbkDataList.get(0);
                    Integer momNumber = (Integer) xbkData.getValue("MomNumber");
                    ModifyChangeDetail xbkChange = new ModifyChangeDetail(xbkData.getID());
                    xbkChange.getPropertyChanges().put("MomNumber", momNumber + reportWorkVo.getCompletedquantno());
                    xbkLcp.modify(xbkChange);
                }
                xbkLcp.save();
            }*/
            LogUtil.error("===========================102集控系统计划报工结束" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            qfLcp.save();
            reportWorkLcp.save();
            dispatchDetailIdLcp.save();
            dispatchOrderLcp.save();
            componentBatchOrderLcp.save();
            componentOrderLcp.save();
            tran.commit();
            //报工业务结束=============================================================================================================================
            returninfo.setCode(200);
            returninfo.setStatus(200);
            returninfo.setContent("操作成功");
        } catch (Throwable e) {
            tran.rollback();
            e.printStackTrace();
            returninfo.setContent("操作失败！" + e.getLocalizedMessage());
            returninfo.setStatus(500);
            returninfo.setCode(500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return returninfo;
    }
}
