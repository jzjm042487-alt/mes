package com.yuejun.springboot.lj.completiondataconfirmation.entity.dto;

import com.yuejun.springboot.mapper.PublicEntity;
import lombok.Data;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/24$
 * @see
 */
@Data
public class CompletionDataConfirmationDto extends PublicEntity {
    /**
     * 工号
     */
    private String momJobNumber;
    /**
     * 部件图号
     */
    private String momPartDrawNo;
    /**
     * 订单状态
     */
    private String momOrderStatus;
}
