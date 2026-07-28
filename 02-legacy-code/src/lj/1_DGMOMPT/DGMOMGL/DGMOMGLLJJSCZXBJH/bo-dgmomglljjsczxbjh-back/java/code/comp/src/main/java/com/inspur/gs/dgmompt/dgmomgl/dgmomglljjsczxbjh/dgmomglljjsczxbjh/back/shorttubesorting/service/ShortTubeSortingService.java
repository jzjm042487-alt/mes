package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.shorttubesorting.service;

import com.alibaba.fastjson.JSONObject;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

//@Api(tags = "短管分拣")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/shortTubeSorting")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ShortTubeSortingService {
//    @ApiOperation("查询接长形式")
//    @GetMapping("/getExtensionType")
//    @ResponseBody
    @GET
    @Path("/getExtensionType")
    JSONObject getExtensionType(@QueryParam(value = "momLineId") String momLineId);
//    @ApiOperation("查询数据")
//    @GetMapping("/getData")
//    @ResponseBody
    @GET
    @Path("/getData")
    JSONObject getData(@QueryParam(value = "momJCId") String momJCId);
//    @ApiOperation("更新短管分拣数据")
//    @GetMapping("/updateData")
//    @ResponseBody
    @GET
    @Path("/updateData")
    JSONObject updateData(@QueryParam(value = "momJCId") String momJCId,
                          @QueryParam(value = "momPalletNo") Integer momPalletNo,
                          @QueryParam(value = "momLineName") String momLineName,
                          @QueryParam(value = "num") Integer  num);
}
