package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManHourManagement.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManHourManagement.bean.ManHour;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManHourManagement.vo.QueryManHourVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

public interface ManHourService {

    /**
     * 查询大工序列表
     * @return
     */
    @POST
    @Path("/queryDgxList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryDgxList();

    /**
     * 查询工时主表列表
     * @return
     */
    @POST
    @Path("/queryManHourList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryManHourList(@RequestBody QueryManHourVo queryVo);

    /**
     * 查询工时明细列表
     * @return
     */
    @POST
    @Path("/queryManHourDetailList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryManHourDetailList(@RequestBody QueryManHourVo queryVo);

    /**
     * 查询工时人员列表
     * @return
     */
    @POST
    @Path("/queryManHourStaffList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryManHourStaffList(@RequestBody QueryManHourVo queryVo);

    /**
     * 查询大工序查询班组
     * @return
     */
    @POST
    @Path("/queryTeamByProcessid")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryTeamByProcessid(@RequestBody QueryManHourVo queryVo);

    /**
     * 查询可分配工时
     * @return
     */
    @POST
    @Path("/queryAllocatioManHour")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryAllocatioManHour(@RequestBody QueryManHourVo queryVo);

    /**
     * 查询部件计划列表
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryPartPlanList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryPartPlanList(@RequestBody QueryManHourVo queryVo);

    /**
     * 查询当前用户所在班组用户
     *
     * @return
     */
    @POST
    @Path("/queryTeamUserList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryTeamUserList(@RequestBody QueryManHourVo queryVo);

    /**
     * 新增工时
     * @return
     */
    @POST
    @Path("/addManHour")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addManHour(@RequestBody ManHour manHour);

    /**
     * 删除工时
     * @param param
     * @return
     */
    @POST
    @Path("/deleteManHour")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject deleteManHour(@RequestBody QueryManHourVo param);

    /**
     * 查询工时人员列表
     * @return
     */
    @POST
    @Path("/querStaffList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject querStaffList(@RequestBody QueryManHourVo queryVo);

    /**
     * 查询人员工时明细
     * @return
     */
    @POST
    @Path("/querStaffDetailList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject querStaffDetailList(@RequestBody QueryManHourVo queryVo);



}
