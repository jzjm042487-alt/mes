package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * @author: liuzhengjian
 * @date: 2020/9/22 6:10 下午
 * @description: MDM请求接口时参数 实际为名称为Parameters的集合 作为泛型提供给所有的接口
 */
public class DisDataStrsDTO<T> {

    /**
     * MDM请求是名称为Parameters的集合
     * @JsonProperty("Parameters") 用于将对象属性与JSON字符串映射起来
     */
    @JsonProperty("Parameters")
    private List<T> parameters;

    public List<T> getParameters() {
        return parameters;
    }

    public void setParameters(List<T> parameters) {
        this.parameters = parameters;
    }

    @Override
    public String toString() {
        return "DisDataStrsDTO{" +
                "parameters=" + parameters +
                '}';
    }
}
