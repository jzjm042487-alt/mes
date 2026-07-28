package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.FixedWelding;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.AjaxResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * 固定焊任务
 */
@Path("/FixedWelding")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface FixedWeldingService {


    /**
     * 查询工号
     */
    @POST
    @Path("/queryJobNumber")
    AjaxResult queryJobNumber(@RequestBody DgMomDispatchorder dgMomDispatchorder);


    /**
     * 查询部件号
     */
    @POST
    @Path("/queryPartNumber")
    AjaxResult queryPartNumber(@RequestBody DgMomDispatchorder dgMomDispatchorder);


    /**
     * 根据工号和部件号，查询零件清单列表；
     */
    @POST
    @Path("/queryComponentNumber")
    AjaxResult queryComponentNumber(@RequestBody DgMomDispatchorder dgMomDispatchorder);




    /**
     * 查询，材质，外径，壁厚；
     */
    @POST
    @Path("/queryComponentInfo")
    AjaxResult queryComponentInfo(@RequestBody DgMomDispatchorder dgMomDispatchorder);


    /**
     * 查询焊接工序
     */
    @POST
    @Path("/queryWeldingProcedure")
    AjaxResult queryWeldingProcedure(@RequestBody DgMomDispatchorder dgMomDispatchorder);


    /**
     * 保存焊接任务
     */
    @POST
    @Path("/saveWeldingTask")
    AjaxResult saveWeldingTask(@RequestBody List<DgMomDispatchorder> dgMomDispatchorderList);


    /**
     * 焊接任务编辑保存
     */
    @POST
    @Path("/editSaveWeldingTask")
    AjaxResult editSaveWeldingTask(@RequestBody List<DgMomDispatchorder> dgMomDispatchorderList);



    /**
     * 查询焊接任务列表
     */
    @POST
    @Path("/findWeldingTaskList/{limitlength}/{startpage}")
    AjaxResult findWeldingTaskList(@RequestBody DgMomDispatchorder dgMomDispatchorder,
                                   @PathParam("limitlength") Integer limitlength,
                                   @PathParam("startpage") Integer startpage);

    /**
     *  审核操作
     */
    @POST
    @Path("/checkWeldingTask")
    AjaxResult checkWeldingTask(@RequestBody List<DgMomDispatchorder> dgMomDispatchorderList);



    /**
     *  查询焊接工步及每个工步已报工量;
     */
    @POST
    @Path("/findWeldingWorkStep")
    AjaxResult findWeldingWorkStep(@RequestBody DgMomDispatchorder dgMomDispatchorder);


    /**
     *  固定焊报工
     */
    @POST
    @Path("/weldingTaskReport")
    AjaxResult weldingTaskReport(@RequestBody DgMomDispatchorder dgMomDispatchorder);


    /**
     * 报工明细查询
     */
    @POST
    @Path("/weldingTaskReportRecords")
    AjaxResult weldingTaskReportRecords(@RequestBody DgMomDispatchorder dgMomDispatchorder);


    /**
     * 确认返修报工
     */
    @POST
    @Path("/weldingTaskRepairReport")
    AjaxResult weldingTaskRepairReport(@RequestBody List<DgMomBgRecords> dgMomBgRecordsList);


    /**
     * 查看返修报工记录
     */
    @POST
    @Path("/findRepairReportRecords")
    AjaxResult findRepairReportRecords(@RequestBody DgMomBgRecords dgMomBgRecords);


    /**
     * 撤销(焊缝任务)
     */
    @POST
    @Path("/deleteWeldingTask")
    AjaxResult deleteWeldingTask(@RequestBody DgMomDispatchorder gMomDispatchorder);





}
