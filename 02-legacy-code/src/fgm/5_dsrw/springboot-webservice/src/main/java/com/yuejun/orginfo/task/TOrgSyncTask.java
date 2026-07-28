package com.yuejun.orginfo.task;

import com.yuejun.orginfo.service.TOrgService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * 组织机构 MDM 同步定时任务
 */
@Component
public class TOrgSyncTask {

    private static final Logger log = LoggerFactory.getLogger(TOrgSyncTask.class);

    private static final int PAGE_SIZE = 500;
    private static final int MAX_PAGE_NUM = 100;

    @Autowired
    private TOrgService tOrgService;

//    @Scheduled(fixedRate = 1000 * 60 * 60 * 6)
    public void syncOrgInfoTask() {
        long startTime = System.currentTimeMillis();
        log.info("【组织机构同步】任务开始，计划同步页数: 1~{}, 每页条数: {}", MAX_PAGE_NUM, PAGE_SIZE);
        int successPages = 0;
        try {
            for (int page = 1; page <= MAX_PAGE_NUM; page++) {
                log.debug("【组织机构同步】开始同步第 {} 页，pageNum={}, pageSize={}", page, page, PAGE_SIZE);
                Map<String, Object> params = buildParamsWithPage(page, PAGE_SIZE);
                String err = tOrgService.syncOrgInfo(params);
                if (err != null) {
                    log.warn("【组织机构同步】第 {} 页同步失败，已成功 {} 页，错误信息: {}", page, successPages, err);
                    break;
                }
                successPages++;
                log.debug("【组织机构同步】第 {} 页同步成功", page);
            }
            long cost = System.currentTimeMillis() - startTime;
            log.info("【组织机构同步】任务结束，共成功同步 {} 页，耗时 {} ms", successPages, cost);
        } catch (Exception e) {
            long cost = System.currentTimeMillis() - startTime;
            log.error("【组织机构同步】任务异常终止，已成功 {} 页，耗时 {} ms，异常: {}", successPages, cost, e.getMessage(), e);
        }
    }

    /**
     * 构建请求参数：queryParams 用 pageNum、pageSize；body 可为 {"Parameters":{"CREATE_TIME":{...}}}
     */
    private Map<String, Object> buildParamsWithPage(int pageNum, int pageSize) {
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum", pageNum);
        params.put("pageSize", pageSize);
        Map<String, Object> createTime = new HashMap<>();
        createTime.put("value", java.util.Arrays.asList("946684800000", String.valueOf(System.currentTimeMillis())));
        createTime.put("type", "7");
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("CREATE_TIME", createTime);
        params.put("Parameters", parameters);
        return params;
    }
}
