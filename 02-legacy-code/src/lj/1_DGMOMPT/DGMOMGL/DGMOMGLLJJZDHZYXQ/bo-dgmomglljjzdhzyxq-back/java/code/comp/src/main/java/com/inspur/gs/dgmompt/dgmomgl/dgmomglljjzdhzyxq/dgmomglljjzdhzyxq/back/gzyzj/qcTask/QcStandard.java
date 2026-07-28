package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzdhzyxq.dgmomglljjzdhzyxq.back.gzyzj.qcTask;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzdhzyxq.dgmomglljjzdhzyxq.back.gzyzj.conver.TypeConversion;
import lombok.Data;

/**
 * @author guozy
 * @title: QcStandard
 * @date 2023年11月10日 13:31
 */
@Data
public class QcStandard {
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    @TypeConversion(dataPropertyName = "momLevelName")
    private String name;
}
