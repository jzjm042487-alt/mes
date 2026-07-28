package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.automaticWeldSpellingNew.entity.dto;




import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.PublicEntity;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/22$
 * @see
 */
@Data
public class AutomaticWeldSpellingNewDto extends PublicEntity {
    private String id;
    private List<String> planTimes;//计划时间
    private String momJobNumber;//工号
    private String momPartsDrawingNumber;//部件图号
    /**
     * 管屏编号
     */
    private String momComponentDrawingNo;
    /**
     * 节距
     */
    private BigDecimal sectionDistance;
    /**
     * 长度
     */
    private BigDecimal tubeLength;
    /**
     * 小屏形式
     */
    private String smallScreenType;
    /**
     * 任务状态
     */
    private String taskStatus;
}
