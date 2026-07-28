package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomwmsjk;

import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomwmsjk.service.WmsService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomwmsjk.service.impl.WmsServiceImpl;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author 吕霞
 * @date 2024/01/23
 * @see
 */
@Configuration(proxyBeanMethods = false)
public class WmsInterfaceConfig {
    @Bean
    public RESTEndpoint myWmsInterfaceApiRestEndPoint() {
        WmsServiceImpl service=new WmsServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/wms", service);
    }
}
