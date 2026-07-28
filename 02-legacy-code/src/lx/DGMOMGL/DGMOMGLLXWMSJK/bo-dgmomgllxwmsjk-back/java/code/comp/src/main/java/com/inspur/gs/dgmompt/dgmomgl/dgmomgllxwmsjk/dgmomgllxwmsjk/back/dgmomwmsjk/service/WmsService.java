package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomwmsjk.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomwmsjk.vo.QuerySetVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomwmsjk.vo.QueryStockItemVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

public interface WmsService {

    /**
     * 查询物料库存
     * @return
     */
    @POST
    @Path("/queryStockItem")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryStockItem(@RequestBody QueryStockItemVo queryStockItemVo);

    /**
     * 查询物料信息
     * @return
     */
    @POST
    @Path("/queryProductCatalog")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryProductCatalog(@RequestBody QueryStockItemVo queryStockItemVo);

    /**
     * 查询原材料齐套
     * @return
     */
    @POST
    @Path("/queryRawMaterialSet")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryRawMaterialSet(@RequestBody QuerySetVo querySetVo);

    /**
     * 查询在制品齐套
     * @return
     */
    @POST
    @Path("/queryProcessedSet")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryProcessedSet(@RequestBody QuerySetVo querySetVo);

    /**
     * 查询某个物料所有库存
     * @return
     */
    @POST
    @Path("/queryAllStockItem")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryAllStockItem(@RequestBody QueryStockItemVo queryStockItemVo);

    /**
     * 查询料单齐套
     * @return
     */
    @POST
    @Path("/queryMaterialListSet")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryMaterialListSet(@RequestBody QuerySetVo querySetVo);

    /**
     * 查询某个物料对应长度的所有库存
     * @return
     */
    @POST
    @Path("/queryAllStockItemByLength")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryAllStockItemByLength(@RequestBody QueryStockItemVo queryStockItemVo);
}
