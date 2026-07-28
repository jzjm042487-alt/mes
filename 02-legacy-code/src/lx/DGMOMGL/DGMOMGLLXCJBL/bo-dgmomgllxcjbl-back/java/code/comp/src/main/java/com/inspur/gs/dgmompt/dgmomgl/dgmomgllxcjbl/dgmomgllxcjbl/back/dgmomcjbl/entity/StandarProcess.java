package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxcjbl.dgmomgllxcjbl.back.dgmomcjbl.entity;

import lombok.Data;

/**
 * 标准工序
 */
@Data
public class StandarProcess {

    private String id;
    /**
     * 工序编码
     */
    private String momprocesscode;
    /**
     * 工序内容
     */
    private String momprocesscontent;
    /**
     * 工序名称
     */
    private String momprocessname;
}
