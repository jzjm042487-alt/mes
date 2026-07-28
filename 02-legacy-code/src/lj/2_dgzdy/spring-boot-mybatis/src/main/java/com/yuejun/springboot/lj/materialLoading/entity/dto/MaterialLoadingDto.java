package com.yuejun.springboot.lj.materialLoading.entity.dto;

import lombok.Data;

import java.util.Date;

/**
 * @author LJ
 * @date 2025/9/10$
 * @see
 */
@Data
public class MaterialLoadingDto {
    private String momInOrOutBoundTime;// 发放时间
    private String momLoadingTime;//上料时间
}
