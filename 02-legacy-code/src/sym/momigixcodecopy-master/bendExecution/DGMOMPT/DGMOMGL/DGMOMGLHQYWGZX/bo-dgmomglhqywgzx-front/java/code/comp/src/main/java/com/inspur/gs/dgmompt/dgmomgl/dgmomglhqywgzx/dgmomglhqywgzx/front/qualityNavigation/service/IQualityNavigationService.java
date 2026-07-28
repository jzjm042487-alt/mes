package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.service;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.entity.FirstFloorQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.query.SummaryQualityDataQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.vo.GetMaterialVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.vo.PlaceOnFileVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.vo.QualityGuaranteeVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.vo.SummaryQualityDataFormNameVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * @Author sym
 * @name IQualityNavigationService
 * @title null.java
 * @Date 2024:10:16 09:09:40
 **/
@Path("/qualityNavigation")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface IQualityNavigationService {

    /**
     * 第一层根据工号部件号查询列表
     *
     * @return
     */
    @POST
    @Path("/getListByGHAndPartNumberOne")
    Result<?> getListByGHAndPartNumberOne(@RequestBody FirstFloorQuery firstFloorQuery);

    /**
     * 第二层根据工号部件号查询列表 102
     *
     * @return
     */
    @POST
    @Path("/getListByGHAndPartNumberTwo")
    Result<?> getListByGHAndPartNumberTwo(@RequestBody FirstFloorQuery firstFloorQuery);

    /**
     * 第三层根据工号部件号查询列表 102
     *
     * @return
     */
    @POST
    @Path("/getListByGHAndPartNumberThree")
    Result<?> getListByGHAndPartNumberThree(@RequestBody FirstFloorQuery firstFloorQuery);

    /**
     * 归档 101和102
     *
     * @return
     */
    @POST
    @Path("/placeOnFile")
    Result<?> placeOnFile(@RequestBody PlaceOnFileVo placeOnFileVo);

    /**
     * 根据表单名称查询表单url
     *
     * @return
     */
    @GET
    @Path("/getQcFormUrl/{qcName}/{cjId}")
    Result<?> getQcFormUrl(@PathParam(value = "qcName") String qcName, @PathParam(value = "cjId") String cjId);

    //===========================101质量导航===================================================

    /**
     * 第一层根据工号部件号查询列表 101
     *
     * @return
     */
    @POST
    @Path("/getListByGHAndPartNumberOne101")
    Result<?> getListByGHAndPartNumberOne101(@RequestBody FirstFloorQuery firstFloorQuery);

    /**
     * 第二层根据工号部件号查询列表
     *
     * @return
     */
    @POST
    @Path("/getListByGHAndPartNumberTwo101")
    Result<?> getListByGHAndPartNumberTwo101(@RequestBody FirstFloorQuery firstFloorQuery);

    /**
     * 第三层根据工号部件号查询列表
     *
     * @return
     */
    @POST
    @Path("/getListByGHAndPartNumberThree101")
    Result<?> getListByGHAndPartNumberThree101(@RequestBody FirstFloorQuery firstFloorQuery);
    //=======================================质量保证书=================================================

    /**
     * 保存质量保证书102
     *
     * @return
     */
    @POST
    @Path("/saveZLBZS102")
    Result<?> saveZLBZS102(@RequestBody List<QualityGuaranteeVo> list);

    /**
     * 查询质量保证书102
     *
     * @return
     */
    @POST
    @Path("/getZLBZS102")
    Result<?> getZLBZS102(@RequestBody QualityGuaranteeVo vo);

    //=======================================103质量导航=================================================

    /**
     * 质量保证书查询母材和焊材 103
     *
     * @return
     */
    @POST
    @Path("/getMCAndHC103")
    Result<?> getMCAndHC103(@RequestBody GetMaterialVo vo);


    /**
     * 第一层根据工号部件号查询列表
     *
     * @return
     */
    @POST
    @Path("/getListByGHAndPartNumberOne103")
    Result<?> getListByGHAndPartNumberOne103(@RequestBody FirstFloorQuery firstFloorQuery);

    /**
     * 第二层根据工号部件号查询列表
     *
     * @return
     */
    @POST
    @Path("/getListByGHAndPartNumberTwo103")
    Result<?> getListByGHAndPartNumberTwo103(@RequestBody FirstFloorQuery firstFloorQuery);

    /**
     * 第三层根据工号部件号查询列表
     *
     * @return
     */
    @POST
    @Path("/getListByGHAndPartNumberThree103")
    Result<?> getListByGHAndPartNumberThree103(@RequestBody FirstFloorQuery firstFloorQuery);

    /**
     * 归档 103
     *
     * @return
     */
    @POST
    @Path("/placeOnFile103")
    Result<?> placeOnFile103(@RequestBody PlaceOnFileVo placeOnFileVo);


    /**
     * 质量保证书查询材质 103
     *
     * @return
     */
    @POST
    @Path("/getMaterial103")
    Result<?> getMaterial103(@RequestBody PlaceOnFileVo placeOnFileVo);

    /**
     * 光谱分析103
     *
     * @return
     */
    @POST
    @Path("/getGPFXBG103")
    Result<?> getGPFXBG103(@RequestBody QualityGuaranteeVo vo);
    //=======================================104质量导航=================================================

    /**
     * 第一层根据工号部件号查询列表
     *
     * @return
     */
    @POST
    @Path("/getListByGHAndPartNumberOne104")
    Result<?> getListByGHAndPartNumberOne104(@RequestBody FirstFloorQuery firstFloorQuery);

    /**
     * 第二层根据工号部件号查询列表
     *
     * @return
     */
    @POST
    @Path("/getListByGHAndPartNumberTwo104")
    Result<?> getListByGHAndPartNumberTwo104(@RequestBody FirstFloorQuery firstFloorQuery);

    /**
     * 第三层根据工号部件号查询列表
     *
     * @return
     */
    @POST
    @Path("/getListByGHAndPartNumberThree104")
    Result<?> getListByGHAndPartNumberThree104(@RequestBody FirstFloorQuery firstFloorQuery);


    //=======================================106质量导航=================================================

    /**
     * 第一层根据工号部件号查询列表
     *
     * @return
     */
    @POST
    @Path("/getListByGHAndPartNumberOne106")
    Result<?> getListByGHAndPartNumberOne106(@RequestBody FirstFloorQuery firstFloorQuery);

    /**
     * 第二层根据工号部件号查询列表
     *
     * @return
     */
    @POST
    @Path("/getListByGHAndPartNumberTwo106")
    Result<?> getListByGHAndPartNumberTwo106(@RequestBody FirstFloorQuery firstFloorQuery);

    /**
     * 第三层根据工号部件号查询列表
     *
     * @return
     */
    @POST
    @Path("/getListByGHAndPartNumberThree106")
    Result<?> getListByGHAndPartNumberThree106(@RequestBody FirstFloorQuery firstFloorQuery);

    /**
     * 归档 106  ,  104共用
     *
     * @return
     */
    @POST
    @Path("/placeOnFile106")
    Result<?> placeOnFile106(@RequestBody PlaceOnFileVo placeOnFileVo);

    //=======================================================106质量资料汇总=====================================================================

    /**
     * 106质量资料汇总
     *
     * @return
     */
    @POST
    @Path("/summaryQualityData106")
    Result<?> summaryQualityData106(@RequestBody SummaryQualityDataQuery query);

    /**
     * 106质量资料汇总-----根据主表生产管理id查询明细
     *
     * @return
     */
    @GET
    @Path("/summaryQualityDataDetail106/{orderId}")
    Result<?> summaryQualityDataDetail106(@PathParam(value = "orderId") String orderId);

    /**
     * 106质量资料汇总-----根据质量材料主表ID查询所有附件信息
     *
     * @return
     */
    @GET
    @Path("/getFileInfo/{mainId}")
    Result<?> getFileInfo(@PathParam(value = "mainId") String mainId);

    /**
     * 新增编辑106质量资料汇总
     *
     * @return
     */
    @POST
    @Path("/saveSummaryQualityData106")
    Result<?> saveSummaryQualityData106(@RequestBody SummaryQualityDataFormNameVo dataFormNameVo);

    //=======================================================201质量资料汇总=====================================================================

    /**
     * 201----第一层根据工号部件号查询列表
     *
     * @return
     */
    @POST
    @Path("/getListByGHAndPartNumberOne201")
    Result<?> getListByGHAndPartNumberOne201(@RequestBody FirstFloorQuery firstFloorQuery);

    /**
     * 201----第二层根据工号部件号查询列表
     *
     * @return
     */
    @POST
    @Path("/getListByGHAndPartNumberTwo201")
    Result<?> getListByGHAndPartNumberTwo201(@RequestBody FirstFloorQuery firstFloorQuery);

    /**
     * 201----第三层根据工号部件号查询列表
     *
     * @return
     */
    @POST
    @Path("/getListByGHAndPartNumberThree201")
    Result<?> getListByGHAndPartNumberThree201(@RequestBody FirstFloorQuery firstFloorQuery);


}
