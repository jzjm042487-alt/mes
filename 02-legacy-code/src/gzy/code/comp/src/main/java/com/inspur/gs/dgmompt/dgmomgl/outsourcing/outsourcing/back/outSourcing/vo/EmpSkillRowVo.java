package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;

/**
 * @author guozy
 * @date 2025年04月26日 11:35
 */
@Data
public class EmpSkillRowVo {
    private String empCode;    // 工号
    private String empName;    // 姓名
    private String bzmc;    // 班组名称
    private String bzId;    // 班组ID

    private Map<String, String> skills = new HashMap<>();
}
