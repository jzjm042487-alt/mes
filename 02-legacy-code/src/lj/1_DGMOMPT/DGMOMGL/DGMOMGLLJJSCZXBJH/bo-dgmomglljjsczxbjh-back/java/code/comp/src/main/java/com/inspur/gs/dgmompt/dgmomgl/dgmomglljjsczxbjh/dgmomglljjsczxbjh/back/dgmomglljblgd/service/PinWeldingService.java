package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.service;


import com.alibaba.fastjson.JSONObject;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.entity.Pin;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.entity.PinDetail;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;


@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface PinWeldingService {

    @POST
    @Path("/getPinWeldingPageFirstData")
    JSONObject getPinWeldingPageFirstData(@RequestBody Pin pin);
    @POST
    @Path("/getPinWeldingPageData")
    JSONObject getPinWeldingPageData(@RequestBody Pin pin);

    @GET
    @Path("/getPinWeldingDetailData/{bid}")
    JSONObject getPinWeldingDetailData(@PathParam( "bid") String bid);
    @POST
    @Path("/reportingForWork")
    JSONObject reportingForWork(@RequestBody PinDetail detail);
}
