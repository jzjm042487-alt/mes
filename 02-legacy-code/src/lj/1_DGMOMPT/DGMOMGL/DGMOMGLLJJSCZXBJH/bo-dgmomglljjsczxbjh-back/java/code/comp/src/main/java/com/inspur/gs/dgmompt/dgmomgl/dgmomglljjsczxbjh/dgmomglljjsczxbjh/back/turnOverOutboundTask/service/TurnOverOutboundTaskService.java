package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.turnOverOutboundTask.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.turnOverOutboundTask.vo.MaterialsVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.turnOverOutboundTask.vo.TurnOverTaskQueryVo;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

//@Api(tags = "转跨出库")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/turnOverTask")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface TurnOverOutboundTaskService {
//    @ApiOperation("查询转跨出库数据")
//    @PostMapping("/selectData")
//    @ResponseBody
    @POST
    @Path("/selectData")
    JSONObject selectData(@RequestBody TurnOverTaskQueryVo vo);//查询转跨出库数据

//    @ApiOperation("查询料单数据")
//    @PostMapping("/selectMaterialsData")
//    @ResponseBody
    @POST
    @Path("/selectMaterialsData")
    JSONObject selectMaterialsData(@RequestBody MaterialsVo vo);//查询料单数据

//    @ApiOperation("查询料单计划数以及完成数")
//    @PostMapping("/queryMaterialsData")
//    @ResponseBody
    @POST
    @Path("/queryMaterialsData")
    JSONObject queryMaterialsData(@RequestBody MaterialsVo vo);//查询料单计划数以及完成数
//    @ApiOperation("保存数据")
//    @PostMapping("/saveZKData")
//    @ResponseBody
    @POST
    @Path("/saveZKData")
    JSONObject saveData(@RequestBody MaterialsVo vo);//保存数据
//    @ApiOperation("查询工号或部件图号")
//    @GetMapping("/queryJobNumberOrPartDrawNo/{status}")
//    @ResponseBody
//    JSONObject queryJobNumberOrPartDrawNo(@RequestBody TurnOverTaskQueryVo vo);//查询工号或部件图号
//    @ApiOperation("查询工号或部件图号")
//    @PostMapping("/queryJobNumberOrPartDrawNo")
//    @ResponseBody
    @POST
    @Path("/queryJobNumberOrPartDrawNo")
    JSONObject queryJobNumberOrPartDrawNo(@RequestBody TurnOverTaskQueryVo vo);//查询工号或部件图号
//    @ApiOperation("请求集控接口")
//    @PostMapping("/queryJk")
//    @ResponseBody
    @POST
    @Path("/queryJk")
    JSONObject queryJk(@RequestBody MaterialsVo vo);

//    @ApiOperation("转跨任务查询")
//    @PostMapping("/queryZKData/{status}")
//    @ResponseBody
    @POST
    @Path("/queryZKData")
    JSONObject queryZKData(@QueryParam(value = "status") String stauts,@QueryParam(value = "taskId") String taskId);//转跨任务查询

    //    @ApiOperation("updateStatus")
//    @GetMapping("/updateStatus/{id}/{status}")
//    @ResponseBody
    @GET
    @Path("/updateStatus/{id}/{status}")
    JSONObject updateStatus(@PathParam(value = "id") String id,@PathParam(value = "status") String stauts);//0:更改到达状态 1更改任务状态

//    @ApiOperation("updateTime")
//    @GetMapping("/updateTime/{id}")
//    @ResponseBody
    @GET
    @Path("/updateTime/{id}")
    JSONObject updateTime(@PathParam(value = "id") String id);//更新打印时间
//    @ApiOperation("转跨任务打印查询")
//    @GetMapping("/printLog")
//    @ResponseBody
    @GET
    @Path("/printLog")
    JSONObject printLog();//转跨任务打印查询
//    @ApiOperation("查询光电信号")
//    @GetMapping("/queryMomPhotoelectricSignal/{status}")
//    @ResponseBody
    @GET
    @Path("/queryMomPhotoelectricSignal/{status}")
    JSONObject queryMomPhotoelectricSignal(@PathParam(value = "status") String status);//查询光电信号
}
