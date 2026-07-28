package com.yuejun.springboot.lj.rollweldingplan106.entity;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import javax.validation.constraints.NotNull;

/**
 * @author LJ
 * @date 2025/9/3$
 * @see
 */
@Data
public class User {
    @ExcelProperty("名称")
    @NotNull(message = "名称不能为空")
    private String name;
    @ExcelProperty("密码")
    private String password;
}
