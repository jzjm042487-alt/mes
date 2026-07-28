package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PartScheduling;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.LayoutApprove.LayoutApprove;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.AjaxResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * 部件排料
 */
@Path("/PartScheduling")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface PartSchedulingService {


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
     * 查询部件计划；
     */
    @POST
    @Path("/findPartPlanList")
    AjaxResult findPartPlanList(@RequestBody DgMomPartPlanInfo dgMomPartPlanInfo);


    /**
     * 排产保存；
     */
    @POST
    @Path("/savePartPlanProductionScheduling")
    AjaxResult savePartPlanProductionScheduling(@RequestBody DgMomPartPlanPlus dgMomPartPlanPlus);


    /**
     * 查询排产记录
     */
    @POST
    @Path("/findPartPlanProductionSchedulingJL/{limitlength}/{startpage}")
    AjaxResult findPartPlanProductionSchedulingJL(@RequestBody DgMombjpcglcz dgMombjpcglcz,
                                                  @PathParam("limitlength") Integer limitlength,
                                                  @PathParam("startpage") Integer startpage);

    /**
     * 组装数据
     * 请求集控系统接口
     * 自动备料线
     */

    @POST
    @Path("/momToJKPostProductionPlanBLX")
    AjaxResult momToJKPostProductionPlanBLX(@RequestBody DgMomPartPlanInfo dgMomPartPlanInfo);






    /**
     * 查询产线信息
     * 102
     */
    @POST
    @Path("/findLineManagement")
    AjaxResult findLineManagement(@RequestBody DgMomLineManagement dgmomlinemanagement);


    /**
     * 查看排产的参数和结果
     * 102
     */
    @POST
    @Path("/findPartSchedulingParamterAndResult")
    AjaxResult findPartSchedulingParamterAndResult(@RequestBody DgMombjpcglcz dgMombjpcglcz);




    /**
     * 102
     * 查询弯管任务
     */
    @POST
    @Path("/findBendingPlanToScada")
    AjaxResult findBendingPlanToScada(@RequestBody DgMomLljjjhglwgjh dgmomlljjjhglwgjh);



    /**
     * 102
     * 弯管任务
     * 弯管计划下发（SCADA）
     */
    @POST
    @Path("/bendingPlanToScada")
    AjaxResult bendingPlanToScada(@RequestBody DgMomLljjjhglwgjh dgmomlljjjhglwgjh);





}
