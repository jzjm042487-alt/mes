package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzdhzyxq.dgmomglljjzdhzyxq.back.dgmomglljzdhzy.mapping;

/**
 * @author LJ
 * @date 2023/11/27$
 * @see
 */
public class TeamSqlData {
    public String getUsersSql(Integer pageSize,Integer currentPage){
        StringBuilder datasql=new StringBuilder(sql);
        if(pageSize!=null&&currentPage!=null){

            datasql.insert(0,"SELECT " +
                    "  id," +
                    " MOMTEAMNAME," +
                    " MOMUSERNAME," +
                    " TEAMID " +
                    " FROM ( select d.*,ROWNUM r from (");
            datasql.append(
                    ") d " +
                    "WHERE" +
                    " ROWNUM <=  " + pageSize * currentPage +
                    ") dk " +
                    " WHERE" +
                    " dk.R >=" + (pageSize * (currentPage - 1) + 1));
        }
        return datasql.toString();
    }
    public String getUsersTotalitySql(){

        StringBuilder datasql=new StringBuilder(sql);
        datasql.insert(0,"select count(*)  from (");
        datasql.append(" )");
        return datasql.toString();
    }
    public static  final String sql = "SELECT DISTINCT " +
            " users.MOMEMPLOYEEID id," +
            " team.MOMTEAMNAME," +
            " team.id teamid," +
            " gusers.NAME_CHS MOMUSERNAME " +
            " FROM " +
            " DGMOMPTDGMOMGLHQYBZGL team," +
            " DGMOMPTABOUTUSERS users," +
            " GSPUSER gusers" +
            " WHERE " +
            " team.momdatastate = '0' " +
            " AND team.id = users.PARENTID " +
            " AND gusers.id=users.MOMEMPLOYEEID" +
            " AND users.PARENTID = ( SELECT PARENTID FROM DGMOMPTABOUTUSERS WHERE momdatastate='0' and MOMEMPLOYEEID = ? )";
}
