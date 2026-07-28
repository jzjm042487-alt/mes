package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.flawDetectionSketch.dto;

import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.baseUtil.PageDto;
import lombok.Data;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/25$
 * @see
 */
@Data
public class FlawDetectionSketchDto extends PageDto {
    /**
     * 简图名称
     */
    private String momDiagramName;
    /**
     * 工厂
     */
    private String workshopName;
    /**
     * 部件订单id
     */
    private String momPartOrderId;
}
