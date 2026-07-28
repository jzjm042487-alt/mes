package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.Result;
import org.apache.commons.io.IOUtils;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.ContentDisposition;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.StringUtils;

import javax.activation.DataHandler;
import java.io.*;
import java.util.UUID;

/**
 * @author guozy
 * @title: AssemblyPlanServiceImpl
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:24
 */
public class PartDrawingFileServiceImpl extends BaseServiceImpl implements PartDrawingFileService {
    private Logger logger = LoggerFactory.getLogger(PartDrawingFileServiceImpl.class);

    @Override
    public Result upload(Attachment fileDrawing, String partDrawingNumber, String componentDrawingNumber) {
        if (StringUtils.isEmpty(partDrawingNumber) || StringUtils.isEmpty(componentDrawingNumber)) {
            return new Result(500, "部件图号或零件图号为空.");
        }
        String parentFileName = "partDrawing";
        String momAttachment = "momAttachment";
        logger.error("图上传,部件图号:{},零件图号:{}", partDrawingNumber, componentDrawingNumber);
        try {
            String previewPath = writeFile(fileDrawing, momAttachment, parentFileName);
        } catch (IOException e) {
            return new Result(500, "读写文件有误.");
        }
        return new Result();
    }

    public String writeFile(Attachment fileDrawing,String momAttachment,String parentFileName) throws IOException {
        DataHandler dataHandler = fileDrawing.getDataHandler();
        ContentDisposition contentDisposition = fileDrawing.getContentDisposition();
        String filename = contentDisposition.getFilename();
        String uuId = UUID.randomUUID().toString();
        String realFileName = uuId.replaceAll("-", "") + "_" + filename;
        String serverPath = System.getProperty("server.runtime.path.name", "");
        String basePath = new File(serverPath).getParentFile().getAbsolutePath() + "/web/"+ momAttachment +"/" + parentFileName + "/";
        File file = new File(basePath);
        if (!file.exists()) {
            file.mkdirs();
        }
        try (InputStream in = dataHandler.getInputStream();
             OutputStream out = new FileOutputStream(basePath + realFileName)) {
            IOUtils.copy(in, out);
        } catch (IOException e) {
            logger.error(e.getMessage());
            throw e;
        }
        return "/" + momAttachment + "/" +  parentFileName + "/" +realFileName;
    }
}
