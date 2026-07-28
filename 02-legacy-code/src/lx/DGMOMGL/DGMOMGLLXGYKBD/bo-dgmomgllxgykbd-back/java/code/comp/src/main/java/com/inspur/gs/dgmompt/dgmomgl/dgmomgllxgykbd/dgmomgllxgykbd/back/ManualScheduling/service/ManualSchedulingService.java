package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManualScheduling.service;


import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManualScheduling.bean.ManualScheduling;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManualScheduling.vo.PartPlanData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManualScheduling.vo.QueryVo;
import org.springframework.beans.factory.annotation.Autowired;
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

public interface ManualSchedulingService {

    /**
     * 根据部件id查询零件图号列表
     * @param
     * @return
     */
    @POST
    @Path("/queryComponentList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryComponentList(@RequestBody PartPlanData queryVo);


    /**
     * 根据部件id查询零件图号列表
     * @param
     * @return
     */
    @POST
    @Path("/queryDgxList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryDgxList(@RequestBody QueryVo queryVo);

    /**
     * 新增手动排产数据
     * @param
     * @return
     */
    @POST
    @Path("/addManualScheduling")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addManualScheduling(@RequestBody List<ManualScheduling> dataList);

    /**
     * 查看齐套信息
     * @param
     * @return
     */
    @POST
    @Path("/addManualScheduling")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryKittingInfo(@RequestBody QueryVo queryVo);
}
