package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.spectrumInspect.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.spectrumInspect.vo.SpectrumInspectVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.stockFeeding.entity.Feeding;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface SpectrumInspectService {
    @POST
    @Path("/queryData")
    JSONObject queryData(@QueryParam(value = "momJobNumber") String momJobNumber, @QueryParam(value = "momPartDrawNo") String momPartDrawNo);//备料上料App首页
//    @ApiOperation("保存数据")
//    @PostMapping("/saveData")
//    @ResponseBody
    @POST
    @Path("/saveData")
    JSONObject saveData(@RequestBody SpectrumInspectVo vo);
}
