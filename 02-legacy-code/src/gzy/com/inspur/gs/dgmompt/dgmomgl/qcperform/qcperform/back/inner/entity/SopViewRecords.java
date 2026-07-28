package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

/**
 * @author guozy
 * @Description TODO
 * @date 2023年10月27日 23:48
 */
@Data
public class SopViewRecords {
    /**
     * ID(不传)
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
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 工序编码
     */
    private String processNo;
    /**
     * 工序名称
     */
    private String processName;
    /**
     * 开始查看时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date viewBeginTime;
    /**
     * 结束查看时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date viewEndTime;
    /**
     * sop信息Id
     */
    private String sopInfoId;
}
