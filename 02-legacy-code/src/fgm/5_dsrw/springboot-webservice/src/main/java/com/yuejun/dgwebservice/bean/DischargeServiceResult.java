package com.yuejun.dgwebservice.bean;

import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @date 2023/719$
 * @see
 */
@Data
public class DischargeServiceResult {
    private String case_name;
    private String Plan_Id;
    private String material;
    private String specifications;
    private String result_util_rate;
    private List<Cutting_pattern> Cutting_patterns;
    private List<Remain_stocks> remain_stocks;
    private String GeneralInfo;


}
