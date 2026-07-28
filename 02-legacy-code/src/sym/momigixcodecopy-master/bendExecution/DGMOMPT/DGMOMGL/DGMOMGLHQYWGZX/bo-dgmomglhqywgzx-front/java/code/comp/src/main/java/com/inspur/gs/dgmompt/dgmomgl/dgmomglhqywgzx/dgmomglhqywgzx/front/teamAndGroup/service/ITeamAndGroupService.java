package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.teamAndGroup.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.teamAndGroup.entity.IdsEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.teamAndGroup.entity.TeamAndGroupEntity;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

/**
 * 班组小组管理
 * @Author sym
 * @name ITeamAndGroupService
 * @title null.java
 * @Date 2024:04:24 10:39:49
 **/
@Path("/teamAndGroupService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ITeamAndGroupService {

    /**
     * 新增数据
     *
     * @param
     * @return
     */
    @POST
    @Path("/addData")
    JSONObject addData(@RequestBody TeamAndGroupEntity teamAndGroupEntity);

    /**
     * 删除子表用户
     *
     * @param
     * @return
     */
    @POST
    @Path("/deleteUsersByMainId")
    JSONObject deleteUsersByMainId(@RequestBody IdsEntity idsEntity);
}
