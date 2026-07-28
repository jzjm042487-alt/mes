package com.yuejun.springboot.lj.processDataExport.service;


import cn.hutool.http.body.MultipartBody;
import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.processDataExport.entity.dto.ProcessDataDto;

import io.swagger.annotations.Api;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

@Api(tags = "工艺数据导出")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/processDataExportService")
public interface ProcessDataExportService {
//    @PostMapping("/queryProcessData")
//    @ResponseBody
//    public JSONObject queryProcessData(@RequestBody ProcessDataDto dto);
//    @PostMapping("/importProcessData")
//    @ResponseBody
//    public JSONObject importProcessData(MultipartBody file);
    @PostMapping("/queryProcessDataDetail")
    @ResponseBody
    public JSONObject queryProcessDataDetail(@RequestBody ProcessDataDto dto);

}
