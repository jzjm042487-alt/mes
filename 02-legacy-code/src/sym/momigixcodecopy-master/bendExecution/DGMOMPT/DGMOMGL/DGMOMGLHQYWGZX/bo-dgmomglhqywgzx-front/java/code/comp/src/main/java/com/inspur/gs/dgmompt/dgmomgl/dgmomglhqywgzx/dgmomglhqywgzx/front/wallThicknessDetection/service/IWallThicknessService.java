package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.service;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.dto.AddCheckMainDataDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.query.GetDataBydetectionSiteQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.query.WallThicknessMainQuery;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

/**
 * 壁厚检测,硬度检测
 *
 * @Author sym
 * @name IWallThicknessMainService
 * @title null.java
 * @Date 2024:11:18 11:31:22
 **/
@Path("/wallThicknessService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface IWallThicknessService {

    /**
     * 查询壁厚检测首页列表
     *
     * @param query
     * @return
     */
    @POST
    @Path("/getBHHomeList")
    Result<?> getBHHomeList(@RequestBody WallThicknessMainQuery query);

    /**
     * 查询主列表数据
     *
     * @param wallThicknessMainQuery
     * @return
     */
    @POST
    @Path("/getMainList")
    Result<?> getMainList(@RequestBody WallThicknessMainQuery wallThicknessMainQuery);


    /**
     * 保存检测数据
     *
     * @param addCheckMainDataDto
     * @return
     */
    @POST
    @Path("/addCheckData")
    Result<?> addCheckData(@RequestBody AddCheckMainDataDto addCheckMainDataDto);

    /**
     * 查询验收标准名称-----batchId : 分批ID
     *
     * @param batchId
     * @return
     */
    @GET
    @Path("/getQCStandardName/{batchId}")
    Result<?> getQCStandardName(@PathParam(value = "batchId") String batchId);

    /**
     * 根据壁厚任务主表ID查看详情-----mainId : 壁厚检测表ID
     *
     * @param mainId
     * @return
     */
    @GET
    @Path("/getDetailbyMainId/{mainId}/{flag}")
    Result<?> getDetailbyMainId(@PathParam(value = "mainId") String mainId, @PathParam(value = "flag") String flag);

    /**
     * 任务终止  壁厚
     *
     * @param wallThicknessMainQuery
     * @return
     */
    @POST
    @Path("/taskTermination")
    Result<?> taskTermination(@RequestBody WallThicknessMainQuery wallThicknessMainQuery);

    /**
     * 根据检测部位查询材质-----detectionSite : 检测部位（筒身，管子，端盖，异径管，三通，弯管）
     *
     * @param query
     * @return
     */
    @POST
    @Path("/getDataBydetectionSite")
    Result<?> getDataBydetectionSite(@RequestBody GetDataBydetectionSiteQuery query);

    /**
     * 根据部件号查询部件下的所有筒身
     *
     * @param partNumber
     * @return
     */
    @GET
    @Path("/getTSByBjhBH/{partNumber}")
    Result<?> getTSByBjhBH(@PathParam(value = "partNumber") String partNumber);

    //-------------------------------------------101硬度检测------------------------------------------------------

    /**
     * 查询硬度检测首页列表   ----在用
     *
     * @param query
     * @return
     */
    @POST
    @Path("/getYDHomeList")
    Result<?> getYDHomeList(@RequestBody WallThicknessMainQuery query);

    /**
     * 硬度选择列表查询
     *
     * @param query
     * @return
     */
    @POST
    @Path("/getYDSelectList")
    Result<?> getYDSelectList(@RequestBody WallThicknessMainQuery query);

    /**
     * 任务终止
     *
     * @param wallThicknessMainQuery
     * @return
     */
    @POST
    @Path("/taskTerminationYd")
    Result<?> taskTerminationYd(@RequestBody WallThicknessMainQuery wallThicknessMainQuery);

    /**
     * 硬度检测查询筒身数据条数
     *
     * @param batchId
     * @return
     */
    @GET
    @Path("/getYDTSCount/{batchId}")
    Result<?> getYDTSCount(@PathParam(value = "batchId") String batchId);

    /**
     * 根据部件号查询部件下的所有筒身
     *
     * @param partNumber
     * @return
     */
    @GET
    @Path("/getTSByBjh/{partNumber}")
    Result<?> getTSByBjh(@PathParam(value = "partNumber") String partNumber);

    /**
     * 保存硬度检测数据
     *
     * @param addCheckMainDataDto
     * @return
     */
    @POST
    @Path("/addYDCheckData")
    Result<?> addYDCheckData(@RequestBody AddCheckMainDataDto addCheckMainDataDto);


    //-------------------------------------------201------------------------------------------------------
    /**
     * 根据部件号查询部件下的其它零件 201
     *
     * @param partNumber
     * @return
     */
    @ApiOperation(value = "根据部件号查询部件下的其它零件 201", notes = "根据部件号查询部件下的其它零件 201")
    @GET
    @Path("/queryComp201/{partNumber}")
    Result<?> queryComp201(@PathParam(value = "partNumber") String partNumber);

}
