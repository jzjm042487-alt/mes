package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.endPoint;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.param.PerformAndPartType;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * @author guozy
 * @date 2023年10月04日 10:31
 */
@Path("/qcFormTemplate")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface QcFormTemplateService {
    @POST
    @Path("/queryQcGroupItem")
    List<QcItemGroup> queryQcGroupItem(@RequestBody(required = false) PerformAndPartType performAndPartType);

    @GET
    @Path("/queryQcFormTempldateById/{id}")
    QcFormTemplate queryQcFormTemplate(@PathParam("id") String id);

    @GET
    @Path("/queryQdtDefaultById/{id}")
    QcDefaultTemplateVo queryQdtDefaultById(@PathParam("id") String id);

    @GET
    @Path("/queryQdtDefaultById/app/{id}")
    QcDefaultGroupTemplateVo queryQdtDefaultByAppId(@PathParam("id") String id);

    @GET
    @Path("/queryQdtDefaultByQcStandardMainId/{qcStandardMainId}")
    QcDefaultTemplateVo queryQdtDefaultByQcStandardMainId(@PathParam("qcStandardMainId") String qcStandardMainId);

    @POST
    @Path("/queryQcDataTemplate")
    List<QcDataTemplateVo> queryQcDataTemplateVo(@RequestBody QcDataTemplateDto qcDataTemplateDto);

    @POST
    @Path("/upsertQcItem")
    void upsertQcItem(@RequestBody List<QcItem> qcItems);

    @POST
    @Path("/upsertQcFormTempldate")
    void upsertQcFormTemplate(@RequestBody QcFormTemplate qcFormTemplate);

    @POST
    @Path("/upsertQcDataTempldate")
    void upsertQcDataTemplate(@RequestBody QcDataTemplate qcDataTemplate);

    @GET
    @Path("/weldModelingConfig104/{partsOrderId}")
    List<WeldModelingConfig104> getWeldModelingConfig104(@PathParam("partsOrderId") String partsOrderId);

    @POST
    @Path("/weldModelingConfig104")
    void saveWeldModelingConfig104(@RequestBody List<WeldModelingConfig104> weldModelingConfig104s);

    @POST
    @Path("/weldProductionMsg")
    void saveWeldProductionMsg(@RequestBody List<WeldProductionMsg> weldProductionMsgs);

}
