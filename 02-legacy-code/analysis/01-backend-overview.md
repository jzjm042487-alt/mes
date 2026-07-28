# 老系统后端代码分析（通读记录）

> 代码来源：`D:\BaiduNetdiskDownload\2026-06-29\后端代码集合`
> 已定向解压（仅源码）到：`02-legacy-code/src/`（sym、lx）
> 分析日期：2026-07-20

## 1. 技术栈定性（关键结论）

老系统是 **浪潮 iGIX / GS Cloud 低代码 BO 平台** 开发的：

- 包名 `com.inspur.gs.dgmompt...`，核心框架 `com.inspur.edp.*`（EDP = Enterprise Development Platform）
- 每个业务对象(BO)是独立模块：`bo-xxx-back`（后端）/ `bo-xxx-front`（前端 BFF）
- 平台产物：`gspproject.json`、`.ide/metadatainboindex`、`bizactions`、`vardeterminations`、`commoncmps`
- **老库表名 `DGMOMPTDGMOMGLLJJWLGLPLGL` 是平台按 BO 编码自动生成的** —— 这解释了拼接式命名的来源
- 构建：Maven；语言：Java；用到 `hutool`、`fastjson`、`lombok`
- 数据访问是平台封装的 **LCP（`ILcpFactory` / `IStandardLcp`）+ BQL**，不是原生 MyBatis/JPA

> 迁移含义：**新系统不会保留浪潮平台**。老代码的价值在于**业务规则**，而非代码结构；表结构可参考但需语义化重建。

## 2. 后端子系统构成

代码分 5 个子系统包（对应压缩包）：`fgm`、`gzy`(空)、`lj`、`lx`、`sym`。
其中 **`sym`（`momigixcodecopy-master`）最干净、最贴蛇形管主题**，是理解业务的主入口。

`sym` 下的业务对象模块（BO）：

| 模块编码 | 推测业务含义 | 类数量 |
|---|---|---|
| DGMOMGLHQYWGZX | 后期焊接-在制/工位在线 | 498 |
| DGMOMGLHQYSCZXBZBG | **生产执行-班组报工**（核心） | 168 |
| DGMOMGLFGMLJEJKLJCRK | фgm零件二级库进出库 | 131 |
| DGMOMGLHQYSYMBZGL | 蛇形管班组管理 | 65 |
| DGMOMGLHQYXTSJGCJM | 系统数据-工厂/车间 | 34 |
| DGMOMGLSYMXTSJSBGL | 蛇形管系统数据-设备管理 | 34 |
| DGMOMGLHQYHBJH | 焊材烘焙（烘干）计划 | 33 |
| DGMOMGLSYMQTSLCRK | 蛇形管其他收料出入库 | 32 |
| DGMOMGLHQYHJGL | **焊接管理** | 23 |
| MigrationTaskSym | 蛇形管迁移任务（老系统内已有迁移逻辑） | 11 |

## 3. 核心业务链路：扫码报工（EquipmentWorkReportingVOAction）

**这是试点最重要的一段逻辑**，还原了"报工"完整业务流：

```
扫码报工触发
  │
  ├─（可选）调集控系统"料箱满转运"接口 PostFullTank
  │
  ├─ 查报工记录 → 关联派工单明细 → 派工单
  ├─ 调「光明」统计报工人员接口 pushReportWorkDataToGM
  ├─ 工时计算：总工时 = 准结工时×60 + 单件工时×60×完工数量
  ├─ 更新报工记录（产线、同步状态、报工设备数），新增报工明细（报工人）
  ├─ 逐级回写数量与状态：
  │     派工单明细(reportQty/reportStatus)
  │     → 派工单(finishedNum/productionStatus)
  │     → 零件订单分批(finishQty/orderStatus)
  │     → 零件订单
  │     （全工序完工才向上滚动状态=2）
  │
  ├─ 完工判断 → generateQcTask() 生成质检任务  ★
  ├─ 零件统计接口 postPartStatistics
  └─ 部件统计接口
```

**核心业务对象（新系统数据模型的输入）**：
- 派工单 DispatchOrder / 派工单明细 DispatchOrderDetail
- 报工记录 ReportWork / 报工明细（报工人 MomEmployeeId）
- 零件订单 ComponentOrder / 零件订单分批 BatchComponentOrder
- 产线 Line、料箱 Bin
- 状态机：reportStatus / productionStatus / orderStatus（0未开始 / 1进行中 / 2完工）

**关键业务规则**：
- 工时公式：`准结工时×60 + 单件工时×60×完工数`
- 状态向上滚动：明细→派工单→分批→订单，逐级判断"需求数量==已完工数量"才置完工
- 产线按名称含"长管/短管/大管"分类 —— 蛇形管按管长分产线

## 4. 质检任务生成（GenerateQcTaskServiceImpl）

报工完工后自动生成质检任务，分两类：

- **专检（specialQc）**：整单必检，生产状态=YWG(已完工)时触发，同标准+模板已存在则跳过
- **抽检（samplingQc）**：按 `MOMSAMPLINGRATIO` 抽检比例，从工厂(103)+工序(processCode/processName)配置查比例，已生成数不足比例时补足

质检任务字段：工号 JobNumber、零件/部件图号、项目名、质检模板、检验标准、
质检点类型（0→H点 / 1→W点）、任务状态 DBJ(待办检)。

- 命名空间 `WeldQcTask` —— **焊接质检任务是独立实体**
- 预留 `generateWeldQcTask(weldDetailId)`——**焊缝明细级质检**（空实现，说明焊缝级追溯是规划中但老系统未完全落地的方向）★

## 5. 外部系统集成（对新系统选型至关重要）

老系统已在对接外部系统，方式为 **HTTP + ESB + SM3 签名**：

| 集成对象 | 方式 | 端点 |
|---|---|---|
| **集控系统（SCADA）** | HTTP POST/GET，走 ESB | `http://10.81.132.3:9292/com.dec.mfg.mdc.controlApi.*`（productFull / getProductOrder） |
| 「光明」统计系统 | HTTP 接口 | pushReportWorkDataToGM / postPartStatistics |

- 鉴权：`X-App-Key` + `X-Access-Token`（SM3(appKey+account+appSecret+timestamp)）+ `X-Timestamp`
- ESB 操作码风格：`OperationCode: com.dec.mfg.mdc.controlApi.productFull`
- **印证了选型讨论**：新系统与 SCADA 是"系统对系统"的接口集成（任务下发 getProductOrder / 报工 productFull），不是直连设备。

> ⚠️ 代码里硬编码了 `appSecret`、内网 IP。新系统必须外部化配置 + 密钥管理。

## 6. 对重构选型/建模的启示

1. **业务规则可复用，代码结构要重写**：浪潮平台强耦合，新系统用 Spring Boot 重建领域模型。
2. **焊缝级追溯是"应做未做"**：老系统停在派工单/报工/质检任务粒度，`generateWeldQcTask` 是空壳。→ 本次重构的**核心增量价值**就是把追溯做到焊缝级。
3. **状态机与数量滚动**是核心域逻辑，需在新模型中清晰建模（明细→单→分批→订单）。
4. **SCADA 集成契约已存在**（productFull/getProductOrder + SM3 鉴权），可作为新系统集成层的参照。
5. **数据迁移**：老库是浪潮平台生成的表，字段名可读性差，需建映射表（见 `01-legacy-schema/`）。

## 7. 待深入阅读清单

- [ ] `DGMOMGLHQYHJGL` 焊接管理其余类（WPS/焊工/焊材绑定）
- [ ] `PublicStatisticsMethods` / `LayoutReportStatisticsServiceImpl`（统计与集成细节）
- [ ] `MigrationTaskSym`（老系统自身的迁移任务逻辑，可能有存量数据迁移经验）
- [ ] 焊材烘焙 `HBJH` + `Baking` 系列（焊材管理规则）
- [ ] `EntityIdEnum`（BO 元数据ID → 对应老库表）
