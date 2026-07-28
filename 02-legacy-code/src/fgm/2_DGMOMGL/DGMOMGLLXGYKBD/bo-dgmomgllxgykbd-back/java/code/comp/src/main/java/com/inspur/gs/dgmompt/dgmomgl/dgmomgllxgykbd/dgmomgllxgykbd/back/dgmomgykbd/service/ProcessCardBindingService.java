package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.dgmomgykbd.service;


import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.dgmomgykbd.entity.ProcessCardBinding;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.dgmomgykbd.vo.QueryBindingVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.List;

public interface ProcessCardBindingService {

    /**
     * 查询管屏零件列表
     * @param processCardBinding
     * @return
     */
    @POST
    @Path("/queryComponentList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryComponentList(@RequestBody ProcessCardBinding processCardBinding);

    /**
     * 新增或修改工艺卡绑定文件号
     * @param bindingList
     * @param bindingList
     * @return
     */
    @POST
    @Path("/addProcessCardBinding")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addProcessCardBinding(@RequestBody List<ProcessCardBinding> bindingList);

    /**
     * 查询绑定主列表
     * @param queryBindingVo
     * @return
     */
    @POST
    @Path("/queryBindingSumList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryBindingSumList(@RequestBody QueryBindingVo queryBindingVo);

    /**
     * 根据所属部件id查询绑定详情
     * @param queryBindingVo
     * @return
     */
    @POST
    @Path("/queryBindingList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryBindingList(@RequestBody QueryBindingVo queryBindingVo);

    /**
     * 删除工艺卡绑定
     * @param queryBindingVo
     * @return
     */
    @POST
    @Path("/deleteProcessCardBinding")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject deleteProcessCardBinding(@RequestBody QueryBindingVo queryBindingVo);

    /**
     * 同步部件版本
     * @param processCardBinding
     * @return
     */
    @POST
    @Path("/syncSsbjbb")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject syncSsbjbb(@RequestBody ProcessCardBinding processCardBinding);
}
