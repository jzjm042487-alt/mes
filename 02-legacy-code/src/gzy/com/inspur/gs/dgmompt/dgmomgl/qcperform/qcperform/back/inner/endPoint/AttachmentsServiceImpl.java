package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.endPoint;

import com.inspur.edp.svc.document.storage.entity.GspDocContent;
import com.inspur.edp.svc.document.storage.entity.GspDocMetadata;
import com.inspur.edp.svc.document.storage.entity.GspDocOperatingModes;
import com.inspur.edp.svc.document.storage.proxy.DocStorageProxyService;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.utils.FilesUtils;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.utils.InputStreamToByteArray;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.ContentDisposition;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.activation.DataHandler;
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
public class AttachmentsServiceImpl implements AttachmentsService {
    private Logger logger = LoggerFactory.getLogger(AttachmentsServiceImpl.class);
    private DocStorageProxyService docStorageService = SpringBeanUtils.getBean(DocStorageProxyService.class);
    private String rootId = "mom-attachments";

    @Override
    public Response viewFileByAttachId(String attachId) throws Exception {
        GspDocContent docContent = docStorageService.getDocContent(attachId, rootId);
        if (docContent == null || docContent.getFileContent() == null || StringUtils.isBlank(docContent.getFileName())) {
            throw new RuntimeException("未找到文件!");
        }
        String fileName = docContent.getFileName();
        String contentType = FilesUtils.headerByExtension(FilenameUtils.getExtension(fileName));
        logger.error("fileName:{},contentType:{}", fileName, contentType);
        return Response.ok(docContent.getFileContent(),contentType).header("Content-Disposition", "inline; filename*=UTF-8''" + URLEncoder.encode(fileName, "UTF-8")).build();
    }

    @Override
    public String uploadFile(Attachment fileDrawing) throws Exception {
        DataHandler dataHandler = fileDrawing.getDataHandler();
        GspDocMetadata gspDocMetadata = getGspDocMetadata(fileDrawing);
        String attachmentId = docStorageService.uploadDoc("", gspDocMetadata, InputStreamToByteArray.readFully(dataHandler.getInputStream()), GspDocOperatingModes.Formal);
        return attachmentId;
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

    @Override
    public Boolean deleteFileByAttachId(String attachId) {
        return docStorageService.removeDoc(attachId, GspDocOperatingModes.Formal, rootId);
    }
}
