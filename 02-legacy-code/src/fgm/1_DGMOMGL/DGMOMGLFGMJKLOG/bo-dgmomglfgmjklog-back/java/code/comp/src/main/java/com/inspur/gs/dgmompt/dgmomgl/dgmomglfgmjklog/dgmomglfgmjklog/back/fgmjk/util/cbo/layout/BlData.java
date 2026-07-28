package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.cbo.layout;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.cbo.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: ZdhData
 * @projectName code
 * @Description 备料
 * @date 2023年09月05日 14:10
 */
@Data
public class BlData extends LayOutData {
    @TypeConversion(source = BigDecimal.class,target = String.class)
    private String length;
}
