package com.yuejun.springboot.lj.problemLedger.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.problemLedger.entity.ProblemLedger;
import com.yuejun.springboot.lj.problemLedger.entity.dto.ProblemLedgerDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;

/**
 * 问题台账
 */
@Api(tags = "问题台账")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/problemLedgerService")
public interface ProblemLedgerService {

    @ApiOperation("分页查询问题台账")
    @PostMapping("/queryData")
    @ResponseBody
    JSONObject queryData(@RequestBody ProblemLedgerDto dto);

    @ApiOperation("查询问题台账统计")
    @PostMapping("/queryStatistics")
    @ResponseBody
    JSONObject queryStatistics(@RequestBody ProblemLedgerDto dto);

    @ApiOperation("根据ID查询问题详情")
    @PostMapping("/queryDataById")
    @ResponseBody
    JSONObject queryDataById(@RequestBody ProblemLedgerDto dto);

    @ApiOperation("新增问题提报")
    @PostMapping("/saveData")
    @ResponseBody
    JSONObject saveData(@RequestBody ProblemLedger record);

    @ApiOperation("关闭问题")
    @PostMapping("/closeProblem")
    @ResponseBody
    JSONObject closeProblem(@RequestBody ProblemLedger record);

    @ApiOperation("删除问题台账")
    @PostMapping("/deleteData")
    @ResponseBody
    JSONObject deleteData(@RequestBody ProblemLedgerDto dto);

    @ApiOperation("导出问题台账Excel")
    @PostMapping("/exportExcel")
    void exportExcel(@RequestBody ProblemLedgerDto dto, HttpServletResponse response);

    @ApiOperation("查询当前登录人班组信息")
    @GetMapping("/queryTeamData")
    @ResponseBody
    JSONObject queryTeamData();
}
