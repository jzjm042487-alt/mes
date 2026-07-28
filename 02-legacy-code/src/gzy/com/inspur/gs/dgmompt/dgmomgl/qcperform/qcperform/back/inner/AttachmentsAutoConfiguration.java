package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.endPoint.AttachmentsService;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.endPoint.AttachmentsServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.endPoint.AttachmentsServiceImplPreview;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.endPoint.AttachmentsServicePreview;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author guozy
 * @title: QcPerformAutoConfiguration
 * @date 2023年10月05日 16:52
 */
@Configuration(proxyBeanMethods = false)
public class AttachmentsAutoConfiguration {
    @Bean
    public RESTEndpoint attachmentsApiRestEndPoint() {
        AttachmentsService attachmentsService = new AttachmentsServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/attachments", attachmentsService);
    }

    @Bean
    public RESTEndpoint attachmentsPreviewApiRestEndPoint() {
        AttachmentsServicePreview attachmentsServicePreview = new AttachmentsServiceImplPreview();
        return new RESTEndpoint("/runtime/v1.0/attachments", attachmentsServicePreview);
    }
}
