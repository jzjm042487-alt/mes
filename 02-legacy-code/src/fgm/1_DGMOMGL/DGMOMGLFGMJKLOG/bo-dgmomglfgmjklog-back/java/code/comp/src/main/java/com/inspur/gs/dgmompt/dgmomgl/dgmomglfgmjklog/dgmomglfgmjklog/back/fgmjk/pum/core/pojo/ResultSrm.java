package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Map;

/**
 * @program: jtgk-dfdq-pum
 * @description:
 * @author: LiuXu
 * @create: 2023-12-18 14:37
 **/
@Getter
@Setter
public class ResultSrm {
    public boolean success;
    public int code;
    public String message;
    public List<Map> result;
    public String timestamp;
}
