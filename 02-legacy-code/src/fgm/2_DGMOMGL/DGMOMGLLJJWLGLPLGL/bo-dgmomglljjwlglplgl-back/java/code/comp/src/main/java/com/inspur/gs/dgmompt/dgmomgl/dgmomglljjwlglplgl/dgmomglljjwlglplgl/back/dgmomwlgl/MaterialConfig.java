package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.MaterialMangementService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.serviceImpl.MaterialMangementServiceImpl;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author LJ
 * @date 2023/7/4$
 * @see
 */
@Configuration(proxyBeanMethods = false)
public class MaterialConfig {
    @Bean
    public RESTEndpoint myMaterialApiRestEndPoint() {
        MaterialMangementService service=new MaterialMangementServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/Material", service);
    }

}
