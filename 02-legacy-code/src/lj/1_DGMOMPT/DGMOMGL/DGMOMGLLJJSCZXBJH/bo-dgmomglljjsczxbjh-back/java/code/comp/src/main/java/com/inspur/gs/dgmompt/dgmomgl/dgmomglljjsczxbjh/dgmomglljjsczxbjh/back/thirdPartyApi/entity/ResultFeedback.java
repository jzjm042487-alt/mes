package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.thirdPartyApi.entity;

import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2026/5/6$
 * @see
 */
@Data
public class ResultFeedback {
    /**
     * 探伤任务id
     */
    private String weldQcTaskId;
    /**
     * 是否合格
     */
    private String qualified;
    /**
     * 结果详情
     */
    private List<ResultDetail> details;
}
