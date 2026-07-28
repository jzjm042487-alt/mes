package com.yuejun.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 随试件ID + 层级编码，用于工序物料消耗解析的批量管圈查询
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SsbjLevelPair {
    private String momssbjguid;
    private String momlevelcode;
}
