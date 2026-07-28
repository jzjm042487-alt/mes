package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.endPoint.*;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author guozy
 * @title: QcPerformAutoConfiguration
 * @date 2023年10月05日 16:52
 */
@Configuration(proxyBeanMethods = false)
public class BakingAutoConfiguration {
    @Bean
    public RESTEndpoint bakingCustomApiRestEndPoint() {
        BakingService bakingService = new BakingServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/baking",bakingService);
    }
}
