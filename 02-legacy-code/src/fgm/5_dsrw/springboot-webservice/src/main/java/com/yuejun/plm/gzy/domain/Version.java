package com.yuejun.plm.gzy.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.util.Date;

/**
 * @author guozy
 * @title: Version
 * @projectName springboot-webservice
 * @Description TODO
 */
@Data
public class Version {
    @TableField(value = "Version")
    private Date version = new Date();
}
