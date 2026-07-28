package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.sql;

import lombok.extern.slf4j.Slf4j;

/**
 * @author LJ
 * @DESC
 * @date 2026/6/24$
 * @see
 */
@Slf4j
public class MaterialManagementSql {
    public static final String updateYCLStateSql = "update DGMOMPTMOMGLLJWLGLPLYCLB set MomDataState='1' where id =?";

    public static final String insertYCLDataSql = "INSERT INTO DGMOMPTMOMGLLJWLGLPLYCLB (id, MOMPLJLBID, MOMMATERIALQUALITY,MOMSPECIFICATIONS,MOMLENGTH,MOMROOTNUMBER,MOMOUTSIDEDIAMETER" +
            ",MOMWALLTHICKNESS,MOMISUSE,momisextended,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON,MomDataState" +
            ") VALUES" +
            " (?,?,?,?,?,?,?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),'0')";
    public static final String updateYCLDataSql = "update DGMOMPTMOMGLLJWLGLPLYCLB " +
            "set MOMLENGTH=?,MOMROOTNUMBER=?, MOMCREATEEDIT_LASTCHANGEDBY = ?,MOMCREATEEDIT_LASTCHANGEDON = TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') " +
            "where id=? ";
}
