package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialUnlockingLock.service;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialUnlockingLock.dto.LockForDedicatedDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialUnlockingLock.query.MainListQuery;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

/**
 * 焊材解锁锁定
 * @Author sym
 * @name IWeldingMaterialUnlockingLockSetvice
 * @title null.java
 * @Date 2025:06:05 14:39:07
 **/
@Path("/weldingMaterialUnlockingLock")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface IWeldingMaterialUnlockingLockSetvice {
    /**
     * 查询主列表数据
     *
     * @param
     * @return
     */
    @POST
    @Path("/queryMainList")
    Result<?> queryMainList(@RequestBody MainListQuery mainListQuery);

    /**
     * 查询明细数据
     *
     * @param
     * @return
     */
    @GET
    @Path("/queryChildList/{wlId}")
    Result<?> queryChildList(@PathParam(value = "wlId") String wlId);

    /**
     * 锁定为专用
     *
     * @param
     * @return
     */
    @POST
    @Path("/lockForDedicated")
    Result<?> lockForDedicated(@RequestBody LockForDedicatedDto lockForDedicatedDto);

    /**
     * 解锁为通用
     *
     * @param
     * @return
     */
    @POST
    @Path("/unlockForUniversal")
    Result<?> unlockForUniversal(@RequestBody LockForDedicatedDto lockForDedicatedDto);
}
