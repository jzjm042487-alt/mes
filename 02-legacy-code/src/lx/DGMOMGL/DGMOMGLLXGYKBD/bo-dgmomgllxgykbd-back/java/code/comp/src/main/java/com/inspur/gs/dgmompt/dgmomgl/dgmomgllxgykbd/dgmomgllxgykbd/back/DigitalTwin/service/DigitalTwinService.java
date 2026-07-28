package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.DigitalTwin.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.DigitalTwin.bean.WorkHoursQueryVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

public interface DigitalTwinService {

    /**
     * 近5年分厂产品吨位完成情况
     * @return
     */
    @POST
    @Path("/queryTonnageCompletionStatus")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryTonnageCompletionStatus();

    /**
     * 本年分厂月度完成吨数
     * @return
     */
    @POST
    @Path("/queryMonthlyCompletedTons")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryMonthlyCompletedTons();

    /**
     * 本年分厂总生产部件数量
     * @return
     */
    @POST
    @Path("/queryTotalPartsNumber")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryTotalPartsNumber();

    /**
     * 本月各工作站生产部件数量
     * @return
     */
    @POST
    @Path("/queryWorkStationPartsNumber")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryWorkStationPartsNumber();

    /**
     * 本年筒体柔性加工中心年度产线信息
     * @return
     */
    @POST
    @Path("/queryYearlyFlexiblProductionLineInfo")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryYearlyFlexiblProductionLineInfo();

    /**
     * 本年锯切工作站年度产线信息（下料锯切）
     * @return
     */
    @POST
    @Path("/queryYearlyCuttingProductionLineInfo")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryYearlyCuttingProductionLineInfo();

    /**
     * 本年环缝焊接年度产线信息
     * @return
     */
    @POST
    @Path("/queryYearlyGirthWeldingProductionLineInfo")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryYearlyGirthWeldingProductionLineInfo();

    /**
     * 本年数控剪板年度产线信息
     * @return
     */
    @POST
    @Path("/queryYearlyCNCShearingProductionLineInfo")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryYearlyCNCShearingProductionLineInfo();

    /**
     * 查询卷板或焊接工序的工时数据
     * @param queryVO 查询参数（可选，包含startTime和endTime）
     * @return 工时数据列表
     */
    @POST
    @Path("/queryRollWeldWorkHours")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryRollWeldWorkHours(@RequestBody WorkHoursQueryVO queryVO);
}
