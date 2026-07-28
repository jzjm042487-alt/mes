package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.grooveFeeding103.sql;


import cn.hutool.core.util.ObjectUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.grooveFeeding103.entity.dto.GrooveFeedingDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;

/**
 * @author LJ
 * @DESC
 * @date 2025/12/16$
 * @see
 */
@Slf4j
public class GrooveFeedingServiceSql {
    //查询坡口上料首页方法
    public static String QueryGrooveFeedingHome(GrooveFeedingDto grooveFeedingDto,String reSql) {
        StringBuilder sql = new StringBuilder(reSql);
        if(StringUtils.isNotEmpty(grooveFeedingDto.getMomAuto())) {
            if("0".equals(grooveFeedingDto.getMomAuto())) {
                if (StringUtils.isNotEmpty(grooveFeedingDto.getMomJobNumber())) {
                    sql.append(" AND pl.MOMJOBNUMBER like '%" + grooveFeedingDto.getMomJobNumber() + "%'");
                }
                if (StringUtils.isNotEmpty(grooveFeedingDto.getMomPartDrawNo())) {
                    sql.append(" AND pl.MOMCOMPONENTDRAWINGNO like '%" + grooveFeedingDto.getMomPartDrawNo() + "%'");
                }
                if (StringUtils.isNotEmpty(grooveFeedingDto.getStatus())) {
                    if (grooveFeedingDto.getStatus().equals("0"))
                        sql.append(" AND to_number(nvl(xx.MOMBY8,0))<to_number(nvl(xx.momnumber,0))");
                    else
                        sql.append(" AND to_number(nvl(xx.MOMBY8,0))=to_number(nvl(xx.momnumber,0)) ");
                }
                if (grooveFeedingDto.getCurrentPage() != null && grooveFeedingDto.getCurrentPage() != null)
                    sql.insert(0, "select id,momJobNumber,momPartDrawNo,total from ( select id,momJobNumber,momPartDrawNo, COUNT(id ) OVER ( ) AS total, " +
                            " ROW_NUMBER ( ) OVER ( ORDER BY id DESC ) AS rn  from ( ").append(" )) WHERE " +
                            " rn BETWEEN " + ((grooveFeedingDto.getCurrentPage() - 1) * grooveFeedingDto.getPageSize() + 1) +
                            " AND " + grooveFeedingDto.getCurrentPage() * grooveFeedingDto.getPageSize() +
                            " ORDER BY " +
                            " rn");
            }else {
                if (StringUtils.isNotEmpty(grooveFeedingDto.getMomJobNumber())) {
                    sql.append(" AND MOMJOBNUMBER like '%" + grooveFeedingDto.getMomJobNumber() + "%'");
                }
                if (StringUtils.isNotEmpty(grooveFeedingDto.getMomPartDrawNo())) {
                    sql.append(" AND MomPartDrawNos like '%" + grooveFeedingDto.getMomPartDrawNo() + "%'");
                }
                if (StringUtils.isNotEmpty(grooveFeedingDto.getStatus())) {
                    sql.append(" AND MomStatus = '"+grooveFeedingDto.getStatus()+"'");

                }
                if(ObjectUtil.isNotEmpty(grooveFeedingDto.getMomLength()))
                    sql.append(" AND momlength = '"+grooveFeedingDto.getMomLength()+"'");

                sql.append(" GROUP BY " +
                        "    MOMLENGTH, " +
                        "    MOMLINEID, " +
                        "    MOMMATERIAL, " +
                        "    MOMSPECIFICATION, " +
                        "    MOMLEFTCHAMFER, " +
                        "    MOMRIGHTCHAMFER, " +
                        "    MOMSTATUS,MOMBY1");
                if (grooveFeedingDto.getCurrentPage() != null && grooveFeedingDto.getCurrentPage() != null)
                    if (grooveFeedingDto.getStatus().equals("0"))
                        sql.insert(0, "select h.*,total from ( select d.*, COUNT(BID ) OVER ( ) AS total, " +
                                " ROW_NUMBER ( ) OVER ( ORDER BY momLength,BID DESC ) AS rn  from ( ").append(" ) d ) h WHERE " +
                                " rn BETWEEN " + ((grooveFeedingDto.getCurrentPage() - 1) * grooveFeedingDto.getPageSize() + 1) +
                                " AND " + grooveFeedingDto.getCurrentPage() * grooveFeedingDto.getPageSize() +
                                " ORDER BY " +
                                " rn");
                    else
                        sql.insert(0, "select h.*,total from ( select d.*, COUNT(BID ) OVER ( ) AS total, " +
                                " ROW_NUMBER ( ) OVER ( ORDER BY momLength,BID DESC ) AS rn  from ( ").append(" ) d ) h WHERE " +
                                " rn BETWEEN " + ((grooveFeedingDto.getCurrentPage() - 1) * grooveFeedingDto.getPageSize() + 1) +
                                " AND " + grooveFeedingDto.getCurrentPage() * grooveFeedingDto.getPageSize() +
                                " ORDER BY " +
                                " createTime");
            }
        }

        log.info("查询坡口上料首页方法sql:{}", sql);
        return sql.toString();

    }

    public static String QueryGrooveFeedingDetail(GrooveFeedingDto grooveFeedingDto) {
        StringBuilder sql = new StringBuilder(SELECT_GROOVE_FEEDING_DETAIL_SQL);
        if(StringUtils.isNotEmpty(grooveFeedingDto.getIds())){
            sql.append(" AND pl.id in (" + StringUtils.conversionDataForIn(grooveFeedingDto.getIds()) + ")");
        }
        if (StringUtils.isNotEmpty(grooveFeedingDto.getStatus())) {
            if (grooveFeedingDto.getStatus().equals("0"))
                sql.append(" AND to_number(nvl(xx.MOMBY8,0))<to_number(nvl(xx.momnumber,0)) ");
            else
                sql.append(" AND to_number(nvl(xx.MOMBY8,0))=to_number(nvl(xx.momnumber,0))");
        }
        sql.append(" GROUP BY" +
                "    pl.id," +
                "    pl.MOMJOBNUMBER," +
                "    pl.MOMCOMPONENTDRAWINGNO," +
                "    xx.MOMBLANKINGLENGTH," +
                "    xx.MOMSPECIFICATION," +
                "    xx.MOMMATERIAL");
        sql.append(" ORDER BY " +
                "    to_number(momLength),momQuality,momSpecification " );
        log.info("查询坡口上料明细方法sql:{}", sql);
        return sql.toString();
    }

    //查询坡口上料首页sql
    public static final String SELECT_GROOVE_FEEDING_HOME_SQL = "SELECT DISTINCT " +
            " pl.id," +
            " regexp_replace(pl.MOMJOBNUMBER, '([^,]+)(,\\1)*(,|$)', '\\1\\3') momJobNumber, " +
            " regexp_replace(pl.MOMCOMPONENTDRAWINGNO, '([^,]+)(,\\1)*(,|$)', '\\1\\3') momPartDrawNo " +
            "FROM " +
            " DGMOMPTDGMOMGLLXPLDJXXB xx " +
            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB pl ON pl.id = xx.mompljlbid  " +
            "WHERE " +
            "  xx.MOMDATASTATE = '0' and xx.MOMBY9 = '1' " +
            " AND pl.momdatastate = '0' ";
    //查询坡口上料明细sql
    public static final String SELECT_GROOVE_FEEDING_DETAIL_SQL = "SELECT DISTINCT " +
            " pl.id," +
            " regexp_replace(pl.MOMJOBNUMBER, '([^,]+)(,\\1)*(,|$)', '\\1\\3') momJobNumber, " +
            " regexp_replace(pl.MOMCOMPONENTDRAWINGNO, '([^,]+)(,\\1)*(,|$)', '\\1\\3') momPartDrawNo, " +
            " xx.MOMBLANKINGLENGTH momLength, " +
            " xx.MOMSPECIFICATION momSpecification, " +
            " xx.MOMMATERIAL momQuality, " +
//            " xx.MOMLEFTCHAMFER, " +
//            " xx.MOMRIGHTCHAMFER " +
            "SUM(xx.MOMNUMBER) - " +
            "    SUM( to_number(nvl(xx.momby8,0))) AS momUncompletedQuantity"+
            " FROM " +
            " DGMOMPTDGMOMGLLXPLDJXXB xx " +
            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB pl ON pl.id = xx.mompljlbid  " +
            "WHERE " +
            "  xx.MOMDATASTATE = '0' and xx.MOMBY9 = '1' " +
            " AND pl.momdatastate = '0' ";

    public static final String updateDJSLDataSql="update DGMOMPTDGMOMGLLXPLDJXXB set momby8=to_number(nvl(momby8,0))+? " +
            "where id=? ";
    public static final String queryDJXXDataSql=" select id,to_number(nvl(momby8,0)) momCompletedQuantity,MOMNUMBER  from DGMOMPTDGMOMGLLXPLDJXXB " +
            "where mompljlbid=? and MOMBLANKINGLENGTH=? and MOMMATERIAL=? and MOMSPECIFICATION=? and MOMDATASTATE='0' and MOMBY9 = '1'";
    public static final String queryAutoDataSql="SELECT " +
            "    LISTAGG(ID, ',') WITHIN GROUP (ORDER BY ID) AS BID, " +
            "    MIN(MOMCOMPDRAWNO) AS MOMCOMPDRAWNO, " +
            "    MIN(MOMCOMPLENGTH) AS MOMCOMPLENGTH, " +
            "    to_char(MIN(MOMCREATEEDIT_CREATEDON), 'yyyy-mm-dd') AS createTime, " +
            "    MIN(MOMJOBNUMBER) AS MOMJOBNUMBER, " +
            "    MOMLEFTCHAMFER, " +
            "    MOMLENGTH, " +
            "    MOMLINEID, " +
            "    MIN(MOMLINENAME) AS MOMLINENAME, " +
            "    MOMMATERIAL AS momQuality, " +
            "    MIN(MOMPARTDRAWNOS) AS MOMPARTDRAWNO, " +
            "    SUM(MOMQTY) AS momIssuedQuantity,  -- 这里使用SUM合并数量\n " +
            "    MOMRIGHTCHAMFER, " +
            "    MOMSPECIFICATION AS momSpecification, " +
            "    MOMSTATUS AS MOMSTATUS, " +
            "    MIN(MOMEXTENDFORM) AS MOMEXTENDFORM, " +
            "    MIN(MOMPLJLBID) AS ID " +
            "FROM " +
            "    DGMOMPTDGMOMGLLJPKSLJLB " +
            "WHERE " +
            "    MOMDATASTATE = '0' ";
    public static final String updatePKSLStatusSql="update DGMOMPTDGMOMGLLJPKSLJLB set MomStatus='1',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') where id in(#{ids}) and MomStatus='0'";
}
