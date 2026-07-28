package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzdhzyxq.dgmomglljjzdhzyxq.back.dgmomglljzdhzy;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzdhzyxq.dgmomglljjzdhzyxq.back.dgmomglljzdhzy.automaticWeldingPao.service.AutomaticWeldingPaoService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzdhzyxq.dgmomglljjzdhzyxq.back.dgmomglljzdhzy.automaticWeldingPao.service.impl.AutomaticWeldingPaoServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzdhzyxq.dgmomglljjzdhzyxq.back.dgmomglljzdhzy.automaticWeldingSpelling.service.AutomaticWeldingSpellingService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzdhzyxq.dgmomglljjzdhzyxq.back.dgmomglljzdhzy.automaticWeldingSpelling.service.impl.AutomaticWeldingSpellingServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzdhzyxq.dgmomglljjzdhzyxq.back.dgmomglljzdhzy.service.AutomaticWeldingService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzdhzyxq.dgmomglljjzdhzyxq.back.dgmomglljzdhzy.service.impl.AutomaticWeldingServiceImpl;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author LJ
 * @date 2023/9/11$
 * @see
 */
@Configuration(proxyBeanMethods = false)
public class AutomaticWeldingConfig {
    @Bean
    public RESTEndpoint myAutomaticWeldingApiRestEndPoint() {
        AutomaticWeldingService service=new AutomaticWeldingServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/AutomaticWelding", service);
    }
    @Bean
    public RESTEndpoint myAutomaticWeldingPaoApiRestEndPoint() {
        AutomaticWeldingPaoService service=new AutomaticWeldingPaoServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/automaticWeldingPao", service);
    }
    @Bean
    public RESTEndpoint myAutomaticWeldingPinApiRestEndPoint() {
        AutomaticWeldingSpellingService service=new AutomaticWeldingSpellingServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/automaticWeldingSpelling", service);
    }
}
