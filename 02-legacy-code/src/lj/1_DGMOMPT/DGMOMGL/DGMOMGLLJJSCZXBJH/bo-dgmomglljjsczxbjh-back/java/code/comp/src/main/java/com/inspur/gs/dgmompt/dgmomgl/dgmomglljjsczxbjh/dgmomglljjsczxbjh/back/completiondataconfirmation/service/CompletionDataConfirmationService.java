package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.completiondataconfirmation.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.completiondataconfirmation.entity.dto.CompletionDataConfirmationDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.completiondataconfirmation.vo.CompletionDataConfirmationVo;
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

//@Api(tags = "完工数据确认")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/completionDataConfirmationService")

@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface CompletionDataConfirmationService {

//    @ApiOperation("查询主表数据")
//    @PostMapping("/queryMainData")
//    @ResponseBody
    @POST
    @Path("/queryMainData")
    public JSONObject queryMainData(@RequestBody CompletionDataConfirmationDto dto);

//    @ApiOperation("查询明细表数据")
//    @PostMapping("/queryDetailData")
//    @ResponseBody
    @POST
    @Path("/queryDetailData")
    public JSONObject queryDetailData(@RequestBody CompletionDataConfirmationDto dto);

//    @ApiOperation("保存数据")
//    @PostMapping("/saveData")
//    @ResponseBody
    @POST
    @Path("/saveData")
    public JSONObject saveData(@RequestBody CompletionDataConfirmationVo vo);

}
