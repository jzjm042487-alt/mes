package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto;

import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.entity.WeldModelingConfig104;
import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: OutSourcingDataDto
 * @projectName code
 * @Description TODO
 * @date 2025年04月26日 11:34
 */
@Data
public class DispatchAndWeldConfigDto {
    /**
     * 派工单ID
     */
    private String dispatchOrderId;
    private String caftFileNos;
    private String materialCode;
    private String componentDrawingNumber;
    /**
     * 104焊缝配置ids
     */
    private List<WeldModelingConfig104> weldModelingConfigs;
}
