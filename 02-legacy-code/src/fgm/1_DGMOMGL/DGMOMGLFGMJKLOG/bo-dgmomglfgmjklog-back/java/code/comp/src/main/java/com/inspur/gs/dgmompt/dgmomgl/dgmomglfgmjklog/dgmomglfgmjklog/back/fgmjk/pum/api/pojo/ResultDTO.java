package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

/**
 * @author: liuzhengjian
 * @date: 2020/9/19 6:40 下午
 * @description: 接口返回值数据传输类 接口返回值封装成返回值类
 */
// 如果属性为空则当前属性字段不显示
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class ResultDTO {
    /**
     * 结果标志位
     * S成功，F失败，E报文格式失败
     */
    private String result;
    /**
     * 具体失败明细
     * key为分发数据id，value为该数据处理成功或者失败的字符串提示。
     * 处理成功的数据，value设置为空，或者不在map中设置当前key。
     * 处理失败的数据，value设置具体从提示信息。
     */
    @JsonProperty(value = "Parameters")
    private Map<String,String> parameters;

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public Map<String, String> getParameters() {
        return parameters;
    }

    public void setParameters(Map<String, String> parameters) {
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
