package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.attachmentWeld.service;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.attachmentWeld.entity.WeldQcTaskEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.query.ComponentQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.Multipart;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * 附件焊缝
 *
 * @Title: AttachmentWeldService.java
 * @Description:
 * @author: sym
 * @date: 2026/4/22 15:13
 */
@Path("/attachmentWeldService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface AttachmentWeldService {


    /**
     * 查询工号部件号列表-----102,103 根据当前登录人车间权限过滤
     *
     * @param
     * @return
     */
    @POST
    @Path("/queryPart")
    Result<?> queryPart(@RequestBody ComponentQuery query);

    /**
     * 根据部件号查询零件清单
     *
     * @param
     * @return
     */
    @POST
    @Path("/queryComponent")
    Result<?> queryComponent(@RequestBody ComponentQuery query);

    /**
     * 保存焊缝信息
     *
     * @param
     * @return
     */
    @POST
    @Path("/save")
    Result<?> save(@RequestBody List<WeldQcTaskEntity> list);

    /**
     * 根据部件订单id查询详情
     *
     * @param
     * @return
     */
    @POST
    @Path("/queryDetail")
    Result<?> queryDetail(@RequestBody ComponentQuery query);

    /**
     * 批量撤回
     *
     * @param
     * @return
     */
    @POST
    @Path("/batchRevoke")
    Result<?> batchRevoke(@RequestBody List<String> ids);

    /**
     * 推送pdf文件流到数字系统
     * 返回的文件id更新到这批任务的文件id字段
     *
     * @param attachment
     * @param taskIdsJson
     * @return
     */
    @POST
    @Path("/uploadPDFToSZXT")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    Result<?> uploadPDFToSZXT(@Multipart("files") Attachment attachment, @Multipart("taskIds") String taskIdsJson);

    /**
     * 请求委托下发
     *
     * @param
     * @return
     */
    @POST
    @Path("/surfaceEntrustment")
    Result<?> surfaceEntrustment(@RequestBody List<WeldQcTaskEntity> list);


}
