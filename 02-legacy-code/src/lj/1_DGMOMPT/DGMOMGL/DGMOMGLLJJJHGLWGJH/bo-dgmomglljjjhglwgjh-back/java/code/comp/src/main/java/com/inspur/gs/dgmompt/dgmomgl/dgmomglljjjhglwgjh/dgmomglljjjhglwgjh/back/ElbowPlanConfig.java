package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.dgmomglljwgjh.service.ElbowPlanService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.dgmomglljwgjh.service.impl.ElbowPlanServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.manualElbow.service.ManualElbowService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.manualElbow.service.impl.ManualElbowServiceImpl;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author LJ
 * @date 2023/10/18$
 * @see
 */
@Configuration(proxyBeanMethods = false)
public class ElbowPlanConfig {
    @Bean
    public RESTEndpoint myElbowPlanApiRestEndPoint() {
        ElbowPlanService service=new ElbowPlanServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/ElbowPlan", service);
    }
    @Bean
    public RESTEndpoint myManualElbowApiRestEndPoint() {
        ManualElbowService service=new ManualElbowServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/ManualElbow", service);
    }
}
