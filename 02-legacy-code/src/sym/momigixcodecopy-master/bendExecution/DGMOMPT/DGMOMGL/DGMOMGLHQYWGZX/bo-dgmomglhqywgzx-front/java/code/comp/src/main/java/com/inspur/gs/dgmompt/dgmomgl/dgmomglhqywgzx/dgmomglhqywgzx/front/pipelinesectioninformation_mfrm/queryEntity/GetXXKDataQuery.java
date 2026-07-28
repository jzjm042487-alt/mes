package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.queryEntity;

import lombok.Data;

/**
 * @Author sym
 * @name GetXXKDataQuery
 * @title null.java
 * @Date 2024:04:09 17:46:55
 **/
@Data
public class GetXXKDataQuery {
    //工号
    private String jobNumber;
    //部件图号
    private String partNumber;
    //零件图号
    private String componentNumber;
    //零件类别（在制品形式）
    private String ljlb;
    //工厂ID
    private String cgId;
    //批次号
    private String momBatchNo;

}
