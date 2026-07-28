package com.yuejun.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 部件类型批量更新项（用于 Oracle CASE WHEN 批量更新）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PartTypeUpdateItem {
    private String name;
    private String type;
}
