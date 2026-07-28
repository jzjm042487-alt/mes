package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.InspectionDocument.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.InspectionDocument.bean.InspectionDocument;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.InspectionDocument.vo.QueryDocumentVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

public interface InspectionDocumentService {
    /**
     * 查询检验文件
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryDataList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryDataList(@RequestBody QueryDocumentVo queryVo);

    /**
     * 新增检验文件
     * @param param
     * @return
     */
    @POST
    @Path("/addInspectionDocument")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addInspectionDocument(@RequestBody InspectionDocument param);

    /**
     * 修改检验文件
     * @param param
     * @return
     */
    @POST
    @Path("/updateInspectionDocument")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateInspectionDocument(@RequestBody InspectionDocument param);

    /**
     * 删除检验文件
     * @param queryVo
     * @return
     */
    @POST
    @Path("/updateInspectionDocument")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject deleteInspectionDocument(@RequestBody QueryDocumentVo queryVo);
}
