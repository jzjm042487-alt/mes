package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.endPoint;

import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.Multipart;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

/**
 * @author guozy
 * @date 2023年10月27日 23:39
 */
@Path("/mom")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface AttachmentsService {

    @GET
    @Path("/file/{attachId}")
    Response viewFileByAttachId(@PathParam("attachId") String attachId) throws Exception;

    @POST
    @Path("/file/upload")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    String uploadFile(@Multipart("files") Attachment fileDrawing) throws Exception;

    @DELETE
    @Path("/file/{attachId}")
    Boolean deleteFileByAttachId(@PathParam("attachId") String attachId);

}
