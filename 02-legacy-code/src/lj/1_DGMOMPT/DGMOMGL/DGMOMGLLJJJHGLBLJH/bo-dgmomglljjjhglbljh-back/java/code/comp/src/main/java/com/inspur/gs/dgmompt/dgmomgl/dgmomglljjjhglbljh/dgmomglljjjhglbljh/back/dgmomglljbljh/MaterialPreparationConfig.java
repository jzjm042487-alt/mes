package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglbljh.dgmomglljjjhglbljh.back.dgmomglljbljh;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglbljh.dgmomglljjjhglbljh.back.dgmomglljbljh.service.MaterialPreparationService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglbljh.dgmomglljjjhglbljh.back.dgmomglljbljh.service.impl.MaterialPreparationServiceImpl;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author LJ
 * @date 2023/10/30$
 * @see
 */
@Configuration(proxyBeanMethods = false)
public class MaterialPreparationConfig {
    @Bean
    public RESTEndpoint myMaterialPreparationApiRestEndPoint() {
        MaterialPreparationService service = new MaterialPreparationServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/MaterialPreparation", service);
    }
}
