package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.questionBank.service;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.questionBank.dto.STRecordMainDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.Map;

@Path("/questionBank")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface IQuestionBankService {

    /**
     * 开始刷题
     *
     * @return
     */
    @POST
    @Path("/start")
    Result<?> start(@RequestBody Map<String, Integer> typeCountMap);

    /**
     * 根据刷题记录表id查询刷题记录明细
     *
     * @return
     */
    @POST
    @Path("/getChildListByMainId/{mainId}")
    Result<?> getChildListByMainId(@PathParam(value = "mainId") String mainId);

    /**
     * 根据题库id查询题库明细id
     *
     * @return
     */
    @POST
    @Path("/getTKMXByTkId/{tkId}")
    Result<?> getTKMXByTkId(@PathParam(value = "tkId") String tkId);

    /**
     * 完成刷题
     *
     * @return
     */
    @POST
    @Path("/complete")
    Result<?> complete(@RequestBody STRecordMainDto stRecordMainDto);

    /**
     * 根据刷题记录表id封装刷题记录主子结构数据 ----回显
     *
     * @return
     */
    @POST
    @Path("/encapsulationData/{mainId}")
    Result<?> encapsulationData(@PathParam(value = "mainId") String mainId);

}
