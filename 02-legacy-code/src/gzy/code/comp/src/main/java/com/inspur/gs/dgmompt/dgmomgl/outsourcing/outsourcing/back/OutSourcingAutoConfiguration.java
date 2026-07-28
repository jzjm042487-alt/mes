package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back;

import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcingApi.OutSourcingOtherService;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcingApi.OutSourcingOtherServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcingApi.OutSourcingService;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcingApi.OutSourcingServiceImpl;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author guozy
 * @title: ElbowSamplingAutoConfiguration
 */
@Configuration(proxyBeanMethods = false)
public class OutSourcingAutoConfiguration {
    @Bean
    public RESTEndpoint outSourcingApiRestEndPoint() {
        OutSourcingService outSourcingService = new OutSourcingServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/outSourcing",outSourcingService);
    }

    @Bean
    public RESTEndpoint outSourcingOtherApiRestEndPoint() {
        OutSourcingOtherService outSourcingService = new OutSourcingOtherServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/outSourcingOther",outSourcingService);
    }
}
