package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo;

import java.util.List;
import java.util.Map;

/**
 * @Description: rpc接口返回封装类
 * @Param:
 * @return:
 * @Author: LiuXu
 * @Date: 2022/5/12
 */
public class RpcResultDTO {
    /**
     * 结果标志位
     */
    private String result;
    /**
     * 返回数据
     */
    private List parameters;

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public List getParameters() {
        return parameters;
    }

    public void setParameters(List parameters) {
        this.parameters = parameters;
    }

    @Override
    public String toString() {
        return "ResultDTO{" +
                "result='" + result + '\'' +
                ", parameters=" + parameters +
                '}';
    }
}
