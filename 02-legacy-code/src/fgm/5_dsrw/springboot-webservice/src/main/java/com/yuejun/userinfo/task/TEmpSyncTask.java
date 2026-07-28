package com.yuejun.userinfo.task;

import com.yuejun.orginfo.service.TOrgService;
import com.yuejun.userinfo.service.TEmpService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * 人员信息 MDM 同步定时任务
 *
 * GSPUSER     用户表
 * BFEMPLOYEE  行政人员表
 *
 *
 */
@Component
public class TEmpSyncTask {

    private static final Logger log = LoggerFactory.getLogger(TEmpSyncTask.class);

    private static final int PAGE_SIZE = 500;
    private static final int MAX_PAGE_NUM = 200;

    @Autowired
    private TEmpService tEmpService;
    @Autowired
    private TOrgService tOrgService;

//    @Scheduled(cron = "${userinfo.sync.cron:0 0 2 * * ?}")
//    @Scheduled(fixedRate = 1000 * 60 * 60 * 6)
    public void syncUserInfoTask() {
        long startTime = System.currentTimeMillis();
        log.info("【人员信息同步】任务开始，计划同步页数: 1~{}, 每页条数: {}", MAX_PAGE_NUM, PAGE_SIZE);
        int successPages = 0;
        try {
            for (int page = 1; page <= MAX_PAGE_NUM; page++) {
                log.debug("【人员信息同步】开始同步第 {} 页，pageNum={}, pageSize={}", page, page, PAGE_SIZE);
                Map<String, Object> params = buildParamsWithPage(page, PAGE_SIZE);
                String err = tEmpService.syncUserInfo(params);
                if (err != null) {
                    log.warn("【人员信息同步】第 {} 页同步失败，已成功 {} 页，错误信息: {}", page, successPages, err);
                    break;
                }
                successPages++;
                log.debug("【人员信息同步】第 {} 页同步成功", page);
            }
            long cost = System.currentTimeMillis() - startTime;
            log.info("【人员信息同步】任务结束，共成功同步 {} 页，耗时 {} ms", successPages, cost);
        } catch (Exception e) {
            long cost = System.currentTimeMillis() - startTime;
            log.error("【人员信息同步】任务异常终止，已成功 {} 页，耗时 {} ms，异常: {}", successPages, cost, e.getMessage(), e);
        }
    }

    /**
     * 构建请求参数：queryParams 用 pageNum、pageSize；body 为 {"Parameters":{"CREATE_TIME":{...}}} 形式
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




    /**
     * 组织类型同步任务：
     * 读取 T_ORG 全量数据，根据 C_ORG_CATECODE 映射 ORGTYPEG，更新两张组织表。
     *
     * 单位，组织
     *
     *
     */
//    @Scheduled(cron = "${userinfo.sync.org-type-cron:0 30 2 * * ?}")

//    @Scheduled(fixedRate = 1000 * 60 * 60 * 6)
    public void syncOrgTypeTask() {
        long startTime = System.currentTimeMillis();
        log.info("【组织类型同步】任务开始");
        try {
            Map<String, Integer> result = tOrgService.syncOrgTypeToBfOrganization();
            if (result.get("total") == null || result.get("total") == 0) {
                log.info("【组织类型同步】T_ORG 无数据，任务结束");
                return;
            }
            long cost = System.currentTimeMillis() - startTime;
            log.info(
                    "【组织类型同步】任务结束，T_ORG总数={}, 跳过无效ID={}, BFADMINORGANIZATION影响={}, BFMASTERORGANIZATION影响={}, 耗时={}ms",
                    result.get("total"), result.get("skip"), result.get("adminAffected"), result.get("masterAffected"), cost
            );
        } catch (Exception e) {
            long cost = System.currentTimeMillis() - startTime;
            log.error("【组织类型同步】任务异常，耗时={}ms，异常: {}", cost, e.getMessage(), e);
        }
    }





    /**
     * 组织是否有下级同步任务：
     * 根据 TREEINFO_PATH（每四位一级）判断是否存在下级，
     * 同步更新 BFADMINORGANIZATION/BFMASTERORGANIZATION 的
     * TREEINFO_ISDETAIL、PNTHRINFO_ISDETAIL（0=有下级，1=无下级）。
     */
//    你现在这段逻辑实际分 3 步：
//    查全量组织路径
//    每条数据有：ID、TREEINFO_PATH
//    例如：0001、00010023、000100230030
//    构造“有下级的父路径集合” parentPathSet
//    对每个路径，把它的所有父级切出来（每 4 位一级）
//    例子：路径 000100230030
//    父级是：0001、00010023
//    放进 parentPathSet
//    所以：只要某个路径在这个集合里，就说明它有子节点
//            逐条打标
//    treePath 在 parentPathSet 里 → isDetail = "0"（有下级）
//    不在 → isDetail = "1"（没有下级）
//    然后按 ID 更新两列：
//    TREEINFO_ISDETAIL
//            PNTHRINFO_ISDETAIL
//    一个极简例子
//    假设表里只有 3 条路径：
//    A: 0001
//    B: 00010023
//    C: 000100230030
//    构建 parentPathSet 后会得到：{0001, 00010023}
//    于是：
//    A 在集合里 → 0（有下级）
//    B 在集合里 → 0（有下级）
//    C 不在集合里 → 1（无下级）
//    @Scheduled(cron = "${userinfo.sync.org-detail-cron:0 0 3 * * ?}")
//    @Scheduled(fixedRate = 1000 * 60 * 60 * 6)
    public void syncOrgIsDetailTask() {
        long startTime = System.currentTimeMillis();
        log.info("【组织下级标识同步】任务开始");
        try {
            Map<String, Integer> result = tOrgService.syncOrgIsDetailToBfOrganization();
            long cost = System.currentTimeMillis() - startTime;
            log.info("【组织下级标识同步】任务结束，BFADMINORGANIZATION影响={}, BFMASTERORGANIZATION影响={}, 耗时={}ms",
                    result.get("adminAffected"), result.get("masterAffected"), cost);
        } catch (Exception e) {
            long cost = System.currentTimeMillis() - startTime;
            log.error("【组织下级标识同步】任务异常，耗时={}ms，异常: {}", cost, e.getMessage(), e);
        }
    }







    








}
