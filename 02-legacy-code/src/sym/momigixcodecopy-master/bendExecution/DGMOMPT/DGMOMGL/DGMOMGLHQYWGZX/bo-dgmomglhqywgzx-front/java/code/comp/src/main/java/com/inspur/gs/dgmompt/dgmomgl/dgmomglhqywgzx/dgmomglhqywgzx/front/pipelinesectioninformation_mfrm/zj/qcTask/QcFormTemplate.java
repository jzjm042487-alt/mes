package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.qcTask;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.conver.TypeConversion;
import lombok.Data;

/**
 * @author guozy
 * @title: QcFormTemplate
 * @date 2023年11月10日 13:31
 */
@Data
public class QcFormTemplate {
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    private String name;
}
