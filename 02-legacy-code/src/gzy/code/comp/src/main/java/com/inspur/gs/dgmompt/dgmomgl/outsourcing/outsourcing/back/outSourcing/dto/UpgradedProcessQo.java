package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto;

import lombok.Data;

/**
 * @author guozy
 * @title: OutSourcingDataDto
 * @projectName code
 * @Description TODO
 * @date 2025年04月26日 11:34
 */
@Data
public class UpgradedProcessQo {
    /**
     * 0:相同,1:新增,2:删除
     */
    private Integer status;
    /**
     * 旧文件号
     */
    private String craftFileNumbers;
    /**
     * 新文件号
     */
    private String newCraftFileNumbers;
    /**
     * 升版版本号
     */
    private String upGradedVersion;
    /**
     * 当前版本号
     */
    private String curVersion;
}
