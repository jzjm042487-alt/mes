package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.problemLedger.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.problemLedger.entity.ProblemLedger;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.problemLedger.entity.dto.ProblemLedgerDto;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

/**
 * 问题台账
 */
//@Api(tags = "问题台账")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/problemLedgerService")

@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ProblemLedgerService {

//    @ApiOperation("分页查询问题台账")
//    @PostMapping("/queryData")
//    @ResponseBody
    @POST
    @Path("/queryData")
    JSONObject queryData(@RequestBody ProblemLedgerDto dto);

//    @ApiOperation("查询问题台账统计")
//    @PostMapping("/queryStatistics")
//    @ResponseBody
    @POST
    @Path("/queryStatistics")
    JSONObject queryStatistics(@RequestBody ProblemLedgerDto dto);

//    @ApiOperation("根据ID查询问题详情")
//    @PostMapping("/queryDataById")
//    @ResponseBody
    @POST
    @Path("/queryDataById")
    JSONObject queryDataById(@RequestBody ProblemLedgerDto dto);

//    @ApiOperation("新增问题提报")
//    @PostMapping("/saveData")
//    @ResponseBody
    @POST
    @Path("/saveData")
    JSONObject saveData(@RequestBody ProblemLedger record);

//    @ApiOperation("关闭问题")
//    @PostMapping("/closeProblem")
//    @ResponseBody
    @POST
    @Path("/closeProblem")
    JSONObject closeProblem(@RequestBody ProblemLedger record);

//    @ApiOperation("删除问题台账")
//    @PostMapping("/deleteData")
//    @ResponseBody
    @POST
    @Path("/deleteData")
    JSONObject deleteData(@RequestBody ProblemLedgerDto dto);

//    @ApiOperation("导出问题台账Excel")
//    @PostMapping("/exportExcel")
    @POST
    @Path("/exportExcel")
    void exportExcel(@RequestBody ProblemLedgerDto dto, HttpServletResponse response);

//    @ApiOperation("查询当前登录人班组信息")
//    @GetMapping("/queryTeamData")
//    @ResponseBody
    @GET
    @Path("/queryTeamData")
    JSONObject queryTeamData();
}
