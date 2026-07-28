package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commonInterface.service;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commonInterface.dto.ZLWTQDFKDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commonInterface.dto.ZLXCLDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commonInterface.query.CommonInterfaceQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commonInterface.query.TeamUserQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.TeamInfoVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * 通用接口
 *
 * @Author sym
 * @name CommonInterfaceService
 * @title null.java
 * @Date 2024:12:25 11:26:40
 **/
@Path("/commonInterfaceService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ICommonInterfaceService {

    /**
     * 查询协作人员
     *
     * @return
     */
    @POST
    @Path("/queryCollaborator")
    Result<?> queryCollaborator(@RequestBody CommonInterfaceQuery query);

    /**
     * 更新协作人员
     *
     * @return
     */
    @POST
    @Path("/updateCollaborator")
    Result<?> updateCollaborator(@RequestBody CommonInterfaceQuery query);

    /**
     * 保存质量问题清单反馈数据 ----郭老板质检触发审批任务
     *
     * @return
     */
    @POST
    @Path("/saveZLWTQDFK")
    Result<?> saveZLWTQDFK(@RequestBody ZLWTQDFKDto zlwtqdfkDto);

    /**
     * 更新问题清单编号 ----郭老板质检触发审批任务
     *
     * @return
     */
    @POST
    @Path("/updateWTQDCode/{mainId}")
    Result<?> updateWTQDCode(@PathParam(value = "mainId") String mainId);

    /**
     * 根据人员id带出班组
     *
     * @return
     */
    @POST
    @Path("/getTeamByUserId")
    Result<?> getTeamByUserId(@RequestBody TeamInfoVo teamInfoVo);

    /**
     * 查询已经绑定班组的人员
     *
     * @return
     */
    @POST
    @Path("/getTeamUserId")
    Result<?> getTeamUserId(@RequestBody TeamUserQuery teamUserQuery);

    /**
     * 质量宣传栏数据-------对接人林超 ---- 前端龙飞
     *
     * @return
     */
    @POST
    @Path("/saveZLXCL")
    Result<?> saveZLXCL(@RequestBody List<ZLXCLDto> list);


}
