package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.MaterialType.service;


import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.MaterialType.entity.MaterialType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.MaterialType.vo.MaterialTypeVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;


public interface MaterialTypeService {

    /**
     * 新增零件类型
     * @param param
     * @return
     */
    @POST
    @Path("/addMaterialType")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addMaterialType(@RequestBody MaterialType param);

    /**
     * 修改零件类型
     * @param param
     * @return
     */
    @POST
    @Path("/updateMaterialType")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateMaterialType(@RequestBody MaterialType param);

    /**
     * 查询零件类型
     * @return
     */
    @POST
    @Path("/queryDataList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryDataList(MaterialTypeVo queryVo);

    /**
     * 删除零件类型
     * @param queryVo
     * @return
     */
    @POST
    @Path("/deleteMaterialType")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject deleteMaterialType(@RequestBody MaterialTypeVo queryVo);
}
