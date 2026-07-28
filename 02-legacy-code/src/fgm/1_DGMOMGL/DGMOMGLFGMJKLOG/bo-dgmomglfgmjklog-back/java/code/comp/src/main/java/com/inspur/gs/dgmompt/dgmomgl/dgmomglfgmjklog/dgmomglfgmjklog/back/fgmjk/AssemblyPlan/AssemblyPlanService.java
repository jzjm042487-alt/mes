package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.AssemblyPlan;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.DispatchOrderSettleAccounts.DispatchOrderSettleAccount;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.FixedWelding.DgMomBgRecords;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.AjaxResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("/AssemblyPlan")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface AssemblyPlanService {



    /**
     * 根据部件图号，查询部件下的所有零件信息
     *
     */
    @POST
    @Path("/queryPartXCompentList")
    AjaxResult queryPartXCompentList(@RequestBody DgMomScgl dgMomScgl);



    /**
     * 手持端 查询103的部件计划
     *
     */
    @POST
    @Path("/queryPartPlanListSCD")
    AjaxResult queryPartPlanListSCD(@RequestBody DgMomScgl dgMomScgl);

    /**
     * 查询103的部件计划
     */
    @POST
    @Path("/queryPartPlanList/{limitlength}/{startpage}")
    AjaxResult queryPartPlanList(@RequestBody DgMomScgl dgMomScgl,
                                        @PathParam("limitlength") Integer limitlength,
                                        @PathParam("startpage") Integer startpage);

    /**
     * 查询装配件的生产订单
     * dgmomptcomponentbatchorder
     */
    @POST
    @Path("/queryComponentBatchOrder/{limitlength}/{startpage}")
    AjaxResult queryComponentBatchOrder(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder,
                                        @PathParam("limitlength") Integer limitlength,
                                        @PathParam("startpage") Integer startpage);

    /**
     * 查询103工厂下所有的班组;
     */
    @POST
    @Path("/queryBzList")
    AjaxResult queryBzList(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder);

    /**
     * 管屏加工等级管理
     */
    @POST
    @Path("/queryPanelGradeList")
    AjaxResult queryPanelGradeList(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder);

    /**
     * 部件类型
     */
    @POST
    @Path("/queryPartTypeList")
    AjaxResult queryPartTypeList(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder);


    /**
     * 根据部件类型ID,查询管屏类型
     */
    @POST
    @Path("/queryTubePanelListByPartTypeID")
    AjaxResult queryTubePanelListByPartTypeID(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder);


    /**
     * 管屏下发确认保存---管屏下发确认保存(派工单操作)
     * DgMomComponentBatchOrder
     */
    @POST
    @Path("/saveComponentBatchOrder")
    AjaxResult saveComponentBatchOrder(@RequestBody List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList);


    /**
     * 管屏下发确认保存---管屏下发确认保存(派工单明细操作)
     * DgMomComponentBatchOrder
     */
    @POST
    @Path("/saveComponentBatchOrder1")
    AjaxResult saveComponentBatchOrder1(@RequestBody List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList);



    /**
     * 管屏下发撤回；
     *
     */
    @POST
    @Path("/revocationDgMomComponentBatchOrder/{partorderplanid}")
    AjaxResult revocationDgMomComponentBatchOrder(@RequestBody DgMomComponentBatchOrder dgmomcomponentbatchorder,
                                                  @PathParam("partorderplanid") String partorderplanid);



    /**
     * 查询管屏等级下的大工序信息；
     */
    @POST
    @Path("/findPanelGradeGxInfo")
    AjaxResult findPanelGradeGxInfo(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder);

    /**
     * 查询下级零件明细（生产情况）
     */
    @POST
    @Path("/queryNextComponentBatchOrder")
    AjaxResult queryNextComponentBatchOrder(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder);

    /**
     * 根据生产订单，查询派工单列表;
     */
    @POST
    @Path("/queryDispatchOrderList")
    AjaxResult queryDispatchOrderList(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder);


    /**
     * 根据生产订单，查询派工单明细列表;
     */
    @POST
    @Path("/queryDispatchOrderListMX")
    AjaxResult queryDispatchOrderListMX(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder);




    /**
     * 查询已经下发装配计划的生产订单
     * dgmomptcomponentbatchorder
     */
    @POST
    @Path("/queryXfComponentBatchOrder/{limitlength}/{startpage}")
    AjaxResult queryXfComponentBatchOrder(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder,
                                          @PathParam("limitlength") Integer limitlength,
                                          @PathParam("startpage") Integer startpage);


    /**
     * 根据生产订单，查询派工单列表及完成进度;
     */
    @POST
    @Path("/queryDispatchOrderListAndSchedule")
    AjaxResult queryDispatchOrderListAndSchedule(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder);


    /**
     * 查询班组下的人员信息；
     */
    @POST
    @Path("/queryTeamGroupPersonnel")
    AjaxResult queryTeamGroupPersonnel(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder);


    /**
     * 装配计划工序报工
     */
    @POST
    @Path("/dispatchOrderDetailReportWork")
    AjaxResult dispatchOrderDetailReportWork(@RequestBody DgMomBgRecords dgMomBgRecords);



    /**
     * 根据派工单ID进行报工撤回操作【派工单明细报工撤回 【以大工序为维度可以批量和单独选择工序进行报工撤回】】
     */
    @POST
    @Path("/dispatchOrderDetailReportWorkCH")
    AjaxResult dispatchOrderDetailReportWorkCH(@RequestBody DgMomBgRecords dgMomBgRecords);

    /**
     * 装配计划（手持端）
     * 装配计划
     * 手动触发生成在制品
     */
    @POST
    @Path("/generateZzp")
    AjaxResult generateZzp(@RequestBody DgMomBgRecords dgMomBgRecords);


    /**
     * 装配计划（web）
     * 装配计划
     * 手动触发生成在制品
     */
    @POST
    @Path("/generateWebZzp")
    AjaxResult generateWebZzp(@RequestBody List<DispatchOrderSettleAccount> dispatchOrderInfoList);


    /**
     * 查询报工明细;
     */
    @POST
    @Path("/findDispatchOrderReportWorkDetail")
    AjaxResult findDispatchOrderReportWorkDetail(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder);




    /**
     * 查询管屏下的等级及工序工作占比
     */
    @POST
    @Path("/findGpDjAndGxZbList")
    AjaxResult findGpDjAndGxZbList(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder);



    /**
     * 查询管屏订单的大工序的进度；
     */
    @POST
    @Path("/findGpOrderProcessList")
    AjaxResult findGpOrderProcessList(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder);




    /**
     * 查询当前登录人的信息及班组信息
     */
    @POST
    @Path("/findLoginPersonInfo")
    AjaxResult findLoginPersonInfo(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder);


    /**
     * 查询没有分组的工序;
     * 未分组的工序工单，作为普通工序报工；
     */
    @POST
    @Path("/queryDispatchOrderListAndSchedule111")
    AjaxResult queryDispatchOrderListAndSchedule111(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder);



    /**
     * 装配计划工序报工 【以普通工序为维度进行报工】
     */
    @POST
    @Path("/dispatchOrderDetailReportWorkPT")
    AjaxResult dispatchOrderDetailReportWorkPT(@RequestBody DgMomBgRecords dgMomBgRecords);


    /**
     * 查询报工明细;
     * 普通工序的报工记录；
     */
    @POST
    @Path("/findDispatchOrderReportWorkDetail111")
    AjaxResult findDispatchOrderReportWorkDetail111(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder);





}
