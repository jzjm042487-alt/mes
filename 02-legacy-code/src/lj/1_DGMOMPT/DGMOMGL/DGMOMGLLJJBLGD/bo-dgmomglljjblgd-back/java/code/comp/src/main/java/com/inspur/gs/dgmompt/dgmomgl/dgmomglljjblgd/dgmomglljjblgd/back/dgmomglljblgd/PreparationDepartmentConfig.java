package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.dgmomglljblgd;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.dgmomglljblgd.momToScada.service.MomToScadaService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.dgmomglljblgd.momToScada.service.impl.MomToScadaServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.dgmomglljblgd.service.PinWeldingService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.dgmomglljblgd.service.PreparationDepartmentService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.dgmomglljblgd.service.WorkReportRecordsService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.dgmomglljblgd.service.serviceImpl.PinWeldingServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.dgmomglljblgd.service.serviceImpl.PreparationDepartmentServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.dgmomglljblgd.service.serviceImpl.WorkReportRecordsServiceImpl;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author LJ
 * @date 2023/9/6$
 * @see
 */
@Configuration(proxyBeanMethods = false)
public class PreparationDepartmentConfig {
    @Bean
    public RESTEndpoint myPreparationApiRestEndPoint() {
        PreparationDepartmentService service=new PreparationDepartmentServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/Preparation", service);
    }
    @Bean
    public RESTEndpoint myWorkReportRecordsApiRestEndPoint() {
        WorkReportRecordsService service=new WorkReportRecordsServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/workReportRecords", service);
    }
    @Bean
    public RESTEndpoint myPinWeldingApiRestEndPoint() {
        PinWeldingService service= new PinWeldingServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/PinWelding", service);
    }
    @Bean
    public RESTEndpoint myMomToScadaApiRestEndPoint() {
        MomToScadaService service= new MomToScadaServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/momToScada", service);
    }
}
