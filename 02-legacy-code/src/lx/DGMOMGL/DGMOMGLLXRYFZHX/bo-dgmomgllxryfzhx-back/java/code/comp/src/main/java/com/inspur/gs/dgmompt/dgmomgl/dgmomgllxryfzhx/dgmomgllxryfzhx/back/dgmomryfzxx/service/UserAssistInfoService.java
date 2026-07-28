package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxryfzhx.dgmomgllxryfzhx.back.dgmomryfzxx.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxryfzhx.dgmomgllxryfzhx.back.dgmomryfzxx.entity.UserAssistInfo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxryfzhx.dgmomgllxryfzhx.back.dgmomryfzxx.vo.QueryFactoryVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxryfzhx.dgmomgllxryfzhx.back.dgmomryfzxx.vo.QueryTypeWorkVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxryfzhx.dgmomgllxryfzhx.back.dgmomryfzxx.vo.QueryUserVo;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.Multipart;
import org.apache.cxf.jaxrs.ext.multipart.MultipartBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.io.IOException;
import java.util.List;

public interface UserAssistInfoService {

   /**
     * test
     * @param
     * @return
     */
    @POST
    @Path("/test")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject test();

   /**
    * 查询用户信息
    * @param queryUserVo
    * @return
    */
   @POST
   @Path("/queryUserList")
   @Consumes(MediaType.APPLICATION_JSON)
   @Produces(MediaType.APPLICATION_JSON)
   @ResponseBody
   JSONObject queryUserList(@RequestBody QueryUserVo queryUserVo);

   /**
    * 将用户信息添加到人员辅助信息表
    * @param userAssistInfoList
    * @return
    */
   @POST
   @Path("/addUserAssistInfo")
   @Consumes(MediaType.APPLICATION_JSON)
   @Produces(MediaType.APPLICATION_JSON)
   @ResponseBody
   JSONObject addUserAssistInfo(@RequestBody List<UserAssistInfo> userAssistInfoList);



   /**
    * 查询人员辅助信息
    * @param queryUserVo
    * @return
    */
   @POST
   @Path("/queryUserAssistInfoList")
   @Consumes(MediaType.APPLICATION_JSON)
   @Produces(MediaType.APPLICATION_JSON)
   @ResponseBody
   JSONObject queryUserAssistInfoList(@RequestBody QueryUserVo queryUserVo);

    /**
     * 查询单个人员辅助信息
     * @param param
     * @return
     */
    @POST
    @Path("/queryUserAssistInfo")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryUserAssistInfo(@RequestBody UserAssistInfo param);

    /**
     * 修改人员辅助信息
     * @param userAssistInfo
     * @return
     */
    @POST
    @Path("/updateUserAssistInfo")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateUserAssistInfo(@RequestBody UserAssistInfo userAssistInfo);

    /**
     * 批量修改人员辅助信息
     * @param userAssistInfo
     * @return
     */
    @POST
    @Path("/updateBatchUserAssistInfo")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateBatchUserAssistInfo(@RequestBody UserAssistInfo userAssistInfo);

    /**
     * 查询工厂信息
     * @param queryFactoryVo
     * @return
     */
    @POST
    @Path("/queryFactoryList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryFactoryList(@RequestBody QueryFactoryVo queryFactoryVo);
    /**
     * 查询工种信息
     * @param queryTypeWorkVo
     * @return
     */
    @POST
    @Path("/queryTypeWorkList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryTypeWorkList(@RequestBody QueryTypeWorkVo queryTypeWorkVo);

    /**
     * 删除人员辅助信息
     * @param userAssistInfo
     * @return
     */
    @POST
    @Path("/deleteUserAssistInfo")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject deleteUserAssistInfo(@RequestBody UserAssistInfo userAssistInfo);

    /**
     * 查询仓库信息
     * @return
     */
    @POST
    @Path("/queryWareHouseList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryWareHouseList();

    @POST
    @Path("/uploadSignature")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject uploadSignature(@Multipart("files") Attachment barrelchart);

    @POST
    @Path("/uploadSignatureTest")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject uploadSignatureTest(@Multipart("files") Attachment barrelchart);

    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/uploadSignatureToOther")
    void uploadSignatureToOther(@Multipart("files") Attachment barrelchart, @QueryParam(value = "realFileName") String realFileName);

}
