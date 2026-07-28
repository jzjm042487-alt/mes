package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.config;

import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.flawDetectionSketch.service.FlawDetectionSketchService;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.flawDetectionSketch.service.impl.FlawDetectionSketchServiceImpl;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.meetingMinutes.service.MeetingMinutesService;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.meetingMinutes.service.impl.MeetingMinutesServiceImpl;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyBuildArchiving.service.PartBuildArchivingService;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyBuildArchiving.service.impl.PartBuildArchivingServiceImpl;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyMemberDevelopment.service.PartyMemberDevelopmentService;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyMemberDevelopment.service.impl.PartyMemberDevelopmentServiceImpl;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.processInspection.service.ProcessInspectionService;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.processInspection.service.impl.ProcessInspectionServiceImpl;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/12$
 * @see
 */
@Configuration(proxyBeanMethods = false)
public class BeanConfigs {
    /**
     * 党建归档服务
     *
     * @return
     */
    @Bean
    public RESTEndpoint partBuildArchivingApiRestEndPoint() {
        PartBuildArchivingService service = new PartBuildArchivingServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/partyBuildArchiving", service);
    }
    /**
     * 探伤简图
     *
     * @return
     */
    @Bean
    public RESTEndpoint flawDetectionSketchApiRestEndPoint() {
        FlawDetectionSketchService service = new FlawDetectionSketchServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/flawDetectionSketch", service);
    }
    /**
     * 党员发展
     *
     * @return
     */
    @Bean
    public RESTEndpoint partyMemberDevelopmentApiRestEndPoint() {
        PartyMemberDevelopmentService service = new PartyMemberDevelopmentServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/partyMemberDevelopment", service);
    }
    /**
     * 会议纪要
     */
    @Bean
    public RESTEndpoint meetingMinutesApiRestEndPoint() {
        MeetingMinutesService service = new MeetingMinutesServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/meetingMinutes", service);
    }
    /**
     * 工艺检查任务
     */
    @Bean
    public RESTEndpoint processInspectionApiRestEndPoint() {
        ProcessInspectionService service = new ProcessInspectionServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/processInspection", service);
    }
}
