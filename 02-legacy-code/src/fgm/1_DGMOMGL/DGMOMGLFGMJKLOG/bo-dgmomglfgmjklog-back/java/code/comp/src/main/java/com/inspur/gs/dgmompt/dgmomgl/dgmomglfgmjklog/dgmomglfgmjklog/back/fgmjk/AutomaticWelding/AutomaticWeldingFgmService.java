package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.AutomaticWelding;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.AssemblyPlan.DgMomComponentBatchOrder;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.AssemblyPlan.DgMomScgl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.AjaxResult;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;


@Path("/AutomaticWelding")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface AutomaticWeldingFgmService {




    /**
     * 查询已生成落料订单的部件计划
     * @param
     * @return
     */
    @POST
    @Path("/findPartPlanList/{limitlength}/{startpage}")
    AjaxResult findPartPlanList(@RequestBody DgMomScgl dgmomscgl,
                                @PathParam("limitlength") Integer limitlength,
                                @PathParam("startpage") Integer startpage);



    /**
     * 查询已经做过计划编制的部件计划
     * @param
     * @return
     */
    @POST
    @Path("/findPartPlanListYbz/{limitlength}/{startpage}")
    AjaxResult findPartPlanListYbz(@RequestBody DgMomScgl dgmomscgl,
                                   @PathParam("limitlength") Integer limitlength,
                                   @PathParam("startpage") Integer startpage);


    /**
     * 根据部件计划查询管屏订单
     * @param
     * @return
     */
    @POST
    @Path("/findGpOrderList")
    AjaxResult findGpOrderList(@RequestBody DgMomScgl dgmomscgl);


    /**
     *
     * 根据管屏订单的ID,查询管屏下的次大屏和小屏；
     *
     */
    @POST
    @Path("/findCdpAndXpOrderList/{czle}")
    AjaxResult findCdpAndXpOrderList(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder,@PathParam("czle") Integer czle);


    /**
     * 小屏和次大屏下发派工
     * 生成班计划
     */
    @POST
    @Path("/makeCdpAndXpClassPlan")
    AjaxResult makeCdpAndXpClassPlan(@RequestBody List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList);



    /**
     * 查询部件下的管屏订单，并把次大屏和小屏一起展示；
     */
    @POST
    @Path("/findGpAndCdpAndXpOrderList")
    AjaxResult findGpAndCdpAndXpOrderList(@RequestBody DgMomScgl dgmomscgl);


    /**
     * 查询部件下的管屏订单，并把次大屏和小屏一起展示；
     * 按照管屏订单分组;
     */
    @POST
    @Path("/findGpAndCdpAndXpOrderListFZ")
    AjaxResult findGpAndCdpAndXpOrderListFZ(@RequestBody List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList);


    /**
     * 查询设备台账
     */
    @POST
    @Path("/findSBTZ")
    AjaxResult findSBTZ(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder);


    /**
     * 自动焊计划编制，保存班组和计划完成时间;  ========(BC)
     * 管屏为维度下发派工,直接生成班计划       ========(AB)
     */
    @POST
    @Path("/updateComponentBatchOrderList/{kua}")
    AjaxResult updateComponentBatchOrderList(@PathParam("kua") String kua,
                                             @RequestBody List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList);


    /**
     * 自动焊计划编制，保存班组和计划完成时间;  ========(BC)
     * 管屏为维度下发派工,直接生成班计划       ========(AB)
     * 自动焊计划编制【重发业务--下发AB,BC跨任务】
     * 保存分配的班组和计划完成时间;操作管屏下的小屏和次大屏生成班计划
     * （根据分批订单查找派工单，然后将派工单进行班计划操作）
     */
    @POST
    @Path("/updateComponentBatchOrderListBY/{kua}")
    AjaxResult updateComponentBatchOrderListBY(@PathParam("kua") String kua,
                                             @RequestBody List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList);



    /**
     * 自动焊任务下发 次大屏为主
     * 次大屏为主
     */
    @POST
    @Path("/xfAutomaticWeldTask/{cztype}")
    AjaxResult xfAutomaticWeldTask(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder,
                                   @PathParam("cztype") Integer cztype);



    /**
     * 以部件订单维度，统计AB跨已下发的管屏情况
     * 集控下发
     */
    @POST
    @Path("/xfAutomaticWeldTaskList/{limitlength}/{startpage}")
    AjaxResult xfAutomaticWeldTaskList(@RequestBody DgMomScgl dgmomscgl,
                                       @PathParam("limitlength") Integer limitlength,
                                       @PathParam("startpage") Integer startpage);


    /**`
     * 以部件订单维度，统计AB跨已下发的次大屏信息
     * 集控下发
     */
    @POST
    @Path("/xfAutomaticWeldTaskCdpList")
    AjaxResult xfAutomaticWeldTaskCdpList(@RequestBody DgMomScgl dgmomscgl);


    /**
     * 统计AB跨已下发的小屏订单;
     * 集控下发
     */
    @POST
    @Path("/xfAutomaticWeldTaskXpList")
    AjaxResult xfAutomaticWeldTaskXpList(@RequestBody DgMomScgl dgmomscgl);



    /**
     * 统计AB跨已下发的小屏订单(没有次大屏的小屏)
     * 集控下发
     */
    @POST
    @Path("/xfAutomaticWeldTaskXpListNotCdp")
    AjaxResult xfAutomaticWeldTaskXpListNotCdp(@RequestBody DgMomScgl dgmomscgl);


    /**
     * 自动焊任务下发
     * 小屏为主
     */
    @POST
    @Path("/xfAutomaticWeldTaskXp/{cztype}")
    AjaxResult xfAutomaticWeldTaskXp(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder,
                                     @PathParam("cztype") Integer cztype);




    /**
     * 小屏需求汇总；
     */
    @POST
    @Path("/xpWlXq")
    AjaxResult xpWlXq(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder);



    /**
     * 小屏需求汇总；（小屏维度）
     */
    @POST
    @Path("/zxpWlXq")
    AjaxResult zxpWlXq(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder);



    /**
     * 计划转跨
     * 将BC跨的数据转成AB跨数据
     */
    @POST
    @Path("/automaticWeldingZk")
    AjaxResult automaticWeldingZk(@RequestBody List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList);



    /**
     * 小屏需求汇总；（小屏维度）
     */
    @POST
    @Path("/zTxpWlXq")
    AjaxResult zTxpWlXq(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder);



    /**
     * 集控下发统计，以部件订单为维度，统计AB跨已下发的次大屏情况
     */
    @POST
    @Path("/xfAutomaticWeldTaskCdpList_ZDH")
    AjaxResult xfAutomaticWeldTaskCdpList_ZDH(@RequestBody DgMomScgl dgmomscgl);



    /**
     * 查询分配到AB跨的小屏订单(没有次大屏的小屏)
     */
    @POST
    @Path("/xfAutomaticWeldTaskXpListNotCdp_ZDH")
    AjaxResult xfAutomaticWeldTaskXpListNotCdp_ZDH(@RequestBody DgMomScgl dgmomscgl);


}
