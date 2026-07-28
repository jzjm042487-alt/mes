package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.processInspection.service;

import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.Result;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.processInspection.dto.ProcessInspectionMain;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.processInspection.dto.QueryDto;
import io.swagger.annotations.Api;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

@Api(tags = "工艺检查任务")
//@Path("/api/dgmompt/dgmomgl/v1.0/processInspection")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ProcessInspectionService {
    /**
     * 获取工艺检查任务列表
     *
     * @param queryDto
     * @return
     */
    @POST
    @Path("/getProcessInspectionList")
    Result<?> getProcessInspectionList(QueryDto queryDto);

    /**
     * 保存工艺检查任务数据
     *
     * @param processInspectionMain
     * @return
     */
    @POST
    @Path("/saveProcessInspection")
    Result<?> saveProcessInspection(ProcessInspectionMain processInspectionMain);

    /**
     * 删除工艺检查任务数据
     *
     * @param dto
     * @return
     */
    @DELETE
    @Path("/deleteProcessInspection")
    Result<?> deleteProcessInspection(QueryDto dto);


}
