package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.bean.PartPlan;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.vo.QueryFileVo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;


public interface FileMaintenanceService {

    /**
     * 查询文件维护主表
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryDataList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryDataList(@RequestBody QueryFileVo queryVo);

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
    JSONObject queryPartPlanList(@RequestBody QueryFileVo queryVo);

    /**
     * 新增文件维护
     * @param partPlan
     * @return
     */
    @POST
    @Path("/addFile")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addFile(@RequestBody PartPlan partPlan);

    /**
     * 删除文件维护
     * @param queryVo
     * @return
     */
    @POST
    @Path("/deleteFile")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject deleteFile(@RequestBody QueryFileVo queryVo);

}
