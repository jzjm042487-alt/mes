package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.WeldingProcedureSpecification.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.WeldingProcedureSpecification.bean.WeldingProcedureSpecification;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.WeldingProcedureSpecification.vo.WeldingProcedureSpecificationVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.WeldingProcedureSpecification.vo.WeldingParamsReqVo;
import org.apache.cxf.jaxrs.ext.multipart.MultipartBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

public interface WeldingProcedureSpecificationService {

    /**
     * 数据导入
     * @param
     * @return
     */
    @POST
    @Path("/dataImport")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject dataImport(MultipartBody file);


    /**
     * 查询WPS列表
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryDataList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryDataList(@RequestBody WeldingProcedureSpecificationVo queryVo);

    /**
     * 根据WPSid查询明细
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryDetailList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryDetailList(@RequestBody WeldingProcedureSpecificationVo queryVo);

    /**
     * 根据WPSid查询明细
     * @param queryVo
     * @return
     */
    @POST
    @Path("/dataExport")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject dataExport(@RequestBody WeldingProcedureSpecificationVo queryVo);


    @GET
    @Path("/dataExport2")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    void dataExport2(@QueryParam("ids") String ids, HttpServletResponse response);

    /**
     * 上传文件保存
     * @param param
     * @return
     */
    @POST
    @Path("/addFile")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addFile(@RequestBody WeldingProcedureSpecification param);

    /**
     * 删除文件
     * @param param
     * @return
     */
    @POST
    @Path("/deleteFile")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject deleteFile(@RequestBody WeldingProcedureSpecification param);


    /**
     * 删除数据
     * @param queryVo
     * @return
     */
    @POST
    @Path("/deleteWps")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject deleteWps(@RequestBody WeldingProcedureSpecificationVo queryVo);

    /**
     * 根据WPS号查询明细
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryWeldingInfo")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryWeldingInfo(@RequestBody WeldingProcedureSpecificationVo queryVo);

    /**
     * 查询焊接参数
     * @param req 请求参数：wpsnumber, weldingfillermetaltype, fillermetaldiameter
     * @return
     */
    @POST
    @Path("/queryWeldingParams")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryWeldingParams(@RequestBody WeldingParamsReqVo req);
}
