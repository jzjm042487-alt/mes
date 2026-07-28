package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.hqyreportwindow_frm.equipmentWorkReporting;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.hqyreportwindow_frm.equipmentWorkReporting.vo.ReportWorkVo;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.io.UnsupportedEncodingException;
import java.util.List;

@Path("/ScadaToMom")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ThirdPartyService {

    /**
     * 设备报工同步（101集控系统计划报工）
     *
     * @param momDispatchOrderDetailList
     * @return
     */
    @POST
    @Path("/dispatchOrderReportForWork")
    ReturnInfo dispatchOrderReportForWork(@RequestBody List<MomDispatchOrderDetail> momDispatchOrderDetailList);

    /**
     * 备料跨自动线-长管1线和2线（101集控系统计划报工）
     *
     * @param reportWorkCGX
     * @return
     */
    @POST
    @Path("/dispatchOrderReportForWorkCGX")
    JSONObject dispatchOrderReportForWorkCGX(@RequestBody ReportWorkCGX reportWorkCGX) throws UnsupportedEncodingException;

    /**
     * 102集控系统计划报工
     *
     * @param reportWorkVo
     * @return
     */
    @POST
    @Path("/dispatchOrderReportForWork102")
    ReturnInfo dispatchOrderReportForWork102(@RequestBody ReportWorkVo reportWorkVo);


}
