package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.grooveFeeding103.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.grooveFeeding103.entity.GrooveFeeding;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.grooveFeeding103.entity.dto.GrooveFeedingDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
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

//@Api(tags = "坡口上料103")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/grooveFeedingService103")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface GrooveFeedingService {

//    @ApiOperation("查询坡口上料首页方法")
//    @PostMapping("/QueryGrooveFeedingHome")
//    @ResponseBody
    @POST
    @Path("/QueryGrooveFeedingHome")
    JSONObject QueryGrooveFeedingHome(@RequestBody GrooveFeedingDto grooveFeedingDto);
//    @ApiOperation("查询坡口上料详情方法")
//    @PostMapping("/QueryGrooveFeedingDetail")
//    @ResponseBody
    @POST
    @Path("/QueryGrooveFeedingDetail")
    JSONObject QueryGrooveFeedingDetail(@RequestBody GrooveFeedingDto grooveFeedingDto);
//    @ApiOperation("下发集控")
//    @PostMapping("/IssueControl")
//    @ResponseBody
    @POST
    @Path("/IssueControl")
    JSONObject IssueControl(@RequestBody GrooveFeeding grooveFeeding);


//    @ApiOperation("查询长度集合")
//    @PostMapping("/QueryLengthList")
//    @ResponseBody
    @POST
    @Path("/QueryLengthList")
    JSONObject QueryLengthList(@RequestBody GrooveFeedingDto grooveFeedingDto);
}
