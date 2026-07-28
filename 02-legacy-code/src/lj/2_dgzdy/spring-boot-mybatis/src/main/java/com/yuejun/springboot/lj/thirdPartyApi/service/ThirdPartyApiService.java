package com.yuejun.springboot.lj.thirdPartyApi.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.QueryParam;

@Api(tags = "提供第三方接口")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/thirdPartyMomApi")
public interface ThirdPartyApiService {
    @ApiOperation("根据工号、部件图号请求各部件备料的工艺参数")
    @GetMapping("/materialPreparationProcessParameters")
    @ResponseBody
    JSONObject partProcessParameters(@RequestParam(value = "workNumber", required = true) String workNumber, @RequestParam(value = "componentDrawingNumber", required = true) String componentDrawingNumber);

    @ApiOperation("根据工号、部件图号请求各零件弯管的工艺参数")
    @GetMapping("/elbowProcessParameters")
    @ResponseBody
    JSONObject elbowProcessParameters(@RequestParam(value = "workNumber", required = true) String workNumber, @RequestParam(value = "componentDrawingNumber", required = true) String componentDrawingNumber);

    @ApiOperation("根据工号、部件图号请求各部件自动焊的工艺参数")
    @GetMapping("/spellingProcessParameters")
    @ResponseBody
    JSONObject spellingProcessParameters(@RequestParam(value = "workNumber", required = true) String workNumber, @RequestParam(value = "componentDrawingNumber", required = true) String componentDrawingNumber);

    @ApiOperation("根据工号、部件图号请求孔组件的工艺参数")
    @GetMapping("/holeAssemblyProcessParameters")
    @ResponseBody
    JSONObject holeAssemblyProcessParameters(@RequestParam(value = "workNumber", required = true) String workNumber, @RequestParam(value = "componentDrawingNumber", required = true) String componentDrawingNumber);

    @ApiOperation("根据时间范围请求已完工的部件图号，以水压工序作为截止")
    @GetMapping("/waterPressureProcessParameters")
    @ResponseBody
    JSONObject waterPressureProcessParameters(@RequestParam(value = "startTime") String startTime, @RequestParam(value = "endTime") String endTime);

    @ApiOperation("根据工号、部件图号请求经过的大工序（备料、接长）")
    @GetMapping("/bLAndJcProcessParameters")
    @ResponseBody
    JSONObject bLAndJcProcessParameters(@RequestParam(value = "workNumber", required = true) String workNumber, @RequestParam(value = "componentDrawingNumber", required = true) String componentDrawingNumber);

    @ApiOperation("根据工号、部件图号请求各零件经过的大工序（其他工序）")
    @GetMapping("/bigProcessParameters")
    @ResponseBody
    JSONObject bigProcessParameters(@RequestParam(value = "workNumber", required = true) String workNumber, @RequestParam(value = "componentDrawingNumber", required = true) String componentDrawingNumber);

    @ApiOperation("根据工号、部件图号请求焊材的参数")
    @GetMapping("/materialParameters")
    @ResponseBody
    JSONObject materialParameters(@RequestParam(value = "workNumber", required = true) String workNumber, @RequestParam(value = "componentDrawingNumber", required = true) String componentDrawingNumber);

    @ApiOperation("根据工号、部件图号查询焊缝信息")
    @GetMapping("/weldData")
    @ResponseBody
    JSONObject weldData(@QueryParam(value = "momJobNumber") String momJobNumber, @QueryParam(value = "momPartDrawNo") String momPartDrawNo);

    @ApiOperation("106报交发运信息")
    @GetMapping("/submitShipmentInformation106")
    @ResponseBody
    JSONObject submitShipmentInformation106();
//    @ApiOperation("MOM【接收】深孔钻完工信息推送")
//    @GetMapping("/deepHoleDrillCompletion")
//    @ResponseBody
//    JSONObject deepHoleDrillCompletion(@RequestBody JSONObject json);


    @ApiOperation("MOM推送工号完成情况")
    @PostMapping("/momJobCompletion")
    @ResponseBody
    JSONObject momJobCompletion(@RequestBody JSONObject json);

    @ApiOperation("MOM推送工号、部件图号的备料、机加、装配完成情况")
    @PostMapping("/momPartCompletion")
    @ResponseBody
    JSONObject momPartCompletion(@RequestBody JSONObject json);

    @ApiOperation("MOM推送装配件进度")
    @PostMapping("/momAssemblyProgress")
    @ResponseBody
    JSONObject momAssemblyProgress(@RequestBody JSONObject json);

    @ApiOperation("MOM推送零件完成进度")
    @PostMapping("/momCompCompletion")
    @ResponseBody
    JSONObject momCompCompletion(@RequestBody JSONObject json);

    @ApiOperation("MOM推送外购件齐套情况")
    @PostMapping("/momOutSourcingCompletion")
    @ResponseBody
    JSONObject momOutSourcingCompletion(@RequestBody JSONObject json);

    @ApiOperation("MOM接收结果反馈")
    @PostMapping("/momResultFeedback")
    @ResponseBody
    JSONObject momResultFeedback(@RequestBody JSONArray array);

    @ApiOperation("MOM接收委托退回数据")
    @PostMapping("/momEntrustReturnData")
    @ResponseBody
    JSONObject momEntrustReturnData(@RequestBody JSONArray array);

    @ApiOperation("管屏节点完成接口")
    @GetMapping("/tubePanelNodeCompletion")
    @ResponseBody
    JSONObject tubePanelNodeCompletion(@RequestParam(value = "componentOrderIds", required = true) String componentOrderIds,
                                       @RequestParam(value = "type", required = true) String type);

    @ApiOperation("MOM【推送】煤油渗漏检查合格率接口")
    @GetMapping("/keroseneInspectionRate")
    @ResponseBody
    JSONObject keroseneInspectionRate(@RequestParam(value = "date", required = true) String date);

}
