package com.yuejun.springboot.lj.dgmomglljckglslcrk.entity.dto;

import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2026/6/11$
 * @see
 */
@Data
public class MaterialDataDto {
    private String momDispatchOrderId;
    private String momWpsNumber;
    private List<String> materialIds;
}
