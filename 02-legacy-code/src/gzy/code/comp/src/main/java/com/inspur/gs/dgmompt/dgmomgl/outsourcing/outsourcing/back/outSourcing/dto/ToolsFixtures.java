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
public class ToolsFixtures {
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 部件名称
     */
    private String partsDrawingName;
    /**
     * 工厂短名(101/102/103/201/104/106)
     */
    private String workshop;
    /**
     * 项目名称
     */
    private String projectName;

    /**
     * 工具工装明细
     */
    private List<ToolsFixturesSub> toolsFixturesSubs;
}
