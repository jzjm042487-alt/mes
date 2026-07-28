package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * @author: luodonglong
 * @date: 2022/01/14 4:13 下午
 * @description: 往来单位表，用于处理自定义字段
 */
@Data
@Entity
@Table(name = "bfpartner")
public class PartnerCustomFiledEntity {
    @Id
    @Column(name = "id")
    private String id;

    @Column(name = "plaintext1")
    private String plaintext1;

    @Column(name = "plaintext2")
    private String plaintext2;

    @Column(name = "plaintext3")
    private String plaintext3;

    @Column(name = "plaintext4")
    private String plaintext4;

    @Column(name = "plaintext5")
    private String plaintext5;

    @Column(name = "referid1")
    private String referid1;
}
