package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyMemberDevelopment.service;

import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.Result;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.baseUtil.PageDto;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyMemberDevelopment.dto.PartyMemberDevelopment;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

@Api(tags = "党员发展")
//@Path("/api/dgmompt/dgmomgl/v1.0/partyMemberDevelopment")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface PartyMemberDevelopmentService {
    /**
     * 新增党员发展数据
     *
     * @param partyMemberDevelopment
     * @return
     */
    @POST
    @Path("/addPartyMemberDevelopment")
    public Result<?> addPartyMemberDevelopment(@RequestBody PartyMemberDevelopment partyMemberDevelopment);
    /**
     * 删除党员发展数据
     *
     * @param dto
     * @return
     */
    @POST
    @Path("/deletePartyMemberDevelopment")
    public Result<?> deletePartyMemberDevelopment(@RequestBody PageDto dto);
    /**
     * 修改党员发展数据
     *
     * @param partyMemberDevelopment
     * @return
     */
    @POST
    @Path("/updatePartyMemberDevelopment/{status}")
    public Result<?> updatePartyMemberDevelopment(@RequestBody PartyMemberDevelopment partyMemberDevelopment, @PathParam("status") String status);

    /**
     * 获取党员发展数据
     *
     * @param dto
     * @return
     */
    @POST
    @Path("/getPartyMemberDevelopment/{status}")
    public Result<?> getPartyMemberDevelopment(@RequestBody PageDto dto, @PathParam("status") String status);
}
