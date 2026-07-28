package com.yuejun.springboot.lj.processDataExport.entity;

import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @date 2025/4/7$
 * @see
 */
@Data
public class ProcessData {
    private String ids;
    private String momPartDrawNo;
    private String momCompDrawNo;
    private String momSeqNos;
    private String momStatus;
    private List<ProcessDataDetail> details;
}
