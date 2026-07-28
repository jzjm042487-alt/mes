package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.sap;

import com.alibaba.fastjson.JSONObject;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
@Path("/sapController")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface SapService{




    /**
     * 接收SAP推送过来的部件订单信息
     * @param
     * @return
     */
    @Path("/receiveBjDdData")
    @POST
    JSONObject receiveBjDdData(@RequestBody DgMomptdgmomglfgmbjddzb dgMomptdgmomglfgmbjddzb);


    /**
     * 接收SAP推送过来的部件订单信息状态
     * @param
     * @return
     */
    @Path("/receiveBjDdDataStat")
    @POST
    JSONObject receiveBjDdDataStat(@RequestBody DgMomptdgmomglfgmbjddzb dgMomptdgmomglfgmbjddzb);


    /**
     * 查询报工情况接口
     * @param
     * @return
     */
    @Path("/findBjDDReportWorkDetails")
    @POST
    JSONObject findBjDDReportWorkDetails(@RequestBody BjDDReportWorkDetails bjDDReportWorkDetails);



    /**
     * 查询委外、外协报工情况接口
     * @param
     * @return
     */
    @Path("/findBjDDReportWorkDetailsWXWW")
    @POST
    JSONObject findBjDDReportWorkDetailsWXWW(@RequestBody BjDDReportWorkDetails bjDDReportWorkDetails);



    /**
     * fgm
     * @param
     * @return
     */
    @Path("/fgm")
    @POST
    JSONObject fgm(@RequestBody BjDDReportWorkDetails bjDDReportWorkDetails);


}
