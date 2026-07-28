package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

import javax.ws.rs.FormParam;
import java.util.List;

/**
 * @author LJ
 * @date 2023/7/4$
 * @see
 */
@Data
public class QueryVo {
    private String momJobNumber;
    private String momPartsDrawingNumber;
    private List<String> momfullset;
    private List<String> dischargeStatus;
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    private String momYear;
    private String momMonth;
    /**
     * 落料单导入状态
     */
    private String blankingimportStatus;
    /**
     * 原料导入状态
     */
    private String materialimportStatus;
    /**
     * 工厂短名
     */
    private String momfactoryshortname;
    /**
     * 筒身排料状态
     */
    private List<String> barrellayoutstatus;
    /**
     * 编制状态  0或null：未编制  1：编制中  2：已编制
     */
    private String compilationStatus;
    /**
     * 计划年度
     */
    private String planyear;
    /**
     * 计划月度
     */
    private String planmonth;
    /**
     * 资料解析状态-0: 资料未解析,1: 零件清单已解析,2: 工艺路线已解析,
     */
    private String materialparsestatus;
    /**
     * 每页条数
     */
    private Integer limitlength;
    /**
     * 当前页数
     */
    private Integer startpage;
    private String id;
    private List<String> ids;

}
