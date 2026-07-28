package com.yuejun.springboot.lj.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.entity.WorkReportRecords;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import oracle.ucp.proxy.annotation.Post;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.PathParam;

@Api(tags = "工序报工记录")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/workReportRecords")
public interface WorkReportRecordsService {
    @PostMapping("/getWorkReportRecords")
    @ResponseBody
    JSONObject getWorkReportRecords(@RequestBody WorkReportRecords workReportRecords);//报工记录查询


}
