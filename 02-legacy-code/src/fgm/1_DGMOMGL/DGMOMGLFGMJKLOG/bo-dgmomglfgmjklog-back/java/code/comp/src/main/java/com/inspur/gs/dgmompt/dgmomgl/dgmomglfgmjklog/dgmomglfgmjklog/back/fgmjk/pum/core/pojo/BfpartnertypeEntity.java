package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo;

import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * @author yuguanglu
 * @date 2022年10月18日 20:43
 */
@Data
@Entity
@Table(name = "bfpartnertype")
public class BfpartnertypeEntity {

    @Id
    String id;

    String code;

    String name_chs;
}
