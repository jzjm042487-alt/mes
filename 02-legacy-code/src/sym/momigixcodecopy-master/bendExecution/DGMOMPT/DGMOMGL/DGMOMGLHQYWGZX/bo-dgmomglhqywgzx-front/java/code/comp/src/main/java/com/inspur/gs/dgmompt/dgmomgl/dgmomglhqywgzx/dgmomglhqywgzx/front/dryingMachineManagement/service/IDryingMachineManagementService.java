package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dryingMachineManagement.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dryingMachineManagement.entity.ChangeFurnaceEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dryingMachineManagement.entity.DryingMachineManagement;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dryingMachineManagement.entity.RelocationEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dryingMachineManagement.vo.MigrationVo;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

/**
 * 烘机管理
 * @Author sym
 * @name IDryingMachineManagementService
 * @title null.java
 * @Date 2024:04:24 10:22:51
 **/
@Path("/dryingMachineManagementService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface IDryingMachineManagementService {

    /**
     * 获取主表数据
     *
     * @param dryingMachineManagement
     * @return
     */
    @POST
    @Path("/getMainList")
    JSONObject getMainList(@RequestBody DryingMachineManagement dryingMachineManagement);

    /**
     * 获取当前用户所在仓库信息
     *
     * @param
     * @return
     */
    @GET
    @Path("/getDefaultWarehouse")
    JSONObject getDefaultWarehouse();

    /**
     * 查询仓库下的库区
     *
     * @param
     * @return
     */
    @GET
    @Path("/getWarehouseArea/{warehouseId}/{type}")
    JSONObject getWarehouseArea(@PathParam(value = "warehouseId") String warehouseId, @PathParam(value = "type") String type);

    /**
     * 查询库区下的货位
     *
     * @param
     * @return
     */
    @GET
    @Path("/getStorageLocation/{kqId}")
    JSONObject getStorageLocation(@PathParam(value = "kqId") String kqId);


    /**
     * 换炉
     *
     * @param
     * @return
     */
    @POST
    @Path("/changeFurnace")
    JSONObject changeFurnace(@RequestBody ChangeFurnaceEntity changeFurnaceEntity);

    /**
     * 退炉
     *
     * @param
     * @return
     */
    @POST
    @Path("/decommissioning")
    JSONObject decommissioning(@RequestBody ChangeFurnaceEntity changeFurnaceEntity);

    //================================================焊材移库===========================================================

    /**
     * 获取移库列表数据
     *
     * @param
     * @return
     */
    @POST
    @Path("/getRelocationMainList")
    JSONObject getRelocationMainList(@RequestBody RelocationEntity relocationEntity);

    /**
     * 移库
     *
     * @param
     * @return
     */
    @POST
    @Path("/relocation")
    JSONObject relocation(@RequestBody MigrationVo migrationVo);
}
