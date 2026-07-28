package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "bfemployeesysuser")
public class Bfemployeesysuser {

  @Id
  private String id;
  private String parentid;
  private String sortorder;
  private String sysuser;


  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }


  public String getParentid() {
    return parentid;
  }

  public void setParentid(String parentid) {
    this.parentid = parentid;
  }


  public String getSortorder() {
    return sortorder;
  }

  public void setSortorder(String sortorder) {
    this.sortorder = sortorder;
  }


  public String getSysuser() {
    return sysuser;
  }

  public void setSysuser(String sysuser) {
    this.sysuser = sysuser;
  }

}
