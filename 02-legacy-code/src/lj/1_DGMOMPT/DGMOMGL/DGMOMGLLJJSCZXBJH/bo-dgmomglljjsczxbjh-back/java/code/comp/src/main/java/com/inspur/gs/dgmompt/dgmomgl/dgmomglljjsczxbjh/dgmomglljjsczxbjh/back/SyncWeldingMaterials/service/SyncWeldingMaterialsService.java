package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.SyncWeldingMaterials.service;

import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Controller;

import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

//@Api(tags = "同步焊材信息")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/SyncWeldingMaterials")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@Controller
public interface SyncWeldingMaterialsService {
//    @ApiOperation("同步焊材一级库数据")
//    @GetMapping("/getData")
//    @ResponseBody
@GET
@Path("/getData")
    JSONObject getData();
}
