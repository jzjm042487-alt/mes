package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.StockPlan;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.LayoutApprove.LayoutApprove;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PartScheduling.DgMomPartPlanInfo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PartScheduling.DgMombjpcglcz;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.AjaxResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

/**
 * 集控系统接口
 * 自动备料线
 */
@Path("/StockPlan")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface StockPlanService {
    /**
     *
     * 查询工号;
     */
    @POST
    @Path("/queryJobNumber")
    AjaxResult queryJobNumber(@RequestBody LayoutApprove layoutApprove);

    /**
     *
     * 查询部件号;
     */
    @POST
    @Path("/queryPartNumber")
    AjaxResult queryPartNumber(@RequestBody LayoutApprove layoutApprove);
    /**
     * 102产线查询；
     */
    @POST
    @Path("/queryLineManagementList")
    AjaxResult queryLineManagementList(@RequestBody LayoutApprove layoutApprove);

    /**
     * 查询备料产线排料数据
     */
    @POST
    @Path("/queryPartSchedulingDate")
    AjaxResult queryPartSchedulingDate(@RequestBody LayoutApprove layoutApprove);

    /**
     *  组装数据
     *  自动备料线:请求集控系统接口
     */
    @POST
    @Path("/momToJKPostProductionPlanBLX")
    AjaxResult momToJKPostProductionPlanBLX(@RequestBody DgMomPartPlanInfo dgMomPartPlanInfo);


    /**
     * 查询排产记录
     * 102
     */
    @POST
    @Path("findPartPlanProductionSchedulingJL/{limitlength}/{startpage}")
    AjaxResult findPartPlanProductionSchedulingJL(@RequestBody DgMombjpcglcz dgMombjpcglcz,
                                                  @PathParam("limitlength") Integer limitlength,
                                                  @PathParam("startpage") Integer startpage);


    /**
     * 查询排产记录
     * 103
     */
    @POST
    @Path("findPartPlanProductionSchedulingJL103/{limitlength}/{startpage}")
    AjaxResult findPartPlanProductionSchedulingJL103(@RequestBody DgMombjpcglcz dgMombjpcglcz,
                                                  @PathParam("limitlength") Integer limitlength,
                                                  @PathParam("startpage") Integer startpage);

    /**
     * 查询排产记录(自动焊)
     * 103
     */
    @POST
    @Path("findZDHProductionSchedulingJL103/{limitlength}/{startpage}")
    AjaxResult findZDHProductionSchedulingJL103(@RequestBody DgMombjpcglcz dgMombjpcglcz,
                                                     @PathParam("limitlength") Integer limitlength,
                                                     @PathParam("startpage") Integer startpage);


    /**
     * 查看排产的参数和结果
     * 102
     */
    @POST
    @Path("/findPartSchedulingParamterAndResult")
    AjaxResult findPartSchedulingParamterAndResult(@RequestBody DgMombjpcglcz dgMombjpcglcz);



    /**
     * 查询排产记录
     * =======================================102===================================
     * 弯管任务
     */
    @POST
    @Path("/findBendingPlanSchedulingJL/{limitlength}/{startpage}")
    AjaxResult findBendingPlanSchedulingJL(@RequestBody DgMombjpcglcz dgMombjpcglcz,
                                           @PathParam("limitlength") Integer limitlength,
                                           @PathParam("startpage") Integer startpage);

    /**
     * 查看排产的参数和结果
     * =======================================102===================================
     * 弯管任务
     */
    @POST
    @Path("/findBendingPlanSchedulingParamterAndResult")
    AjaxResult findBendingPlanSchedulingParamterAndResult(@RequestBody DgMombjpcglcz dgMombjpcglcz);




    /**
     *
     * =======================================103===================================
     *  组装数据
     *  103
     *  自动备料线:请求集控系统接口
     *
     */
    @POST
    @Path("/momToJKPostProductionPlanBLX103")
    AjaxResult momToJKPostProductionPlanBLX103(@RequestBody DgMomPartPlanInfo dgMomPartPlanInfo);


    /**
     * 103  自动备料线:撤回操作
     */
    @POST
    @Path("/momStockPreparationRevocation103")
    AjaxResult momStockPreparationRevocation103(@RequestBody DgMomPartPlanInfo dgMomPartPlanInfo);




    /**
     * 查看排产的参数和结果(自动焊)
     * 103
     */

    @POST
    @Path("/findZDHParamterAndResult")
    AjaxResult findZDHParamterAndResult(@RequestBody DgMombjpcglcz dgMombjpcglcz);



    /**
     *
     * 根据工号，部件号，查询部件计划，及部件焊口的详细信息
     */
    @PostMapping("/StockPlan/queryPartHKData")
    @ResponseBody

    @POST
    @Path("/queryPartHKData")
    AjaxResult queryPartHKData(@RequestBody LayoutApprove layoutApprove);




}
