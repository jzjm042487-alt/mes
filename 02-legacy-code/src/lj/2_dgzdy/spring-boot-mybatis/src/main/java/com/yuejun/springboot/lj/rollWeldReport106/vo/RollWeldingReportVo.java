package com.yuejun.springboot.lj.rollWeldReport106.vo;

import com.yuejun.springboot.lj.rollWeldReport106.entity.ComponentReportData;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2025/5/13$
 * @see
 */
@Data
public class RollWeldingReportVo {
    private String id;//派工单id
    private BigDecimal reportQty;//报工数量
    private String userIds;
}
