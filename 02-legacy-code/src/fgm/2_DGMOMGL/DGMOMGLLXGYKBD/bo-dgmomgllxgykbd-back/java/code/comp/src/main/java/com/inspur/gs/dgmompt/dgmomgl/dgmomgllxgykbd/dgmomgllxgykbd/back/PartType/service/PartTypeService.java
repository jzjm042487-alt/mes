package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.PartType.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.PartType.entity.PartType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.PartType.vo.QueryPartTypeVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

public interface PartTypeService {


    /**
     * 新增部件类型
     * @param param
     * @return
     */
    @POST
    @Path("/addPartType")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addPartType(@RequestBody PartType param);

    /**
     * 修改部件类型
     * @param param
     * @return
     */
    @POST
    @Path("/updatePartType")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updatePartType(@RequestBody PartType param);

    /**
     * 查询检验文件
     * @return
     */
    @POST
    @Path("/queryDataList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryDataList();

    /**
     * 删除部件类型
     * @param queryVo
     * @return
     */
    @POST
    @Path("/deletePartType")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject deletePartType(@RequestBody QueryPartTypeVo queryVo);

}
