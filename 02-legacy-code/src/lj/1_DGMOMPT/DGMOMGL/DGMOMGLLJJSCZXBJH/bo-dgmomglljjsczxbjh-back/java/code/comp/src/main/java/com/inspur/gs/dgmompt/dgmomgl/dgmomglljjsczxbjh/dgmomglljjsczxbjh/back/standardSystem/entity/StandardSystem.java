package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.standardSystem.entity;

import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @date 2025/8/22$
 * @see
 */
@Data
public class StandardSystem {
    private String id;
    /**
     * 标准体系
     */
    private String bztx;
    /**
     * 分厂名称
     */
    private String fcmc;
    /**
     * 明细是否有数据(0:否，1: 是)
     */
    private String momHasDetails;
    /**
     * 明细
     */
    private List<StandardSystemDetail> details;
}
