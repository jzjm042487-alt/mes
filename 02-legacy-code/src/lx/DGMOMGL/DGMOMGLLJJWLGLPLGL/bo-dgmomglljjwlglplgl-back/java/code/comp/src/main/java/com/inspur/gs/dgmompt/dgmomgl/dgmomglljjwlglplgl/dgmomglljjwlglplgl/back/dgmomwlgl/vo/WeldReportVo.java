package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

import java.util.List;

/**
 * 焊接报工VO（用于新增自动焊/手工焊）
 */
@Data
public class WeldReportVo {

    /** 报工焊接主表信息 */
    private WeldReportMain weldReportMain;

    /** 焊接基础参数列表（一个主表对应多条基础参数） */
    private List<WeldBaseParam> weldBaseParamList;

    /** 直接关联主表的实际焊接参数记录列表 */
    private List<WeldActualParam> weldActualParamList;
}
