package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bakingPlan.service;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bakingPlan.dto.BakingPlanMainDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bakingPlan.dto.GhBjhInfoDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

/**
 * 烘焙计划app
 */
@Path("/bakingPlanService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface IBakingPlanService {
    /**
     * 新增烘焙计划 104,106
     *
     * @param
     * @return
     */
    @POST
    @Path("/insert")
    Result<?> insert(@RequestBody BakingPlanMainDto bakingPlanMainDto);

    /**
     * 查询物料相关数据 104,106
     *
     * @param
     * @return
     */
    @GET
    @Path("/getWLInfo/{ckId}")
    Result<?> getWLInfo(@PathParam(value = "ckId") String ckId);

    /**
     * 查询工号部件号信息 104,106
     *
     * @param
     * @return
     */
    @POST
    @Path("/getGhBjhInfo")
    Result<?> getGhBjhInfo(@RequestBody GhBjhInfoDto dto);
}
