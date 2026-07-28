package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

import java.util.List;

/**
 * 完工特殊检查dto
 *
 * @author guozy
 * @date 2023年10月27日 23:48
 */
@Data
public class WeldQcRepairDto {
    /**
     * id
     */
    private String id;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 图片1
     */
    private String img1;
    /**
     * 图片2
     */
    private String img2;
    /**
     * 图片3
     */
    private String img3;
    /**
     * 图片4
     */
    private String img4;
    /**
     * 图片5
     */
    private String img5;
    /**
     * 返修明细
     */
    private List<WeldQcRepair> weldQcRepairs;

}
