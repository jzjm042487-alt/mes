package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyBuildArchiving.service;

import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.Result;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyBuildArchiving.dto.PartyBuildArchivingDto;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyBuildArchiving.dto.QueryDto;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partybuildarchiving_frm.dto.PartBuildArchiving;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Api(tags = "党建归档服务")
//@Path("/api/dgmompt/dgmomgl/v1.0/partyBuildArchiving")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface PartBuildArchivingService {
    /**
     * 新增党建归档数据
     *
     * @param partBuildArchiving
     * @return
     */
    @POST
    @Path("/addPartBuildArchiving")
    public Result<?> addPartBuildArchiving(@RequestBody PartBuildArchiving partBuildArchiving);

    /**
     * 同步党建基础数据
     *
     * @param dto
     * @return
     */
    @POST
    @Path("/syncPartBuildArchiving")
    public Result<?> syncPartBuildArchiving(@RequestBody PartyBuildArchivingDto dto);

    /**
     * 删除党建归档数据
     */
    @POST
    @Path("/deletePartBuildArchiving")
    public Result<?> deletePartBuildArchiving(@RequestBody PartyBuildArchivingDto dto);

    /**
     * 查询党建归档数据
     */
    @POST
    @Path("/queryPartBuildArchiving")
    public Result<?> queryPartBuildArchiving(@RequestBody QueryDto queryDto);

}
