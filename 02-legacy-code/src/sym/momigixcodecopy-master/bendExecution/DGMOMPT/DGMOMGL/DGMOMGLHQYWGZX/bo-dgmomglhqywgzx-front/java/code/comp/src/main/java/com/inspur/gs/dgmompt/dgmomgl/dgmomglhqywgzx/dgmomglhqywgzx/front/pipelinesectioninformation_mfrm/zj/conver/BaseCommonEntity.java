package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.conver;

import lombok.Data;

import java.io.Serializable;

/**
 * @author guozy
 * @title: BaseEntity
 * @projectName code
 * @date 2023年06月16日 14:36
 */
@Data
public class BaseCommonEntity implements Serializable {
    @TypeConversion(dataPropertyName = "ID")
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
