package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.service;


import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto.ReportingHoleComponents;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.HoleComponentVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.TeamInfoVo;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.websocket.server.PathParam;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

/**
 * 孔组件
 */
@Path("/reportingHoleComponents")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ReportingHoleComponentsService {
    /**
     * 获取孔组件第一层列表
     * @param holeComponentVo
     * @return
     */
    @POST
    @Path("/getHoleComponentsDataList")
    JSONObject getHoleComponentsDataList(@RequestBody HoleComponentVo holeComponentVo);

    /**
     * 获取孔组件第二层列表
     * @param holeComponentVo
     * @return
     */
    @POST
    @Path("/getHoleComponentsChildDataList")
    JSONObject getHoleComponentsChildDataList(@RequestBody HoleComponentVo holeComponentVo);

    /**
     * 获取孔组件派工单信息
     * @param teamInfoVo
     * @return
     */
    @POST
    @Path(("/getHoleComponentsData"))
    JSONObject getHoleComponentsData(@RequestBody TeamInfoVo teamInfoVo);

    /**
     * 获取班组信息
     * @return
     */
    @GET
    @Path("/getTeamNameData")
    JSONObject getTeamNameData();

    /**
     * 获取班组下人员信息
     * @return
     */
    @POST
    @Path("/getEmployeeData")
    JSONObject getEmployeeData(@RequestBody TeamInfoVo teamInfoVo);

    /**
     * 查看管段
     * @return
     */
    @POST
    @Path(("/getPipeSegmentsData"))
    JSONObject getPipeSegmentsData(@RequestBody HoleComponentVo holeComponentVo);

    /**
     * 孔组件报工
     * @param reportingHoleComponents
     * @return
     */
    @POST
    @Path("/dispatchOrderReportForWork")
    JSONObject  dispatchOrderReportForWork(@RequestBody ReportingHoleComponents reportingHoleComponents);

    /**
     * 通过当前登录人获取默认协作人员
     * @return
     */
    @GET
    @Path("/getDefaultCollaboratingPersonnel")
    JSONObject getDefaultCollaboratingPersonnel();
}
