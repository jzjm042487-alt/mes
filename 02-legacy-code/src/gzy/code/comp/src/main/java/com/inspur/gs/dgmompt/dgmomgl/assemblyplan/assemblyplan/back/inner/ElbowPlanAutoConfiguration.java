package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner;

import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author guozy
 * @title: ElbowPlanAutoConfiguration
 * @date 2023年10月05日 16:52
 */
@Configuration(proxyBeanMethods = false)
public class ElbowPlanAutoConfiguration {
    @Bean
    public RESTEndpoint elbowClassPlanApiRestEndPoint() {
        ElbowClassPlanService elbowClassPlanService = new ElbowClassPlanServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/elbowClassPlan",elbowClassPlanService);
    }
}
