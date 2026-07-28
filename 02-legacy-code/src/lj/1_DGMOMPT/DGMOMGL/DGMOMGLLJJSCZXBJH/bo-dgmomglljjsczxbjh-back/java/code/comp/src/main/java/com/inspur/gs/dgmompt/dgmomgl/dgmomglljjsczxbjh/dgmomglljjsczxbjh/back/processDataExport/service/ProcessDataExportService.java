package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.processDataExport.service;



import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.processDataExport.entity.dto.ProcessDataDto;
import io.swagger.annotations.Api;
import org.apache.cxf.jaxrs.ext.multipart.MultipartBody;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

//@Api(tags = "工艺数据导出")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/processDataExportService")

@Produces(MediaType.APPLICATION_JSON)
public interface ProcessDataExportService {
//    @PostMapping("/queryProcessData")
//    @ResponseBody
//    public JSONObject queryProcessData(@RequestBody ProcessDataDto dto);
//    @PostMapping("/importProcessData")
//    @ResponseBody
    @POST
    @Path("/importProcessData")
    public JSONObject importProcessData(MultipartBody file);
//    @PostMapping("/queryProcessDataDetail")
//    @ResponseBody
    @POST
    @Path("/queryProcessDataDetail")
    public JSONObject queryProcessDataDetail(@RequestBody ProcessDataDto dto);

}
