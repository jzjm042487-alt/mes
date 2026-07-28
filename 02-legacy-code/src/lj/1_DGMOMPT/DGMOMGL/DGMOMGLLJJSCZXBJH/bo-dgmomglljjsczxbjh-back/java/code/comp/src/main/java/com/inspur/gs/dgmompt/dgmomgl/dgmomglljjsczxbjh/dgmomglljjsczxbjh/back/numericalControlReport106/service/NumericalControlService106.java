package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.numericalControlReport106.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.numericalControlReport106.entity.dto.NumericalControlDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.numericalControlReport106.vo.NumericalControlVo;
import io.swagger.annotations.Api;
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

//@Api(tags = "数控剪板报工106")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/numericalControlService106")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface NumericalControlService106 {
//    @PostMapping("/getNumericalControlData")
//    @ResponseBody
    @POST
    @Path("/getNumericalControlData")
    public JSONObject getNumericalControlData(@RequestBody NumericalControlDto dto);
//    @PostMapping("/getNumericalControlDetailData")
//    @ResponseBody
    @POST
    @Path("/getNumericalControlDetailData")
    public JSONObject getNumericalControlDetailData(@RequestBody NumericalControlDto dto);
//    @PostMapping("/numericalControlReport")
//    @ResponseBody
    @POST
    @Path("/numericalControlReport")
    public JSONObject numericalControlReport(@RequestBody NumericalControlVo vo);
}
