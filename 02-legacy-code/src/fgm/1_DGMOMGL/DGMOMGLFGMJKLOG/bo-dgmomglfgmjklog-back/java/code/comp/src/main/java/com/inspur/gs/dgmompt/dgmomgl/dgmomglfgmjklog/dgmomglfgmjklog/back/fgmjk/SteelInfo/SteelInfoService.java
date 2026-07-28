package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.SteelInfo;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.AjaxResult;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("/steelInfo")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface SteelInfoService {


    /**
     * 获取原材料使用管理
     */

    @POST
    @Path("/getSteelInfo")
    AjaxResult getSteelInfo(@RequestBody QuerySteelDto dto);


    /**
     * 获取原材料使用明细
     */
    @POST
    @Path("/getSteelInfoDetails")
    AjaxResult getSteelInfoDetails(@RequestBody QuerySteelDetailDto dto);

    /**
     * 原材料占用/释放
     */
    @POST
    @Path("/StockUing")
    AjaxResult StockUing(@RequestBody UpSteelNumDto dto);

    /**
     * 原材料添加备注
     */
    @POST
    @Path("/addSteelMemo")
    AjaxResult addSteelMemo(@RequestBody SteelMemoDto dto);

    /**
     * 获取分组的列表
     */
    @POST
    @Path("/getSpeGroup")
    AjaxResult getSpeGroup();

    /**
     * 获取钢板原材料，然后进行占用/释放
     */
    @POST
    @Path("/findSteelAndUpdate")
    AjaxResult findSteelAndUpdate(@RequestBody QuerySteelAndUpDto dto);


}
