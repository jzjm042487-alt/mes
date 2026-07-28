package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.PartChangeInfo.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.PartChangeInfo.service.impl.PartChangeInfoServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.PartChangeInfo.vo.PartChangeInfoVo;
import org.apache.cxf.jaxrs.ext.multipart.MultipartBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;

public interface PartChangeInfoService {
    /**
     * 数据导入
     * @param
     * @return
     */
    @POST
    @Path("/dataImport")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject dataImport(MultipartBody file, @QueryParam(value = "momPlanMonth") String momPlanMonth);

    /**
     * 查询数据列表
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryDataList")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject queryDataList(@RequestBody PartChangeInfoVo queryVo);
}
