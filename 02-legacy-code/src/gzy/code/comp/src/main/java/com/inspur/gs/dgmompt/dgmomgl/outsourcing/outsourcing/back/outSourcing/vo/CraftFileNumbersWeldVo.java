package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo;

import lombok.Data;

/**
 * @author guozy
 * @date 2025年04月26日 11:35
 */
@Data
public class CraftFileNumbersWeldVo {
    /**
     * 旧文件号
     */
    private String craftFileNumbers;
    /**
     * 显示
     */
    private String label;

    public String getLabel() {
        return this.craftFileNumbers;
    }
}
