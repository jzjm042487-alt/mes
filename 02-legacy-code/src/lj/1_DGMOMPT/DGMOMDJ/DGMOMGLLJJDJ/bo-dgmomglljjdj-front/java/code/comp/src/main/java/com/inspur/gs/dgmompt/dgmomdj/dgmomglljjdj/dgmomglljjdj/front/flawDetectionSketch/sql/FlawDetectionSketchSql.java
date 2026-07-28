package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.flawDetectionSketch.sql;

import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.flawDetectionSketch.dto.FlawDetectionSketchDto;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/25$
 * @see
 */
public class FlawDetectionSketchSql {
    public static final String queryFlawDetectionSketchData(FlawDetectionSketchDto dto){
        StringBuilder sql = new StringBuilder(queryFlawDetectionSketchSql);
        if (dto.getMomDiagramName() != null && !dto.getMomDiagramName().isEmpty()) {
            sql.append(" AND jt.MOMDIAGRAMNAME LIKE '%").append(dto.getMomDiagramName()).append("%'");
        }
        if (dto.getWorkshopName() != null && !dto.getWorkshopName().isEmpty()) {
            sql.append(" AND gc.MOMFACTORYNAME_CHS LIKE '%").append(dto.getWorkshopName()).append("%'");
        }
        if (dto.getMomPartOrderId() != null && !dto.getMomPartOrderId().isEmpty()) {
            sql.append(" AND jt.momPartOrderId ='").append(dto.getMomPartOrderId()).append("'");
        }
        return sql.toString();
    }
    public static final String queryFlawDetectionSketchSql = 
            "SELECT" +
            " jt.id," +
            " jt.MOMDIAGRAM," +
            " jt.MOMDIAGRAMCODE," +
            " jt.MOMDIAGRAMNAME," +
            " jt.momDiagramType," +
            " jt.momPartOrderId," +
            " gc.id workShopLd," +
            " gc.MOMFACTORYNAME_CHS WORKSHOPNAME " +
            " FROM" +
            " DGMOMPTDGMOMGLLJTSJT jt" +
            " LEFT JOIN DGMOMPTGCJMSYMGCGL gc ON gc.id = jt.WORKSHOPLD and gc.momdatastate='0'" +
            " WHERE" +
            " jt.MOMDATASTATE = '0'";
    public static final String deleteFlawDetectionSketchSqlWithId = "update  DGMOMPTDGMOMGLLJTSJT set momdatastate='1' where id = ?";
}
