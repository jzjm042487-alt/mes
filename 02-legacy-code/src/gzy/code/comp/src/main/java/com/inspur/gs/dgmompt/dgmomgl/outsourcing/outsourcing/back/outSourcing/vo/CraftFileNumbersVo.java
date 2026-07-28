package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @date 2025年04月26日 11:35
 */
@Data
public class CraftFileNumbersVo {
    /**
     * 旧文件号
     */
    private String craftFileNumbers;
    /**
     * 新文件号
     */
    private String newCraftFileNumbers;
    /**
     * 工序列表
     */
    private List<ProcessCompare> processCompareList;
    /**
     * 显示
     */
    private String label;

    public String getLabel() {
        return this.craftFileNumbers;
    }
}
