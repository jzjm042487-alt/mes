package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.endPoint.*;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author guozy
 * @title: QcTemplateAutoConfiguration
 * @date 2023年10月05日 16:52
 */
@Configuration(proxyBeanMethods = false)
public class QcTemplateAutoConfiguration {
    @Bean
    public RESTEndpoint qcApiRestEndPoint() {
        QcFormTemplateService qcFormTemplateService = new QcFormTemplateServiceImpl();
        QcPointTemplateService qcPointTemplateService = new QcPointTemplateServiceImpl();
        FpisService fpisService = new FpisServiceImpl();
        ProjectModelingService projectModelingService = new ProjectModelingServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/qc", qcFormTemplateService,qcPointTemplateService,fpisService,projectModelingService);
    }
}
