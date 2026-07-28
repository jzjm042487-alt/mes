package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.capacitycalculationprocesscomparison.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.capacitycalculationprocesscomparison.entity.dto.ComparisonDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.capacitycalculationprocesscomparison.vo.ComparisonVo;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

//@Api(tags = "产能计算工序对比")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/comparisonService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ComparisonService {
//    @ApiOperation("查询数据")
//    @PostMapping("/queryDataList")
//    @ResponseBody
    @POST
    @Path("/queryDataList")
    JSONObject queryDataList(@RequestBody ComparisonVo vo);

}
