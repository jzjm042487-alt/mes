package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxcjbl.dgmomgllxcjbl.back.dgmomcjbl;

import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxcjbl.dgmomgllxcjbl.back.dgmomcjbl.service.impl.SamplingRatioServiceImpl;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author 吕霞
 * @date 2023/12/8
 * @see
 */
@Configuration(proxyBeanMethods = false)
public class SamplingRatioConfig {
    @Bean
    public RESTEndpoint mySamplingRatioApiRestEndPoint() {
        SamplingRatioServiceImpl service=new SamplingRatioServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/SamplingRatioController", service);
    }

}

