package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back;

import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.DigitalTwin.service.impl.DigitalTwinServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.service.impl.FileMaintenanceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.InspectionDocument.service.impl.InspectionDocumentServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManHourManagement.service.impl.ManHourServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManualScheduling.service.impl.ManualSchedulingServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.MaterialType.service.MaterialTypeService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.MaterialType.service.impl.MaterialTypeServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.PartChangeInfo.service.impl.PartChangeInfoServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.PartType.service.impl.PartTypeServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ProcessingPeriod.service.impl.ProcessingPeriodServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.QualityCertificate.service.impl.QualityCertificateServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.WeldingProcedureSpecification.service.impl.WeldingProcedureSpecificationServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.service.impl.ContractServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.dgmomgykbd.service.impl.ProcessCardBindingServiceImpl;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author 吕霞
 * @date 2023/12/8
 * @see
 */
@Configuration(proxyBeanMethods = false)
public class ProcessCardBindingConfig {
    @Bean
    public RESTEndpoint myProcessCardBindingApiRestEndPoint() {

        ProcessCardBindingServiceImpl service=new ProcessCardBindingServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/ProcessCardBindingController",
                service);
    }

    @Bean
    public RESTEndpoint myFileMaintenancegApiRestEndPoint() {

        FileMaintenanceImpl service=new FileMaintenanceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/fileMaintenance",
                service);
    }

    @Bean
    public RESTEndpoint myProcessingPeriodApiRestEndPoint() {

        ProcessingPeriodServiceImpl service=new ProcessingPeriodServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/processingPeriod",
                service);
    }

    @Bean
    public RESTEndpoint myInspectionDocumentApiRestEndPoint() {

        InspectionDocumentServiceImpl service=new InspectionDocumentServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/inspectionDocument",
                service);
    }

    @Bean
    public RESTEndpoint myQualityCertificateApiRestEndPoint() {

        QualityCertificateServiceImpl service=new QualityCertificateServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/qualityCertificate",
                service);
    }

    @Bean
    public RESTEndpoint myWeldingProcedureSpecificationApiRestEndPoint() {

        WeldingProcedureSpecificationServiceImpl service=new WeldingProcedureSpecificationServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/wps",
                service);
    }

    @Bean
    public RESTEndpoint myManHourRestEndPoint() {

        ManHourServiceImpl service=new ManHourServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/manHour",
                service);
    }


    @Bean
    public RESTEndpoint myDigitalTwinRestEndPoint() {

        DigitalTwinServiceImpl service=new DigitalTwinServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/digitalTwin",
                service);
    }

    @Bean
    public RESTEndpoint myPartChangeInfoRestEndPoint() {

        PartChangeInfoServiceImpl service=new PartChangeInfoServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/partChangeInfo",
                service);
    }

    @Bean
    public RESTEndpoint myPartTypeRestEndPoint() {

        PartTypeServiceImpl service=new PartTypeServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/partType",
                service);
    }

    @Bean
    public RESTEndpoint myMaterialTypeRestEndPoint() {

        MaterialTypeServiceImpl service=new MaterialTypeServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/materialType",
                service);
    }

    @Bean
    public RESTEndpoint myManualSchedulingRestEndPoint() {

        ManualSchedulingServiceImpl service=new ManualSchedulingServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/manualScheduling",
                service);
    }

    @Bean
    public RESTEndpoint myContractRestEndPoint() {

        ContractServiceImpl service=new ContractServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/contract",
                service);
    }

}

