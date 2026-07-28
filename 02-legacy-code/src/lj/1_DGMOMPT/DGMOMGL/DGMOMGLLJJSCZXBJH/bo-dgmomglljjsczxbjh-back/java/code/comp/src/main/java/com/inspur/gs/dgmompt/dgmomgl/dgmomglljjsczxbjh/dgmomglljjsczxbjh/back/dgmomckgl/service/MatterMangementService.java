package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomckgl.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomckgl.entity.MatterMangement;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomckgl.entity.WarehousingData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomckgl.vo.CodingInventoryDataVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomckgl.vo.InventoryDataVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomckgl.vo.MatterMangementVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomckgl.vo.WarehousingVo;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface MatterMangementService {
    //新增物料基础数据
    @POST
    @Path("/insertMatterMangement")
    JSONObject insertMatterMangement(@RequestBody MatterMangement matterMangement);
    //修改物料基础数据
    @POST
    @Path("/updateMatterMangement")
    JSONObject updateMatterMangement(@RequestBody MatterMangement matterMangement);
    //删除物料基础数据
    @POST
    @Path("/deleteMatterMangement")
    JSONObject deleteMatterMangement(@RequestBody List<String> ids);
    //查询分页物料基础数据
    @POST
    @Path("/selectMatterMangement")
    JSONObject selectMatterMangement(@RequestBody MatterMangementVo mangementVo);
    //查询物料基础数据
    @GET
    @Path("/selectMatterMangement")
    JSONObject selectMatterMangement();
    //物料基础数据停用
    @GET
    @Path("/modifyStatus")
    JSONObject modifyStatus(@QueryParam("id") String id,@QueryParam("status") String status);
    //获取物料编码
    @GET
    @Path("/getMaxCode")
    JSONObject getMaxCode();
    //获取入库(出库)列表
    @POST
    @Path("/selectWarehousingList")
    JSONObject selectWarehousingList(@RequestBody WarehousingVo warehousingVo);
    //新增入库(出库)数据
    @POST
    @Path("/insertWarehousing")
    JSONObject insertWarehousing(@RequestBody WarehousingData warehousingData);
    //修改入库(出库)数据
    @POST
    @Path("/updateWarehousing")
    JSONObject updateWarehousing(@RequestBody WarehousingData warehousingData);
    //删除物料基础数据
    @GET
    @Path("/deleteWarehousing")
    JSONObject deleteWarehousing(@QueryParam("id") String id);
    //获取编码及当前用户信息
    @GET
    @Path("/getMaxWarehousingCode")
    JSONObject getWarehousingMessage(@QueryParam("nowDate")String nowdate,@QueryParam("status") String status);
    //编辑入库(出库)单据信息
    @GET
    @Path("/modifyWarehousingData")
    JSONObject modifyWarehousingData(@QueryParam("id") String id);
    //复制入库(出库)单据信息
    @GET
    @Path("/copyWarehousingData")
    JSONObject copyWarehousingData(@QueryParam("id") String id);
    //红冲
    @POST
    @Path("/redFlush")
    JSONObject redFlush(@RequestBody WarehousingData warehousingData);
    //获取筛选入库总长度及总数量结果
    @POST
    @Path("/getMonthData")
    JSONObject getMonthData(@RequestBody WarehousingVo warehousingVo);
    //获取库存查询数据(带筛选)
    @POST
    @Path("/getInventoryData")
    JSONObject getInventoryData(@RequestBody InventoryDataVo inventoryDataVo);
    //获取编码库存查询数据(带筛选)
    @POST
    @Path("/getCodingInventoryData")
    JSONObject getCodingInventoryData(@RequestBody CodingInventoryDataVo codingInventoryDataVo);
    //获取检验编码信息
    @GET
    @Path("/getInspectioncodeData")
    JSONObject getInspectioncodeData(@QueryParam("materialId") String mid);
}
