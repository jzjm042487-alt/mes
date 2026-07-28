package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglkzjjh.dgmomglljjjhglkzjjh.back.dgmomljkzjjh.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglkzjjh.dgmomglljjjhglkzjjh.back.dgmomljkzjjh.entity.HoleAssembly;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglkzjjh.dgmomglljjjhglkzjjh.back.dgmomljkzjjh.entity.HoleAssemblyDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglkzjjh.dgmomglljjjhglkzjjh.back.dgmomljkzjjh.vo.SaveHoleAssemblyVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.POST;
import javax.ws.rs.Path;

public interface HoleAssemblyPlanService {
    //首页主表数据
    @POST
    @Path("/selectHoleAssemblyPlanData")
    JSONObject selectHoleAssemblyPlanData(@RequestBody HoleAssembly holeAssembly);
   //明细信息
    @POST
    @Path("/selectHoleAssemblyDetailData")
    JSONObject selectHoleAssemblyDetailData(@RequestBody HoleAssembly holeAssembly);
   //明细信息
    @POST
    @Path("/QueryHoleAssemblyDetailData")
    JSONObject QueryHoleAssemblyDetailData(@RequestBody HoleAssemblyDetail detail);
    //保存
    @POST
    @Path("/saveHoleAssemblyPlanData")
    JSONObject saveHoleAssemblyPlanData(@RequestBody SaveHoleAssemblyVo saveVo);
}
