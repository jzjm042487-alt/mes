package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PartScheduling.DgMombjpcglcz;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.AjaxResult;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;


import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

/**
 * 接长计划
 */
@Path("/ExtensionPlan")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ExtensionPlanService {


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
     * 产线变更
     * @param
     * @param
     * @return
     */
    @POST
    @Path("/updateMomproductionlines/{id}/{momproductionlinesid}")
    AjaxResult updateMomproductionlines(@PathParam("id") String id,
                                        @PathParam("momproductionlinesid") String momproductionlinesid);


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
     * 接长计划报工;
     * 补报
     */
    @POST
    @Path("/extensionPlanReportWorkBB")
    AjaxResult extensionPlanReportWorkBB(@RequestBody ExtensionPlanInfo extensionPlanInfo);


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



    /**
     * 自动组焊线任务（SCADA上位机）=================102
     * 机焊任务报工
     */
    @POST
    @Path("/scadaReportWorkToMom")
    AjaxResult scadaReportWorkToMom(@RequestBody ScadaReportWorkToMom scadareportworktomom);


    /**
     * 校验是否需要扫码上料
     */
    @POST
    @Path("/checkScanCodeToLoadMaterial")
    AjaxResult checkScanCodeToLoadMaterial(@RequestBody ExtensionPlanInfo extensionPlanInfo);


    /**
     * 扫码上料
     * 可扫头码，或者未码
     * 逻辑判断，能否上料
     */
    @POST
    @Path("/scanCodeToLoadMaterial")
    AjaxResult scanCodeToLoadMaterial(@RequestBody ExtensionPlanInfo extensionPlanInfo);


    /**
     * 扫码上料
     * 可扫头码，或者未码
     * 强制上料
     */
    @POST
    @Path("/qZscanCodeToLoadMaterial")
    AjaxResult qZscanCodeToLoadMaterial(@RequestBody ExtensionPlanInfo extensionPlanInfo);



    /**
     * 扫码上料
     * 可扫头码，或者未码
     * 根据条码，查询相关在制品信息;
     */
    @POST
    @Path("/findZzpInfoByCode/{allCode}")
    AjaxResult findZzpInfoByCode(@PathVariable("allCode") String allCode);






    /**
     * 请求剥标机,获取头尾码
     */
    @POST
    @Path("/getHeadAndTailCode/{lineId}")
    AjaxResult getHeadAndTailCode(@PathParam("lineId") String lineId);





    /**
     * 自动组焊线任务（SCADA上位机）=================103
     * 机焊任务报工
     */
    @POST
    @Path("/scadaReportWorkToMom103")
    AjaxResult scadaReportWorkToMom103(@RequestBody ScadaReportWorkToMom scadareportworktomom);



    /**
     *
     * 根据接长计划id,查询在制品信息
     *
     */
    @POST
    @Path("/findZzpInfo/{id}")
    AjaxResult findZzpInfo(@PathParam("id") String id);



    /**
     *
     * 自动组焊线任务（SCADA上位机） 机焊任务报工------撤回
     * 机焊任务报工------撤回
     * 102
     * 根据在制品ID
     *
     */
    @POST
    @Path("/scadaReportWorkToMomCancel")
    AjaxResult scadaReportWorkToMomCancel(@RequestBody ScadaReportWorkToMom scadareportworktomom);



    /**
     * MOM系统录入信息进行补报发起操作
     * 102机焊任务报工(补报转发操作)
     */
    @POST
    @Path("/scadaReportWorkToMomBb")
    AjaxResult scadaReportWorkToMomBb(@RequestBody ScadaReportWorkToMom scadareportworktomom);





    /**
     *
     * 接长计划虚拟报工;
     *
     */
    @POST
    @Path("/extensionPlanReportWorkXn")
    AjaxResult extensionPlanReportWorkXn(@RequestBody ExtensionPlanInfo extensionPlanInfo);


}
