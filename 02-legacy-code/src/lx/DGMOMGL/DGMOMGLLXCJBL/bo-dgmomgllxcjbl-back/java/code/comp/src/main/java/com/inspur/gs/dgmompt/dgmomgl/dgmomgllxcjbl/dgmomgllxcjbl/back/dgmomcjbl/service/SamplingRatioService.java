package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxcjbl.dgmomgllxcjbl.back.dgmomcjbl.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxcjbl.dgmomgllxcjbl.back.dgmomcjbl.entity.SamplingRatio;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxcjbl.dgmomgllxcjbl.back.dgmomcjbl.vo.QuerySamplingRatioVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

public interface SamplingRatioService {

    /**
     * 查询工序列表
     * @return
     */
    @POST
    @Path("/queryStandarProcessList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryStandarProcessList();

    /**
     * 查询工厂信息
     * @return
     */
    @POST
    @Path("/queryFactoryList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryFactoryList();

    /**
     * 新增抽检比例
     * @param samplingRatio
     * @return
     */
    @POST
    @Path("/addSamplingRatio")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addSamplingRatio(@RequestBody SamplingRatio samplingRatio);

    /**
     * 修改抽检比例
     * @param samplingRatio
     * @return
     */
    @POST
    @Path("/updateSamplingRatio")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    public JSONObject updateSamplingRatio(@RequestBody SamplingRatio samplingRatio);

    /**
     * 查询抽检比例列表
     * @return
     */
    @POST
    @Path("/querySamplingRatioList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject querySamplingRatioList(@RequestBody QuerySamplingRatioVo querySamplingRatioVo);

    /**
     * 删除抽检比例
     * @param querySamplingRatioVo
     * @return
     */
    @POST
    @Path("/deleteSamplingRatio")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject deleteSamplingRatio(@RequestBody QuerySamplingRatioVo querySamplingRatioVo);
}
