package com.yuejun.springboot.lj.grooveFeeding103.entity.dto;

import com.yuejun.springboot.fgmjk.util.PageSqlUtil;
import com.yuejun.springboot.fgmjk.util.PageUtil;
import com.yuejun.springboot.mapper.PublicEntity;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @DESC
 * @date 2025/12/16$
 * @see
 */
@Data
public class GrooveFeedingDto extends PublicEntity {
    //工号
    private String momJobNumber;
    //部件图号
    private String momPartDrawNo;
    //是否自动
    private String momAuto;
    //长度
    private BigDecimal momLength;
}
