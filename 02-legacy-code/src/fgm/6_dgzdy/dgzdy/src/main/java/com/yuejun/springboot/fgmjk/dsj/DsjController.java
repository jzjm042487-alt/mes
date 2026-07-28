package com.yuejun.springboot.fgmjk.dsj;

import com.alibaba.fastjson.JSONObject;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@Api(tags = "大数据平片")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/momlx")
public class DsjController {

    @Autowired
    private DsjServerImpl dsjServerImpl;


    @ApiOperation(value = "大数据平片：查询焊缝数据（大数据评片系统）")
    @PostMapping("/MaterialP/queryWeldData/{headCode}/{line}")
    @ResponseBody
    JSONObject queryWeldData(@PathVariable(value = "headCode") String headCode, @PathVariable(value = "line") String line) {
        return dsjServerImpl.queryWeldData(headCode,line);
    }


    @ApiOperation(value = "大数据平片：获取焊缝评片结果（大数据评片系统）")
    @PostMapping("/MaterialP/updateWeldPpResult")
    @ResponseBody
    JSONObject updateWeldPpResult(@RequestBody Map weldResult) {
        return dsjServerImpl.updateWeldPpResult(weldResult);
    }



}
