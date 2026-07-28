package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.shiftHandoverRecord.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.shiftHandoverRecord.entity.ShiftHandoverRecord;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.shiftHandoverRecord.entity.dto.ShiftHandoverRecordDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.Multipart;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.io.IOException;

/**
 * 交接班记录
 *
 * @author LJ
 * @date 2026/5/26
 */
//@Api(tags = "交接班记录")
//@Controller
//@RequestMapping("/apic")
public interface ShiftHandoverRecordService {

//    @ApiOperation("分页查询交接班记录")
//    @PostMapping("/queryData")
//    @ResponseBody
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @POST
    @Path("/queryData")
    JSONObject queryData(@RequestBody ShiftHandoverRecordDto dto);

//    @ApiOperation("根据ID查询交接班记录")
//    @PostMapping("/queryDataById")
//    @ResponseBody
    @POST
    @Path("/queryDataById")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryDataById(@RequestBody ShiftHandoverRecordDto dto);

//    @ApiOperation("新增交接班记录（单条）")
//    @PostMapping("/saveData")
//    @ResponseBody

    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @POST
    @Path("/saveData")
    JSONObject saveData(@RequestBody ShiftHandoverRecord record);

//    @ApiOperation("导入Excel新增交接班记录")
//    @PostMapping("/importSaveData")
//    @ResponseBody
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    @POST
    @Path("/importSaveData")
    JSONObject importSaveData(@Multipart("file") Attachment fileAttachment,
                              @QueryParam("momJobGroup") String momJobGroup,
                              @QueryParam("momShift") String momShift,
                              @QueryParam("momSubmitDate") String momSubmitDate,
                              @QueryParam(value = "workShopLd") String workShopLd) throws IOException;

//    @ApiOperation("修改交接班记录")
//    @PostMapping("/updateData")
//    @ResponseBody
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @POST
    @Path("/updateData")
    JSONObject updateData(@RequestBody ShiftHandoverRecord record);

//    @ApiOperation("删除交接班记录")
//    @PostMapping("/deleteData")
//    @ResponseBody
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @POST
    @Path("/deleteData")
    JSONObject deleteData(@RequestBody ShiftHandoverRecordDto dto);
}
