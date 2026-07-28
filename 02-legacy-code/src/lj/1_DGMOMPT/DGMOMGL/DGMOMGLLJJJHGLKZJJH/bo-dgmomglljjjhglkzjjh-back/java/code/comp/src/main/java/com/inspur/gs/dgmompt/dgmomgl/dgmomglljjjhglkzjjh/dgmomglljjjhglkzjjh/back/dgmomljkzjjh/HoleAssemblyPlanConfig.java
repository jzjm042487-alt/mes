package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglkzjjh.dgmomglljjjhglkzjjh.back.dgmomljkzjjh;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglkzjjh.dgmomglljjjhglkzjjh.back.dgmomljkzjjh.service.HoleAssemblyPlanService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglkzjjh.dgmomglljjjhglkzjjh.back.dgmomljkzjjh.service.impl.HoleAssemblyPlanServiceImpl;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author LJ
 * @date 2023/10/23$
 * @see
 */
@Configuration(proxyBeanMethods = false)
public class HoleAssemblyPlanConfig {
    @Bean
    public RESTEndpoint myHoleAssemblyPlanApiRestEndPoint() {
        HoleAssemblyPlanService service=new HoleAssemblyPlanServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/HoleAssemblyPlan", service);
    }
}
