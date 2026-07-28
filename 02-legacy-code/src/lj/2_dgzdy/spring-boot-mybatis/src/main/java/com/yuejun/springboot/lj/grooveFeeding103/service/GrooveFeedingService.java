package com.yuejun.springboot.lj.grooveFeeding103.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.grooveFeeding103.entity.GrooveFeeding;
import com.yuejun.springboot.lj.grooveFeeding103.entity.dto.GrooveFeedingDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
@Api(tags = "坡口上料103")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/grooveFeedingService103")
public interface GrooveFeedingService {

    @ApiOperation("查询坡口上料首页方法")
    @PostMapping("/QueryGrooveFeedingHome")
    @ResponseBody
    JSONObject QueryGrooveFeedingHome(@RequestBody GrooveFeedingDto grooveFeedingDto);
    @ApiOperation("查询坡口上料详情方法")
    @PostMapping("/QueryGrooveFeedingDetail")
    @ResponseBody
    JSONObject QueryGrooveFeedingDetail(@RequestBody GrooveFeedingDto grooveFeedingDto);
    @ApiOperation("下发集控")
    @PostMapping("/IssueControl")
    @ResponseBody
    JSONObject IssueControl(@RequestBody GrooveFeeding grooveFeeding);

    @ApiOperation("查询长度集合")
    @PostMapping("/QueryLengthList")
    @ResponseBody
    JSONObject QueryLengthList(@RequestBody GrooveFeedingDto grooveFeedingDto);
}
