package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import java.util.List;

/**
 * @author LJ
 * @date 2023/719$
 * @see
 */
public class DischargeServiceResult {
    private String case_name;
    private String Plan_Id;
    private String material;
    private String specifications;
    private String result_util_rate;
    private List<Cutting_pattern> Cutting_patterns;
    private List<Remain_stocks> remain_stocks;
    private String GeneralInfo;

    public String getCase_name() {
        return case_name;
    }

    public void setCase_name(String case_name) {
        this.case_name = case_name;
    }

    public String getPlan_Id() {
        return Plan_Id;
    }

    public void setPlan_Id(String plan_Id) {
        Plan_Id = plan_Id;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getSpecifications() {
        return specifications;
    }

    public void setSpecifications(String specifications) {
        this.specifications = specifications;
    }

    public String getResult_util_rate() {
        return result_util_rate;
    }

    public void setResult_util_rate(String result_util_rate) {
        this.result_util_rate = result_util_rate;
    }

    public List<Cutting_pattern> getCutting_patterns() {
        return Cutting_patterns;
    }

    public void setCutting_patterns(List<Cutting_pattern> cutting_patterns) {
        Cutting_patterns = cutting_patterns;
    }

    public List<Remain_stocks> getRemain_stocks() {
        return remain_stocks;
    }

    public void setRemain_stocks(List<Remain_stocks> remain_stocks) {
        this.remain_stocks = remain_stocks;
    }

    public String getGeneralInfo() {
        return GeneralInfo;
    }

    public void setGeneralInfo(String generalInfo) {
        GeneralInfo = generalInfo;
    }
}
