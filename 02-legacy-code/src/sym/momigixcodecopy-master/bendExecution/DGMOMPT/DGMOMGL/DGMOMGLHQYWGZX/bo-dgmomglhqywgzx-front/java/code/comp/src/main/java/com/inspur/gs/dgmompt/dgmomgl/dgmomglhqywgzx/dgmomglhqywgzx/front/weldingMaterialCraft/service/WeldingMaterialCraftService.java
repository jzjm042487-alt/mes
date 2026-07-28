package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialCraft.service;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.TeamInfoVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialCraft.dto.WeldingProcessParam;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialCraft.query.WeldingProcessParamQuery;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * @Title: weldingMaterialCraftService.java
 * @Description: 焊材工艺表
 * @author: sym
 * @date: 2026/2/24 17:06
 */
@Path("/weldingMaterialCraftService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface WeldingMaterialCraftService {

    /**
     * 新增焊接工艺参数
     *
     * @param list 焊接工艺参数对象
     * @return 操作结果
     */
    @POST
    @Path("/add")
    Result<?> addOrUpdate(@RequestBody List<WeldingProcessParam> list);

    /**
     * 根据ID查询焊接工艺参数详情
     *
     * @param query 包含ID的查询参数
     * @return 焊接工艺参数详情
     */
    @POST
    @Path("/getById")
    Result<?> getById(@RequestBody WeldingProcessParamQuery query);

    /**
     * 查询焊接工艺参数列表（全字段查询）
     *
     * @param query 全字段查询参数
     * @return 焊接工艺参数列表
     */
    @POST
    @Path("/getList")
    Result<?> getList(@RequestBody WeldingProcessParamQuery query);


    /**
     * 批量删除焊接工艺参数
     *
     * @param ids 批量删除参数（ID集合）
     * @return 操作结果
     */
    @POST
    @Path("/batchDelete")
    Result<?> batchDelete(@RequestBody List<String> ids);

    /**
     * 批量提交审批
     *
     * @param ids 未提交数据ids
     * @return 操作结果
     */
    @POST
    @Path("/batchSubmit")
    Result<?> batchSubmit(@RequestBody List<String> ids);

    /**
     * 批量取消审批
     *
     * @param procInstIds 已提交的流程实例ids
     * @return 操作结果
     */
    @POST
    @Path("/batchCancel")
    Result<?> batchCancel(@RequestBody List<String> procInstIds);

    /**
     * 判断是否有权限  删除
     *
     * @param teamInfoVo 班组
     * @return 操作结果
     */
    @POST
    @Path("/isPermission")
    Result<?> isPermission(@RequestBody TeamInfoVo teamInfoVo);


}
