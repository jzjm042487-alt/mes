package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.QualityCertificate.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.bean.PartPlan;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.QualityCertificate.bean.QualityCertificate;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.QualityCertificate.vo.QueryCertificateVo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

public interface QualityCertificateService {

    /**
     * 查询量证明文件
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryDataList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryDataList(@RequestBody QueryCertificateVo queryVo);

    /**
     * 新增质量证明文件
     * @param param
     * @return
     */
    @POST
    @Path("/addQualityCertificate")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addQualityCertificate(@RequestBody QualityCertificate param);

    /**
     * 修改质量证明文件
     * @param param
     * @return
     */
    @POST
    @Path("/updateQualityCertificate")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateQualityCertificate(@RequestBody QualityCertificate param);

    /**
     * 查询部件计划
     * @param
     * @return
     */
    @POST
    @Path("/queryPartPlanList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryPartPlanList(@RequestBody QueryCertificateVo param);

    /**
     * 合并文件
     * @param
     * @return
     */
    @POST
    @Path("/mergeFile")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    ResponseEntity<String> mergeFile(@RequestBody QueryCertificateVo param, HttpServletResponse response);

    /**
     * 合并文件
     * @param
     * @return
     */
    @POST
    @Path("/mergeFile")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject confirmMergeFile(@RequestBody PartPlan param);

    /**
     * 报检撤回审批
     * @param param
     * @return
     */
    @POST
    @Path("/addQualityCertificateApproval")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addQualityCertificateApproval(@RequestBody QualityCertificate param, HttpServletRequest request);

}
