package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.TypeConversion;
import lombok.Data;

import java.util.Date;

/**
 * @author guozy
 * @title: dischargeLog
 * @projectName code
 * @Description TODO
 * @date 2023年07月27日 17:00
 */
@Data
public class DischargeLog {
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    @TypeConversion(ignore = true)
    private Date MomProSchedulReturn;
    @TypeConversion(ignore = true)
    private String MomProSchedulStatue;
    @TypeConversion(ignore = true)
    private byte[] MomReturnResult;
}
