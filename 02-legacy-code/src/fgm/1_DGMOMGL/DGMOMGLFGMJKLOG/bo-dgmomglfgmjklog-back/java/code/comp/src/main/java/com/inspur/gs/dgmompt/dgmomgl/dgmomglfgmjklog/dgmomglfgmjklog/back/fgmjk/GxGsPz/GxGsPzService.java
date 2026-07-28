package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.GxGsPz;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.AjaxResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;


@Path("/GxGsPz")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface GxGsPzService {


    /**
     * 工序工时配置查看
     */

    @POST
    @Path("/queryGxGsPzList/{startpage}/{limitlength}")
    AjaxResult queryGxGsPzList(@RequestBody GxGsPzBean gxGsPzBean,
                               @PathParam("limitlength") Integer limitlength,
                               @PathParam("startpage") Integer startpage);


    /**
     * 工序工时配置
     * 新增/修改
     */

    @POST
    @Path("/updateGxGsPzInfo")
    AjaxResult updateGxGsPzInfo(@RequestBody GxGsPzBean gxGsPzBean);


    /**
     * 工序工时配置
     * 删除
     */
    @POST
    @Path("/deleteGxGsPzInfo")
    AjaxResult deleteGxGsPzInfo(@RequestBody GxGsPzBean gxGsPzBean);


    /**
     * 工序工时配置明细查看
     */
    @POST
    @Path("/queryGxGsPzMxList")
    AjaxResult queryGxGsPzMxList(@RequestBody GxGsPzBean gxGsPzBean);


    /**
     * 工序工时配置明细
     * 新增/修改
     */
    @POST
    @Path("/updateGxGsPzMxInfo")
    AjaxResult updateGxGsPzMxInfo(@RequestBody GxGsPzMxBean gxGsPzMxBean);


    /**
     * 工序工时配置明细
     * 删除
     */

    @POST
    @Path("/deleteGxGsPzMxInfo")
    AjaxResult deleteGxGsPzMxInfo(@RequestBody GxGsPzMxBean gxGsPzMxBean);


    /**
     * 根据派工单ID，查询对应的工时信息
     */
    @POST
    @Path("/findGsInfoByDispatchorder")
    AjaxResult findGsInfoByDispatchorder(@RequestBody GxGsPzMxBean gxGsPzMxBean);




}
