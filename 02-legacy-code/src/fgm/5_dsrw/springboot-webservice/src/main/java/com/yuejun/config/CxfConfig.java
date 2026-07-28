package com.yuejun.config;


import com.yuejun.dgwebservice.service.DgWebService;
import org.apache.cxf.Bus;
import org.apache.cxf.bus.spring.SpringBus;
import org.apache.cxf.interceptor.LoggingInInterceptor;
import org.apache.cxf.interceptor.LoggingOutInterceptor;
import org.apache.cxf.jaxws.EndpointImpl;
import org.apache.cxf.transport.servlet.CXFServlet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.xml.ws.Endpoint;

@Configuration
public class CxfConfig {
    @Autowired
    DgWebService dgwebservice;

    @Bean(name = Bus.DEFAULT_BUS_ID)
    public SpringBus springBus() {
        return new SpringBus();
    }


    /**
     * http://ip:port/yuejun/WebService
     */
    @Bean
    public ServletRegistrationBean cxfServlet() {
        return new ServletRegistrationBean(new CXFServlet(),"/WebService/*");
    }
    /**
     * 东锅接口服务
     * @return
     */
    @Bean
    @Qualifier("dgWebServiceImpl")
    public Endpoint DgWebServiceImpl() {
        EndpointImpl endpoint = new EndpointImpl(springBus(), dgwebservice);
        endpoint.publish("/DgWebServiceInterface");
        //添加日志,观察soap请求
        endpoint.getInInterceptors().add(new LoggingInInterceptor());
        //添加日志,观察soap响应
        endpoint.getOutInterceptors().add(new LoggingOutInterceptor());
        return endpoint;
    }

}
