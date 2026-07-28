package com.yuejun.springboot.lj.processDataExport.sql;

import cn.hutool.core.util.ObjectUtil;
import com.yuejun.springboot.fgmjk.util.StringUtils;
import com.yuejun.springboot.lj.processDataExport.entity.dto.ProcessDataDto;

/**
 * @author LJ
 * @date 2025/4/7$
 * @see
 */
public class ProcessDataSql {

    public static final String getProcessCountSql = "SELECT " +
            "count(*)  " +
            "FROM " +
            " DGMOMPTDGFGMPROCESSROUTEMX mx " +
            " LEFT JOIN DGMOMPTDGFGMPROCESSROUTE gy ON gy.id = mx.PARENTID  " +
            "WHERE " +
            " mx.MOMDATASTATE = '0'  " +
            " AND gy.MOMDATASTATE = '0'  " ;
    public static final String getProcessDataSql = "SELECT " +
            " mx.*  " +
            "FROM " +
            " DGMOMPTDGFGMPROCESSROUTEMX mx " +
            " LEFT JOIN DGMOMPTDGFGMPROCESSROUTE gy ON gy.id = mx.PARENTID  " +
            "WHERE " +
            " mx.MOMDATASTATE = '0'  " +
            " AND gy.MOMDATASTATE = '0'  " +
            " AND gy.MOMCOMPONENTGID=?" +
            " order by mx.MOMPROCEDURENUMBER " ;
    public static final String getCompDataSql=" SELECT " +
            " REGEXP_REPLACE(LISTAGG ( ID, ',' ) WITHIN GROUP ( ORDER BY ID ),'([^,]+)(,\\1)*(,|$)', '\\1\\3')   IDS," +
            " REGEXP_REPLACE(LISTAGG ( SEQNO, ',' ) WITHIN GROUP ( ORDER BY ID ),'([^,]+)(,\\1)*(,|$)', '\\1\\3') MOMSEQNOS  " +
            "FROM " +
            " DGMOMPTDGFGMCOMPONENT  " +
            "WHERE " +
            " DRAWING = ?  " +
            " AND ISDELETE = '0'  " +
            " AND SSBJGUID = ( SELECT SSBJGUID FROM DGMOMPTDGFGMCOMPONENT WHERE DRAWING = ? AND SEQNO = '0' AND ISDELETE = '0' ORDER BY SSBJBB DESC FETCH FIRST 1 ROW ONLY ) " ;

    }
