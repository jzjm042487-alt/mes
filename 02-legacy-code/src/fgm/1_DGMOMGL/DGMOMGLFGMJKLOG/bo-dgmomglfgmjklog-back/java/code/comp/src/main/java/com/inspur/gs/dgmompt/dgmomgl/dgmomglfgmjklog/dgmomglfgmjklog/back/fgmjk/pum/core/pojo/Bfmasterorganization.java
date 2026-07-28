package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo;

import com.alibaba.fastjson.annotation.JSONField;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
* @Description:
* @Param:
* @return:
* @Author: LiuXu
* @Date: 2022/9/22
*/

@Entity
@Table(name = "bfmasterorganization")
public class Bfmasterorganization {

  @Id
  @JSONField(name = "ID")
  private String id;
  @JSONField(name = "CODE")
  private String code;
  @JSONField(name = "NAME_CHS")
  private String nameChs;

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

  public String getNameChs() {
    return nameChs;
  }

  public void setNameChs(String nameChs) {
    this.nameChs = nameChs;
  }
}
