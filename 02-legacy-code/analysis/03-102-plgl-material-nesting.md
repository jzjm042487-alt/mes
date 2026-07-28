# 102 车间 · 排料管理（PLGL）业务分析

> 模块：`DGMOMGLLJJWLGLPLGL`（物料管理-排料管理）
> 位置：lj 与 lx 两套并存，代码完全一致（lx 疑似同步副本）
> 核心类：`dgmomwlgl.service.serviceImpl.MaterialMangementServiceImpl`（约 38700 行，上帝类）
> 入口层：`back/dgmomglljplgl/` 下 8 个定时任务/接口类
> 分析日期：2026-07-20

## 一、业务本质

102 车间排料管理 = **蛇形管管段的套裁排料（Nesting / Cutting-Stock 优化）**。

目标：把一批"需要的管段（不同长度、不同数量）"，用最优方式从"可用的定尺原材料棒料"上切割组合，
使**材料利用率最高**（目标利用率 `Target_Util_Rate = 0.9925`），并给出每根原料的切割/焊接方案。

这是一个组合优化问题，**MOM 系统本身不算，委托外部排料算法服务计算**。

## 二、系统交互架构

```
┌─────────────┐   1.提交排料问题(JSON)    ┌──────────────────┐
│  MOM 系统    │ ───────────────────────> │  外部排料算法服务   │
│ (本模块)     │                          │ 10.81.132.7:8080 │
│             │   2.轮询取结果(定时任务)   │  /submit         │
│             │ <─────────────────────── │  /get_nest_result│
└─────────────┘                          │  /get_purecut_.. │
      │                                   └──────────────────┘
      │ 3.解析结果入库 + 数字孪生上报
      ▼
   Oracle 库（排料结果表、料表、切割/焊接明细）
```

- 外部算法服务地址：`http://10.81.132.7:8080`
  - `/get_nest_result` —— 套裁排料结果（含焊接拼接）
  - `/get_purecut_result` —— 纯切割排料结果
  - 返回体 `"The program is running, wait a minute!"` 表示仍在计算
- 接口日志表：`DGMOMPTDGMOMFGMSCADATOMOMH`（记录每次 MOM→排料系统 调用）
- 数字孪生：结果回来后调 `digitalTwinsNesting(planId, "长管", 耗时分钟)` 上报排料耗时

## 三、核心业务闭环（3 步）

### 步骤1 · 创建并提交排料问题 `createAndSubmitProblem`（行 38695）
1. 校验：排料主表ID、材质、规格(外径×壁厚)、原材料数据非空
2. **查零件需求（Pipe 数组）**：
   - 表：`DGMOMPTCOMPONENTORDER` join `DGMOMPTDGFGMCOMPONENT`
   - 条件：零件类别 `LJLB in ('管排','连接管排')`，工艺数量 `GYSL > 已排料数 GYDISCHARGEDQTY`
   - 字段：图号、计量序号(ZJLXH)、部件图号、管段长度(LEN)、需求数量、**不可焊区(UNWELDABLEAREA)**
3. **组织 OriginalProblem JSON**，关键排料参数：
   - `Target_Util_Rate=0.9925`（目标利用率）
   - `Adjacent_Distance=150` / `Corner_Distance=100` / `Adjacent_Corner_Distance=500`（焊缝间距约束）
   - `Min_Welding_Length=500`（最小焊接长度）
   - `NestParam.BladeMargin=10`（刀口余量）
   - `Pipe[]`：每个管段需求；`Stock[]`：用户录入的可用原料（定尺长度、根数、是否必用 Is_Must）
4. 原材料入库表：`DGMOMPTMOMGLLJWLGLPLYCLB`（排料原材料表）
5. 问题分解记录入表：`DGMOMPTDGMOMGLLXWTFJB`（问题分解表，存 problemJson）
   - 状态字段：`MOMSUBMITSTATUS`(提交状态) / `MOMCALCULATESTATUS`(计算状态)

### 步骤2 · 定时轮询取结果
两个定时任务：
- `GetDischargeResult.getDischargeResult()`：扫 `DGMOMPTDGMOMGLLXWTFJB` 中已提交(`SUBMITSTATUS=1`)未算(`CALCULATESTATUS` 空/0) 的记录，逐条调 `getNestIdResult`
- `QueryDischargeResult.queryDischargeResult()`：调 `/get_purecut_result` 取纯切割结果
  - 用 planId 校验 `COMPONENTBATCHORDER.LAYOUTSTATUS != '1'`（未保存过才处理）
  - 调 `getDischargeResult(resultVo)` 保存 → `digitalTwinsNesting` 数字孪生上报

### 步骤3 · 解析结果入库 `analyseSubDischargeResult`（行 19484）/ `getDischargeResult`
排料结果落库到多张表：
- `DGMOMPTMOMGLLJWLGLPLJGQFB`（排料结果-切割坯料表，含 `insertDischargeResultSql102`）
- `DGMOMPTMOMGLLJWLGLPLJGQFMXB`（结果明细）
- `DGMOMPTDGMOMGLLXWLGLLJPFB` / `...PFBMX`（拼焊表/明细）
- `DGMOMPTDGMOMGLLJPLDRQFB` / `...PLDRPFB` / `DGMOMPTDGMOMGLJPLDRTEMP`（导入切分/拼焊临时）
- 回写 `DGMOMPTDGMOMGLCLFSCGL`（下料生成管理表）`LAYOUTSTATUS` / `longPipeDischarge`

## 四、关键数据表清单

| 表名 | 含义 |
|---|---|
| `DGMOMPTDGMOMGLLXWTFJB` | 排料问题分解表（problemJson/resultJson，状态机） |
| `DGMOMPTMOMGLLJWLGLPLYCLB` | 排料原材料表（用户录入的定尺棒料） |
| `DGMOMPTMOMGLLJWLGLPLJLB` | 排料结果主表（planId） |
| `DGMOMPTMOMGLLJWLGLPLMXB` | 排料结果明细表 |
| `DGMOMPTMOMGLLJWLGLPLJGQFB(MXB)` | 排料结果切割坯料表(+明细) |
| `DGMOMPTDGMOMGLLXWLGLLJPFB(MX)` | 零件拼焊表(+明细) |
| `DGMOMPTDGMOMGLLJPLDRQFB/PFB` | 排料导入去（切分）/拼（焊）表 |
| `DGMOMPTDGFGMCOMPONENT` | 零件（管段）主数据，含 LEN/GYSL/UNWELDABLEAREA |
| `DGMOMPTCOMPONENTORDER` | 零件订单（GYDISCHARGEDQTY 已排料数） |
| `DGMOMPTDGMOMGLCLFSCGL` | 下料生成管理（LAYOUTSTATUS 排料状态） |
| `DGMOMPTCOMPONENTBATCHORDER` | 批次订单（LAYOUTSTATUS） |
| `DGMOMPTDGMOMFGMSCADATOMOMH` | MOM→排料系统 接口调用日志 |

## 五、重构要点（供新系统设计参考）

1. **排料算法是外部服务**——新系统同样应把 nesting 算法解耦为独立微服务（HTTP/gRPC），
   MOM 只负责"组织问题 → 提交 → 轮询/回调 → 解析入库"。可用回调替代轮询定时任务。
2. **问题分解表是状态机**：`提交状态 + 计算状态` 驱动异步流程，新系统建议用消息队列 + 明确状态枚举。
3. **排料参数应可配置**（利用率、焊缝间距、刀口余量），老系统硬编码在代码里，新系统应做成工艺参数配置。
4. **上帝类必须拆分**：38700 行的 `MaterialMangementServiceImpl` 混杂了排料/料表/派工/外协结算/焊接报工/探伤，
   新系统按 DDD 拆成独立限界上下文（排料、下料、派工、结算…）。
5. **不可焊区(UNWELDABLE_AREA)** 是蛇形管排料的特有约束，排料时不能在这些位置产生焊缝——需保留。

## 六、待与用户确认

- 排料的上游：零件订单/管排数据从哪来（设计BOM导入？）
- "长管/短管"排料区别（`digitalTwinsNesting` 传了"长管"）
- 外部排料算法服务是否要一起重构，还是沿用
- lx 那套 PLGL 与 lj 是否真的是同一份（是否有分叉）
