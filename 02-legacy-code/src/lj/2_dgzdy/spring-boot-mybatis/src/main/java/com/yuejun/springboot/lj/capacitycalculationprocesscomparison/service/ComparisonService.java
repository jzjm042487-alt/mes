package com.yuejun.springboot.lj.capacitycalculationprocesscomparison.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.capacitycalculationprocesscomparison.entity.dto.ComparisonDto;
import com.yuejun.springboot.lj.capacitycalculationprocesscomparison.vo.ComparisonVo;
import com.yuejun.springboot.lj.entity.SortMeterHeader;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@Api(tags = "产能计算工序对比")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/comparisonService")
public interface ComparisonService {
    @ApiOperation("查询数据")
    @PostMapping("/queryDataList")
    @ResponseBody
    JSONObject queryDataList(@RequestBody ComparisonVo vo);

}
