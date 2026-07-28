package com.yuejun.springboot.lj.processDataExport.entity.dto;

import com.yuejun.springboot.lj.processDataExport.entity.ProcessData;
import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @date 2025/4/7$
 * @see
 */
@Data
public class ProcessDataDto {
    private List<ProcessData> processDataList;
}
