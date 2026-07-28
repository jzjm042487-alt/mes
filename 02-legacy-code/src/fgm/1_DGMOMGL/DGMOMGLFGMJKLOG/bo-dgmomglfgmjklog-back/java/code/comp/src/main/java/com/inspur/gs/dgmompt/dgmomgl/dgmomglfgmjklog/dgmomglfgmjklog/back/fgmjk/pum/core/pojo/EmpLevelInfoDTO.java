package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo;

import com.alibaba.fastjson.annotation.JSONField;

/**
 * @author: liuzhengjian
 * @date: 2020/10/8 9:39 上午
 * @description:
 */
public class EmpLevelInfoDTO {
    /**
     * ID
     */
    @JSONField(name = "ID")
    private String id;

    /**
     * 人员编码
     * MDM下发数据时，增加前缀U
     */
    @JSONField(name = "CODE")
    private String code;

    /**
     * 人员名称
     */
    @JSONField(name = "NAME")
    private String name;

    /**
     * 人员扩展信息-是否需领导干部外出备案 - whetherRecord
     * 未传或传空是默认否
     * TODO 确认这个地方的扩展字段是否为全大写
     */
    @JSONField(name = "WHETHERRECORD")
    private String whetherRecord;

    /**
     * 人员扩展信息-是否公司领导班子成员 - isLeader
     * 未传或传空是默认否
     */
    @JSONField(name = "ISLEADER")
    private String isLeader;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getWhetherRecord() {
        return whetherRecord;
    }

    public void setWhetherRecord(String whetherRecord) {
        this.whetherRecord = whetherRecord;
    }

    public String getIsLeader() {
        return isLeader;
    }

    public void setIsLeader(String isLeader) {
        this.isLeader = isLeader;
    }

    @Override
    public String toString() {
        return "EmpLevelInfoDTO{" +
                "id='" + id + '\'' +
                ", code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", whetherRecord='" + whetherRecord + '\'' +
                ", isLeader='" + isLeader + '\'' +
                '}';
    }
}
