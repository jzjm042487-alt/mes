package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.query.ComponentQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.query.WmsReceiptParam;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.wj.QueryCheckTaskInputDao;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * 零件库
 *
 * @Author sym
 * @Date 2024:01:03 15:50:42
 **/
@Path("/partsOutboundService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface PartsOutboundService {


    /**
     * 根据查询条件获取主列表数据
     *
     * @param
     * @return
     */
    @POST
    @Path("/getMainListData")
    JSONObject getMainListData(@RequestBody PartsOutboundQueryEntity queryEntity);

    /**
     * 仓库
     *
     * @param
     * @return
     */
    @GET
    @Path("/getWareHouses")
    JSONObject getWareHouses();

    /**
     * 根据零件出库id查询零件出库详情
     *
     * @return
     */
    @GET
    @Path("/getDetailData/{mainId}")
    JSONObject getDetailData(@PathParam(value = "mainId") String mainId);

    /**
     * 根据仓库id过滤生产订单id
     *
     * @return
     */
    @GET
    @Path("/getProductionOrder/{ckId}")
    JSONObject getProductionOrder(@PathParam(value = "ckId") String ckId);

    /**
     * 根据工号查询部件号
     *
     * @return
     */
    @GET
    @Path("/getPartsDrawingNumber/{jobNumber}")
    JSONObject getPartsDrawingNumber(@PathParam(value = "jobNumber") String jobNumber);

    /**
     * 新增获取默认信息 单据编号，班组，申请人
     *
     * @param
     * @return
     */
    @GET
    @Path("/getDefaultInfo")
    JSONObject getDefaultInfo();

    /**
     * 根据仓库id,生产订单id过滤零件数据
     *
     * @return
     */
    @POST
    @Path("/getComponentData")
    JSONObject getComponentData(@RequestBody ComponentQueryEntity componentQueryEntity);

    /**
     * 新增
     *
     * @return
     */
    @POST
    @Path("/insertData")
    JSONObject insertData(@RequestBody MainDataEntity mainDataEntity);

    //=====================================零件退库==========================================================

    /**
     * 根据查询条件获取退库主列表数据
     *
     * @param
     * @return
     */
    @POST
    @Path("/getTKMainListData")
    JSONObject getTKMainListData(@RequestBody PartsOutboundQueryEntity queryEntity);

    /**
     * 根据零件退库id查询零件出库详情
     *
     * @return
     */
    @GET
    @Path("/getTKDetailMainData/{mainId}/{flag}")
    JSONObject getTKDetailMainData(@PathParam(value = "mainId") String mainId, @PathParam(value = "flag") String flag);

    /**
     * 新增
     *
     * @return
     */
    @POST
    @Path("/insertTKData")
    JSONObject insertTKData(@RequestBody List<ComponentTKEntity> componentTKEntity);
    //=====================================零件退库==========================================================

    //=====================================零件库盘点列表----王杰接口重写==========================================================

    /**
     * 零件盘点列表
     *
     * @param queryCheckTaskInputDao
     * @return
     */
    @POST
    @Path(("/queryCheckTask"))
    JSONObject queryCheckTask(@RequestBody QueryCheckTaskInputDao queryCheckTaskInputDao);


    //================================================零件库103==========================================================

    /**
     * 根据当前登录人查询车间信息-----人员辅助信息
     *
     * @return
     */
    @GET
    @Path("/getDefaultCJInfo")
    JSONObject getDefaultCJInfo();

    /**
     * 根据当前登录人查询车间信息-----岗位绑定
     *
     * @return
     */
    @GET
    @Path("/getDefaultCJInfoByGW")
    JSONObject getDefaultCJInfoByGW();

    /**
     * 根据当前登录人查询仓库信息
     *
     * @return
     */
    @GET
    @Path("/getDefaultCKInfo")
    JSONObject getDefaultCKInfo();

    /**
     * 查询零件类别
     *
     * @return
     */
    @GET
    @Path("/getComponentType/{drawing}")
    JSONObject getComponentType(@PathParam(value = "drawing") String mainId);

    /**
     * 根据车间ID过滤 工号部件号
     *
     * @return
     */
    @POST
    @Path("/getGhBJH")
    JSONObject getGhBJH(@RequestBody GetGhBJHEntity getGhBJHEntity);

    /**
     * 根据部件图号查询零件清单工艺路线
     *
     * @return
     */
    @GET
    @Path("/getRouteLine/{drawing}")
    JSONObject getRouteLine(@PathParam(value = "drawing") String drawing);


    /**
     * 查询零件库存管理列表
     *
     * @param partsInventoryManagement
     * @return
     */
    @POST
    @Path("/queryPartsInventoryManagementList")
    JSONObject queryPartsInventoryManagementList(@RequestBody PartsInventoryManagementEntity partsInventoryManagement);

    /**
     * 保存入库数据
     *
     * @param
     * @return
     */
    @POST
    @Path("/saveRKData")
    JSONObject saveRKData(@RequestBody SaveRKDataMainEntity saveRKDataMainEntity);

    /**
     * 保存出库数据
     *
     * @param
     * @return
     */
    @POST
    @Path("/saveCKData")
    Result<?> saveCKData(@RequestBody SaveRKDataMainEntity saveRKDataMainEntity);

    /**
     * 保存借用数据
     *
     * @param
     * @return
     */
    @POST
    @Path("/saveJYData")
    JSONObject saveJYData(@RequestBody SaveJYDataMainEntity saveJYDataMainEntity);

    /**
     * 保存入库数据 ----106批量入库
     *
     * @param
     * @return
     */
    @POST
    @Path("/saveRKData106")
    Result<?> saveRKData106(@RequestBody List<SaveRKDataMainEntity> saveRKDataMainEntity);


    //=======================================================================================201零件库与wms交互==========================================================================================

    /**
     * 根据工号，部件图号，零件图号查询零件清单数据
     *
     * @return
     */
    @POST
    @Path("/getComponent201")
    Result<?> getComponent201(@RequestBody ComponentQuery query);

    /**
     * 查询wms零件库存
     *
     * @return
     */
    @POST
    @Path("/getWMSCompKC")
    Result<?> getWMSCompKC(@RequestBody WmsReceiptParam param);


    /**
     * 保存申领数据---201
     *
     * @param
     * @return
     */
    @POST
    @Path("/saveSLData201")
    Result<?> saveSLData201(@RequestBody SaveRKDataMainEntity saveRKDataMainEntity);

    //=======================================================================================201零件库与wms交互==========================================================================================
}
