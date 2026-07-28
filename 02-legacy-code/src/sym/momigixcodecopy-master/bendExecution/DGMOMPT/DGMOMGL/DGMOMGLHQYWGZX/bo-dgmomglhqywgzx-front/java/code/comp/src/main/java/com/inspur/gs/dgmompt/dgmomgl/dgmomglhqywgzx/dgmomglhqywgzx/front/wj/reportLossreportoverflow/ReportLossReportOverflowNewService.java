package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wj.reportLossreportoverflow;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wj.reportLossreportoverflow.dao.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wj.util.AjaxResult;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;


@Path("/reportLossReportOverflowNew")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ReportLossReportOverflowNewService {

    @POST
    @Path("/getCode/{code}")
    AjaxResult getCode(@PathParam(value = "code") String var1);

    @POST
    @Path("/getCurrentDate")
    AjaxResult getCurrentDate();

    @POST
    @Path("/getUser")
    AjaxResult getUser();


    @POST
    @Path("/queryUsers")
    AjaxResult queryUsers(@RequestBody QueryUserInputDao var1);


    @POST
    @Path("/queryReportOverflowIntoStorage")
    AjaxResult queryReportOverflowIntoStorage(@RequestBody QueryReportOverflowStorageInputDao var1);

    @POST
    @Path("/queryReportOverflowIntoStorageDetails")
    AjaxResult queryReportOverflowIntoStorageDetails(@RequestBody QueryReportOverflowDetailsDao var1) ;

    @POST
    @Path("/updateReportOverflowIntoStorageDetails")
    AjaxResult updateReportOverflowIntoStorageDetails(@RequestBody UpdateReportOverflowDetailsDao var1) ;

    @POST
    @Path("/queryIntoStorageReservoirArea")
    AjaxResult queryIntoStorageReservoirArea(@RequestBody QueryReservoirAreaDao var1);

    @POST
    @Path("/addReportOverflowIntoStorage")
    AjaxResult addReportOverflowIntoStorage(@RequestBody AddReportOverflowIntoStorageDao var1) ;

    @POST
    @Path("/addReportLossOutWarehouse")
    AjaxResult addReportLossOutWarehouse(@RequestBody AddReportOverflowIntoStorageDao var1) ;


    @POST
    @Path("/queryJobNumber")
    AjaxResult queryJobNumber(@RequestBody QueryJobDao var1) ;

    @POST
    @Path("/queryNumber")
    AjaxResult queryNumber(@RequestBody QueryJobDao var1) ;

    @POST
    @Path("/queryWarehouse/{state}")
    AjaxResult queryWarehouse(@PathParam(value = "state") String var1) ;

    @POST
    @Path("/queryPartInformation")
    AjaxResult queryPartInformation(@RequestBody QueryReservoirAreaDao var1) ;

    @POST
    @Path("/queryContainerNumber")
    AjaxResult queryContainerNumber(@RequestBody QueryNumberDao var1) ;

    @POST
    @Path("/queryInventory")
    AjaxResult queryInventory(@RequestBody QueryInventoryDao var1) ;

    @POST
    @Path("/queryBbInventory")
    AjaxResult queryBbInventory(@RequestBody List<QueryInventoryDao> var1) ;


}

