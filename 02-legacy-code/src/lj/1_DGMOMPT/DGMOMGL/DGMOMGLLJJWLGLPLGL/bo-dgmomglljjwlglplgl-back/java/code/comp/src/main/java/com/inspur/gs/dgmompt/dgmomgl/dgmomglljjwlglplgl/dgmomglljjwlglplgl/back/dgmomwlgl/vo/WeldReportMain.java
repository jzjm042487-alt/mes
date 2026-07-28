package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

import java.util.List;

/**
 * 报工焊接主表
 */
@Data
public class WeldReportMain {
    /** 主表ID（编辑时传入） */
    private String id;
    /** 派工单ID */
    private String dispatchingOrderId;
    /** 支撑文件及焊材 */
    private String momzcwjandhc;
    /** 焊材类型 */
    private String momMaterialName;
    /** 焊材牌号 */
    private String momMark;
    /** 焊材规格 */
    private String momSpecifications;
    /** 提交人 */
    private String submitter;
    /** 提交时间 */
    private String submitTime;
    /** 制造分厂 */
    private String manufactureBranch;
    /** 班组长 */
    private String teamLeader;
    /** 单据状态 */
    private String billstatus;
    /** 焊接类型（0：自动焊  1：手工焊） */
    private String weldType;
    /** 创建人 */
    private String createdby;
    /** 创建时间 */
    private String createdon;
    /** 焊接基础参数列表 */
    private List<WeldBaseParam> weldBaseParamList;
    /** 实际焊接参数记录列表 */
    private List<WeldActualParam> weldActualParamList;
    /** 分页大小 */
    private Integer pageSize;
    /** 当前页码 */
    private Integer currentPage ;
    /** 修改人 */
    private String lastChangedby;
    /** 修改时间 */
    private String lastChangedon;
    /** 工号 */
    private String jobNumber;
    /** 部件图号 */
    private String partsDrawingNumber;
}
