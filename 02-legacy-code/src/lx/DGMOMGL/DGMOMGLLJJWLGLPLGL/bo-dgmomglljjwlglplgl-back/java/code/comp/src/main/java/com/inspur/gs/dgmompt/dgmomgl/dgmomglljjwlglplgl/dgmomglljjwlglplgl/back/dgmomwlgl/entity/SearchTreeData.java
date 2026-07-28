package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class SearchTreeData {
    private String label;
    private String value;
    private List<SearchTreeData> children;
    private BigDecimal zjlxh;
    private String craftfilenumber;
}
