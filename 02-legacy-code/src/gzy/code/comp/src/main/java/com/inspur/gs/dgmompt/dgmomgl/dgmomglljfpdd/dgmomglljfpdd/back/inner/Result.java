package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner;

import lombok.Data;

/**
 * @author guozy
 * @title: Result
 * @projectName code
 * @Description TODO
 * @date 2023年07月26日 18:46
 */
@Data
public class Result {
    private Integer Code = 200;
    private String Message = "";
    public Result(){}
    public Result(Integer code, String message) {
        this.Code = code;
        this.Message = message;
    }
}
