package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.thirdPartyApi.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

//@Api(tags = "提供第三方接口")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/thirdPartyMomApi")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ThirdPartyApiService {
//    @ApiOperation("根据工号、部件图号请求各部件备料的工艺参数")
//    @GetMapping("/materialPreparationProcessParameters")
//    @ResponseBody
    @GET
    @Path("/materialPreparationProcessParameters")
    JSONObject partProcessParameters(@QueryParam(value = "workNumber") String workNumber, @QueryParam(value = "componentDrawingNumber") String componentDrawingNumber);

//    @ApiOperation("根据工号、部件图号请求各零件弯管的工艺参数")
//    @GetMapping("/elbowProcessParameters")
//    @ResponseBody
    @GET
    @Path("/elbowProcessParameters")
    JSONObject elbowProcessParameters(@QueryParam(value = "workNumber") String workNumber, @QueryParam(value = "componentDrawingNumber") String componentDrawingNumber);

//    @ApiOperation("根据工号、部件图号请求各部件自动焊的工艺参数")
//    @GetMapping("/spellingProcessParameters")
//    @ResponseBody
    @GET
    @Path("/spellingProcessParameters")
    JSONObject spellingProcessParameters(@QueryParam(value = "workNumber") String workNumber, @QueryParam(value = "componentDrawingNumber") String componentDrawingNumber);

//    @ApiOperation("根据工号、部件图号请求孔组件的工艺参数")
//    @GetMapping("/holeAssemblyProcessParameters")
//    @ResponseBody
    @GET
    @Path("/holeAssemblyProcessParameters")
    JSONObject holeAssemblyProcessParameters(@QueryParam(value = "workNumber") String workNumber, @QueryParam(value = "componentDrawingNumber") String componentDrawingNumber);

//    @ApiOperation("根据时间范围请求已完工的部件图号，以水压工序作为截止")
//    @GetMapping("/waterPressureProcessParameters")
//    @ResponseBody
    @GET
    @Path("/waterPressureProcessParameters")
    JSONObject waterPressureProcessParameters(@QueryParam(value = "startTime") String startTime, @QueryParam(value = "endTime") String endTime);
//    @ApiOperation("根据工号、部件图号请求经过的大工序（备料、接长）")
//    @GetMapping("/bLAndJcProcessParameters")
//    @ResponseBody
    @GET
    @Path("/bLAndJcProcessParameters")
    JSONObject bLAndJcProcessParameters(@QueryParam(value = "workNumber") String workNumber, @QueryParam(value = "componentDrawingNumber") String componentDrawingNumber);
//    @ApiOperation("根据工号、部件图号请求各零件经过的大工序（其他工序）")
//    @GetMapping("/bigProcessParameters")
//    @ResponseBody
    @GET
    @Path("/bigProcessParameters")
    JSONObject bigProcessParameters(@QueryParam(value = "workNumber") String workNumber, @QueryParam(value = "componentDrawingNumber") String componentDrawingNumber);

//    @ApiOperation("根据工号、部件图号请求焊材的参数")
//    @GetMapping("/materialParameters")
//    @ResponseBody
    @GET
    @Path("/materialParameters")
    JSONObject materialParameters(@QueryParam(value = "workNumber") String workNumber, @QueryParam(value = "componentDrawingNumber") String componentDrawingNumber);

//    @ApiOperation("根据工号、部件图号查询焊缝信息")
//    @GetMapping("/weldData")
//    @ResponseBody
    @GET
    @Path("/weldData")
    JSONObject weldData(@QueryParam(value = "momJobNumber") String momJobNumber, @QueryParam(value = "momPartDrawNo") String momPartDrawNo);
//    @ApiOperation("106报交发运信息")
//    @GetMapping("/submitShipmentInformation106")
//    @ResponseBody
    @GET
    @Path("/submitShipmentInformation106")
    JSONObject submitShipmentInformation106();

//    @ApiOperation("MOM推送工号完成情况")
//    @PostMapping("/momJobCompletion")
//    @ResponseBody
    @POST
    @Path("/momJobCompletion")
    JSONObject momJobCompletion(@RequestBody JSONObject json);

//    @ApiOperation("MOM推送工号、部件图号的备料、机加、装配完成情况")
//    @PostMapping("/momPartCompletion")
//    @ResponseBody
    @POST
    @Path("/momPartCompletion")
    JSONObject momPartCompletion(@RequestBody JSONObject json);


//    @ApiOperation("MOM推送零件完成进度")
//    @PostMapping("/momCompCompletion")
//    @ResponseBody
    @POST
    @Path("/momCompCompletion")
    JSONObject momCompCompletion(@RequestBody JSONObject json);

    //    @ApiOperation("MOM推送装配件进度")
//    @PostMapping("/momAssemblyProgress")
//    @ResponseBody
    @POST
    @Path("/momAssemblyProgress")
    JSONObject momAssemblyProgress(@RequestBody JSONObject json);

//    @ApiOperation("MOM推送外购件齐套情况")
//    @PostMapping("/momOutSourcingCompletion")
//    @ResponseBody
    @POST
    @Path("/momOutSourcingCompletion")
    JSONObject momOutSourcingCompletion(@RequestBody JSONObject json);

//    @ApiOperation("MOM接收结果反馈")
//    @PostMapping("/momResultFeedback")
//    @ResponseBody
    @POST
    @Path("/momResultFeedback")
    JSONObject momResultFeedback(@RequestBody JSONArray array);

//    @ApiOperation("MOM接收委托退回数据")
//    @PostMapping("/momEntrustReturnData")
//    @ResponseBody
    @POST
    @Path("/momEntrustReturnData")
    JSONObject momEntrustReturnData(@RequestBody JSONArray array);


//    @ApiOperation("管屏节点完成接口")
//    @GetMapping("/tubePanelNodeCompletion")
//    @ResponseBody
    @GET
    @Path("/tubePanelNodeCompletion")
    JSONObject tubePanelNodeCompletion(@QueryParam(value = "componentOrderIds") String componentOrderIds,
                                       @QueryParam(value = "type") String type);


//    @ApiOperation("MOM【推送】煤油渗漏检查合格率接口")
//    @GetMapping("/keroseneInspectionRate")
//    @ResponseBody
    @GET
    @Path("/keroseneInspectionRate")
    JSONObject keroseneInspectionRate(@QueryParam(value = "date") String date);
}
