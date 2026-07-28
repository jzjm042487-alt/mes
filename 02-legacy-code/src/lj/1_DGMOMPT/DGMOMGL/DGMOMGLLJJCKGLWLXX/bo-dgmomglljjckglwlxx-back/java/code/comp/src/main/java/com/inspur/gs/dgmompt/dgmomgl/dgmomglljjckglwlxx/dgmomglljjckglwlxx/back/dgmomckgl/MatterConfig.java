package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglwlxx.dgmomglljjckglwlxx.back.dgmomckgl;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglwlxx.dgmomglljjckglwlxx.back.dgmomckgl.service.MatterMangementService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglwlxx.dgmomglljjckglwlxx.back.dgmomckgl.service.impl.MatterMangementServiceImpl;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author LJ
 * @date 2023/7/24$
 * @see
 */
@Configuration(proxyBeanMethods = false)
public class MatterConfig {
    @Bean
    public RESTEndpoint myMatterApiRestEndPoint() {
        MatterMangementService service=new MatterMangementServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/matter", service);
    }
}
