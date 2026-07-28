package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machineWelding102.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/7/12$
 * @see
 */
@Data
public class Flawdetection {
    private String MOMFLAWDETECTIONSTATUS;//探伤状态
    private String MOMDEFECTMESSAGE;//缺陷信息
    private String MOMFLAWDETECTIONTIME;//探伤时间
    private String MOMFLAWDETECTIONWORKER;//探伤人
    private String MOMFLAWDETECTIONLINE;//探伤线
    private String MOMWELDCODE;//焊口编号
    private String QCSTANDARDNAME;//检验标准名称
    private String TASKSTATUS;//评片状态
    private String REPAIRSTATUS;//返修状态
    private String QUALIFIED;//是否合格
    private String IMAGENAME;//照片名称
    private String SCADAREPORT;//是否探伤
    private BigDecimal MOMREPAIRFREQUENCY;//探伤次数
}
