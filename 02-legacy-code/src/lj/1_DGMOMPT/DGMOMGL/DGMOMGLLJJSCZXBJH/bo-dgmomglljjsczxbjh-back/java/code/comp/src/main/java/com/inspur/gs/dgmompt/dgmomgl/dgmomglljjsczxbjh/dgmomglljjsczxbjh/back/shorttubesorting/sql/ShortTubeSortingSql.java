package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.shorttubesorting.sql;

import lombok.extern.slf4j.Slf4j;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/17$
 * @see
 */
@Slf4j
public class ShortTubeSortingSql {
    public static final String getExtensionTypeSql = "SELECT DISTINCT " +
            "  bl.MOMJCID, " +
            "  jh.MOMSPELLINGDETAIL " +
            "FROM " +
            "  DGMOMPTDGMOMGLSYMDGBL bl " +
            "  LEFT JOIN DGMOMPTDGMOMGLLJSCZXJCBJH jh ON bl.MOMJCID = jh.MOMBATNO " +
            "WHERE " +
            "  bl.MOMPRODUCTIONLINEID = ?" +
            "  AND jh.MOMDATASTATE = '0' " +
            "  AND jh.MOMBATNO IS NOT NULL " +
            "  AND bl.MOMDATASTATE = '0'"+
            "  AND bl.MOMTASKSTATE = '0' ";
    public static final String getCountTotalSql = "SELECT " +
            "  count(DISTINCT MOMPALLETNO) " +
            "FROM " +
            "  DGMOMPTDGMOMGLSYMDGBL " +
            "WHERE " +
            "  MOMDATASTATE = '0' " +
            "  AND MOMJCID = ? " +
            "  AND MOMPALLETNO IS NOT NULL";
    public static final String getCurrentSql =
            " SELECT " +
            " MIN(MOMPALLETNO) " +
            " FROM " +
            " DGMOMPTDGMOMGLSYMDGBL " +
            " WHERE MOMDATASTATE = '0' " +
            " AND MOMJCID = ? " +
            " AND MOMTASKSTATE = '0'";
    public static final String getLimitSql ="SELECT " +
            "  count(DISTINCT MOMPIPESEGNUM) " +
            "FROM " +
            "  DGMOMPTDGMOMGLSYMDGBL t " +
            "WHERE " +
            "  MOMDATASTATE = '0' " +
            "  AND MOMJCID = ? " +
            "  AND MOMTASKSTATE = '0' " +
            "  AND MOMPALLETNO = ?";
    public static final String getDataSql="SELECT " +
            "  MOMLEFTCHAMFER, " +
            "  MOMRIGHTCHAMFER, " +
            "  MOMMATERIAL, " +
            "  MOMLENTH, " +
            "  MOMSPECIFICATIONS, " +
            "  MOMPIPESEGNUM " +
            "FROM " +
            "  DGMOMPTDGMOMGLSYMDGBL t " +
            "WHERE " +
            "  MOMDATASTATE = '0' " +
            "  AND MOMJCID = ? " +
            "  AND MOMTASKSTATE = '0' " +
            "  AND MOMPALLETNO = ?" +
            "  ORDER BY MOMPIPESEGNUM ";
    public static final String updateSql="UPDATE DGMOMPTDGMOMGLSYMDGBL SET MOMTASKSTATE = '1' WHERE MOMJCID = ? and  momPalletNo=?";
}
