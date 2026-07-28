package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo;/**
 * @author yugugnglu
 * @date 2022/7/19
 * @apiNote
 */

import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * @author yuguanglu
 * @date 2022年07月19日 10:24
 */

@Data
@Entity
@Table(name = "bfnationalandregionaldict")
public class BfnationaEntity {

    @Id
    String id;

    String twoCharCode;
}
