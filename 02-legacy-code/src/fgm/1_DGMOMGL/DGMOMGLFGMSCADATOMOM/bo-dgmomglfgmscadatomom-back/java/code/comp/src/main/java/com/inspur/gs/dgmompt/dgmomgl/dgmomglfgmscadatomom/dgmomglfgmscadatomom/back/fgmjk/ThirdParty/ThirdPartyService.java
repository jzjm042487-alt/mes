package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.ThirdParty;

import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("/ScadaToMom")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ThirdPartyService {


    /**
     * 产线状态同步
     * @param momLineList
     * @return
     */
    @POST
    @Path("/updateLineStatus")
    ReturnInfo  updateLineStatus(@RequestBody List<MomLine> momLineList);


    /**
     * 设备报工同步
     * @param momDispatchOrderDetailList
     * @return
     */
    //@POST
    //@Path("/dispatchOrderReportForWork")
    //ReturnInfo  dispatchOrderReportForWork(@RequestBody List<MomDispatchOrderDetail> momDispatchOrderDetailList);



















}
