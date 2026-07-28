package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.endPoint.InspectTaskService;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.endPoint.InspectTaskServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.endPoint.WeldQcTaskService;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.endPoint.WeldQcTaskServiceImpl;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author guozy
 * @title: QcPerformAutoConfiguration
 * @date 2023年10月05日 16:52
 */
@Configuration(proxyBeanMethods = false)
public class QcPerformAutoConfiguration {
    @Bean
    public RESTEndpoint qcPerformApiRestEndPoint() {
        InspectTaskService inspectTaskService = new InspectTaskServiceImpl();
        WeldQcTaskService weldQcTaskService = new WeldQcTaskServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/qcPerform",weldQcTaskService,inspectTaskService);
    }
}
