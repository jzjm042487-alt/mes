package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WeldingTaskWT.relation;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WeldingTaskWT.entity.DGMOMPTDGMOMGLLXHFB;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WeldingTaskWT.entity.DGMOMPTDGMOMGLLXHFMXB;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WeldingTaskWT.entity.DGMOMPTWELDQCTASK;

/**
 * 焊接探伤任务相关表 SQL 关联关系定义。
 *
 * <pre>
 * DGMOMPTDGMOMGLCLFSCGL (生产管理/部件订单)
 *         ▲
 *         │ 1 : N  PARTORDERID → ID
 *         │
 * DGMOMPTWELDQCTASK (焊缝探伤任务) ──WELDID──► DGMOMPTDGMOMGLLXHFB (焊缝主表)
 *         │ 1 : 1  WELDDETAILID → ID              ▲
 *         │                                      │ 1 : N  PARENTID → ID
 *         └────────────────────────────────► DGMOMPTDGMOMGLLXHFMXB (焊缝明细表)
 * </pre>
 */
public final class WeldingTaskTableRelation {

    private WeldingTaskTableRelation() {
    }

    // ======================== 表名 ========================

    /** 焊缝主表 */
    public static final String TABLE_WELD_HEADER = DGMOMPTDGMOMGLLXHFB.TABLE_NAME;
    /** 焊缝明细表 */
    public static final String TABLE_WELD_DETAIL = DGMOMPTDGMOMGLLXHFMXB.TABLE_NAME;
    /** 焊缝探伤任务表 */
    public static final String TABLE_WELD_QC_TASK = DGMOMPTWELDQCTASK.TABLE_NAME;
    /** 生产管理表（部件订单） */
    public static final String TABLE_PART_ORDER = "DGMOMPTDGMOMGLCLFSCGL";
    /** 班组派工单 */
    public static final String TABLE_DISPATCH_ORDER = "DGMOMPTDISPATCHORDER";

    // ======================== 常用别名（与系统 SQL 写法一致） ========================

    /** 焊缝主表别名 */
    public static final String ALIAS_WELD_HEADER = "hf";
    /** 焊缝明细表别名 */
    public static final String ALIAS_WELD_DETAIL = "hfm";
    /** 探伤任务表别名 */
    public static final String ALIAS_QC_TASK = "wt";
    /** 生产管理表别名 */
    public static final String ALIAS_PART_ORDER = "scgl";
    /** 派工单别名 */
    public static final String ALIAS_DISPATCH_ORDER = "do";

    // ======================== 关联字段 ========================

    /** 明细表外键：上级焊缝主表 ID */
    public static final String COL_DETAIL_PARENT_ID = "PARENTID";
    /** 探伤任务外键：焊缝明细 ID */
    public static final String COL_QC_WELD_DETAIL_ID = "WELDDETAILID";
    /** 探伤任务外键：焊缝主表 ID */
    public static final String COL_QC_WELD_ID = "WELDID";
    /** 探伤任务外键：部件订单 ID */
    public static final String COL_QC_PART_ORDER_ID = "PARTORDERID";
    /** 探伤任务外键：派工单 ID */
    public static final String COL_QC_DISPATCH_ORDER_ID = "DISPATCHORDERID";
    /** 主键字段 */
    public static final String COL_ID = "ID";
    /** 派工单：批次号 */
    public static final String COL_DISPATCH_BATCH_NO = "BATCHNO";
    /** 焊缝委托是否下发：0 未下发，1 已下发 */
    public static final String COL_DELEGATE_ISSUE = "DELEGATEISSUE";

    /** 生产管理：是否已删除（0 未删除） */
    public static final String COL_PART_ORDER_HAS_DELETED = "HASDELETED";
    /** 生产管理：数据状态（0 有效，1 无效） */
    public static final String COL_PART_ORDER_MOM_DATA_STATE = "MOMDATASTATE";
    /** 生产管理：是否弃用（0 否，1 是） */
    public static final String COL_PART_ORDER_MOM_LS_ABANDON = "MOMLSABANDON";

    /**
     * 生产管理表有效数据条件
     * <p>生产管理数据必定可关联，直接按有效条件过滤。</p>
     *
     * @param partOrderAlias 生产管理表别名，如 {@link #ALIAS_PART_ORDER}
     */
    public static String wherePartOrderActive(String partOrderAlias) {
        return " AND ( " + partOrderAlias + "." + COL_PART_ORDER_HAS_DELETED + " = 0"
                + " or " + partOrderAlias + "." + COL_PART_ORDER_MOM_DATA_STATE + " = '0' )";
    }

    // ======================== ON 条件（表名，无别名） ========================

    /**
     * 主子：焊缝明细 → 焊缝主表（多对一）
     * <p>{@code DGMOMPTDGMOMGLLXHFMXB.PARENTID = DGMOMPTDGMOMGLLXHFB.ID}</p>
     */
    public static final String ON_DETAIL_TO_HEADER =
            TABLE_WELD_DETAIL + "." + COL_DETAIL_PARENT_ID + " = " + TABLE_WELD_HEADER + "." + COL_ID;

    /**
     * 主子：焊缝主表 → 焊缝明细（一对多，反向书写）
     */
    public static final String ON_HEADER_TO_DETAIL = ON_DETAIL_TO_HEADER;

    /**
     * 平级一一对应：探伤任务 → 焊缝明细
     * <p>{@code DGMOMPTWELDQCTASK.WELDDETAILID = DGMOMPTDGMOMGLLXHFMXB.ID}</p>
     */
    public static final String ON_QC_TASK_TO_DETAIL =
            TABLE_WELD_QC_TASK + "." + COL_QC_WELD_DETAIL_ID + " = " + TABLE_WELD_DETAIL + "." + COL_ID;

    /**
     * 平级一一对应：焊缝明细 → 探伤任务（反向）
     */
    public static final String ON_DETAIL_TO_QC_TASK = ON_QC_TASK_TO_DETAIL;

    /**
     * 探伤任务 → 焊缝主表（直接字段）
     * <p>{@code DGMOMPTWELDQCTASK.WELDID = DGMOMPTDGMOMGLLXHFB.ID}</p>
     */
    public static final String ON_QC_TASK_TO_HEADER =
            TABLE_WELD_QC_TASK + "." + COL_QC_WELD_ID + " = " + TABLE_WELD_HEADER + "." + COL_ID;

    /**
     * 探伤任务 → 生产管理（部件订单）
     * <p>{@code DGMOMPTWELDQCTASK.PARTORDERID = DGMOMPTDGMOMGLCLFSCGL.ID}</p>
     */
    public static final String ON_QC_TASK_TO_PART_ORDER =
            TABLE_WELD_QC_TASK + "." + COL_QC_PART_ORDER_ID + " = " + TABLE_PART_ORDER + "." + COL_ID;

    /**
     * 探伤任务经明细间接关联焊缝主表
     * <p>{@code wt.WELDDETAILID = hfm.ID AND hfm.PARENTID = hf.ID}</p>
     */
    public static final String ON_QC_TASK_TO_HEADER_VIA_DETAIL =
            ALIAS_QC_TASK + "." + COL_QC_WELD_DETAIL_ID + " = " + ALIAS_WELD_DETAIL + "." + COL_ID
                    + " AND " + ALIAS_WELD_DETAIL + "." + COL_DETAIL_PARENT_ID + " = " + ALIAS_WELD_HEADER + "." + COL_ID;

    // ======================== 兼容旧常量名 ========================

    /** @deprecated 请使用 {@link #ON_DETAIL_TO_HEADER} */
    @Deprecated
    public static final String REL_HEADER_TO_DETAIL = ON_DETAIL_TO_HEADER;

    /** @deprecated 请使用 {@link #ON_QC_TASK_TO_DETAIL} */
    @Deprecated
    public static final String REL_QC_TASK_TO_DETAIL = ON_QC_TASK_TO_DETAIL;

    /** @deprecated 请使用 {@link #ON_QC_TASK_TO_HEADER} */
    @Deprecated
    public static final String REL_QC_TASK_TO_HEADER = ON_QC_TASK_TO_HEADER;

    // ======================== JOIN 片段（带别名，可直接拼接 SQL） ========================

    /** 探伤任务 LEFT JOIN 焊缝明细 */
    public static final String JOIN_QC_TASK_LEFT_DETAIL =
            " LEFT JOIN " + TABLE_WELD_DETAIL + " " + ALIAS_WELD_DETAIL
                    + " ON " + ALIAS_WELD_DETAIL + "." + COL_ID + " = " + ALIAS_QC_TASK + "." + COL_QC_WELD_DETAIL_ID;

    /** 焊缝明细 LEFT JOIN 焊缝主表 */
    public static final String JOIN_DETAIL_LEFT_HEADER =
            " LEFT JOIN " + TABLE_WELD_HEADER + " " + ALIAS_WELD_HEADER
                    + " ON " + ALIAS_WELD_HEADER + "." + COL_ID + " = " + ALIAS_WELD_DETAIL + "." + COL_DETAIL_PARENT_ID;

    /** 探伤任务 LEFT JOIN 焊缝主表（经 WELDID 直接关联） */
    public static final String JOIN_QC_TASK_LEFT_HEADER =
            " LEFT JOIN " + TABLE_WELD_HEADER + " " + ALIAS_WELD_HEADER
                    + " ON " + ALIAS_WELD_HEADER + "." + COL_ID + " = " + ALIAS_QC_TASK + "." + COL_QC_WELD_ID;

    /** 探伤任务 LEFT JOIN 生产管理 */
    public static final String JOIN_QC_TASK_LEFT_PART_ORDER =
            " LEFT JOIN " + TABLE_PART_ORDER + " " + ALIAS_PART_ORDER
                    + " ON " + ALIAS_PART_ORDER + "." + COL_ID + " = " + ALIAS_QC_TASK + "." + COL_QC_PART_ORDER_ID;

    /**
     * 探伤任务 LEFT JOIN 派工单（取批次号等字段，关联列 wt.DISPATCHORDERID → do.ID 走派工单主键）
     */
    public static final String JOIN_QC_TASK_LEFT_DISPATCH_ORDER =
            " LEFT JOIN " + TABLE_DISPATCH_ORDER + " " + ALIAS_DISPATCH_ORDER
                    + " ON " + ALIAS_DISPATCH_ORDER + "." + COL_ID + " = " + ALIAS_QC_TASK + "."
                    + COL_QC_DISPATCH_ORDER_ID;

    /** 派工单批次号 SELECT 片段：do.BATCHNO MOMBY2 */
    public static final String SELECT_DISPATCH_BATCH_NO =
            "   " + ALIAS_DISPATCH_ORDER + "." + COL_DISPATCH_BATCH_NO + " MOMBY2, ";

    /**
     * 探伤任务关联焊缝主表+明细（与 DsjServerImpl 写法一致）
     * <pre>
     * LEFT JOIN DGMOMPTDGMOMGLLXHFMXB hfm ON hfm.ID = wt.WELDDETAILID
     * LEFT JOIN DGMOMPTDGMOMGLLXHFB hf ON hf.ID = hfm.PARENTID
     * </pre>
     */
    public static final String JOIN_QC_TASK_CHAIN_DETAIL_HEADER =
            JOIN_QC_TASK_LEFT_DETAIL + JOIN_DETAIL_LEFT_HEADER;

    /**
     * 探伤任务关联明细+主表+生产管理（完整链路）
     */
    public static final String JOIN_QC_TASK_CHAIN_DETAIL_HEADER_PART_ORDER =
            JOIN_QC_TASK_CHAIN_DETAIL_HEADER + JOIN_QC_TASK_LEFT_PART_ORDER;

    /**
     * 以探伤任务为主表的 FROM 子句骨架
     * <pre>
     * FROM DGMOMPTWELDQCTASK wt
     * </pre>
     */
    public static final String FROM_QC_TASK =
            " FROM " + TABLE_WELD_QC_TASK + " " + ALIAS_QC_TASK;

    /**
     * 拼接 ON 条件（别名.字段 = 别名.字段）
     */
    public static String on(String leftAlias, String leftCol, String rightAlias, String rightCol) {
        return leftAlias + "." + leftCol + " = " + rightAlias + "." + rightCol;
    }
}
