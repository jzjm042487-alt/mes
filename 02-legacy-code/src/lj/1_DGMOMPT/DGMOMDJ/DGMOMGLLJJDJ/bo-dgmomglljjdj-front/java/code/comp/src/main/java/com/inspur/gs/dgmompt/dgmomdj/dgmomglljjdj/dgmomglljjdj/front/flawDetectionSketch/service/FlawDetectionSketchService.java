package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.flawDetectionSketch.service;

import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.Result;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.flawDetectionSketch.dto.FlawDetectionSketch;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.flawDetectionSketch.dto.FlawDetectionSketchDto;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Api(tags = "探伤简图")
//@Path("/api/dgmompt/dgmomgl/v1.0/flawDetectionSketch")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface FlawDetectionSketchService {
    /**
     * 新增或修改探伤简图数据
     *
     * @param flawDetectionSketch
     * @return
     */
    @POST
    @Path("/addOrUpDateFlawDetectionSketch")
    public Result<?> addOrUpDateFlawDetectionSketch(@RequestBody FlawDetectionSketch flawDetectionSketch);

    /**
     * 删除探伤简图数据
     *
     * @param dto
     * @return
     */
    @POST
    @Path("/deleteFlawDetectionSketch")
    public Result<?> deleteFlawDetectionSketch(@RequestBody FlawDetectionSketchDto dto);
    /**
     * 查询探伤简图数据
     *
     * @param dto
     * @return
     */
    @POST
    @Path("/queryFlawDetectionSketch")
    public Result<?> queryFlawDetectionSketch(@RequestBody FlawDetectionSketchDto dto);
}
