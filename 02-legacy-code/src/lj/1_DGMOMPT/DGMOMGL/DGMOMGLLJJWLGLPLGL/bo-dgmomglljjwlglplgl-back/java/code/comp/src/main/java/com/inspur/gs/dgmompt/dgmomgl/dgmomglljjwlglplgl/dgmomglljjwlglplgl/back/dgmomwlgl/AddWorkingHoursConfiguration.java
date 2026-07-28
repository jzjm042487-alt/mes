package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.serviceImpl.AddWorkingHoursServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AddWorkingHoursConfiguration {

    @Bean
    public AddWorkingHoursServiceImpl GetAddWorkingHoursService(){
        return new AddWorkingHoursServiceImpl();
    }
}
