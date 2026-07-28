package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @date 2025年04月26日 11:35
 */
@Data
public class BzJgNlGxPzVo {
    /**
     * id
     */
    private String id;
    /**
     * 父级id
     */
    private String parentId;
    /**
     * 班组名称
     */
    private String bzmc;
    /**
     * 班组id
     */
    private String bzId;
    /**
     * 班组能力名称
     */
    private String jgnlmc;
    /**
     * 工序名称
     */
    private String gxmc;
    /**
     * 层级
     */
    private String cj;
    /**
     * 子集
     */
    private List<BzJgNlGxPzVo> children;
    /**
     * 显示内容
     */
    private String label;

    private String getLabel() {
        return "0".equals(cj) ? this.jgnlmc + " - " + this.bzmc : this.getBzmc();
    }
}
