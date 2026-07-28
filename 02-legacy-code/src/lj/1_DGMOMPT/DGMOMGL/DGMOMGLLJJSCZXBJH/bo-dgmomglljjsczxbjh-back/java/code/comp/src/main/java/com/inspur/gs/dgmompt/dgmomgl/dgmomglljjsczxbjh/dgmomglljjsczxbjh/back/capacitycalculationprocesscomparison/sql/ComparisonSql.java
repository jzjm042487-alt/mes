package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.capacitycalculationprocesscomparison.sql;

import cn.hutool.core.util.ObjectUtil;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.capacitycalculationprocesscomparison.entity.dto.ComparisonDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;

/**
 * @author LJ
 * @date 2025/9/24$
 * @see
 */
@Slf4j
public class ComparisonSql {
    public static String queryDataSql(ComparisonDto dto,String  type) {
        String dataSql = "";
        if(StringUtils.isNotEmpty(type)) {
            if ("0".equals(type))
                dataSql = queryCapacityCalculationSql;
            else
                dataSql = queryComparisonSql;
            if (StringUtils.isNotEmpty(dto.getJobNumber()))
                dataSql=dataSql.replace("#{jobNumber}",dto.getJobNumber());
            if (StringUtils.isNotEmpty(dto.getPartNumber()))
                dataSql=dataSql.replace("#{partNumber}",dto.getPartNumber());
            if(StringUtils.isNotEmpty(dto.getCompNumber()))
                if("0".equals( type))
                    dataSql += " AND a.DRAWING = '"+dto.getCompNumber()+"'";
                else
                    dataSql += " AND a.COMPONENTDRAWINGNUMBER = '"+dto.getCompNumber()+"'";
            if (StringUtils.isNotEmpty(dto.getBigProcessName()))
                dataSql += " AND pz.processname in ("+StringUtils.conversionDataForIn(dto.getBigProcessName())+")";
            if (ObjectUtil.isNotEmpty(dto.getQty())) {
                dataSql = dataSql.replace("#{qty}", dto.getQty().toString());
            } else {
                dataSql = dataSql.replace("#{qty}", "null");
            }
            if ("0".equals(type))
                dataSql += "GROUP BY " +
                        "    pz.processname  " +
                        "ORDER BY  " +
                        "    pz.processname";
            else
                dataSql += "GROUP BY " +
                        "    a.JOBNUMBER, " +
                        "    a.PARTSDRAWINGNUMBER, " +
                        "    a.COMPONENTDRAWINGNUMBER," +
                        "    pz.processname";

        }
        log.info("查询数据sql：{}",dataSql);
        return dataSql.toString();
    }
    public static final String queryCapacityCalculationSql=
            "WITH RankedData AS ( " +
                    "    SELECT  " +
                    "        DRAWING, " +
                    "        SSBJBB, " +
                    "        SSBJGUID, " +
                    "        ROW_NUMBER() OVER ( " +
                    "            PARTITION BY DRAWING " +
                    "            ORDER BY SSBJBB DESC " +
                    "        ) AS rn " +
                    "    FROM DGMOMPTDGFGMCOMPONENT   " +
                    "    WHERE FARM LIKE '%101%' " +
                    "        AND UDA3N = '工时已处理' " +
                    "        AND DRAWING = '#{partNumber}' " +
                    "), " +
                    "MaxSSBJGUID AS ( " +
                    "    SELECT DISTINCT " +
                    "        SSBJGUID AS max_ssbjbb_guid, " +
                    "        DRAWING, " +
                    "        SSBJBB " +
                    "    FROM RankedData  " +
                    "    WHERE rn = 1 " +
                    ") " +
                    "SELECT " +
                    "    MAX(m.DRAWING) AS PARTSDRAWINGNUMBER, " +
                    "    MAX(a.DRAWING) AS COMPONENTDRAWINGNUMBER, " +
                    "    pz.processname, " +
                    "        MAX(pz.workingDays) AS workingDays," +
                    "    MAX(pz.dailyWorkingHours) AS dailyWorkingHours," +
                    "    MAX(pz.numberOfWorkers) AS numberOfWorkers," +
                    "    MAX(pz.coefficient1) AS coefficient1," +
                    "    MAX(pz.coefficient2) AS coefficient2," +
                    "    MAX(pz.coefficient3) AS coefficient3, " +
                    "    SUM( " +
                    "        (nvl(to_number(regexp_substr(nvl(pfc.SDDJ, '00:00'), '^[0-9]+')), 0) * 60 + " +
                    "        nvl(to_number(SUBSTR(nvl(regexp_substr(nvl(pfc.SDDJ, '00:00'), ':([0-9]+)', 1, 1, null, 1), '0'), 1, 2)), 0))*nvl(#{qty},a.qty) " +
                    "    ) AS totalHSSDDJ " +
                    "FROM " +
                    "    DGMOMPTDGFGMCOMPONENT a " +
                    "    LEFT JOIN DGMOMPTDGFGMPROCESSROUTE route ON a.id = route.MOMCOMPONENTGID " +
                    "    LEFT JOIN DGMOMPTDGFGMPROCESSROUTEMX rmx ON route.ID = rmx.PARENTID " +
                    "    LEFT JOIN DGMOMPTDGFGMPROCESSFLOWCARD pfc ON rmx.MOMPROCEDURELD = pfc.id  " +
                    "    LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS ss ON ss.MOMPROCESSCODE = rmx.MOMPROCEDURECODE " +
                    "    LEFT JOIN DGMOMPTHQYSDGSPZMX mx ON mx.process = ss.ID " +
                    "    LEFT JOIN DGMOMPTDGMOMGLHQYSDGSPZ pz ON pz.id = mx.PARENTID AND pz.type='0' " +
                    "    INNER JOIN MaxSSBJGUID m ON a.SSBJGUID = m.max_ssbjbb_guid " +
                    "WHERE " +
                    "    pz.PROCESSNAME IS NOT NULL " +
                    "   AND mx.MOMDATASTATE = '0' " +
                    "   AND pz.MOMDATASTATE = '0'" +
                    "  AND ss.MOMDATASTATE = '0' " ;
    public static final String queryComparisonSql="SELECT " +
            "    a.JOBNUMBER, " +
            "    a.PARTSDRAWINGNUMBER, " +
            "    a.COMPONENTDRAWINGNUMBER, " +
            "    pz.processname," +
            "    MAX(pz.workingDays) AS workingDays, " +
            "    MAX(pz.dailyWorkingHours) AS dailyWorkingHours, " +
            "    MAX(pz.numberOfWorkers) AS numberOfWorkers, " +
            "    MAX(pz.coefficient1) AS coefficient1, " +
            "    MAX(pz.coefficient2) AS coefficient2, " +
            "    MAX(pz.coefficient3) AS coefficient3, " +
            "    SUM( " +
            "        (CASE " +
            "            WHEN a.PROCESSNO IN ( " +
            "                'J811050501', 'J924010901', 'J211990626', 'J822010801', " +
            "                'J355100901', 'J822010802', 'J212990601', 'J351800201', " +
            "                'J315350201', 'J92980902', 'J350010101' " +
            "            ) THEN NVL(a.SDDJHOUR, 0) " +
            "            ELSE NVL(st.HSSDDJ, 0) " +
            "        END)*nvl(#{qty},a.qty) " +
            "    ) AS TOTALHSSDDJ " +
            "FROM " +
            "    DGMOMPTDISPATCHORDER a " +
            "    LEFT JOIN DGMOMPTDGFGMCOMPONENT lj ON a.COMPONENTGID = lj.id " +
            "    LEFT JOIN ZXBGSTJ st ON a.PARTSDRAWINGNUMBER = st.bjth  " +
            "        AND a.COMPONENTDRAWINGNUMBER = st.DRAWING  " +
            "        AND lj.COMPCODE = st.COMPCODE  " +
            "        AND a.PROCESSNO = st.PROCESSNO  " +
            "        AND a.PROCESSSERIALNUMBER = st.PROCESSSERIALNUMBER  " +
            "    LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS ss ON ss.MOMPROCESSCODE = a.PROCESSNO " +
            "    LEFT JOIN DGMOMPTHQYSDGSPZMX mx ON mx.process = ss.ID " +
            "    LEFT JOIN DGMOMPTDGMOMGLHQYSDGSPZ pz ON pz.id = mx.PARENTID AND pz.TYPE = '0' " +
            "WHERE " +
            "    a.MOMWORKSHOPLD = '27c506db-db09-4e6d-a44e-02eaa9eb41e6'  " +
            "    AND a.HASDELETED = 0  " +
            "    AND pz.processname IS NOT NULL " +
            "    AND a.JOBNUMBER = '#{jobNumber}' " +
            "    AND a.PARTSDRAWINGNUMBER = '#{partNumber}'  " +
            "   AND mx.MOMDATASTATE = '0' " +
            "   AND pz.MOMDATASTATE = '0'" +
            "   AND ss.MOMDATASTATE = '0' " ;
}
