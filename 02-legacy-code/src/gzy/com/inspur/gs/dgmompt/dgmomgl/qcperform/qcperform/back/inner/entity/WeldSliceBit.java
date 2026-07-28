package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.LcpIgnore;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.TypeConversion;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.util.Date;

/**
 * @author guozy
 * @title: WeldSliceBit
 * @projectName code
 * @Description TODO
 * @date 2023年10月29日 15:21
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class WeldSliceBit {
    /**
     * id
     */
    private String id;
    /**
     * 焊缝探伤任务ID
     */
    private String weldQcTaskId;
    /**
     * 片位名称
     */
    private String sliceBitCode;
    /**
     * 片位长度
     */
    private Integer sliceBitLength;
    /**
     * 是否录入(0:未录入,1:已录入)
     */
    private String typeIn;
    /**
     * 是否评片(0:未评,1:已评)
     */
    private String checkIn;
    /**
     * 录入时间
     */
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date typeInTime;
    /**
     * 录入人
     */
    private String typeInWorker;
    /**
     * 评片人
     */
    private String checkInWorker;
    /**
     * 评片时间
     */
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date checkInTime;
    /**
     * 评片结果
     */
    private String checkInResult;
    /**
     * 透照编号
     */
    private String xRayNo;
    /**
     * 所在象限
     */
    private String quadrant;

    @TypeConversion(ignore = true)
    @LcpIgnore
    private Boolean repeatCheckIn;
}
