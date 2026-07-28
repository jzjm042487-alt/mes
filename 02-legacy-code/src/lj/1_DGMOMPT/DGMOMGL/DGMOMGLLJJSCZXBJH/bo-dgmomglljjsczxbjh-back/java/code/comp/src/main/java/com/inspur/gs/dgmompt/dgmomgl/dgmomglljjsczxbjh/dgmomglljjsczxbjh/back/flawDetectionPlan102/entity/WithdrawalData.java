package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.flawDetectionPlan102.entity;

import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/28$
 * @see
 */
@Data
public class WithdrawalData {
    // 对应 MomJobNumber（工号）
    private String momJobNumber;

    // 对应 MomPartDrawNo（部件图号）
    private String momPartDrawNo;

    // 对应 MomType（类型）
    private String momType;

    // 对应 MomWithdrawalReason（撤回原因）
    private String momWithdrawalReason;

    // 对应 MomWithdrawalPerson（撤回人）
    private String momWithdrawalPerson;

    // 对应 MomWithdrawalTime（撤回时间）
    private String momWithdrawalTime;

    List<WithdrawalDetailData> detailData;
}
