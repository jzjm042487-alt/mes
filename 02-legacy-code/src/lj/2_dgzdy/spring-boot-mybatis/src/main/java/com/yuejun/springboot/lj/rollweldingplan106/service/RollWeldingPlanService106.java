package com.yuejun.springboot.lj.rollweldingplan106.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.rollweldingplan106.entity.ComponentData;
import com.yuejun.springboot.lj.rollweldingplan106.entity.PartOrder;
import com.yuejun.springboot.lj.rollweldingplan106.entity.dto.ComponentDataDto;
import com.yuejun.springboot.lj.rollweldingplan106.vo.RollWeldingPlanVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Api(tags = "卷焊计划106")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/rollWeldingPlanService106")
public interface RollWeldingPlanService106 {
    @PostMapping("/getPartOrderData")
    @ResponseBody
    public JSONObject getPartOrderData(@RequestBody PartOrder partOrder);
    @PostMapping("/getCompData")
    @ResponseBody
    public JSONObject getCompData(@RequestBody PartOrder partOrder);
    @ApiOperation("首页列表查询")
    @PostMapping("/getRollWeldingData")
    @ResponseBody
    public JSONObject getRollWeldingData(@RequestBody ComponentDataDto dto);
    @PostMapping("/getClassData106")
    @ResponseBody
    public JSONObject getClassData106();
    @PostMapping("/saveRollWeldingPlanData106")
    @ResponseBody
    public JSONObject saveRollWeldingPlanData106(@RequestBody RollWeldingPlanVo vo);
    @ApiOperation("查看参数")
    @PostMapping("/checkParam")
    @ResponseBody
    public JSONObject checkParam(@RequestBody ComponentData componentData);
    @ApiOperation("导入")
    @PostMapping("/importData")
    @ResponseBody
    public JSONObject importData(@RequestParam("file") MultipartFile file) throws IOException;
//    @POST
//    @Path("/addRollWeldingReport")
    @ApiOperation("自动线报工")
    @PostMapping("/addRollWeldingReport")
    @ResponseBody
    public JSONObject addRollWeldingReport(@RequestBody Map paramMap);
}
