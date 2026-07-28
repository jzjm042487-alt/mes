package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 分配记录
 */
@Data
public class AllocateRecode {
    private String id;
    /**
     * 分配人
     */
    private String momallocator;
    /**
     * 分配时间
     */
    private String momallocatortime;
    /**
     * 参与人数
     */
    private BigDecimal momparticipantnumber;
    /**
     * 版本
     */
    private String momversion;
    /**
     * 本次参与工时
     */
    private BigDecimal momworkedhour;
    /**
     * 分配详情
     */
    private List<AllocateRecodeDetail> detailList;
    private String parentid;
    private String bccygs;
}
