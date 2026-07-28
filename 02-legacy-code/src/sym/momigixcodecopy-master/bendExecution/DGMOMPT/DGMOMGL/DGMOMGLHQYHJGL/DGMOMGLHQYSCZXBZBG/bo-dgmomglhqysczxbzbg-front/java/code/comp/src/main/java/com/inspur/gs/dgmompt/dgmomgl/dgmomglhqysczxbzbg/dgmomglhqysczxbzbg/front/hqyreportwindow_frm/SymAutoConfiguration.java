package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.hqyreportwindow_frm;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.hqyreportwindow_frm.equipmentWorkReporting.ThirdPartyService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.hqyreportwindow_frm.equipmentWorkReporting.ThirdPartyServiceImp;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.warehouseManagement.service.WarehouseManagementService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.warehouseManagement.service.impl.WarehouseManagementImpl;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class SymAutoConfiguration {
    @Bean
    public RESTEndpoint SYMDgMomApiRestEndPoint() {
        ThirdPartyService thirdPartyService = new ThirdPartyServiceImp();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/mom/deviceReporting", thirdPartyService);
    }

    @Bean
    public RESTEndpoint WarehouseManagementPoint() {
        WarehouseManagementService warehouseManagementService = new WarehouseManagementImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/warehouseManagement", warehouseManagementService);
    }

}
