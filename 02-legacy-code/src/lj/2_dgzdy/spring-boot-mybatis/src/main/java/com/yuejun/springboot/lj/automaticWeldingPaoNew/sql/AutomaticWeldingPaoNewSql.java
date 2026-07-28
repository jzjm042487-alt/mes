package com.yuejun.springboot.lj.automaticWeldingPaoNew.sql;

import cn.hutool.core.util.ObjectUtil;
import com.yuejun.springboot.fgmjk.util.StringUtils;
import com.yuejun.springboot.lj.automaticWeldingPaoNew.entity.dto.AutomaticWeldPaoNewDto;
import lombok.extern.slf4j.Slf4j;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/22$
 * @see
 */
@Slf4j
public class AutomaticWeldingPaoNewSql {

    public static String getDataByDto(AutomaticWeldPaoNewDto dto){
        StringBuilder sqlBuilder = new StringBuilder(getDataByDtoSql);
        //工号
        if (StringUtils.isNotEmpty(dto.getMomJobNumber())) {

                sqlBuilder.append(" and gl.MOMJOBNUMBER" + " like '%" + dto.getMomJobNumber() + "%' ");
        }
        //部件图号
        if (StringUtils.isNotEmpty(dto.getMomPartsDrawingNumber())) {
            sqlBuilder.append(" and gl.MOMPARTSDRAWINGNUMBER" + " like '%" + dto.getMomPartsDrawingNumber() + "%' ");
        }
        //计划时间
        if (dto.getPlanTimes() != null && dto.getPlanTimes().size() > 0) {
            sqlBuilder.append(" and SUBSTR(gl.momProjectPlan,0,10) >= '" + dto.getPlanTimes().get(0) + "' ");
            sqlBuilder.append(" and SUBSTR(gl.momProjectPlan,0,10) <= '" + dto.getPlanTimes().get(1) + "' ");
        }
        sqlBuilder.append("  order by MOMJOBNUMBER,MOMPARTSDRAWINGNUMBER ");
        log.error(">>>>>>>>>>>>>>>>>>>>>>sql:" + sqlBuilder.toString());
       return sqlBuilder.toString();
    };
    public static String getDetailDataByDto(AutomaticWeldPaoNewDto dto) {
        StringBuilder sqlBuilder = new StringBuilder(getDetailDataSql);

        if(StringUtils.isNotEmpty(dto.getMomComponentDrawingNo()))
            sqlBuilder.append(" and pd.momComponentDrawingNo  like '%" + dto.getMomComponentDrawingNo() + "%' ");
        if(ObjectUtil.isNotEmpty(dto.getSectionDistance()))
            sqlBuilder.append(" and pd.SECTIONDISTANCE" + " = " + dto.getSectionDistance() );
        if(ObjectUtil.isNotEmpty(dto.getTubeLength()))
            sqlBuilder.append(" and pd.TUBELENGTH" + " = " + dto.getTubeLength() );
        if(ObjectUtil.isNotEmpty(dto.getSmallScreenType()))
            sqlBuilder.append(" and pd.smallScreenType" + " like '%" + dto.getSmallScreenType() + "%' ");
        sqlBuilder.append("GROUP BY " +
                "      pd.MOMPARTORDERID," +
                "      pd.momJobNumber," +
                "      pd.momPartsDrawingNumber," +
                "      pd.momComponentDrawingNo," +
                "      pd.tubeLength," +
                "      pd.planTime," +
                "      pd.smallScreenType," +
                "      pd.momSpecification," +
                "      pd.momMaterial," +
                "      pd.sectionDistance," +
                "      pd.momSlope," +
                "      pd.momDatumTerminal," +
                "      pd.momGasCuttingForm," +
                "      pd.momWeldingPosition1," +
                "      pd.momWeldingPosition2," +
                "      pd.momWeldingPosition3," +
                "      pd.momWeldingPosition4," +
                "      cf.MOMFORM");
        sqlBuilder.append(
                " order by  SUBSTR(MOMCOMPONENTDRAWINGNO,0,INSTR( MOMCOMPONENTDRAWINGNO, '-') - 1) asc,to_number(  " +
                        "    SUBSTR(  " +
                        "      MOMCOMPONENTDRAWINGNO,  " +
                        "      INSTR( MOMCOMPONENTDRAWINGNO, '-', 1, 1 ) + 1,  " +
                        "      INSTR( MOMCOMPONENTDRAWINGNO, '-', 1, 2 ) - INSTR( MOMCOMPONENTDRAWINGNO, '-', 1, 1 )-1  " +
                        "    )   " +
                        "  ) ASC, to_number(TUBELENGTH) asc");
        if(StringUtils.isNotEmpty(dto.getTaskStatus()))
            sqlBuilder.insert(0, "SELECT * from (").append(" ) t where t.taskstatus= '" + dto.getTaskStatus() + "' ");
        log.error(">>>>>>>>>>>>>>>>>>>>>>sql:" + sqlBuilder.toString());
        return sqlBuilder.toString();
    }
    public static final String getDataByDtoSql ="SELECT DISTINCT " +
            " gl.id," +
            " gl.MOMJOBNUMBER MOMJOBNUMBER, " +
            " gl.MOMPARTSDRAWINGNUMBER MOMPARTSDRAWINGNUMBER," +
            " jh.workcenter " +
            "FROM " +
            " DGMOMPTDGMOMGLCLFSCGL gl, " +
            " DGMOMPTDGMOMGLFGMZDHEWB jh " +
            "WHERE " +
            " jh.MOMDATASTATE = '0'  " +
            " AND gl.HASDELETED = '0'  " +
            " AND jh.MOMPARTORDERID = gl.id" +
            " AND jh.momby9='小屏'";
    public static final String getDetailDataSql ="WITH parsed_data AS (" +
            "  SELECT DISTINCT" +
            "      jh.MOMPARTORDERID," +
            "      er.id id," +
            "      er.JOBNUMBER AS momJobNumber," +
            "      er.PARTSDRAWINGNUMBER AS momPartsDrawingNumber," +
            "      er.COMPONENTDRAWINGNUMBER AS momComponentDrawingNo," +
            "      er.TUBELENGTH AS tubeLength," +
            "      er.TUBENUM*jh.MOMDEMANDQTY AS tubeNum," +
            "      er.momby10 smallScreenType," +
            "      jh.MOMDEMANDQTY AS qty," +
            "      SUBSTR(jh.MOMPLANSTARTTIME, 0, 10) AS planTime," +
            "      nvl(jh.MOMCOMPLETEQTY, 0) AS compQty," +
            "      dh.MOMSPECIFICATION AS momSpecification," +
            "      dh.MOMMATERIAL AS momMaterial," +
            "      nvl(dh.MOMSECTIONDISTANCE, dh.MOMRIGHTSECTIONDISTANCE) AS sectionDistance," +
            "      dh.MOMSLOPE AS momSlope," +
            "      dh.MOMDATUMTERMINAL AS momDatumTerminal," +
            "      dh.MOMGASCUTTINGFORM AS momGasCuttingForm," +
            "      dh.MOMWELDINGPOSITION1 AS momWeldingPosition1," +
            "      dh.MOMWELDINGPOSITION2 AS momWeldingPosition2," +
            "      dh.MOMWELDINGPOSITION3 AS momWeldingPosition3," +
            "      dh.MOMWELDINGPOSITION4 AS momWeldingPosition4," +
            "      CASE " +
            "        WHEN dh.MOMGASCUTTINGFORM IS NOT NULL AND INSTR(dh.MOMGASCUTTINGFORM, '+') > 0 " +
            "        THEN TRIM(SUBSTR(dh.MOMGASCUTTINGFORM, 1, INSTR(dh.MOMGASCUTTINGFORM, '+') - 1))" +
            "        WHEN dh.MOMGASCUTTINGFORM IS NOT NULL " +
            "        THEN TRIM(dh.MOMGASCUTTINGFORM)" +
            "        ELSE NULL" +
            "      END AS gasCuttingFirstStr," +
            "      CASE " +
            "        WHEN dh.MOMGASCUTTINGFORM IS NOT NULL AND INSTR(dh.MOMGASCUTTINGFORM, '+') > 0 " +
            "        THEN TRIM(SUBSTR(dh.MOMGASCUTTINGFORM, INSTR(dh.MOMGASCUTTINGFORM, '+') + 1))" +
            "        ELSE NULL" +
            "      END AS gasCuttingSecondStr" +
            "      " +
            "    FROM" +
            "      DGMOMPTDGMOMGLFGMZDHEWB jh" +
            "      LEFT JOIN DGMOMPTCOMPONENTORDER er ON er.id = jh.MOMCOMPONENTORDERIDP" +
            "      LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf ON pf.MOMDATASTATE = '0'" +
            "        AND pf.MOMJOBNUMBER = er.JOBNUMBER" +
            "        AND pf.MOMCOMPONENTDRAWINGNO = er.COMPONENTDRAWINGNUMBER" +
            "        AND pf.MOMPARTDRAWINGNO = er.PARTSDRAWINGNUMBER" +
            "      LEFT JOIN DGMOMPTDGMOMGLLXLLDZDH dh ON dh.MOMJOBNUMBER = er.JOBNUMBER" +
            "        AND dh.MOMCOMPONENTDRAWINGNO = er.COMPONENTDRAWINGNUMBER" +
            "        AND dh.MOMPARTDRAWINGNO = er.PARTSDRAWINGNUMBER" +
            "        AND dh.MOMREQUIREDLENGTH = er.TUBELENGTH" +
            "        AND  dh.momholeassemblyno IS NULL and dh.MomRootId IS NULL " +
            "       and (dh.IsAssemblyPipe IS NULL or dh.IsAssemblyPipe = '0') AND dh.MOMDATASTATE='0' " +
            "    WHERE" +
            "      jh.MOMDATASTATE = '0'" +
            "      AND jh.momby9 = '小屏'" +
            "      AND er.HASDELETED = '0'" +
            "      AND jh.MOMPARTORDERID=? " +
            ")," +
            "component_data AS (" +
            "    SELECT" +
            "        pf.MOMPARTORDERPLANID," +
            "        pf.id AS pfId," +
            "        pf.MOMROOTNUMBER," +
            "        pf.MOMPARTDRAWINGNO," +
            "        pf.MOMCOMPONENTDRAWINGNO," +
            "        pf.MOMBLANKINGLENGTH," +
            "        CASE " +
            "            WHEN mx.MOMISSTANDARDEND = '1' " +
            "                 AND REGEXP_LIKE(mx.MOMORIENTATION, '上|左') " +
            "            THEN CONCAT(mx.MOMORIENTATION, mx.MOMLENGTH)" +
            "            WHEN mx.MOMISSTANDARDEND = '1' " +
            "                 AND NOT REGEXP_LIKE(mx.MOMORIENTATION, '上|左') " +
            "            THEN CONCAT(mx.MOMLENGTH, mx.MOMORIENTATION)" +
            "            ELSE TO_CHAR(mx.MOMLENGTH)" +
            "        END AS FORM," +
            "        mx.MOMSERIALNUMBER" +
            "    FROM DGMOMPTDGMOMGLLXWLGLLJPFB pf" +
            "    LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX mx " +
            "        ON pf.id = mx.parentid " +
            "        AND mx.MOMDATASTATE = '0'" +
            "    WHERE pf.MOMDATASTATE = '0'" +
            ")," +
            "component_form AS (" +
            "    SELECT " +
            "        MOMPARTORDERPLANID," +
            "        pfId," +
            "        MOMCOMPONENTDRAWINGNO," +
            "        MOMBLANKINGLENGTH," +
            "        LISTAGG(FORM, '+') WITHIN GROUP (ORDER BY MOMSERIALNUMBER) || '(' || MOMROOTNUMBER || ')' AS MOMFORM" +
            "    FROM component_data" +
            "    GROUP BY MOMPARTORDERPLANID,pfId, MOMCOMPONENTDRAWINGNO, MOMROOTNUMBER, MOMBLANKINGLENGTH" +
            ")" +
            "SELECT " +
            "      pd.MOMPARTORDERID," +
            "       LISTAGG(pd.id, ',') WITHIN GROUP (ORDER BY pd.id) AS id," +
            "      pd.momJobNumber," +
            "      pd.momPartsDrawingNumber," +
            "      pd.momComponentDrawingNo," +
            "      pd.tubeLength," +
            "      sum(pd.tubeNum) as tubeNum," +
            "      SUM(pd.qty) AS qty," +
            "      pd.planTime," +
            "      pd.smallScreenType," +
            "      SUM(pd.compQty) AS compQty," +
            "      pd.momSpecification," +
            "      pd.momMaterial," +
            "      pd.sectionDistance," +
            "      pd.momSlope," +
            "      pd.momDatumTerminal," +
            "      pd.momGasCuttingForm," +
            "      pd.momWeldingPosition1," +
            "      pd.momWeldingPosition2," +
            "      pd.momWeldingPosition3," +
            "      pd.momWeldingPosition4," +
            "      cf.MOMFORM, " +
            "      case " +
            "         when SUM(pd.qty) =  SUM(pd.compQty)  then 2" +
            "         when SUM(pd.compQty)>0 then 1" +
            "          else 0 end as taskstatus,"+
            "      AVG(" +
            "        CASE " +
            "          WHEN pd.gasCuttingFirstStr IS NULL OR pd.gasCuttingSecondStr IS NULL THEN 0" +
            "          WHEN pd.gasCuttingFirstStr IS NOT NULL AND REGEXP_LIKE(pd.gasCuttingFirstStr, '^[0-9]+\\.?[0-9]*$') AND pd.momWeldingPosition1 IS NOT NULL " +
            "          THEN TO_NUMBER(pd.gasCuttingFirstStr) - NVL(pd.momWeldingPosition1, 0) - NVL(pd.momWeldingPosition3, 0)" +
            "          ELSE 0" +
            "        END" +
            "      ) AS leftWeldLength," +
            "      " +
            "      AVG(" +
            "        CASE " +
            "          WHEN pd.gasCuttingFirstStr IS NULL OR pd.gasCuttingSecondStr IS NULL THEN 0" +
            "          WHEN pd.tubeLength IS NOT NULL AND REGEXP_LIKE(pd.gasCuttingFirstStr, '^[0-9]+\\.?[0-9]*$') " +
            "          THEN pd.tubeLength - TO_NUMBER(pd.gasCuttingFirstStr) - NVL(pd.momWeldingPosition4, 0) - NVL(pd.momWeldingPosition2, 0)" +
            "          ELSE 0" +
            "        END" +
            "      ) AS rightWeldLength," +
            "      " +
            "      ROUND(" +
            "        AVG(" +
            "          CASE " +
            "            WHEN pd.momSlope IS NOT NULL AND pd.momSlope != 0 THEN " +
            "               pd.sectionDistance* TAN(pd.momSlope * ACOS(-1) / 180)" +
            "            ELSE 0" +
            "          END" +
            "        )," +
            "        2" +
            "      ) AS offsetLength," +
            "      " +
            "      AVG(" +
            "        CASE " +
            "          WHEN pd.gasCuttingFirstStr IS NULL OR pd.gasCuttingSecondStr IS NULL THEN 0" +
            "          ELSE NVL(pd.momWeldingPosition3, 0) + NVL(pd.momWeldingPosition4, 0)" +
            "        END" +
            "      ) AS nonWeldLength," +
            "      AVG(" +
            "        CASE " +
            "          WHEN pd.gasCuttingFirstStr IS NULL OR pd.gasCuttingSecondStr IS NULL THEN " +
            "            NVL(pd.tubeLength, 0) - NVL(pd.momWeldingPosition1, 0) - NVL(pd.momWeldingPosition2, 0)" +
            "          ELSE " +
            "            (" +
            "              CASE " +
            "                WHEN pd.gasCuttingFirstStr IS NOT NULL AND REGEXP_LIKE(pd.gasCuttingFirstStr, '^[0-9]+\\.?[0-9]*$') AND pd.momWeldingPosition1 IS NOT NULL " +
            "                THEN TO_NUMBER(pd.gasCuttingFirstStr) - NVL(pd.momWeldingPosition1, 0) - NVL(pd.momWeldingPosition3, 0)" +
            "                ELSE 0" +
            "              END" +
            "            ) + (" +
            "              CASE " +
            "                WHEN pd.tubeLength IS NOT NULL AND REGEXP_LIKE(pd.gasCuttingFirstStr, '^[0-9]+\\.?[0-9]*$') " +
            "                THEN pd.tubeLength - TO_NUMBER(pd.gasCuttingFirstStr) - NVL(pd.momWeldingPosition4, 0) - NVL(pd.momWeldingPosition2, 0)" +
            "                ELSE 0" +
            "              END" +
            "            )" +
            "        END" +
            "      ) AS weldLength" +
            " FROM parsed_data pd" +
            " LEFT JOIN component_form cf ON cf.MOMPARTORDERPLANID = pd.MOMPARTORDERID and cf.MOMCOMPONENTDRAWINGNO= pd.momComponentDrawingNo and cf.MOMBLANKINGLENGTH=pd.tubeLength " +
            " WHERE" +
            " 1=1 ";
    public static final String selectBGJLData = "SELECT " +
                    "  BID," +
                    "  momComponentDrawingNo," +
                    "  tubeLength,SPELLINGS," +
                    " REGEXP_REPLACE(LISTAGG ( ID, ',' ) WITHIN GROUP ( ORDER BY BID ),'([^,]+)(,\\1)*(,|$)', '\\1\\3')  ID, " +
                    " REGEXP_REPLACE(LISTAGG ( TO_CHAR( REPORTWORKER ), ',' ) WITHIN GROUP ( ORDER BY BID ),'([^,]+)(,\\1)*(,|$)', '\\1\\3') REPORTWORKER, " +
                    " REGEXP_REPLACE(LISTAGG ( TO_CHAR( REPORTTEAM ), ',' ) WITHIN GROUP ( ORDER BY BID ),'([^,]+)(,\\1)*(,|$)', '\\1\\3')  REPORTTEAM, " +
                    " REPORTTIME " +
                    "FROM (" +
                    "SELECT DISTINCT " +
                    " BG.MOMBY8 BID," +
                    " er.ID," +
                    " er.TUBELENGTH AS tubeLength," +
                    " er.momby10 as SPELLINGS," +
                    " er.COMPONENTDRAWINGNUMBER AS momComponentDrawingNo," +
                    " GSPUSER.NAME_CHS REPORTWORKER, " +
                    " GL.MOMTEAMNAME REPORTTEAM, " +
                    " TO_CHAR( BG.MOMENDTIME, 'YYYY-MM-DD HH24:MI:SS' ) REPORTTIME " +
                    "FROM " +
                    " DGMOMPTDGMOMGLSCZXBZBG BG " +
                    " LEFT JOIN DGMOMPTDGMOMHQYBZBGDMX MX ON BG.ID = MX.PARENTID " +
                    " LEFT JOIN DGMOMPTABOUTUSERS ERS ON MX.MOMEMPLOYEEID = ERS.MOMEMPLOYEEID " +
                    " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL GL ON GL.ID = ERS.PARENTID AND GL.MOMDATASTATE='0' " +
                    " LEFT JOIN GSPUSER GSPUSER ON GSPUSER.ID = MX.MOMEMPLOYEEID " +
                    " LEFT JOIN DGMOMPTDGMOMGLFGMZDHEWB JH ON JH.MOMCOMPONENTORDERIDP = BG.MOMBY10 " +
                    " left join DGMOMPTCOMPONENTORDER er on er.id=jh.MOMCOMPONENTORDERIDP and er.id=bg.momby10 " +
                    "WHERE " +
                    " BG.MOMDATASTATE = '0' " +
                    " AND JH.MOMPARTORDERID=? " +
                    ")" +
                    "GROUP BY" +
                    " BID,momComponentDrawingNo,tubeLength,SPELLINGS," +
                    " REPORTTIME " +
                    " order by REPORTTIME desc ";

    public static final String getBZBGCOMPQTY = "select  momby8 bId,sum(TO_NUMBER(MOMCOMPLETEDQUANTNO)) compQty from  DGMOMPTDGMOMGLSCZXBZBG  where momby8 in (@ids) and  momdatastate='0' group by momby8";

}
