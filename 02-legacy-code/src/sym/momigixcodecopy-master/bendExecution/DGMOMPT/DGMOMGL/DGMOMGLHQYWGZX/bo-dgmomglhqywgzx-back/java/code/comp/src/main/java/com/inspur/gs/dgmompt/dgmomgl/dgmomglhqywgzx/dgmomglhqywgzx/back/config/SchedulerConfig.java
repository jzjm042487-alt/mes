package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back.config;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back.commoncmps.ProductionProgressScheduler;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration(proxyBeanMethods = false)
public class SchedulerConfig {


    /**
     * 生产进度同步到一体化平台
     *
     * @return
     */

    @Bean("fc3beb35-2574-4d34-8d60-f29927d1af0e")
    @Scope(ConfigurableBeanFactory.SCOPE_SINGLETON)
    public ProductionProgressScheduler ProductionProgress() {
        return new ProductionProgressScheduler();
    }
}
