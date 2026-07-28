package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: OutSourcingDataDto
 * @projectName code
 * @Description TODO
 * @date 2025年04月26日 11:34
 */
@Data
public class ThreeToolsFixturesDto {
    /**
     * 三包数据
     */
    private List<ThreeToolsFixtures> threeToolsFixtures;
    /**
     * 备注
     */
    private String remark;
    private Boolean projectThreeFix = false;
}
