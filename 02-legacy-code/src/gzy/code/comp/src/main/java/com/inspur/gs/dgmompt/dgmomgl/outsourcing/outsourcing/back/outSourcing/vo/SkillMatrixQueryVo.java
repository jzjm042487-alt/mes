package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @date 2025年04月26日 11:35
 */
@Data
public class SkillMatrixQueryVo {
    /**
     * 表头
     */
    private List<BzJgNlGxPzVo> headers;

    /**
     * 行数据
     */
    private List<EmpSkillRowVo> rows;
}
