package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.endPoint;

import com.inspur.edp.svc.document.storage.entity.GspDocContent;
import com.inspur.edp.svc.document.storage.entity.GspDocMetadata;
import com.inspur.edp.svc.document.storage.proxy.DocStorageProxyService;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.utils.FilesUtils;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.ContentDisposition;
import org.jetbrains.annotations.NotNull;

import javax.ws.rs.core.Response;
import java.net.URLEncoder;
import java.util.UUID;

/**
 * @author guozy
 * @title: AttachmentsServiceImpl
 * @projectName code
 * @Description TODO
 * @date 2024年09月13日 12:14
 */
public class AttachmentsServiceImplPreview implements AttachmentsServicePreview {
    private DocStorageProxyService docStorageService = SpringBeanUtils.getBean(DocStorageProxyService.class);
    private String rootId = "mom-attachments";

    @Override
    public Response viewFileByAttachId(String attachId) throws Exception {
        GspDocContent docContent = docStorageService.getDocContent(attachId, rootId);
        if (docContent == null || docContent.getFileContent() == null || StringUtils.isBlank(docContent.getFileName())) {
            throw new RuntimeException("未找到文件!");
        }
        Response.ResponseBuilder responseBuilder = Response.ok(docContent.getFileContent());
        String fileName = docContent.getFileName();
        responseBuilder.header("Content-Type", FilesUtils.headerByExtension(FilenameUtils.getExtension(fileName)));
        responseBuilder.header("Content-Disposition","inline; filename*=UTF-8''" + URLEncoder.encode(fileName, "UTF-8"));
        return responseBuilder.build();
    }


    @NotNull
    private GspDocMetadata getGspDocMetadata(Attachment fileDrawing) {
        GspDocMetadata gspDocMetadata = new GspDocMetadata(rootId);
        ContentDisposition contentDisposition = fileDrawing.getContentDisposition();
        String filename = contentDisposition.getFilename();
        String uuId = UUID.randomUUID().toString();
        String realFileName = uuId.replaceAll("-", "") + "_" + filename;
        gspDocMetadata.setFileName(realFileName);
        return gspDocMetadata;
    }

}
