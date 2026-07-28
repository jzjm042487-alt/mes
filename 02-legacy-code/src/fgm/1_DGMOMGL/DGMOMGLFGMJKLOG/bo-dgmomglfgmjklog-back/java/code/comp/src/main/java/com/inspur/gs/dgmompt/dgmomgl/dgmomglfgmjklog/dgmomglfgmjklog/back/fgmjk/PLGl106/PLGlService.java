package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PLGl106;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.AjaxResult;
import org.springframework.web.bind.annotation.RequestBody;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;


@Path("/PLGl")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface PLGlService {


    /**
     * 备料计划查询，
     * 条件：
     * 1.含有数控工序的备料计划
     * 2.没有做完排产的备料计划
     *
     */
    @POST
    @Path("/queryBlPlanList/{typeBS}/{startpage}/{limitlength}")
    AjaxResult queryBlPlanList(@RequestBody Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb106,
                               @PathParam("typeBS") Integer typeBS,
                               @PathParam("limitlength") Integer limitlength,
                               @PathParam("startpage") Integer startpage);



    /**
     * 构建本次排版明细
     * mombcplqty : 原材料数量
     */
    @POST
    @Path("/buildPbList/{yclsl}")
    AjaxResult buildPbList(@RequestBody Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb106,
                           @PathParam("yclsl") Integer yclsl);




    /**
     *  保存排料记录
     */
    @POST
    @Path("/savePlJlInfoList")
    AjaxResult savePlJlInfoList(@RequestBody List<Dgmomptdgmomglljjsczxblb106> dgmomptdgmomglljjsczxblb106ListL);

    /**
     *
     * 查询采用分体排料方式未排完的数据
     *
     */
    @POST
    @Path("/findPlJlMx")
    AjaxResult findPlJlMx(@RequestBody Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb106);


    /**
     *
     * 分体排料未排完的数据继续排料保存；
     *
     */
    @POST
    @Path("/updatePlJlMx")
    AjaxResult updatePlJlMx(@RequestBody List<Dgmomptdgmomglfgmpljlmxb> dgmomptdgmomglfgmpljlmxbList);




    /**
     * 排料操作日志查询，
     *
     */
    @POST
    @Path("/queryPlanList/{startpage}/{limitlength}")
    AjaxResult queryPlanList(@RequestBody Dgmomptdgmomglfgmpljlb dgmomptdgmomglfgmpljlb,
                                                           @PathParam("limitlength") Integer limitlength,
                                                           @PathParam("startpage") Integer startpage);



    /**
     * 查询排料操作的备料计划明细
     *
     */
    @POST
    @Path("/queryPlCzMxList")
    AjaxResult queryPlCzMxList(@RequestBody Dgmomptdgmomglfgmpljlb dgmomptdgmomglfgmpljlb);



    /**
     *
     * 本次排版文件是否重复
     *
     */
    @POST
    @Path("/wjmcCFJC/{wjmc}")
    AjaxResult wjmcCFJC(@PathParam("wjmc") String wjmc);




    /**
     *
     * 106备料计划批量撤回
     *
     */
    @POST
    @Path("/chPlanList")
    AjaxResult chPlanList(@RequestBody Dgmomptdgmomglfgmpljlb dgmomptdgmomglfgmpljlb);





    /**
     *
     * 保存106排料结果（父子孙三层结构）
     *
     *
     */
    @POST
    @Path("/savePlJlInfoNew")
    AjaxResult savePlJlInfoNew(@RequestBody SavePlJlRequest request);





    /**
     * 同步备料计划数据到下料软件中间表
     * 将DGMOMPTDGMOMGLLJJSCZXBLB106表中未同步的数据（MOMBY8不为'1'）同步到WorkOrder中间表
     */
    @POST
    @Path("/syncBlPlanToXS")
    AjaxResult syncBlPlanToXS(@RequestBody Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb106);



}
