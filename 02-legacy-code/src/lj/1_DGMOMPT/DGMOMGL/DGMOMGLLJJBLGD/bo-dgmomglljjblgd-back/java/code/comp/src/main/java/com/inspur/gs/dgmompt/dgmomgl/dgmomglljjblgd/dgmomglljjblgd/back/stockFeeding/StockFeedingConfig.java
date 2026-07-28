package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.stockFeeding;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.dgmomglljblgd.service.PinWeldingService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.dgmomglljblgd.service.PreparationDepartmentService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.dgmomglljblgd.service.WorkReportRecordsService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.dgmomglljblgd.service.serviceImpl.PinWeldingServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.dgmomglljblgd.service.serviceImpl.PreparationDepartmentServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.dgmomglljblgd.service.serviceImpl.WorkReportRecordsServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.stockFeeding.service.StockFeedingService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.stockFeeding.service.impl.StockFeedingServiceImpl;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author LJ
 * @date 2023/9/6$
 * @see
 */
@Configuration(proxyBeanMethods = false)
public class StockFeedingConfig {
    @Bean
    public RESTEndpoint myStockFeedingApiRestEndPoint() {
        StockFeedingService service=new StockFeedingServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/StockFeeding", service);
    }

}
