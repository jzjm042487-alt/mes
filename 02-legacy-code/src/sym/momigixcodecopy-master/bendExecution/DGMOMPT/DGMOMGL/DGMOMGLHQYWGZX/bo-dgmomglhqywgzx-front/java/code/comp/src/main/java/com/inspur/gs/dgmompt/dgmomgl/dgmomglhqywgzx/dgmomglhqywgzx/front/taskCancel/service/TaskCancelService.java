package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.taskCancel.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.taskCancel.entity.TaskCancelEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.taskCancel.entity.TaskCancelQueryEntity;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * 任务取消
 * @Author sym
 * @Date 2024:01:05 09:45:38
 **/
@Path("/taskCancelService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface TaskCancelService {

    /**
     * 根据查询条件获取主列表数据
     * @param
     * @return
     */
    @POST
    @Path("/getMainListData")
    JSONObject getMainListData(@RequestBody TaskCancelQueryEntity queryEntity);
    /**
     * 根据查询条件获取主列表数据
     * @param
     * @return
     */
    @POST
    @Path("/taskCancel")
    JSONObject taskCancel(@RequestBody List<TaskCancelEntity> list);
    /**
     * 根据查询条件获取主列表数据
     * @param
     * @return
     */
    @GET
    @Path("/getProductionLine")
    JSONObject getProductionLine();
}
