package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.DispatchOrderSettleAccounts;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.AjaxResult;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("/DispatchOrderSettleAccounts")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface DispatchOrderSettleAccountsService {


    /**
     * 查询尚未结算并完工的派工单
     * @param
     * @return
     */
    @POST
    @Path("/findDispatchOrderNotSettleAccounts/{limitlength}/{startpage}")
    AjaxResult findDispatchOrderNotSettleAccounts(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount,
                                                  @PathParam("limitlength") Integer limitlength,
                                                  @PathParam("startpage") Integer startpage);



    /**
     * 查询派工单对应的零件信息
     * @param
     * @return
     */

    @POST
    @Path("/findDispatchOrderComponentInfo")
    AjaxResult findDispatchOrderComponentInfo(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount);



    /**
     * 查询报工人员信息
     */
    @POST
    @Path("/findDispatchOrderComponentBgPerson")
    AjaxResult findDispatchOrderComponentBgPerson(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount);

    /**
     * 保存审核记录
     */
    @POST
    @Path("/saveDispatchOrderComponentJSperson/{momdispatchorderid}/{mompartid}/{momteamgroupid}/{momlsabandon}/{momremark}")
    AjaxResult saveDispatchOrderComponentJSperson(@RequestBody List<DgMomFgmJsmx> dgMomFgmJsmxList,
                                                  @PathParam("momdispatchorderid") String momdispatchorderid,
                                                  @PathParam("mompartid") String mompartid,
                                                  @PathParam("momteamgroupid") String momteamgroupid,
                                                  @PathParam("momlsabandon") String momlsabandon,
                                                  @PathParam("momremark") String momremark);


    /**
     * 查询派工单明细,即完工的班计划工单
     * @param
     * @return
     */
    @POST
    @Path("/findWgDispatchOrderDetail")
    AjaxResult findWgDispatchOrderDetail(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount);


    /**
     * 查询派工单的报工记录明细
     * @param
     * @return
     */
    @POST
    @Path("/findDispatchOrderBgJlDetail")
    AjaxResult findDispatchOrderBgJlDetail(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount);

    /**
     * 查询结算审批记录;
     */
    @POST
    @Path("/findDispatchOrderSettleAccountRecords")
    AjaxResult findDispatchOrderSettleAccountRecords(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount);


    /**
     * 查询结算审批记录明细;
     */
    @POST
    @Path("/findDispatchOrderSettleAccountRecordsMX")
    AjaxResult findDispatchOrderSettleAccountRecordsMX(@RequestBody DgMomFgmJs dgMomFgmJs);


//    /**
//     * 统一入口
//     * 普通派工单报工，统计报工人员及报工时间；
//     */
//    @POST
//    @Path("/recordsDispatchOrderReportWorkPersonnelandTime")
//    AjaxResult recordsDispatchOrderReportWorkPersonnelandTime(@RequestBody List<DgMomFgmJs> dgMomFgmJsList);
//
//    /**
//     * 统一入口
//     * 质检派工单报工，统计质检人员及质检时间；
//     */
//    @POST
//    @Path("/recordsDispatchOrderCheckPersonnelandTime")
//    AjaxResult recordsDispatchOrderCheckPersonnelandTime(@RequestBody List<DgMomFgmJs> dgMomFgmJsList);


    /**
     * 103管屏
     * 一屏一卡,文件号同步
     */
    @POST
    @Path("/synchronizationWjh")
    AjaxResult synchronizationWjh(@RequestBody DgMomFgmJs dgmomfgmjs);


    /**
     * 手动触发，生成工艺路线明细；
     */
    @POST
    @Path("/generateGylxmx")
    AjaxResult generateGylxmx(@RequestBody DgMomFgmJs dgmomfgmjs);



    /**
     * 手动触发，删除部件工艺信息
     */
    @POST
    @Path("/deleteBjInfo/{cztype}")
    AjaxResult deleteBjInfo(@RequestBody DgMomFgmJs dgmomfgmjs,@PathParam("cztype") Integer cztype);


    /**
     * 查询部件信息列表
     */
    @POST
    @Path("/findBjInfo")
    AjaxResult findBjInfo(@RequestBody DgMomFgmJs dgmomfgmjs);


    /**
     * 查询部件工艺信息数量
     */
    @POST
    @Path("/findBjInfoCount/{cztype}")
    AjaxResult findBjInfoCount(@RequestBody DgMomFgmJs dgmomfgmjs,@PathParam("cztype") Integer cztype);



    /**
     * 查询部件工艺信息同步情况
     */

    @POST
    @Path("/findBjInfoZH/{cztype}")
    AjaxResult findBjInfoZH(@RequestBody DgMomFgmJs dgmomfgmjs,@PathParam("cztype") Integer cztype);




















}
