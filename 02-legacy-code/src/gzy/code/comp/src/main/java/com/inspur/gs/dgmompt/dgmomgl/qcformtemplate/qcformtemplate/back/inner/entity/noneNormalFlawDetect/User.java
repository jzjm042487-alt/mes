package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.noneNormalFlawDetect;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

/**
 * @author guozy
 * @title: User
 * @projectName code
 * @Description TODO
 * @date 2023年10月29日 15:50
 */
@Data
public class User {
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    @TypeConversion(dataPropertyName = "Name")
    private String name;
    @TypeConversion(dataPropertyName = "Code")
    private String code;
}
