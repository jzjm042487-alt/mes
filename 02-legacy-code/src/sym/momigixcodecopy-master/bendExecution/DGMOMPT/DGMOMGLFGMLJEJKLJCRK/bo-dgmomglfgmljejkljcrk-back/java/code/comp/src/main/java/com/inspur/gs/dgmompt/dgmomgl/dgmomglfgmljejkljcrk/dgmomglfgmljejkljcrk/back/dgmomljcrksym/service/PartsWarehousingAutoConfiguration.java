package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.back.dgmomljcrksym.service;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.back.dgmomljcrksym.service.impl.PartsWarehousingServiceImpl;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @Author sym
 * @Date 2023:10:09 09:18:43
 **/

@Configuration(proxyBeanMethods = false)
public class PartsWarehousingAutoConfiguration {

    @Bean
    public RESTEndpoint WarehousingComponentsPoint() {
        PartsWarehousingService partsWarehousingService = new PartsWarehousingServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/parts", partsWarehousingService);
    }
}
