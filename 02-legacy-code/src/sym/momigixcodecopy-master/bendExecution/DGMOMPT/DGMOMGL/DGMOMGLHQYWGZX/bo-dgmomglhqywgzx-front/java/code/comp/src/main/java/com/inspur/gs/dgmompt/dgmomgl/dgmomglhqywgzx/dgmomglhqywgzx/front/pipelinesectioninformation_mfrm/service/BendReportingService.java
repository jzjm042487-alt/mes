package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto.BendReportingDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.BendReportingDataVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.TeamInfoVo;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * 弯管执行
 *
 * @Author sym
 * @Date 2023:09:23 09:46:46
 **/
@Path("/bendReportingForWork")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface BendReportingService {
    /**
     * 获取弯管报工列表数据
     *
     * @return
     */
    @POST
    @Path("/getBendReportingData")
    JSONObject getBendReportingData(@RequestBody BendReportingDataVo bendReportingDataVo);

    /**
     * @param teamInfoVo
     * @return
     */
    @POST
    @Path("/getBendReportingChildList")
    JSONObject getBendReportingChildList(@RequestBody TeamInfoVo teamInfoVo);


    /**
     * 根据派工单id查询派工单明细
     *
     * @return
     */
    @POST
    @Path(("/getDispatcherData"))
    JSONObject getDispatcherData(@RequestBody TeamInfoVo teamInfoVo);

    /**
     * 弯管和划线报工
     *
     * @param
     * @return
     */
    @POST
    @Path("/BendReporting")
    JSONObject BendReporting(@RequestBody List<BendReportingDto> bendReportingDtos);

    /**
     * 查看简图
     *
     * @param bendReportingDto
     * @return
     */
    @POST
    @Path("/queryDiagram")
    JSONObject queryDiagram(@RequestBody BendReportingDto bendReportingDto);

    /**
     * 获取默认登录人和班组
     *
     * @param
     * @return
     */
    @GET
    @Path("/getDefaultLoginPersonAndTeam")
    JSONObject getDefaultLoginPersonAndTeam();


}


