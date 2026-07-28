package com.yuejun.springboot.lj.automaticWeldingPao.vo;

import com.yuejun.springboot.lj.automaticWeldingPao.entity.ExtensionForm;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2024/4/18$
 * @see
 */
@Data
public class ExtensionFormVo {
    List<ExtensionForm> extensionForms;
    private BigDecimal qty;
}
