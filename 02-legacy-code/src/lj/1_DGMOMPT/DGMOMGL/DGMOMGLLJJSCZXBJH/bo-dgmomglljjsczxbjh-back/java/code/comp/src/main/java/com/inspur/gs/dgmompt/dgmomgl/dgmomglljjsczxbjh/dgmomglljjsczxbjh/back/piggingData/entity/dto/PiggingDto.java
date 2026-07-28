package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.piggingData.entity.dto;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.piggingData.entity.PiggingDetail;
import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @date 2025/5/16$
 * @see
 */
@Data
public class PiggingDto {
    private String id;
    private String momJobNumber;//工号
    private String momPartDrawNo;//部件号
    private String momPartDrawName;//部件名称
    private String momProjectPlan;//项目时间
    private String momWorkShopId;
    /**
     * 页码
     */
    private Integer pageSize;
    /**
     * 当前页
     */
    private Integer currentPage;
    private String status;//0:工号 1:部件号
    private String starttime;
    private String endtime;
    private List<PiggingDetail> piggingDetails;
}
