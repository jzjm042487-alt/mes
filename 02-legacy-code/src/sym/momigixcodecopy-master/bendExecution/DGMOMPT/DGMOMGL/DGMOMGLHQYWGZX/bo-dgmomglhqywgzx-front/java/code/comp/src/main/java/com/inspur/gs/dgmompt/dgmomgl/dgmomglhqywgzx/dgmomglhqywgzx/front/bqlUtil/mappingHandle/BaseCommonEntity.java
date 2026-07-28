package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bqlUtil.mappingHandle;

import lombok.Data;

import java.io.Serializable;

/**
 * @author guozy
 * @title: BaseEntity
 * @projectName code
 */
@Data
public class BaseCommonEntity implements Serializable {
    private String id;
    /**
     * 项目名称
     */
    private String projectName;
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
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 零件名称
     */
    private String componentDrawingName;

}
