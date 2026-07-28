package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.service;

import com.inspur.edp.wf.runtime.api.payload.StartProcessPayload;
import com.inspur.edp.wf.runtime.entity.ExecutionResponse;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.dto.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.query.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.vo.MeasuringToolCheckVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import io.swagger.annotations.ApiOperation;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.Multipart;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * 工具工装
 *
 * @Author sym
 * @name ToolsAndFixturesService
 * @title null.java
 * @Date 2024:08:02 09:22:27
 **/
@Path("/toolsAndFixturesService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ToolsAndFixturesService {

    /**
     * 接收sap基础数据
     *
     * @return
     */
    @ApiOperation(value = "接收sap基础数据")
    @POST
    @Path("/receiveSapBaseDatas")
    Result<?> receiveSapBaseDatas(@RequestBody List<ReceiveSapBaseData> list);

    /**
     * 查询分类
     *
     * @return
     */
    @ApiOperation(value = "查询分类")
    @POST
    @Path("/queryType")
    Result<?> queryType(@RequestBody KCDataQuery kcDataQuery);

    /**
     * 查询基础信息
     *
     * @return
     */
    @POST
    @Path("/queryBasicInformation")
    Result<?> queryBasicInformation(@RequestBody BasicInformationQuery basicInformationQuery);

    /**
     * 保存入库信息
     *
     * @return
     */
    @POST
    @Path("/saveRKData")
    Result<?> saveRKData(@RequestBody BasicInformationDto basicInformationDto);

    /**
     * 查询库存列表数据
     *
     * @return
     */
    @POST
    @Path("/getKCDataList")
    Result<?> getKCDataList(@RequestBody KCDataQuery kcDataQuery);

    /**
     * 查询入库记录
     *
     * @return
     */
    @GET
    @Path("/getRKRecords/{toolId}")
    Result<?> getRKRecords(@PathParam(value = "toolId") String toolId);

    /**
     * 查询出库记录
     *
     * @return
     */
    @GET
    @Path("/getCKRecords/{toolId}")
    Result<?> getCKRecords(@PathParam(value = "toolId") String toolId);


    /**
     * 保存出库信息
     *
     * @return
     */
    @POST
    @Path("/saveCKData")
    Result<?> saveCKData(@RequestBody BasicInformationDto basicInformationDto);

    /**
     * 查询货位库区信息
     *
     * @return
     */
    @GET
    @Path("/getHwAndKqInfo/{ckId}")
    Result<?> getHwAndKqInfo(@PathParam(value = "ckId") String ckId);

    /**
     * 更换----根据工具ID，查询库区货位
     *
     * @return
     */
    @GET
    @Path("/getKCKQHWInfo/{toolId}/{kqId}")
    Result<?> getKCKQHWInfo(@PathParam(value = "toolId") String toolId, @PathParam(value = "kqId") String kqId);

    /**
     * 获取编码
     *
     * @return
     */
    @POST
    @Path("/getCodeNumber")
    Result<?> getCodeNumber(@RequestBody GetCodeNumberQuery getCodeNumberQuery);

    /**
     * 保存待出库信息----app申领
     *
     * @return
     */
    @POST
    @Path("/saveDCKDataApp")
    Result<?> saveDCKDataApp(@RequestBody BasicInformationDto basicInformationDto);

    /**
     * 查询申领列表
     *
     * @return
     */
    @POST
    @Path("/getApplicationList")
    Result<?> getApplicationList(@RequestBody ApplicationQuery applicationQuery);

    /**
     * 删除申领数据
     *
     * @return
     */
    @POST
    @Path("/deleteApplicationData")
    Result<?> deleteApplicationData(List<String> childIds);

    /**
     * 工具发放
     *
     * @return
     */
    @POST
    @Path("/toolDistribution")
    Result<?> toolDistribution(@RequestBody List<ToolDistributionDto> toolDistributionDtoList);

    /**
     * 借用还回列表
     *
     * @return
     */
    @POST
    @Path("/getJYHHList")
    Result<?> getJYHHList(@RequestBody ApplicationQuery applicationQuery);

    /**
     * 更换
     *
     * @return
     */
/*    @POST
    @Path("/replace")
    Result<?> replace(@RequestBody List<ReplaceDto> replaceDtoList);*/

    /**
     * 还回
     *
     * @return
     */
/*    @POST
    @Path("/toBack")
    Result<?> toBack(@RequestBody List<ReplaceDto> replaceDtoList);*/

    /**
     * 报废
     *
     * @param baoFeiDto
     * @return
     */
    @POST
    @Path("/baoFei")
    Result<?> baoFei(@RequestBody BaoFeiDto baoFeiDto);

    /**
     * 新增工具工装基础数据
     *
     * @param toolBaseDataDto
     * @return
     */
    @POST
    @Path("/addToolBaseData")
    Result<?> addToolBaseData(@RequestBody ToolBaseDataDto toolBaseDataDto);

    /**
     * 借用还回列表审核是否通过
     *
     * @param passOrNotPassDtos
     * @return
     */
    @POST
    @Path("/examinePassOrNotPass")
    Result<?> examinePassOrNotPass(@RequestBody List<PassOrNotPassDto> passOrNotPassDtos);

    /**
     * 工具工装待处理列表审核是否通过
     *
     * @param passOrNotPassDtos
     * @return
     */
    @POST
    @Path("/examinePassOrNotPassNew")
    Result<?> examinePassOrNotPassNew(@RequestBody List<PassOrNotPassDto> passOrNotPassDtos);

    /**
     * 查询班组根据userid
     *
     * @param userId
     * @return
     */
    @GET
    @Path("/getTeamGroup/{userId}")
    Result<?> getTeamGroup(@PathParam(value = "userId") String userId);

    /**
     * 审批流-----开始提交审批   bizDefKey：必传  dataId：必传
     *
     * @param startProcessPayload
     * @return
     */
    @POST
    @Path("/startProcess")
    ExecutionResponse startProcess(@RequestBody StartProcessPayload startProcessPayload);

    /**
     * 审批流-----取消提交审批
     *
     * @param procInstId
     * @return
     */
    @GET
    @Path("/cancelSubmit/{procInstId}")
    Result<?> cancelSubmit(@PathParam(value = "procInstId") String procInstId);

    /**
     * 保存带统一编号工具入库信息  103,104,106新需求逻辑
     *
     * @return
     */
    @POST
    @Path("/saveRKDataWithUniqueNumber")
    Result<?> saveRKDataWithUniqueNumber(@RequestBody BasicInformationDto basicInformationDto);

    /**
     * 保存带统一编号工具出库信息  103,104,106新需求逻辑 （存在统一编号库存明细）
     *
     * @return
     */
    @POST
    @Path("/saveCKDataWithUniqueNumber")
    Result<?> saveCKDataWithUniqueNumber(@RequestBody BasicInformationDto basicInformationDto);

    /**
     * 根据库存id查询库存明细 ---- 参数为库存id （存在统一编号库存明细）
     *
     * @param kcID
     * @return
     */
    @GET
    @Path("/getKCMXByKcId/{kcID}")
    Result<?> getKCMXByKcId(@PathParam(value = "kcID") String kcID);

    /**
     * 根据出入库明细id查询库存明细 ---- 参数为出入库明细id （存在统一编号库存明细）
     *
     * @param crkMxID
     * @return
     */
    @GET
    @Path("/getKCMXYFFByKcId/{crkMxID}")
    Result<?> getKCMXYFFByKcId(@PathParam(value = "crkMxID") String crkMxID);


    /**
     * 工具发放   103,104,106新需求逻辑 （存在统一编号库存明细）
     *
     * @return
     */
    @POST
    @Path("/toolDistributionNew")
    Result<?> toolDistributionNew(@RequestBody List<ToolDistributionDto> toolDistributionDtoList);

    /**
     * 审核是否通过  103,106新需求逻辑 （存在统一编号库存明细）
     *
     * @param passOrNotPassDtos
     * @return
     */
    @POST
    @Path("/examinePassOrNotPassLastest")
    Result<?> examinePassOrNotPassLastest(@RequestBody List<PassOrNotPassNewDto> passOrNotPassDtos);

    /**
     * 工具工装出入库页面导入库存
     *
     * @param attachment
     * @return
     */
    @POST
    @Path("/importInventory")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    Result<?> importInventory(@Multipart("files") Attachment attachment);


    /**
     * 库存报表更换货位   106,103
     *
     * @param ChangeLocationDto
     * @return
     */
    @POST
    @Path("/changeLocation")
    Result<?> changeLocation(@RequestBody List<ChangeLocationDto> ChangeLocationDto);


    /**
     * 106保存申领数据pc端
     *
     * @return
     */
    @POST
    @Path("/saveSLData")
    Result<?> saveSLData(@RequestBody BasicInformationDto basicInformationDto);

    /**
     * 106续借
     *
     * @return
     */
    @POST
    @Path("/renew")
    Result<?> renew(@RequestBody RenewDto renewDto);

    /**
     * 106申领确认App端
     *
     * @return
     */
    @POST
    @Path("/claimConfirmation")
    Result<?> claimConfirmation(@RequestBody List<ToolDistributionDto> toolDistributionDtoList);

    /**
     * 104库管修改库存
     *
     * @return
     */
    @POST
    @Path("/updateInventory")
    Result<?> updateInventory(@RequestBody List<ToolDistributionDto> list);

    /**
     * 104修改备注
     *
     * @return
     */
    @POST
    @Path("/updateNotes")
    Result<?> updateNotes(@RequestBody UpdateNotesDto dto);

    /**
     * 设置库存预警值
     *
     * @return
     */
    @POST
    @Path("/setInventoryAlert")
    Result<?> setInventoryAlert(@RequestBody InventoryAlertDto dto);

    /**
     * 发送超期消息给申请人和经手人-----智云东方
     *
     * @return
     */
    @POST
    @Path("/sendOverdueMsgToZYDF")
    Result<?> sendOverdueMsgToZYDF();


    //===================================106量具鉴定管理=================================================

    /**
     * 查询量具检定列表
     *
     * @return
     */
    @POST
    @Path("/selectMeasuringToolCheckList")
    Result<?> selectMeasuringToolCheckList(@RequestBody MeasuringToolQuery query);


    /**
     * 修改量具检定
     *
     * @return
     */
    @POST
    @Path("/modifyMeasuringToolCheck")
    Result<?> modifyMeasuringToolCheck(@RequestBody MeasuringToolCheckVo vo);

    //===================================106与数字孪生对接接口=================================================

    /**
     * 查询数字孪生常用工具轮播图展示数据
     *
     * @return
     */
    @POST
    @Path("/queryCommonTools")
    Result<?> queryCommonTools();

    //===================================106与数字孪生对接接口=================================================
}
