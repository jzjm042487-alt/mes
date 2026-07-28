package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo;

import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * @program: jtgk-dfdq-pum
 * @description:
 * @author: LiuXu
 * @create: 2025-03-19 11:04
 **/
@Data
@Entity
@Table(name = "BFCODEITEMS")
public class DecBfcodeitemsDTO {

    @Id
    String id;

    String code;

    String name_chs;

    String state_isenabled;

    String setid;
}
