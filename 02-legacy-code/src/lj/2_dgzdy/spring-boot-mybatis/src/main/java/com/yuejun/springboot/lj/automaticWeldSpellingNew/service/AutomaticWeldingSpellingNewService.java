package com.yuejun.springboot.lj.automaticWeldSpellingNew.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.automaticWeldSpellingNew.entity.dto.AutomaticWeldSpellingNewDto;
import com.yuejun.springboot.lj.automaticWeldingSpelling.entity.ReportingRecords;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Api(tags = "自动焊-拼屏newWeb")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/automaticWeldingSpellingNew")
//@Consumes(MediaType.APPLICATION_JSON)
//@Produces(MediaType.APPLICATION_JSON)
public interface AutomaticWeldingSpellingNewService {

    @ApiOperation("查询首页数据")
    @PostMapping("/getDataByDto")
    @ResponseBody
//    @POST
//    @Path("/getDataByDto")
    JSONObject getDataByDto(@RequestBody AutomaticWeldSpellingNewDto dto);

//    @ApiOperation("查询明细数据")
//    @PostMapping("/getDetailDataByDto")
//    @ResponseBody
////    @POST
////    @Path("/getDetailDataByDto")
//    JSONObject getDetailDataByDto(@RequestBody AutomaticWeldSpellingNewDto dto);

    @ApiOperation("报工记录")
    @PostMapping("/reportingRecords")
    @ResponseBody
//    @POST
//    @Path("/reportingRecords")
    JSONObject reportingRecords(@RequestBody ReportingRecords reportingRecords);

    @ApiOperation("查询拼法数据")
    @PostMapping("/getSpellingData")
    @ResponseBody
    JSONObject getSpellingData(@RequestBody AutomaticWeldSpellingNewDto dto);

    @ApiOperation("查询零件图号下拉")
    @GetMapping("/getComponentDrawingNoList")
    @ResponseBody
    JSONObject getComponentDrawingNoList(@RequestParam("partOrderId") String partOrderId);

}
