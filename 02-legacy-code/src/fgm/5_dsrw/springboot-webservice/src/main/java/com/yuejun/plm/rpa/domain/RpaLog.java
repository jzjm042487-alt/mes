package com.yuejun.plm.rpa.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.Date;

/**
 * @author guozy
 * @title: RpaLog
 * @projectName springboot-webservice
 * @Description TODO
 * @date 2024年09月24日 10:04
 * id、单据名称、状态（0失败1成功）、操作参数json字符串、失败原因描述、时间
 */
@Data
@TableName(value = "RpaLog")
public class RpaLog {
    @NotEmpty
    /**
     * id
     */
    private String id;
    @NotEmpty
    /**
     * 单据名称
     */
    private String name;
    @NotEmpty
    /**
     * 状态
     */
    private String reqStatus;
    @NotEmpty
    /**
     * 操作参数json字符串
     */
    private String reqParam;
    /**
     * 失败原因描述
     */
    private String reason;
    /**
     * 时间(不用传)
     */
    private Date logDate = new Date();
}
