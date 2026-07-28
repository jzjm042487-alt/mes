package com.yuejun.domain.task;

import com.yuejun.domain.service.ComponentListService;
import com.yuejun.domain.service.DgMomFgmPLMljqdService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class DgMomFgmPLMljqdHistoryTask {

    private static final Logger log = LoggerFactory.getLogger(DgMomFgmPLMljqdHistoryTask.class);

    @Autowired
    private DgMomFgmPLMljqdService dgMomFgmPLMljqdService;

    @Autowired
    private ComponentListService componentListService;

    /**
     * 历史履历清单工艺路线补齐任务，默认每天凌晨 2 点执行一次
     */
//    @Scheduled(cron = "${ljqd.history-process-route.cron:0 0 2 * * ?}")
//    @Scheduled(fixedRate = 1000 * 60 * 60 * 2)
    public void handleHistoryProcessRouteTask() {
        long start = System.currentTimeMillis();
        try {
            int updated = dgMomFgmPLMljqdService.handleHistoryProcessRoute();
            log.info("历史工艺路线定时任务完成，更新条数: {}, 耗时: {} ms", updated, System.currentTimeMillis() - start);
        } catch (Exception e) {
            log.error("历史工艺路线定时任务执行异常: {}", e.getMessage(), e);
        }
    }



    /**
     * 历史 CAPP 零件清单工艺路线补齐任务，默认每天凌晨 2 点 30 分执行一次
     */
//    @Scheduled(cron = "${component.history-route-line.cron:0 30 2 * * ?}")
//    @Scheduled(fixedRate = 1000 * 60 * 60 * 2)
    public void handleHistoryComponentRouteLineTask() {
        long start = System.currentTimeMillis();
        try {
            int updated = componentListService.handleHistoryRouteLine();
            log.info("历史CAPP工艺路线定时任务完成，更新条数: {}, 耗时: {} ms", updated, System.currentTimeMillis() - start);
        } catch (Exception e) {
            log.error("历史CAPP工艺路线定时任务执行异常: {}", e.getMessage(), e);
        }
    }
}
