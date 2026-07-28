package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.thirdPartyApi.entity;

import lombok.Data;

/**
 * @author LJ
 * @DESC
 * @date 2026/5/6$
 * @see
 */
@Data
public class EntrustReturn {
    /**
     * 探伤任务id
     */
    private String weldQcTaskId;

    // 对应 MomWithdrawalReason（撤回原因）
    private String momWithdrawalReason;

    // 对应 MomWithdrawalPerson（撤回人）
    private String momWithdrawalPerson;

    // 对应 MomWithdrawalTime（撤回时间）
    private String momWithdrawalTime;
}
