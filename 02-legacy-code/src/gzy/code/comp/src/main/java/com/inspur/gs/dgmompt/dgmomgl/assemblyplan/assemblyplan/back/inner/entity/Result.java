package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author guozy
 * @title: Result
 * @projectName code
 * @Description TODO
 * @date 2024年03月08日 15:45
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Result {
    private Integer code = 200;
    private String message = "success";
}
