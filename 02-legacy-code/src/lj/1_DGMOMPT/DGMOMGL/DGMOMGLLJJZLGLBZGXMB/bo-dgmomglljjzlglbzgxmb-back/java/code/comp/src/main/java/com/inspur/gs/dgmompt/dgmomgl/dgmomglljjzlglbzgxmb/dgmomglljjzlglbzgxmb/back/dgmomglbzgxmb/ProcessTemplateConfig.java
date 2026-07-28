package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzlglbzgxmb.dgmomglljjzlglbzgxmb.back.dgmomglbzgxmb;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzlglbzgxmb.dgmomglljjzlglbzgxmb.back.dgmomglbzgxmb.service.ProcessTemplateService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzlglbzgxmb.dgmomglljjzlglbzgxmb.back.dgmomglbzgxmb.service.impl.ProcessTemplateServiceImpl;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author LJ
 * @date 2023/10/11$
 * @see
 */
@Configuration(proxyBeanMethods = false)
public class ProcessTemplateConfig {
    @Bean
    public RESTEndpoint myProcessTemplateApiRestEndPoint() {
        ProcessTemplateService service=new ProcessTemplateServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/ProcessTemplate", service);
    }
}
