package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialLoading.sql;

import cn.hutool.core.util.ObjectUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialLoading.entity.dto.MaterialLoadingDto;


/**
 * @author LJ
 * @date 2025/9/10$
 * @see
 */
public class MaterialLoadingSql {
    public static String getMaterialLoadingListSql(String reSql, MaterialLoadingDto dto) {
        StringBuilder sql = new StringBuilder(reSql);
        if (ObjectUtil.isNotEmpty(dto))
            if (ObjectUtil.isNotEmpty(dto.getMomInOrOutBoundTime()))
                sql.append("and to_char(MOMINOROUTBOUNDTIME,'yyyy-mm-dd') = '" + dto.getMomInOrOutBoundTime() + "'");
            if(ObjectUtil.isNotEmpty(dto.getMomLoadingTime()))
                sql.append("and to_char(MOMLOADINGTIME,'yyyy-mm-dd') = '" + dto.getMomLoadingTime() + "'");
        return sql.toString();
    }

    public static final String materialLoadingListSql = "SELECT " +
            " wh.id MOMMATERIALID, " +
            " wh.MOMMATERIALNAME MomMaterialName, " +
            " wh.MOMMARK MomMaterialGrade, " +
            " wh.MOMSPECIFICATIONS MOMSPECIFICATION, " +
            " mx.id MomSLMXId, " +
            " mx.MOMINSPECTIONCODE MomInspectionNumber, " +
            " to_char(mx.MOMINOROUTBOUNDTIME,'yyyy-mm-dd') MOMINOROUTBOUNDTIME," +
            " rk.MOMAPPLICANT  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJCKGLSLCRK rk " +
            " LEFT JOIN DGMOMPTLJSLCRKMX mx ON rk.id = mx.PARENTID " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH wh ON wh.id = mx.mommaterialid  " +
            "WHERE " +
            " rk.MOMDATASTATE = '0'  " +
            " AND mx.MOMDATASTATE = '0'  " +
            " AND rk.MOMDOCUMENTTYPE = '1'  " +
            " AND rk.MOMDOCUMENTSTATUS = '1'  " +
            " AND rk.MOMWAREHOUSE = '4a0dda3c-332c-421f-aeee-9e2136ac7a4c'  " +
            " AND MOMAPPLICANT = ? ";
    public static final String saveMaterialLoadingDataSql = "INSERT INTO DGMOMPTDGMOMGLLJHCSLB102 (ID, MOMDATASTATE, " +
            "MOMDEVICENAME, MOMGUNCODE, MOMINSPECTIONNUMBER, MOMLOADINGTIME, MOMLOADINGWORKER, MOMLOADINGWORKERID, " +
            "MOMMATERIALGRADE, MOMMATERIALID, MOMMATERIALNAME, MOMSLMXID, MOMSPECIFICATION, VERSION) " +
            "VALUES (?, '0', ?, ?, ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?, ?, ?, ?, ?, ?, ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'))";
    public static final String getMaterialLoadingRecordSql = "select ID, MOMDATASTATE," +
            "MOMDEVICENAME, MOMGUNCODE, MOMINSPECTIONNUMBER, to_char(MOMLOADINGTIME,'YYYY-MM-DD HH24:MI:SS.FF') MOMLOADINGTIME, MOMLOADINGWORKER, MOMLOADINGWORKERID, " +
            "MOMMATERIALGRADE, MOMMATERIALID, MOMMATERIALNAME, MOMSLMXID, MOMSPECIFICATION from DGMOMPTDGMOMGLLJHCSLB102 " +
            " where momdatastate='0' and MOMLOADINGWORKERID=? ";
}
