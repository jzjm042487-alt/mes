package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.codeFormation.vo;

import lombok.Data;

import java.util.List;

/**
 * @Author sym
 * @name RecallNumber
 * @title null.java
 * @Date 2024:06:21 09:53:48
 **/
@Data
public class RecallNumber {
    //编号编制id
    private String mainId;
    private List<String> childIds;
}
