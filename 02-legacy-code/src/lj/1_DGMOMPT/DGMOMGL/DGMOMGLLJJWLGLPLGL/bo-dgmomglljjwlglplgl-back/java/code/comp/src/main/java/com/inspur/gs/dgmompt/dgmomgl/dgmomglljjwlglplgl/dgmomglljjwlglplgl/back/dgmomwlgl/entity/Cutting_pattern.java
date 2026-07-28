package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import java.util.List;

/**
 * @author LJ
 * @date 2023/7/19$
 * @see
 */
public class Cutting_pattern {
    private String length;
    private List<Cutting_model> cutting_model;
    private String cut_method_number;
    private String trimloss;
    private String number;
    private String blade_margin;

    public String getBlade_margin() {
        return blade_margin;
    }

    public void setBlade_margin(String blade_margin) {
        this.blade_margin = blade_margin;
    }

    public String getLength() {
        return length;
    }

    public void setLength(String length) {
        this.length = length;
    }

    public List<Cutting_model> getCutting_model() {
        return cutting_model;
    }

    public void setCutting_model(List<Cutting_model> cutting_model) {
        this.cutting_model = cutting_model;
    }

    public String getCut_method_number() {
        return cut_method_number;
    }

    public void setCut_method_number(String cut_method_number) {
        this.cut_method_number = cut_method_number;
    }

    public String getTrimloss() {
        return trimloss;
    }

    public void setTrimloss(String trimloss) {
        this.trimloss = trimloss;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }
}
