package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan103;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PartScheduling.DgMombjpcglcz;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.AjaxResult;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

@Path("/ExtensionPlan103")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ExtensionPlanService103 {


    /**
     * 接长计划任务查询
     * @param
     * @param
     * @return
     */
    @POST
    @Path("/findExtensionPlanList/{limitlength}/{startpage}")
    AjaxResult findExtensionPlanList(@RequestBody ExtensionPlanInfo extensionPlanInfo,
                                     @PathParam("limitlength") Integer limitlength,
                                     @PathParam("startpage") Integer startpage);



    /**
     * 拼法明细查询
     * @param
     * @param
     * @return
     */
    @POST
    @Path("/findExtensionPlanDetailList")
    AjaxResult findExtensionPlanDetailList(@RequestBody ExtensionPlanInfo extensionPlanInfo);


    /**
     * 根据拼法ID,查询拼法明细；
     */
    @POST
    @Path("/findPfMxListByID")
    AjaxResult findPfMxListByID(@RequestBody ExtensionPlanInfo extensionPlanInfo);

    /**
     * 接长计划报工;
     */
    @POST
    @Path("/extensionPlanReportWork")
    AjaxResult extensionPlanReportWork(@RequestBody ExtensionPlanInfo extensionPlanInfo);


    /**
     * 查询产线信息
     * (下拉框)
     */
    @POST
    @Path("/findProductionLineInfoList")
    AjaxResult findProductionLineInfoList(@RequestBody ExtensionPlanInfo extensionPlanInfo);




    /**
     * 接长计划任务查询--接口下发
     * @param
     * @param
     * @return
     */
    @POST
    @Path("/findExtensionPlanListWXF")
    AjaxResult findExtensionPlanListWXF(@RequestBody ExtensionPlanInfo extensionPlanInfo);


    /**
     * 接长计划下发-接口下发
     * @param
     * @param
     * @return
     */
    @POST
    @Path("/xfExtensionPlanListWXF")
    AjaxResult xfExtensionPlanListWXF(@RequestBody ExtensionPlanInfo extensionPlanInfo);


    /**
     * 查询接长计划排产记录
     */
    @POST
    @Path("/findExtensionPlanSchedulingJL/{limitlength}/{startpage}")
    AjaxResult findExtensionPlanSchedulingJL(@RequestBody DgMombjpcglcz dgMombjpcglcz,
                                             @PathParam("limitlength") Integer limitlength,
                                             @PathParam("startpage") Integer startpage);
}
