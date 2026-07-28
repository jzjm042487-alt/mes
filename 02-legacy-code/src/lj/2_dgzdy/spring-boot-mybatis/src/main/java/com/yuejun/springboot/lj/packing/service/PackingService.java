package com.yuejun.springboot.lj.packing.service;

import com.yuejun.springboot.lj.ShotBlasting103.entity.ShotBlastingDetail;
import com.yuejun.springboot.lj.packing.entity.Packing;
import com.yuejun.springboot.lj.packing.vo.PackingVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import net.minidev.json.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Api(tags = "包装")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/packing")
public interface PackingService {
    @ApiOperation("查询包号")
    @GetMapping("/getPackingNo/{nowTime}")
    @ResponseBody
    JSONObject getPackingNo(@PathVariable(value = "nowTime") String nowTime);//查询包号
    @ApiOperation("查询在制品")
    @PostMapping("/getXBKData")
    @ResponseBody
    JSONObject getXBKData(@RequestBody Packing packing);//查询在制品

    @ApiOperation("查询包号列表")
    @PostMapping("/getPackingData")
    @ResponseBody
    JSONObject getPackingData(@RequestBody Packing packing);//查询包号列表
    @ApiOperation("下拉列表")
    @PostMapping("/pullDown/{status}")
    @ResponseBody
    JSONObject pullDown(@RequestBody Packing packing,@PathVariable(value = "status") String status);//下拉列表
    @ApiOperation("保存")
    @PostMapping("/savePackingData")
    @ResponseBody
    JSONObject savePackingData(@RequestBody PackingVo vo);//保存
}
