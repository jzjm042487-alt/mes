package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.qcTask;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.TypeConversion;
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
