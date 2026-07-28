package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commonInterface.dto;

import lombok.Data;

/**
 * @Title: ZLXCLMXDto.java
 * @Description:  质量宣传比明细
 * @author: sym
 * @date: 2026/4/3 17:17
 */
@Data
public class ZLXCLMXDto {
    //子表id
    private String id;
    //子标题
    private String momChildTitle;
    //连接地址
    private String momLinkInformation;
    //图片信息
    private FileInfoDto momPictureId;
    //数据状态  默认false   删除给true
    private Boolean momDataState;
}
