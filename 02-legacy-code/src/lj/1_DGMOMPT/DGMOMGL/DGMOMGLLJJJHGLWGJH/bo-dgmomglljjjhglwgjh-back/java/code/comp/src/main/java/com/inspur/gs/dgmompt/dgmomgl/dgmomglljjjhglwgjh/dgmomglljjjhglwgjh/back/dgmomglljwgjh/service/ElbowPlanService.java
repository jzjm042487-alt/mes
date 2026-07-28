package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.dgmomglljwgjh.service;


import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.dgmomglljwgjh.entity.ElbowPlan;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.vo.SaveElbowPlanVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ElbowPlanService {
    @POST
    @Path("/selectElbowPlanData")
    JSONObject selectElbowPlanData(@RequestBody ElbowPlan elbowPlan);

    @POST
    @Path("/selectElbowPlanDetailData")
    JSONObject selectElbowPlanDetailData(@RequestBody ElbowPlan elbowPlan);

    //    @PostMapping("/queryHoleNos")
//    @ResponseBody
    @POST
    @Path("/queryHoleNos")
    JSONObject queryHoleNos(@RequestBody ElbowPlan elbowPlan);

    //    @PostMapping("/queryQty")
//    @ResponseBody
    @POST
    @Path("/queryQty")
    JSONObject queryQty(@RequestBody SaveElbowPlanVo vo);

    @POST
    @Path("/saveElbowPlanDetailData")
    JSONObject saveElbowPlanDetailData(@RequestBody SaveElbowPlanVo saveVo);
}
