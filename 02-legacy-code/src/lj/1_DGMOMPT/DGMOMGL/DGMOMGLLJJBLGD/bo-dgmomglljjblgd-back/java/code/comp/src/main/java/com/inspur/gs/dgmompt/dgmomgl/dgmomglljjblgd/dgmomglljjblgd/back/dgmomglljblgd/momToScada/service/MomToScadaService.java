package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.dgmomglljblgd.momToScada.service;


import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.dgmomglljblgd.momToScada.entity.ReportWorks;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.dgmomglljblgd.momToScada.entity.ReportWorksVo;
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
import java.util.List;
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface MomToScadaService {
    @POST
    @Path("/PostDispatchingCompletedOrder")
    JSONObject getShotBlastingAppMainData(@RequestBody  ReportWorksVo reportWorks);//抛丸执行App首页
}
