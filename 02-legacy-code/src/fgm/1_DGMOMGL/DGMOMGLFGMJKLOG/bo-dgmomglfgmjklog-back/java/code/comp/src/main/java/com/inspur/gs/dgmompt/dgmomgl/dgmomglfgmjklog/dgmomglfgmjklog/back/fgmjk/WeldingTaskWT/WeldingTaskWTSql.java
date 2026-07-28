package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WeldingTaskWT;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WeldingTaskWT.entity.DGMOMPTWELDQCTASK;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WeldingTaskWT.relation.WeldingTaskTableRelation;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WeldingTaskWT.vo.WeldingTaskPartOrderQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.StringUtils;

/**
 * 焊接探伤任务 SQL
 */
public class WeldingTaskWTSql {


    /** 部件订单信息查询 SELECT 字段（与 Count 保持一致，避免重复定义） */
    private static final String PART_ORDER_INFO_SELECT =
            "   " + WeldingTaskTableRelation.ALIAS_QC_TASK + ".JOBNUMBER, "
                    + WeldingTaskTableRelation.ALIAS_QC_TASK + ".PARTDRAWINGNUMBER, "
                    + WeldingTaskTableRelation.ALIAS_QC_TASK + ".PARTORDERID, "
                    + WeldingTaskTableRelation.ALIAS_PART_ORDER + ".MOMPARTSDRAWINGNAME, "
                    + WeldingTaskTableRelation.ALIAS_PART_ORDER + ".MOMPROJECTNAME, "
                    + WeldingTaskTableRelation.ALIAS_PART_ORDER + ".MOMPROJECTPLAN ";

    /** 部件订单信息查询 GROUP BY（替代原 DISTINCT，提升 Oracle 执行计划稳定性） */
    private static final String PART_ORDER_INFO_GROUP_BY =
            " GROUP BY "
                    + WeldingTaskTableRelation.ALIAS_QC_TASK + ".JOBNUMBER, "
                    + WeldingTaskTableRelation.ALIAS_QC_TASK + ".PARTDRAWINGNUMBER, "
                    + WeldingTaskTableRelation.ALIAS_QC_TASK + ".PARTORDERID, "
                    + WeldingTaskTableRelation.ALIAS_PART_ORDER + ".MOMPARTSDRAWINGNAME, "
                    + WeldingTaskTableRelation.ALIAS_PART_ORDER + ".MOMPROJECTNAME, "
                    + WeldingTaskTableRelation.ALIAS_PART_ORDER + ".MOMPROJECTPLAN ";

    private static final String WELD_DETAIL_WHERE_ACTIVE =
            " AND (hfm.MOMDATASTATE IS NULL OR hfm.MOMDATASTATE = '0') "
                    + " AND (hf.MOMDATASTATE IS NULL OR hf.MOMDATASTATE = '0') ";

    /**
     * 按工号、部件号、项目计划年/月查询部件订单信息（条件均可为空）。
     * <p>关联：{@link WeldingTaskTableRelation#ON_QC_TASK_TO_PART_ORDER}</p>
     * <p>返回字段含义：</p>
     * <p>wt.JOBNUMBER：工号</p>
     * <p>wt.PARTDRAWINGNUMBER：部件号（部件图号）</p>
     * <p>wt.PARTORDERID：部件订单ID</p>
     * <p>scgl.MOMPARTSDRAWINGNAME：部件名称</p>
     * <p>scgl.MOMPROJECTNAME：项目名称</p>
     * <p>scgl.MOMPROJECTPLAN：项目时间</p>
     */
    public static StringBuilder queryPartOrderInfo(WeldingTaskPartOrderQuery query) {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT ")
                .append(PART_ORDER_INFO_SELECT)
                .append(WeldingTaskTableRelation.FROM_QC_TASK)
                .append(WeldingTaskTableRelation.JOIN_QC_TASK_LEFT_PART_ORDER);
        appendPartOrderInfoConditions(sql, query);
        sql.append(PART_ORDER_INFO_GROUP_BY)
                .append(" ORDER BY ")
                .append(WeldingTaskTableRelation.ALIAS_QC_TASK).append(".JOBNUMBER, ")
                .append(WeldingTaskTableRelation.ALIAS_QC_TASK).append(".PARTDRAWINGNUMBER ");
        return sql;
    }

    /**
     * 部件订单信息查询总条数（与 {@link #queryPartOrderInfo} 条件一致）
     */
    public static StringBuilder queryPartOrderInfoCount(WeldingTaskPartOrderQuery query) {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT COUNT(DISTINCT ")
                .append(WeldingTaskTableRelation.ALIAS_QC_TASK).append(".PARTORDERID) ")
                .append(WeldingTaskTableRelation.FROM_QC_TASK)
                .append(WeldingTaskTableRelation.JOIN_QC_TASK_LEFT_PART_ORDER);
        appendPartOrderInfoConditions(sql, query);
        return sql;
    }

    private static void appendPartOrderInfoConditions(StringBuilder sql, WeldingTaskPartOrderQuery query) {
        sql.append(" WHERE 1 = 1 ");
        sql.append(WeldingTaskTableRelation.wherePartOrderActive(WeldingTaskTableRelation.ALIAS_PART_ORDER));
        if (query == null) {
            return;
        }
        if (StringUtils.isNotEmpty(query.getJOBNUMBER())) {
            sql.append(" AND ").append(WeldingTaskTableRelation.ALIAS_QC_TASK).append(".JOBNUMBER LIKE '%")
                    .append(query.getJOBNUMBER()).append("%' ");
        }
        if (StringUtils.isNotEmpty(query.getPARTDRAWINGNUMBER())) {
            sql.append(" AND ").append(WeldingTaskTableRelation.ALIAS_QC_TASK).append(".PARTDRAWINGNUMBER LIKE '%")
                    .append(query.getPARTDRAWINGNUMBER()).append("%' ");
        }
        appendMomProjectPlanYearMonth(sql, WeldingTaskTableRelation.ALIAS_PART_ORDER + ".MOMPROJECTPLAN",
                query.getSEARCHYEAR(), query.getSEARCHMONTH());
    }

    /**
     * 按 MOMPROJECTPLAN（yyyy-MM-dd，如 2026-04-01）筛选年/月，使用 LIKE 避免空值/短值 TO_DATE 报 ORA-01840。
     */
    private static void appendMomProjectPlanYearMonth(StringBuilder sql, String planCol, String year, String month) {
        String y = StringUtils.isEmpty(year) ? "" : year.trim().replaceAll("[^0-9]", "");
        String m = StringUtils.isEmpty(month) ? "" : month.trim().replaceAll("[^0-9]", "");
        if (StringUtils.isEmpty(y) && StringUtils.isEmpty(m)) {
            return;
        }
        if (StringUtils.isNotEmpty(y) && StringUtils.isEmpty(m)) {
            sql.append(" AND ").append(planCol).append(" LIKE '").append(y).append("-%' ");
            return;
        }
        if (StringUtils.isEmpty(y) && StringUtils.isNotEmpty(m)) {
            int monthVal = Integer.parseInt(m);
            String monthPad = monthVal < 10 ? "0" + monthVal : String.valueOf(monthVal);
            String monthPlain = String.valueOf(monthVal);
            sql.append(" AND (").append(planCol).append(" LIKE '%-").append(monthPad).append("-%' ");
            if (!monthPad.equals(monthPlain)) {
                sql.append(" OR ").append(planCol).append(" LIKE '%-").append(monthPlain).append("-%' ");
            }
            sql.append(") ");
            return;
        }
        int monthVal = Integer.parseInt(m);
        String monthPad = monthVal < 10 ? "0" + monthVal : String.valueOf(monthVal);
        String monthPlain = String.valueOf(monthVal);
        sql.append(" AND (").append(planCol).append(" LIKE '").append(y).append("-").append(monthPad).append("%' ");
        if (!monthPad.equals(monthPlain)) {
            sql.append(" OR ").append(planCol).append(" LIKE '").append(y).append("-").append(monthPlain).append("%' ");
        }
        sql.append(") ");
    }

    /**
     * 按部件订单ID查询焊缝父子结构（仅固定焊对接焊缝）。
     * <p>过滤条件：</p>
     * <p>wt.PARTORDERID：部件订单ID</p>
     * <p>wt.COMPONENTDRAWINGNUMBER：零件图号（可选，模糊匹配）</p>
     * <p>wt.WELDTYPENAME = 固定焊对接焊缝</p>
     * <p>hfm.MOMDATASTATE = 0、hf.MOMDATASTATE = 0（仅有效数据）</p>
     * <p>返回字段含义（父节点）：</p>
     * <p>hf.MOMBY1：零件图号（父级分组键之一）</p>
     * <p>hf.MOMBY2：批次号（父级分组键之一）</p>
     * <p>wt.BASEMETAL / wt.BASEMETALDIAMETER / wt.BASEMETALTHICKNESS：母材材质/外径/壁厚</p>
     * <p>wt.SONMETAL / wt.SONMETALDIAMETER / wt.SONMETALTHICKNESS：子材材质/外径/壁厚</p>
     * <p>wt.FLAWNODE：探伤方点</p>
     * <p>wt.FLAWTYPE：探伤方法</p>
     * <p>wt.QCFORMTEMPLATENAME：探伤表单</p>
     * <p>wt.QCSTANDARDNAME：检验标准</p>
     * <p>wt.DELEGATEISSUE：焊缝委托是否下发（0 未下发，1 已下发）</p>
     * <p>返回字段含义（子节点）：</p>
     * <p>hfm.MOMWELDCODE：焊缝编号</p>
     * <p>wt.GROOVE：坡口形式</p>
     * <p>wt.QUALIFIED：检验结果（0:合格,1:不合格,2:未检）</p>
     */
    public static StringBuilder queryWeldTreeByPartId(String partOrderId, String pDrawingNumber) {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT ")
                .append("   wt.ID WELDQCTASKID, ")      // 探伤任务ID
                .append("   hf.MOMBY1 PDRAWINGNUMBER, ") // 零件图号（父级分组键）
                .append("   hf.MOMBY2, ")              // 批次号
                .append("   wt.BASEMETAL, ")           // 母材材质
                .append("   wt.BASEMETALDIAMETER, ")   // 母材外径
                .append("   wt.BASEMETALTHICKNESS, ")  // 母材壁厚
                .append("   wt.SONMETAL, ")            // 子材材质
                .append("   wt.SONMETALDIAMETER, ")    // 子材外径
                .append("   wt.SONMETALTHICKNESS, ")   // 子材壁厚
                .append("   wt.FLAWNODE, ")            // 探伤方点
                .append("   wt.FLAWTYPE, ")            // 探伤方法
                .append("   wt.QCFORMTEMPLATENAME, ")  // 探伤表单
                .append("   wt.QCSTANDARDNAME, ")      // 检验标准
                .append("   wt.WELDINGMETHOD, ")       // 焊接方法
                .append("   wt.PACKAGENO, ")           // 弯曲角度
                .append("   wt.DELEGATEISSUE, ")       // 焊缝委托是否下发
                .append("   hfm.MOMWELDCODE, ")        // 焊缝编号（子级）
                .append("   wt.GROOVE, ")              // 坡口形式（子级）
                .append("   wt.QUALIFIED ")            // 检验结果（子级）
                .append(WeldingTaskTableRelation.FROM_QC_TASK)
                .append(WeldingTaskTableRelation.JOIN_QC_TASK_LEFT_DETAIL)
                .append(WeldingTaskTableRelation.JOIN_DETAIL_LEFT_HEADER)
                .append(" WHERE 1 = 1 ")
                .append(" AND wt.PARTORDERID = '").append(escapeSqlLiteral(partOrderId)).append("' ")
                .append(" AND wt.WELDTYPENAME = '固定焊对接焊缝' ")
                .append(WELD_DETAIL_WHERE_ACTIVE);
        if (StringUtils.isNotEmpty(pDrawingNumber)) {
            sql.append(" AND wt.COMPONENTDRAWINGNUMBER LIKE '%").append(escapeSqlLiteral(pDrawingNumber)).append("%' ");
        }
        sql.append(" ORDER BY hf.MOMBY1, hf.MOMBY2, hfm.MOMWELDCODE ");
        return sql;
    }

    /**
     * 按部件订单ID和指定焊缝类型查询探伤数据明细，返回平铺列表。
     */
    public static StringBuilder queryWeldListByWeldTypeName(String partOrderId, String pDrawingNumber, String weldTypeName) {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT ")
                .append("   wt.ID WELDQCTASKID, ")      // 探伤任务ID
                .append("   wt.WELDTYPENAME, ")         // 焊缝类型名称
                .append("   wt.COMPONENTDRAWINGNUMBER PDRAWINGNUMBER, ") // 零件图号
                .append(WeldingTaskTableRelation.SELECT_DISPATCH_BATCH_NO)      // 批次号（来源派工单）
                .append("   wt.BASEMETAL, ")           // 母材材质
                .append("   wt.BASEMETALDIAMETER, ")   // 母材外径
                .append("   wt.BASEMETALTHICKNESS, ")  // 母材壁厚
                .append("   wt.SONMETAL, ")            // 子材材质
                .append("   wt.SONMETALDIAMETER, ")    // 子材外径
                .append("   wt.SONMETALTHICKNESS, ")   // 子材壁厚
                .append("   wt.FLAWNODE, ")            // 探伤方点
                .append("   wt.FLAWTYPE, ")            // 探伤方法
                .append("   wt.QCFORMTEMPLATENAME, ")  // 探伤表单
                .append("   wt.QCSTANDARDNAME, ")      // 检验标准
                .append("   wt.WELDINGMETHOD, ")       // 焊接方法
                .append("   wt.PACKAGENO, ")           // 弯曲角度
                .append("   wt.SAMPLINGPROPORTION, ")  // 抽检比例
                .append("   wt.DELEGATEISSUE, ")       // 焊缝委托是否下发
                .append("   hfm.MOMWELDCODE, ")        // 焊缝编号
                .append("   wt.GROOVE, ")              // 坡口形式
                .append("   wt.QUALIFIED ")            // 检验结果
                .append(WeldingTaskTableRelation.FROM_QC_TASK)
                .append(WeldingTaskTableRelation.JOIN_QC_TASK_LEFT_DETAIL)
                .append(WeldingTaskTableRelation.JOIN_DETAIL_LEFT_HEADER)
                .append(WeldingTaskTableRelation.JOIN_QC_TASK_LEFT_DISPATCH_ORDER);
        appendWeldListConditions(sql, partOrderId, pDrawingNumber, weldTypeName);
        sql.append(" ORDER BY wt.COMPONENTDRAWINGNUMBER, hfm.MOMWELDCODE ");
        return sql;
    }

    /**
     * queryWeldListByWeldTypeName 的总条数（与查询条件一致，不含排序）
     */
    public static StringBuilder queryWeldListByWeldTypeNameCount(String partOrderId, String pDrawingNumber, String weldTypeName) {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT COUNT(1) FROM ( ")
                .append(" SELECT wt.ID ")
                .append(WeldingTaskTableRelation.FROM_QC_TASK)
                .append(WeldingTaskTableRelation.JOIN_QC_TASK_LEFT_DETAIL)
                .append(WeldingTaskTableRelation.JOIN_DETAIL_LEFT_HEADER);
        appendWeldListConditions(sql, partOrderId, pDrawingNumber, weldTypeName);
        sql.append(" ) ");
        return sql;
    }

    /**
     * 指定焊缝类型探伤明细查询的公共 WHERE 条件（数据查询与总条数查询共用）
     */
    private static void appendWeldListConditions(StringBuilder sql, String partOrderId, String pDrawingNumber, String weldTypeName) {
        sql.append(" WHERE 1 = 1 ")
                .append(" AND wt.PARTORDERID = '").append(escapeSqlLiteral(partOrderId)).append("' ")
                .append(" AND wt.WELDTYPENAME = '").append(escapeSqlLiteral(weldTypeName)).append("' ")
                .append(WELD_DETAIL_WHERE_ACTIVE);
        if (StringUtils.isNotEmpty(pDrawingNumber)) {
            sql.append(" AND wt.COMPONENTDRAWINGNUMBER LIKE '%").append(escapeSqlLiteral(pDrawingNumber)).append("%' ");
        }
    }




    /**
     * 按部件订单ID查询附件探伤数据父子结构。
     * <p>和 queryWeldTreeByPartId 返回字段保持一致，仅 WELDTYPENAME 过滤条件不同。</p>
     */
    public static StringBuilder queryAttachmentFlawDetectWeldTreeByPartId(String partOrderId, String pDrawingNumber) {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT ")
                .append("   wt.ID WELDQCTASKID, ")      // 探伤任务ID
                .append("   wt.WELDTYPENAME, ")         // 焊缝名称
                .append("   wt.COMPONENTDRAWINGNUMBER PDRAWINGNUMBER, ") // 零件图号（父级分组键）
                .append("   wt.BASEMETAL, ")           // 母材材质
                .append("   wt.BASEMETALDIAMETER, ")   // 母材外径
                .append("   wt.BASEMETALTHICKNESS, ")  // 母材壁厚
                .append("   wt.SONMETAL, ")            // 子材材质
                .append("   wt.SONMETALDIAMETER, ")    // 子材外径
                .append("   wt.SONMETALTHICKNESS, ")   // 子材壁厚
                .append("   wt.FLAWNODE, ")            // 探伤方点
                .append("   wt.FLAWTYPE, ")            // 探伤方法
                .append("   wt.QCFORMTEMPLATENAME, ")  // 探伤表单
                .append("   wt.QCSTANDARDNAME, ")      // 检验标准
                .append("   wt.WELDINGMETHOD, ")       // 焊接方法
                .append("   wt.PACKAGENO, ")           // 弯曲角度
                .append("   wt.DELEGATEISSUE, ")       // 焊缝委托是否下发
                .append(WeldingTaskTableRelation.SELECT_DISPATCH_BATCH_NO)        // 批次号（来源派工单）
                .append("   hfm.MOMWELDCODE, ")        // 焊缝编号（子级）
                .append("   wt.GROOVE, ")              // 坡口形式（子级）
                .append("   wt.QUALIFIED ")            // 检验结果（子级）
                .append(WeldingTaskTableRelation.FROM_QC_TASK)
                .append(WeldingTaskTableRelation.JOIN_QC_TASK_LEFT_DETAIL)
                .append(WeldingTaskTableRelation.JOIN_DETAIL_LEFT_HEADER)
                .append(WeldingTaskTableRelation.JOIN_QC_TASK_LEFT_DISPATCH_ORDER);
        appendAttachmentFlawDetectConditions(sql, partOrderId, pDrawingNumber);
        sql.append(" ORDER BY wt.COMPONENTDRAWINGNUMBER, hfm.MOMWELDCODE ");
        return sql;
    }

    /**
     * queryAttachmentFlawDetectWeldTreeByPartId 的总条数（与查询条件一致，不含排序）
     */
    public static StringBuilder queryAttachmentFlawDetectWeldTreeByPartIdCount(String partOrderId, String pDrawingNumber) {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT COUNT(1) FROM ( ")
                .append(" SELECT wt.ID ")
                .append(WeldingTaskTableRelation.FROM_QC_TASK)
                .append(WeldingTaskTableRelation.JOIN_QC_TASK_LEFT_DETAIL)
                .append(WeldingTaskTableRelation.JOIN_DETAIL_LEFT_HEADER);
        appendAttachmentFlawDetectConditions(sql, partOrderId, pDrawingNumber);
        sql.append(" ) ");
        return sql;
    }

    /**
     * 附件探伤明细查询的公共 WHERE 条件（数据查询与总条数查询共用）
     */
    private static void appendAttachmentFlawDetectConditions(StringBuilder sql, String partOrderId, String pDrawingNumber) {
        sql.append(" WHERE 1 = 1 ")
                .append(" AND wt.PARTORDERID = '").append(escapeSqlLiteral(partOrderId)).append("' ")
                .append(" AND wt.WELDTYPENAME IN ( ")
                .append(queryAttachmentFlawDetectWeldTypeNames())
                .append(" ) ")
                .append(WELD_DETAIL_WHERE_ACTIVE);
        if (StringUtils.isNotEmpty(pDrawingNumber)) {
            sql.append(" AND wt.COMPONENTDRAWINGNUMBER LIKE '%").append(escapeSqlLiteral(pDrawingNumber)).append("%' ");
        }
    }

    /**
     * 查询 103 车间探伤配置中配置过的焊缝类型名称，用于过滤 DGMOMPTWELDQCTASK.WELDTYPENAME。
     */
    private static StringBuilder queryAttachmentFlawDetectWeldTypeNames() {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT DISTINCT DgMomFgmWeldType.MomWeldTypeName ")
                .append(" FROM DGMOMPTFlawDetectConfig FlawDetectConfig ")
                .append(" INNER JOIN DGMOMPTGCJMSYMGCGL GCJMSYMGCGL ON FlawDetectConfig.workshopId = GCJMSYMGCGL.ID ")
                .append(" INNER JOIN DGMOMPTDgMomFgmWeldType DgMomFgmWeldType ON FlawDetectConfig.weldType = DgMomFgmWeldType.ID ")
                .append(" WHERE GCJMSYMGCGL.MomFactoryShortName = '103' ")
                .append(" AND DgMomFgmWeldType.MomWeldTypeName IS NOT NULL ");
        return sql;
    }

    /**
     * 根据探伤任务ID集合查询固定焊射线委托推送数据（关联 4 张表）。
     */
    public static StringBuilder queryRayEntrustPushRows(String weldQcTaskIdsInSql) {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT ")
                .append("   wt.ID WELDQCTASKID, ")               // 探伤任务ID
                .append("   wt.JOBNUMBER, ")                     // 工号
                .append("   wt.PARTDRAWINGNUMBER, ")             // 部件号（部件图号）
                .append("   wt.PARTDRAWINGNAME, ")               // 部件图名
                .append("   scgl.MOMPARTSDRAWINGNAME, ")         // 部件名称
                .append("   hf.MOMBATCHCOMPONENTORDERID PIPELOOPID, ") // 生产订单分批id
                .append("   wt.GROOVE, ")                        // 坡口形式
                .append("   wt.FLAWNODE, ")                      // 探伤方点
                .append("   wt.QCSTANDARDNAME, ")                // 检验标准
                .append("   wt.WELDINGMETHOD, ")                 // 焊接方法
                .append("   wt.SURFACECONDITION, ")              // 表面条件
                .append("   wt.FLAWTYPE, ")                      // 探伤方法
                .append("   wt.REMARK, ")                        // 备注
                .append("   wt.DECLARANTER, ")                   // 申报人
                .append("   wt.COMPONENTDRAWINGNUMBER, ")        // 零件图号
                .append("   wt.BASEMETAL, ")                     // 母材材质
                .append("   wt.BASEMETALDIAMETER, ")             // 母材外径
                .append("   wt.BASEMETALTHICKNESS, ")            // 母材壁厚
                .append("   wt.SONMETAL, ")                      // 子材材质
                .append("   wt.SONMETALDIAMETER, ")              // 子材外径
                .append("   wt.SONMETALTHICKNESS, ")             // 子材壁厚
                .append("   wt.SLICEBITSNUM, ")                  // 片位数(透照张数)
                .append("   wt.SAMPLINGPROPORTION, ")            // 抽检比例
                .append("   wt.SDRAWINGLNUMBER, ")               // 子材零件图号
                .append("   wt.SDRAWINGNAME, ")                  // 子材零件名称
                .append("   wt.REPAIRSTATUS, ")                  // 返修状态-0: 未返修,1: 已返修,
                .append("   wt.WELDTOTALNUM WELDINGJOINT, ")      // 焊缝条数（焊口数）
                .append("   hfm.MOMWELDCODE ")                    // 焊缝编号
                .append(WeldingTaskTableRelation.FROM_QC_TASK)
                .append(WeldingTaskTableRelation.JOIN_QC_TASK_LEFT_PART_ORDER)
                .append(WeldingTaskTableRelation.JOIN_QC_TASK_LEFT_DETAIL)
                .append(WeldingTaskTableRelation.JOIN_DETAIL_LEFT_HEADER)
                .append(" WHERE wt.ID IN (").append(weldQcTaskIdsInSql).append(") ")
                .append(" AND wt.WELDTYPENAME = '固定焊对接焊缝' ")
                .append(WELD_DETAIL_WHERE_ACTIVE)
                .append(" ORDER BY wt.JOBNUMBER, wt.PARTDRAWINGNUMBER, wt.COMPONENTDRAWINGNUMBER, hfm.MOMWELDCODE ");
        return sql;
    }

    /**
     * 按工号、部件图号、零件图号将固定焊探伤任务标记为已下发（DELEGATEISSUE=1）。
     */
    public static StringBuilder updateDelegateIssueIssued(String jobNumber, String partDrawingNumber,
                                                          String componentDrawingNumber) {
        String wt = WeldingTaskTableRelation.ALIAS_QC_TASK;
        StringBuilder sql = new StringBuilder();
        sql.append(" UPDATE ").append(DGMOMPTWELDQCTASK.TABLE_NAME).append(" ").append(wt)
                .append(" SET ").append(wt).append(".").append(WeldingTaskTableRelation.COL_DELEGATE_ISSUE)
                .append(" = '1' ")
                .append(" WHERE ").append(wt).append(".WELDTYPENAME = '固定焊对接焊缝' ")
                .append(" AND ").append(wt).append(".JOBNUMBER = '").append(escapeSqlLiteral(jobNumber)).append("' ")
                .append(" AND ").append(wt).append(".PARTDRAWINGNUMBER = '")
                .append(escapeSqlLiteral(partDrawingNumber)).append("' ");
        if (StringUtils.isEmpty(componentDrawingNumber)) {
            sql.append(" AND ").append(wt).append(".COMPONENTDRAWINGNUMBER IS NULL ");
        } else {
            sql.append(" AND ").append(wt).append(".COMPONENTDRAWINGNUMBER = '")
                    .append(escapeSqlLiteral(componentDrawingNumber)).append("' ");
        }
        return sql;
    }

    private static String escapeSqlLiteral(String value) {
        return value == null ? "" : value.replace("'", "''");
    }
}
