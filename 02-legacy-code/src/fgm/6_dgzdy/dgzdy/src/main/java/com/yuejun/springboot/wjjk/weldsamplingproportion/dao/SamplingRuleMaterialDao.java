package com.yuejun.springboot.wjjk.weldsamplingproportion.dao;

import java.util.List;

public class SamplingRuleMaterialDao {
    private String id;
    private String name;
    private List<SamplingRuleMaterialDao> children;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<SamplingRuleMaterialDao> getChildren() {
        return children;
    }

    public void setChildren(List<SamplingRuleMaterialDao> children) {
        this.children = children;
    }
}
