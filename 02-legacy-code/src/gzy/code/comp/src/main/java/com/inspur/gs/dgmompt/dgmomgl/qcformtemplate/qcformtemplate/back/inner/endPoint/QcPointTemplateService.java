package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.endPoint;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.qcPointTemplate.QcPointTemplate;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

/**
 * @author guozy
 * @date 2023年10月04日 10:31
 */
@Path("/qcPointTemplate")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface QcPointTemplateService {

    @GET
    @Path("/{id}")
    QcPointTemplate queryQcPointTemplate(@PathParam("id") String id);


    @POST
    @Path("/upsertQcPointTempldate")
    void upsertQcPointTemplate(@RequestBody QcPointTemplate qcPointTemplate);

}
