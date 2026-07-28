package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxryfzhx.dgmomgllxryfzhx.back.dgmomryfzxx;

import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxryfzhx.dgmomgllxryfzhx.back.dgmomryfzxx.service.serviceImpl.UserAssistInfoServiceImpl;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author 吕霞
 * @date 2023/12/8
 * @see
 */
@Configuration(proxyBeanMethods = false)
public class UserAssistInfoConfig {
    @Bean
    public RESTEndpoint myUserAssistInfoApiRestEndPoint() {
        UserAssistInfoServiceImpl service=new UserAssistInfoServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/UserAssistInfo", service);
    }

}

