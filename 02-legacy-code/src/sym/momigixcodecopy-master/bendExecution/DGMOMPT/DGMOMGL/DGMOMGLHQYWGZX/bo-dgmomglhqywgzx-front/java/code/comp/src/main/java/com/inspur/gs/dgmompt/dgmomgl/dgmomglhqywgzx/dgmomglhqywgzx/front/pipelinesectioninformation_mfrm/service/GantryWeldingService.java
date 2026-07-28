package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto.BendReportingDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto.GantryWeldingDto;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

/**
 * 龙门焊
 * @Author sym
 * @name GantryWelding
 * @title null.java
 * @Date 2024:03:18 18:41:43
 **/
@Path("/gantryWeldingService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface GantryWeldingService {

    /**
     * 获取主列表数据
     *
     * @return
     */
    @POST
    @Path("/getMainList")
    JSONObject getMainList(@RequestBody GantryWeldingDto gantryWeldingDto);

    /**
     * 获取子列表数据
     *
     * @return
     */
    @POST
    @Path("/getChildList")
    JSONObject getChildList(@RequestBody GantryWeldingDto gantryWeldingDto);

    /**
     * 获取龙门焊或加固详情数据数据
     *
     * @return
     */
    @POST
    @Path("/getChildDetail")
    JSONObject getChildDetail(@RequestBody GantryWeldingDto gantryWeldingDto);

    /**
     * 报工
     *
     * @return
     */
    @POST
    @Path("/reportWork")
    JSONObject reportWork(@RequestBody BendReportingDto bendReportingDto);


}
