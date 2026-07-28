package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.sql.Timestamp;

/**
 * @program: jtgk-dfdq-pum
 * @description: DecWorkConnectionEntity
 * @author: LiuXu
 * @create: 2022-04-11 16:27
 **/
@Entity
@Table(name = "DECWORKCONNECTION")
public class DecWorkConnectionEntity {
    @Id
    private String id;
    /**
     * 人员代码
     */
    private String userId;
    /**
     * 人员名称
     */
    private String userName;

    /**
     * 所属组织
     */
    private String orgId;

    /**
     * 兼岗部门
     */
    private String jgOrgId;
    /**
     * 兼岗位
     */
    private String pPost;

    /**
     *类型
     */
    private String type;

    /**
     *实际变动日期
     */
    private String startTime;

    /**
     *变动结束日期
     */
    private String endTime;

    /**
     * 创建时间
     */
    private String creatTime;

    /**
     * 最后修改时间
     */
    private String lastChangeTime;

    /**
     * 状态
     *  1 启用
     *  2 冻结
     */
    private String state;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getOrgId() {
        return orgId;
    }

    public void setOrgId(String orgId) {
        this.orgId = orgId;
    }

    public String getJgOrgId() {
        return jgOrgId;
    }

    public void setJgOrgId(String jgOrgId) {
        this.jgOrgId = jgOrgId;
    }

    public String getpPost() {
        return pPost;
    }

    public void setpPost(String pPost) {
        this.pPost = pPost;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getCreatTime() {
        return creatTime;
    }

    public void setCreatTime(String creatTime) {
        this.creatTime = creatTime;
    }

    public String getLastChangeTime() {
        return lastChangeTime;
    }

    public void setLastChangeTime(String lastChangeTime) {
        this.lastChangeTime = lastChangeTime;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    @Override
    public String toString() {
        return "DecWorkConnectionEntity{" +
                "id='" + id + '\'' +
                ", userId='" + userId + '\'' +
                ", userName='" + userName + '\'' +
                ", orgId='" + orgId + '\'' +
                ", jgOrgId='" + jgOrgId + '\'' +
                ", type='" + type + '\'' +
                ", pPost='" + pPost + '\'' +
                ", startTime='" + startTime + '\'' +
                ", endTime='" + endTime + '\'' +
                ", creatTime='" + creatTime + '\'' +
                ", lastChangeTime='" + lastChangeTime + '\'' +
                ", state='" + state + '\'' +
                '}';
    }
}
