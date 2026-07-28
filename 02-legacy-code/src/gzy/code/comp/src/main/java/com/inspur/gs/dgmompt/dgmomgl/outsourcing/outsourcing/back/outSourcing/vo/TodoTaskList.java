package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo;

import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Association;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Query;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.TypeConversion;
import lombok.Data;

import java.sql.Timestamp;

/**
 *
 * ret.put("nmisWebUrl", URL);//点击的url
 * ret.put("GZMSNAME", "PMS系统");//系统名称
 *
 *
 * ret.put("KSRQ1", FromDate);//形如 2025-09-24 19:42:07 的字符串
 * ret.put("BZSQID", Id);//ID或者UUID的字符串
 * ret.put("FQRYNAME", "张三");//发起人姓名
 * ret.put("TITLE", Type+":"+Title);//显示的标题
 * @author guozy
 * @date 2025年04月26日 11:35
 */
@Data
public class TodoTaskList {
    /**
     * url
     */
    private String url;
    /**
     * 系统
     */
    private String gzmsName;
    /**
     * 发起时间
     */
    @TypeConversion(query = @Query(source = Timestamp.class,target = String.class,association = @Association(regular = "yyyy-MM-dd HH:mm:ss")))
    private String fromDate;
    /**
     * 发起人姓名
     */
    private String fqryName;
    /**
     * 标题
     */
    private String title;
    /**
     * 标题
     */
    private String id;

}
