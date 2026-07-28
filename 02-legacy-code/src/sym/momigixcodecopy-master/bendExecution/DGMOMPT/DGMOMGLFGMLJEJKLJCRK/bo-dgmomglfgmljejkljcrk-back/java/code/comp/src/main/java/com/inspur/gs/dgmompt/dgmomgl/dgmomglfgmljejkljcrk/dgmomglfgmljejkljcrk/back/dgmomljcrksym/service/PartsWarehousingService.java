package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.back.dgmomljcrksym.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.back.dgmomljcrksym.vo.*;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

/**
 * 零件出入库
 *
 * @Author sym
 * @Date 2023:10:08 18:22:08
 **/
@Path("/wareHousing")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface PartsWarehousingService {
    //=========================================零件入库新增页面接口===============================================================

    /**
     * 新增,编辑入库信息
     *
     * @param
     * @return
     */
    @POST
    @Path("/insertOrUpdateWareHousing")
    JSONObject insertOrUpdateWareHousing(@RequestBody PartsWareHousing partsWareHousing);

    /**
     * 入库仓库
     *
     * @param
     * @return
     */
    @POST
    @Path("/getWareHouses")
    JSONObject getWareHouses(@RequestBody WareHouseInfo wareHouseInfo);

    /**
     * 获取人员信息
     *
     * @param
     * @return
     */
    @POST
    @Path("/getPeopleInfo")
    JSONObject getPeopleInfo(@RequestBody PeopleInfo peopleInfo);

    /**
     * 获取工号部件图号部件名称
     *
     * @param
     * @return
     */
    @POST
    @Path("/getProductionManagementInfo")
    JSONObject getProductionManagementInfo(@RequestBody ProductionManagementInfo productionManagementInfo);

    /**
     * 获取货位信息
     *
     * @param
     * @return
     */
    @POST
    @Path("/getGoodsAllocationInfo")
    JSONObject getGoodsAllocationInfo(@RequestBody GoodsAllocationInfo goodsAllocationInfo);

    /**
     * 获取零件信息
     *
     * @param
     * @return
     */
    @POST
    @Path("/getPartInformation")
    JSONObject getPartInformation(@RequestBody PartInfo partInfo);

    /**
     * 获取默认登录人
     * @param
     * @return
     */
    @GET
    @Path("/getDefaultLoginPeople")
    JSONObject getDefaultLoginPeople();
    //===========================================零件入库列表页面=============================================================


    /**
     * 复制数据
     * @param
     * @return
     */
    @POST
    @Path("/copyData")
    JSONObject copyData(@RequestBody PartsWareHousing partsWareHousing);

}
