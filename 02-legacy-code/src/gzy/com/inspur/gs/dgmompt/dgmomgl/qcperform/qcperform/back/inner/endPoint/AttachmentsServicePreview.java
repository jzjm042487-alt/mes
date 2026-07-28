package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.endPoint;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

/**
 * @author guozy
 * @date 2023年10月27日 23:39
 */
@Path("/preview")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface AttachmentsServicePreview {

    @GET
    @Path("/file/{attachId}")
    Response viewFileByAttachId(@PathParam("attachId") String attachId) throws Exception;
}
