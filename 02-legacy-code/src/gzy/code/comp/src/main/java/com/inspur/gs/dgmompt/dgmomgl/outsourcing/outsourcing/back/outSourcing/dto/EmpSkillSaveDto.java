package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto;

import lombok.Data;

import java.util.Map;

/**
 * @author guozy
 * @date 2025年04月26日 11:35
 */
@Data
public class EmpSkillSaveDto {
    /**
     * 员工工号
     */
    private String empCode;

    /**
     * 员工姓名
     */
    private String empName;
    /**
     * 班组ID
     */
    private String bzId;

    /**
     * 技能字典
     * Key:   三级工序ID
     * Value: 评定的技能等级（例如 "S", "A", "B", "C", "D", "N"）
     */
    private Map<String, String> skills;
}
