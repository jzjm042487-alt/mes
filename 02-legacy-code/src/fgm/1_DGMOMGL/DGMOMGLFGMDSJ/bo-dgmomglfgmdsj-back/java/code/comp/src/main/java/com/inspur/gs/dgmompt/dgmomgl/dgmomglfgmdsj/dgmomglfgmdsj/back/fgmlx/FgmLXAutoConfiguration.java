package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmdsj.dgmomglfgmdsj.back.fgmlx;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmdsj.dgmomglfgmdsj.back.fgmlx.lx.dsj.DsjServer;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmdsj.dgmomglfgmdsj.back.fgmlx.lx.dsj.DsjServerImpl;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class FgmLXAutoConfiguration {
    @Bean
    public RESTEndpoint myFgmLXDgMomApiRestEndPoint() {
        DsjServer dsjserver = new DsjServerImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/momlx",dsjserver);
    }


}
