package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.Result;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.Multipart;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

/**
 * @author guozy
 * @date 2023年11月13日 19:24
 */
@Path("/drawing")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface PartDrawingFileService {

    @POST
    @Path("/upload")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    Result upload(@Multipart("files") Attachment fileDrawing, @FormParam("partDrawingNumber") String partDrawingNumber,@FormParam("componentDrawingNumber") String componentDrawingNumber);
}
