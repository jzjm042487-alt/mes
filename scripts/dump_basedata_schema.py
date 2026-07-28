#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""导出 102 基础数据主线 + PLM 支线相关表结构到 Markdown。
表名来源：fgm SpringBoot 代码 @TableName / SQL FROM。
"""
import sys, os
sys.path.insert(0, r'D:\codeing\01-projects\sql-agent\oracle_dgmompt')
sys.stdout.reconfigure(encoding='utf-8')
import oracledb
from connect_oracle import DB_CONFIG

# (表名, 中文说明, 分组)
TABLES = [
    # ===== 订单层（gzy）=====
    ("DGMOMPTDGMOMGLCLFSCGL", "材料分厂生产管理(部件订单主表)", "订单层"),
    ("DGMOMPTCOMPONENTORDER", "零件订单", "订单层"),
    ("DGMOMPTCOMPONENTBATCHORDER", "零件分批订单", "订单层"),
    ("DGMOMPTDISPATCHORDER", "派工单", "订单层"),
    ("DGMOMPTDISPATCHORDERDETAIL", "派工单明细", "订单层"),
    ("DGMOMPTDGMOMGLLXWLGLLJPFB", "排料/拼料表(接长拼料)", "排料"),
    ("DGMOMPTDGMOMGLLXWLGLLJPFBMX", "排料/拼料明细", "排料"),
    ("DGMOMPTDGMOMGLLJEJKGLXBK", "二级库管-下料卡(管圈追溯核心)", "排料"),
    ("DGMOMPTDGMOMGLLXWTFJB", "排料问题分解表(problemJson/resultJson/利用率)", "排料"),
    ("DGMOMPTMOMGLLJWLGLPLJLB", "排料记录主表", "排料"),
    ("DGMOMPTMOMGLLJWLGLPLMXB", "排料计划明细表", "排料"),
    ("DGMOMPTMOMGLLJJWLGLGXGSB", "拼法工序工时表", "排料"),
    ("DGMOMPTDGMOMGLHQYSCZXBHBZMX", "编号/流程号标准明细(hqy)", "排料"),
    # ===== 机焊/接长执行（lj计划 + fgm报工）=====
    ("DGMOMPTDGMOMGLLJSCZXJCBJH", "接长计划/班计划(生产执行中心,MomIssued下发)", "机焊执行"),
    ("DGMOMPTDGMOMGLSCZXBZBG", "报工记录表(班组报工,头尾码/焊接方向)", "机焊执行"),
    ("DGMOMPTDGMOMFGMSCADATOMOMH", "SCADA→MOM报工回传", "机焊执行"),
    ("DGMOMPTDGMOMGLFGMXNXBK", "虚拟线边库(虚拟报工)", "机焊执行"),
    ("DGMOMPTDGMOMGLLJJGYDB", "公用段主表(可公用连续段,拼法+NOS)", "机焊执行"),
    ("DGMOMPTDGMOMGLLJJGYDBMX", "公用段明细(每拼法对应段+累计公用量)", "机焊执行"),
    # ===== 热处理（sym，RCL炉次）=====
    ("DGMOMPTDGMOMGLSYMRCLLCB", "热处理炉次主表(炉设备/标准卡/方法/状态)", "热处理"),
    ("DGMOMPTDGMOMGLSYMRCLLCMXB", "热处理炉次明细(装炉管屏/派工单/XBK)", "热处理"),
    ("DGMOMPTDGMOMGLSYMRCLLCZCB", "热处理炉次装出/自检表", "热处理"),
    # ===== 水压/油包（lj，packing包号）=====
    ("DGMOMPTDGMOMGLLJJSCZXBHJLB", "水压包号记录主表(包号/水压工/是否水压)", "水压油包"),
    ("DGMOMPTDGMOMGLLJJBHMXB", "水压包号明细(派工单/XBK/数量)", "水压油包"),
    ("DGMOMPTDGMOMGLSYMZZPPZ", "组装配置(按MOMPROCESSTYPE定可选上游FORM)", "水压油包"),
    # ===== 主线：基础数据 =====
    ("CAPP_COMPONENTS_LIST_IF_TEMP", "零件清单接口临时表(PLM/CAPP来源)", "主线-接口临时"),
    ("DGMOMPTDGFGMCOMPONENTTEMP", "零件清单临时表", "主线-零件清单"),
    ("DGMOMPTDGFGMCOMPONENT", "零件清单正式表", "主线-零件清单"),
    ("DGMOMPTDGFGMBZCOMPONENT", "标准物料", "主线-零件清单"),
    ("DGMOMPTDGFGMBOM", "BOM表", "主线-BOM"),
    ("DGMOMPTDGFGMPROCESSROUTE", "工艺路线主表", "主线-工艺路线"),
    ("DGMOMPTDGFGMPROCESSROUTEMX", "工艺路线明细", "主线-工艺路线"),
    ("DGMOMPTDGFGMPROCESSFLOWCARD", "工艺流转卡(视图/表)", "主线-工艺流转卡"),
    ("DGMOMPTDGFGMPROCEFLOWCARDLS", "工艺流转卡临时表", "主线-工艺流转卡"),
    ("DGMOMPTDGFGMFILESUMMARY", "文件汇总", "主线-文件"),
    ("DGMOMPTDGFGMFILESUMMARYTEMP", "文件汇总临时表", "主线-文件"),
    ("DGMOMPTDGMOMGLFGMJCSJWLXH", "工序物料消耗(辅助工艺)", "主线-辅助工艺"),
    ("DGMOMPTDGMOMFGMHFHCXH", "焊材/焊媒信息(辅助工艺)", "主线-辅助工艺"),
    ("DGMOMPTDGMOMPIPEPROCESSTEMP", "管子工艺临时", "主线-辅助工艺"),
    ("DGMOMPTDGFGMPROCESSCARD", "工艺卡(工时来源)", "主线-工时"),
    # ===== 支线：PLM 接口 =====
    ("CAPP_TNY_REQUIRE_IF", "CAPP需求接口", "支线-PLM"),
    ("MOM_ROUTE_FLOW_IF_JK", "工艺流程接口", "支线-PLM"),
    ("DGMOMPTMOMDGFGMPLMGYK", "PLM工艺卡", "支线-PLM"),
    ("DGMOMPTMOMDGFGMPLMGYKMX", "PLM工艺卡明细", "支线-PLM"),
    ("DGMOMPTMOMDGFGMPLMLJQD", "PLM零件清单", "支线-PLM"),
    ("DGMOMPTMOMDGFGMPLMLJQDXGZS", "PLM零件清单修改", "支线-PLM"),
    ("DGMOMPTMOMDGFGMPLMSW", "PLM水压/一体化", "支线-PLM"),
    ("DGMOMPTMOMDGFGMPLMGYK", "PLM工艺卡", "支线-PLM"),
    ("DGMOMPTDGMOMGLSYMNPLMGZGY", "sym管子工艺主(PLM)", "支线-PLM-sym"),
    ("DGMOMPTDGMOMGLSYMNPLMGZGYMX", "sym管子工艺明细(PLM)", "支线-PLM-sym"),
    ("DGMOMPTDGMOMGLLJPLMGXHFTEMP", "lj工序焊缝临时(PLM)", "支线-PLM-lj"),
    ("DGMOMPTDGMOMGLLJPLMGBXXTEMP", "lj工步信息临时(PLM)", "支线-PLM-lj"),
    ("DGMOMPTDGMOMGLLJPLMGXGZTEMP", "lj工序工装临时(PLM)", "支线-PLM-lj"),
    ("DGMOMPTDGMOMGLLJNPLMGXGZB", "lj工序工装表(PLM)", "支线-PLM-lj"),
    ("DGMOMPTDGMOMGLLJNPLMGXHFB", "lj工序焊缝表(PLM)", "支线-PLM-lj"),
]

def get_owner(cur, table):
    cur.execute("""SELECT owner FROM all_tables WHERE table_name=:t
                   UNION SELECT owner FROM all_views WHERE view_name=:t""", {'t': table})
    r = cur.fetchone()
    return r[0] if r else None

def dump(cur, table):
    owner = get_owner(cur, table)
    if not owner:
        return None, [], None
    cur.execute("""SELECT column_name,data_type,data_length,data_precision,data_scale,nullable,column_id
                   FROM all_tab_columns WHERE owner=:o AND table_name=:t ORDER BY column_id""",
                {'o': owner, 't': table})
    cols = []
    for cn, dt, dl, dp, ds, nl, cid in cur.fetchall():
        if dt in ('NUMBER','NUMERIC'):
            ty = f"{dt}({dp},{ds})" if dp and ds else (f"{dt}({dp})" if dp else dt)
        elif dt in ('VARCHAR2','CHAR','NVARCHAR2','NCHAR'):
            ty = f"{dt}({dl})"
        else:
            ty = dt
        cols.append([cn, ty, 'Y' if nl=='Y' else 'N'])
    # comments
    cur.execute("""SELECT column_name,comments FROM all_col_comments WHERE owner=:o AND table_name=:t""",
                {'o': owner, 't': table})
    cmt = {r[0]: r[1] for r in cur.fetchall() if r[1]}
    for c in cols:
        c.append(cmt.get(c[0], ''))
    # rowcount
    rc = None
    try:
        cur.execute(f'SELECT COUNT(*) FROM {owner}."{table}"')
        rc = cur.fetchone()[0]
    except Exception:
        try:
            cur.execute(f'SELECT COUNT(*) FROM "{table}"')
            rc = cur.fetchone()[0]
        except Exception:
            rc = 'N/A'
    return owner, cols, rc

def main():
    dsn = oracledb.makedsn(DB_CONFIG['host'], DB_CONFIG['port'], sid=DB_CONFIG['sid'])
    c = oracledb.connect(user=DB_CONFIG['user'], password=DB_CONFIG['password'], dsn=dsn)
    cur = c.cursor()
    out = [f"# 102 基础数据主线 + PLM 支线 —— 后台表结构\n",
           f"> 连接：{DB_CONFIG['host']}:{DB_CONFIG['port']}/{DB_CONFIG['sid']}  用户：{DB_CONFIG['user']}\n",
           f"> 表名来源：fgm SpringBoot 代码 @TableName / SQL。自动导出。\n"]
    # 概览
    out.append("\n## 表清单概览\n\n| 分组 | 表名 | 说明 | 字段数 | 行数 |\n|---|---|---|---|---|")
    details = []
    seen = set()
    for table, desc, grp in TABLES:
        if table in seen:
            continue
        seen.add(table)
        owner, cols, rc = dump(cur, table)
        if owner is None:
            out.append(f"| {grp} | {table} | {desc} | **不存在** | - |")
            continue
        out.append(f"| {grp} | {table} | {desc} | {len(cols)} | {rc} |")
        d = [f"\n### {table}  \n**说明**：{desc}｜**分组**：{grp}｜**OWNER**：{owner}｜**行数**：{rc}\n",
             "| 字段 | 类型 | 可空 | 注释 |","|---|---|---|---|"]
        for cn, ty, nl, cm in cols:
            d.append(f"| {cn} | {ty} | {nl} | {cm} |")
        details.append("\n".join(d))
    out.append("\n---\n\n## 表结构详情\n")
    out.extend(details)
    c.close()
    dst = r"d:\codeing\07-share\1-mes\02-legacy-code\analysis\07-basedata-plm-schema.md"
    with open(dst, 'w', encoding='utf-8') as f:
        f.write("\n".join(out))
    print("WROTE:", dst)
    print("tables:", len(seen))

if __name__ == '__main__':
    main()
