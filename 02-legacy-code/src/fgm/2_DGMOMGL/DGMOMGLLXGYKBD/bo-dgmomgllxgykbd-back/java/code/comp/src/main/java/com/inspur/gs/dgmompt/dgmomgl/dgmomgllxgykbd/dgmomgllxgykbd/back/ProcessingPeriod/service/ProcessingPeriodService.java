package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ProcessingPeriod.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ProcessingPeriod.bean.ProcessingPeriod;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ProcessingPeriod.vo.QueryVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.List;

public interface ProcessingPeriodService {


    /**
     * 查询加工期量列表
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryDataList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryDataList(@RequestBody QueryVo queryVo);

    /**
     * 查询部件类型
     * @return
     */
    @POST
    @Path("/queryPartTyeList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryPartTyeList();

    /**
     * 查询部件类型
     * @return
     */
    @POST
    @Path("/queryProcessList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryProcessList(@RequestBody QueryVo queryVo);

    /**
     * 新增加工期量数据
     * @param periodList
     * @return
     */
    @POST
    @Path("/addProcessingPeriod")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addProcessingPeriod(@RequestBody List<ProcessingPeriod> periodList);

    /**
     * 删除加工期量数据
     * @param queryVo
     * @return
     */
    @POST
    @Path("/deleteProcessingPeriod")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject deleteProcessingPeriod(@RequestBody QueryVo queryVo);

    /**
     * 新增物料齐套绑定
     * @param queryVo
     * @return
     */
    @POST
    @Path("/addMaterialTypeKitting")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addMaterialTypeKitting(@RequestBody QueryVo queryVo);

    /**
     * 查询物料齐套绑定
     * @return
     */
    @POST
    @Path("/queryMaterialTypeKitting")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryMaterialTypeKitting(@RequestBody QueryVo queryVo);
}

