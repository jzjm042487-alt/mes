package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner;

import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class ApsAutoConfiguration {
    @Bean
    public RESTEndpoint apsApiRestEndPoint() {
        ApsResultService service = new ApsResultServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/aps", service);
    }
    @Bean
    public RESTEndpoint jkApiRestEndPoint() {
        JkService service = new JkServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/scada", service);
    }

    @Bean
    public RESTEndpoint blankingUpgradedRestEndPoint() {
        BlankingUpgradedService service = new BlankingUpgradedServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/blankingUpgraded", service);
    }
}
