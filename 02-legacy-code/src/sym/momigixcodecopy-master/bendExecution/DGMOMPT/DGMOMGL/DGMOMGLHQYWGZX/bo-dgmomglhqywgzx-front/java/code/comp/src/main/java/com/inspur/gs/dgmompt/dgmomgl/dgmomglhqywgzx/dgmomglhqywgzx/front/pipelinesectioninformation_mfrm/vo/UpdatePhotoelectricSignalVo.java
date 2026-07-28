package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo;

import lombok.Data;

/**
 * 更新光电信号
 *
 * @Author sym
 * @name UpdatePhotoelectricSignalVo
 * @title null.java
 * @Date 2024:11:15 15:58:22
 **/
@Data
public class UpdatePhotoelectricSignalVo {
    //任务ID
    private String taskId;
    //光电信号  110=西有料东无料，101西无料东有料，111=东西均有料
    private String photoelectricSignal;
}
