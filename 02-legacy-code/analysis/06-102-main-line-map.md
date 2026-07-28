# 102 车间主线业务地图（迁移/升级改造总纲）

> 用户口述主线（2026-07-22）为准。本文档是 102 迁移的总纲：先按此顺序逐块读取老代码、理清主线逻辑，逻辑不通处随时与用户确认，最后再做升级改造。
> "迁移" = 对老业务的**升级改造**：老代码业务实现了但写得乱（上帝类、手写 JDBC、魔法数字、硬编码 SQL），要在理解老逻辑基础上用规范方式重写。
> 新系统脚手架：**RuoYi-Vue-Plus**。

---

## 一、102 主线总览（订单 → 成品）

```
① 订单层        部件订单 → 零件订单 → 零件订单分批 → 派工单
                                    │
② 排料          排料管理（物料员 / 技术员）→ 订单生成
                                    │
③ 基础数据      基础数据解析 → BOM 生成 → 工艺路线生成 → 辅助工艺数据生成
                                    │
④ 机焊(手氩)    计划 ──→ 执行
                                    │
⑤ 弯管
                                    │
⑥ 装配
                                    │
⑦ 热处理
                                    │
⑧ 水压 → 油包
```

## 二、各阶段取源出处（用户指定）

| # | 阶段 | 业务块 | 取源（子系统/作者） | 状态 |
|---|---|---|---|---|
| ① | 订单层 | 部件订单 → 零件订单 → 零件订单分批 → 派工单 | **gzy**（郭子扬） | 待读 |
| ② | 排料 | 排料管理（物料员/技术员）→ 订单生成 | **lx**（吕霞） | 待读 |
| ③ | 基础数据 | 基础数据解析 → BOM 生成 → 工艺路线生成 → 辅助工艺数据生成 | **fgm** | 待读 |
| ④ | 机焊(手氩) | 计划 | **lj** | 待读 |
| ④ | 机焊(手氩) | 执行 | **fgm** | 待读 |
| ⑤ | 弯管 | 弯管 | **gzy** | 待读 |
| ⑥ | 装配 | 装配 | **gzy** | 待读 |
| ⑦ | 热处理 | 热处理 | **sym**（宋宜蔓，非 sys） | 待读 |
| ⑧ | 水压/油包 | 水压、油包 | **lj** | 待读 |

## 三、读取原则

1. 严格按 ①→⑧ 顺序逐块读，每块只从用户指定的子系统取源。
2. 每读完一块，回填该块的：核心类/接口、主表实体、主线数据流、与上下游的衔接对象、技术债与升级要点。
3. 逻辑不通（找不到对应代码、命名对不上、跨子系统衔接不清）→ 立即与用户确认，不臆测。
4. 忽略 `node_modules/`、`target/`、`*.class`、`-front/metadata` 等构建产物；`103/106` 后缀仅作对照。

---

## 四、逐块分析（读一块补一块）

### ① 订单层（gzy，作者 guozy） — 已读

**涉及 3 个 BO 模块：**
- `dgmomglclfscgl`（材料分厂生产管理）= 部件订单 / 零件订单计划主表 `DGMOMGLCLFSCGL`。核心类 `ComponentOrderServiceImpl`（单例，~1300 行）。
- `dgmomglljdd`（接长订单）= 零件订单 `componentOrder` + 部件→零件树 `ComponentOrderTree`。
- `dgmomglljfpdd`（接长分派订单，最全）= 分批订单 `componentBatchOrder`(cbo) + 派工单生成 `GenerateDispatchOrderServiceImpl` + APS 排产 `ApsServiceImpl`/`ApsResult102` + 派工单实体 `DispatchOrder102`/`DispatchOrderDetail`。

**主线数据流：**
```
部件订单(DGMOMGLCLFSCGL)
   │ 部件下发：按 BOM 展开
   ▼
零件订单(componentOrder)  ──┐
   │ 分批                  │ 工段计划 workshopSection（按材质/规格聚合成 管屏/管组/管件）
   ▼                       │
零件分批订单(componentBatchOrder / cbo) ◄─ 工段分派 valueRatio
   │ 派工单下发：cbo × 工艺路线明细(DgFgmProcessRoute + Mx)，逐工序展开
   ▼
派工单(dispatchOrder + dispatchOrderDetail)   ← 落在 dgmomglhqysczxbzpg（不在 gzy）
```

**订单状态机 `momOrderStatus`：** `WXF`(未下发) → `SCDDXF`(生产订单下发) → `3` / `PGDXF`(派工单下发)。撤回(`revocation`)级联删 componentOrder/cbo/dispatchOrder，回退到 `1`。

**关键入口方法（`ComponentOrderServiceImpl`）：**
- `preImportOrder` / `importOrder`：计划导入（工号+部件图号+车间101/102/104/106/201+项目计划日期），落主表。
- `saveComponentOrderAndBatchOrder`：批量生成零件订单 + 分批订单（BE→LCP 批量 modify/save）。
- `workshopSection`：工段计划（BOM 查材质/规格 → 聚合 → 更新 cbo 的 `valueRatio` 价值占比）。
- `saveDispatchOrderBe` / `GenerateDispatchOrderServiceImpl.saveDispatchOrderByBcoIds`：**分批订单 × 工艺路线明细 → 派工单**（每道工序一行，带工时/质检点H/W/9）。
- `validNecessaryDispatch`：派工前校验——**102 规则**：零件类别="管屏" 或 "管件"(-0结尾) 必须已同步工艺(craftFileNumbers + routingDetailId)，否则报"工艺数据未同步"。106 会自动按工序模板补非工艺派工单。

**与上下游衔接：**
- 上游：计划导入来自外部（Excel/接口）；零件清单/BOM/工艺路线来自 **fgm**（`DgFgmComponent`/`DgFgmBom`/`DgFgmProcessRoute`）——即③基础数据阶段的产物。
- 下游：派工单 `dispatchOrder` → 各工序执行（机焊/弯管/装配…）报工消费。

**技术债 / 升级要点：**
1. `ComponentOrderServiceImpl` 单例 + 手写 `JpaTransaction.begin/commit/rollback`，无声明式事务。
2. 大量硬编码 BQL/SQL 字符串 + 硬编码实体 metaId(UUID 数组)，可读性差、易错。
3. 车间判断用魔法字符串 `"101"/"102"/"104"/"106"/"201"`，散落分支。
4. 订单状态用魔法码 `WXF/SCDDXF/PGDXF/1/2/3` 混用，无状态枚举。
5. 依赖 iGIX LCP/BQL 平台 API（`IStandardLcp`/`IBqlExecuter`/`ModifyChangeDetail`）——迁移到 RuoYi 需换成 MyBatis-Plus + 领域服务，订单/分批/派工建为清晰聚合，状态机显式建模。

**核心动作：部件下发（`DGMOMGLCLFSCGLxiafaMgrAction.execute()`，页面选中部件订单点"下发"）**
1. 校验状态必须 `WXF`（未下发），否则报错。
2. 部件图号 → 查零件清单 `DgFgmComponent` 取所属部件 `SsbjGuid`。
3. `queryComponentOrderBql`：按 `SsbjGuid` 关联 **BOM(`DgFgmBom`) + 零件清单(`DgFgmComponent`) + 工艺路线(`DgFgmProcessRoute`)**，查出该部件全部零件（层级码 `levelCode`、用量、材质、工艺文件号、提前期）。
4. `generateComponentsOrder`：
   - 逐零件建 `ComponentOrderBe`，按 **层级码 levelCode**（长度 6/10/14/18/22/26 → 层级 1~6）建父子树。
   - `handleMrp`：按提前期(advanceTime)从塔期(`momTowerDate`)倒排计划起止时间。
   - **分批策略**：103 → `handleDivideBatch`（管屏 `-0` 按用量 `conversionQuantity` 分批）；其他车间 → `handleCombinedBatch`（相同物料+工艺文件号先合批、再按合批数分批）。
   - `saveComponentOrderAndBatchOrder`：批量落零件订单 + 分批订单。
5. 订单状态置 `2`；**102 校验**：顶层零件类别 `ljlb` 必须含 "DG"，否则报"请先联系工艺维护正确零件类别"。

**其他动作（bizactions）：** 撤销 `revocation`、暂缓 `zanhuan`、工段计划 `WorkshopSectionPlan`、同步物料 `syncMaterial`、分派 `dispatchfun`、导入 `ImportOrder`/`PreImportOrder`。

**关键数据字典（代码注释挖出，迁移建字典表）：**
| 字段 | 含义 | 取值 |
|---|---|---|
| `orderGenerateType` | 零件订单生成方式 | 0手动下发 / 1ERP同步 / 2共同整合 |
| `orderType` | 生产类型 | 0厂内 / 1外协 / 2外委 / 3平衡 |
| `orderStatus`（cbo/co） | 订单状态 | 0未开工 / 1已开工 / 2已完工 |
| `batchOrCombined` | 分批/合批 | 1分批 / 2合批 |
| `momOrderStatus`（部件订单） | 部件订单状态 | WXF未下发 / 2生产订单已生成 / SCDDXF生产订单下发 / 3(PGDXF)派工单下发 |
| `levelCode` | 层级码 | 6=1级 10=2级 14=3级 18=4级 22=5级 26=6级 |

> **派工单定位（用户口径）**：派工单 = **所有工序执行的底层数据**，生成方式有多种。gzy 这套生成方式 = **匹配工艺数据生成**（分批订单 × 工艺路线明细逐工序展开）。后续其他工序有各自的派工单生成方式，本阶段只认 gzy 这套。



### ② 排料（lx 吕霞，源码 `.../DGMOMGLLJJWLGLPLGL/`） — 已读（深挖版 2026-07-22）

> **★ 排料是 102 的核心驱动功能。** 它不只是"下料"，而是**从零件订单一直贯穿到派工单/流程号/焊缝任务/探伤/结算的整条生产驱动中枢**。承载它的 BO `dgmomglljjwlglplgl`(接长+物料管理+排料 PLGL, 280 java) 是全系统最重的模块，核心服务 `MaterialMangementService` 有 **200+ REST 接口**，实现类 `MaterialMangementServiceImpl` 达 **3.8 万行上帝类**（101/102/103/104/106 全车间共用，方法名后缀区分车间）。

#### A. 包结构全景（`dgmomwlgl` 物料管理为主体）
| 子包 | 内容 |
|---|---|
| `service` / `serviceImpl` | 6 个服务：`MaterialMangement`(主,200+接口)、`AdjustSeq`(调序)、`ParallelSqe`(并序)、`SplitOrder`(工序拆分104)、`AddWorkingHours`(补工时)、`WithdrawInspection`(撤检) |
| `utils` | **`MaterialScheduleGenerator`(排料单生成器★)**、**`ManualExcelImporter`(人工导入解析★)**、`JDBCUtils`(手写JDBC)、`OkHttpUtils`(调算法)、`MaterialScheduleGenerator` |
| `dgmomglljplgl` | 定时任务/回调：`GetDischargeResult`·`QueryDischargeResult`(取排料结果)、`ResendToScada`(重推SCADA)、`SyncSettlementDetail`(同步结算)、`WithdrawInspection` |
| `momglgzypgdsc` | `GenerateDispatchOrderImpl`(派工单生成，与①订单层同源) |
| `entity`(130+) | 覆盖：排料记录/切法/拼法/落料单(备料BL/弯管WG/自动化ZDH)/派工单/报工/外委/装配焊接/水压通球/工时/审批/探伤/管圈追溯 |

#### B. 排料算法本质 = 外部 Python 服务 + MES 编排（MES 不做算法）
算法服务 `http://10.81.132.7:8080`，端点全集：
- `/comp_bg` 拆解零件、`/disasm` **问题分解**（按材质规格拆成多个子问题）
- `/nest_sub`·`/nest_sub_bg`·`/nest_sub_id_bg` **提交排料**（bg=后台异步）
- `/get_nest_result`·`/get_nest_id_result` **取结果**、`/merge` 合并、`/pure_comp_id_bg`·`/get_purecut_id_result` 纯切
- 旁路：工时 `10.81.132.50:8080/CalcHourByStand`、101产线下发 `10.81.201.80:9292/PostDischarge`

**算法交互协议（`getDisasmResult`→`getSubResult`）：**
```
1. 前端传部件问题JSON → POST /disasm → 返回按"材质规格"拆分的多个子问题(problemNo)
   → 每个子问题落 DGMOMPTDGMOMGLLXWTFJB(问题分解表)，含 material/规格/目标利用率/problemJson
2. 逐子问题 getSubResult：POST /nest_sub_id_bg(带request_id=问题id)
   → 返回 "Service submitted, starting calculation" 则再 POST /get_nest_id_result 取结果
   → 解析 GeneralInfo.Result 含 "Success" → MOMCALCULATESTATUS=1(成功)/2(失败)，回写 MOMRESULTJSON
3. 失败问题：update MomDataState='1' where MOMCALCULATESTATUS='2'（逻辑删重排）
```
问题JSON 构造（`createAndSubmitProblem`）数据源：零件订单 `DGMOMPTCOMPONENTORDER` JOIN 零件清单 `DGMOMPTDGFGMCOMPONENT`，筛 `LJLB='管段'/'连接管段'` 且 `GYSL>GYDISCHARGEDQTY`（未排完）；关联排料主表 `MOMPRODUCTIONORDERID`(部件订单ID串) → `DGMOMPTDGMOMGLCLFSCGL`。**硬编码算法参数**：目标利用率 0.9925、相邻距离 150、倒角距离 100、相邻倒角 500、最小焊缝长 500、刀口余量 10、最大焊点 2000。`Pipe[]` 含 不可焊区域 `UNWELDABLE_AREA`、计量序号 `ZJLXH`。

#### C. 排料单生成器 `MaterialScheduleGenerator`（★工艺知识内核，移植自 CAD 版 .cs）
输入：算法结果 `algorithmResults`(WeldingPattern拼焊/CuttingPattern切法) + 零件几何 `partGeoDataMap`(PipeList/Line/Circle弯头) + 手氩选择 `manualArgonOptions`。输出 **落料单(25列)** + **切法表(17列)** 两张 Excel。核心逻辑：
1. **NO 分组贪心算法**（`SegmentAllocator`）：多段按当前最小可用量对齐分组，逐 NO 分配拼焊。
2. **焊接类型判定**：手氩/机焊，按"零件号+材质+规格+长度"精确匹配（±1mm 容差），回退段号匹配。
3. **磨光任务量**：右焊口→本行右磨光+下行左磨光；**不锈钢材质(15种硬编码集合)或长度<500 不磨光**。
4. **倒角内镗**：机焊→∠Ｕ倒角/内径=外径−1.84×壁厚；手氩→∠25°/内径=外径−2×壁厚（内镗计算已注释停用）。
5. **通球直径**(DG1133-2014)：弯头按 R/Dw 比值分档系数、焊缝按内径分档，取最小值；弯头从几何 Circle 的 Length_total/Radius 精确定位。
6. 落料单列：工号/部件图号/零件号/元件图号/段号/材质/规格/代用/下料长度/数量/左右倒角/左右内镗/左右磨光/左右缩口/右侧焊口/弯头数/挤压数/是否手弯/弯管半径/通球直径/焊缝类型/备注。

#### D. 人工导入 `ManualExcelImporter`（与算法结果格式对齐）
- 智能列名匹配(零件号/图号、NO/元件图号)+前10行找表头+规格标准化(φ45×10→45x10)+自动分配 jlxh。
- 解析"落料单"+"切法"两 sheet → 按 NO 分组 → 构建统一的 `WeldingPattern.WeldingPipe[].Pattern[]`(拼焊) 与 `CuttingPattern.CuttingPipe[]`(切法) JSON——**与算法输出同构**，故下游处理完全复用。

#### E. 排料的多入口（前端不同岗位/场景）— 200+接口按阶段归类
| 阶段 | 代表接口 |
|---|---|
| 原料导入 | `saveRawMaterials`/`reImportRawMaterials`(覆盖)/`rawMaterialImport`(103)/`saveBarrelRawMaterials`(101筒身) |
| 排料编制 | `getDisasmResult`(分解)/`getNestSubResult`·`getNestIdResult`(提交/取结果)/`getMergeResult`(合并)/`resubmitProblem`(重排)/`createAndSubmitProblem`(新建待排) |
| 排料单/导入 | `generateMaterialSchedule`(生成Excel)/`layoutImport`/`dischargeResultImport`/`problemResultImport`(单问题)/`blankingSheetImport`(落料单) |
| 落料单在线维护 | `queryLldData`/`addLldData`/`updateLldData`/`addOnlineBlData`(备料)/`addOnlineWgData`(弯管)/`finishGpCompilation`(管屏编制完成) |
| **生成订单/派工(核心出口)** | `generatPfOrderByPjljbidnew`(拼法→派工单)/`generatHfDataByPjljbid`(生成焊缝任务)/`generateLldComponentOrder`(落料单生产订单)/`dispatchOrderHours`(派工工时) |
| 校验/审批 | `dataVerification`/`calculateBlankSheet`(算焊口)/`updateApproveStatus`/`generateProductionOrder`(下发) |
| 撤销/删除 | `revoke`/`updateWithdrawalStatus`(撤一步)/`deleteMaterialRecordDetail`(重排前清理并恢复零件订单数量) |

#### F. ★ 排料驱动生产的两大出口（真正的"核心驱动"）
> **出口1 — 排料状态回写（决定订单能否派工）：** 排料明细落库 →
> `DGMOMPTCOMPONENTBATCHORDER.LAYOUTSTATUS=1`(分批已排) → 回查部件下全部分批 → `DGMOMPTDGMOMGLCLFSCGL.LAYOUTSTATUS=1(部分)/2(全部)`。**LAYOUTSTATUS 是"订单→派工"的前置闸门。**
>
> **出口2 — 拼法直接生成派工单/流程号（`generatPfOrderByPjljbidnew`）：**
> 拼法主表 `DGMOMPTDGMOMGLLXWLGLLJPFB`(未生成派工) + 拼法明细 `...PFBMX`(逐段左右焊口/磨光/倒角/缩口/内镗) →
> 关联分批订单(`Layoutstatus='1'`) + 标准工序模板(`gs.MomStandProcessId`) → 逐工序 `buildDispatchOrder`→`saveDispatchOrder` 生成派工单 `DGMOMPTDISPATCHORDER`；
> 同时写流程号 `NumberingSystemDetail`(管圈追溯基础)；合并下料另生成合并流程号。**这就是"排料→焊缝/接长派工"的落地点。**

#### G. 关键表（连库实测行数）
| 领域 | 表 | 字段/行数 |
|---|---|---|
| 排料记录主表 | `DGMOMPTMOMGLLJWLGLPLJLB` | 55 / 3347 |
| 排料问题分解表 | `DGMOMPTDGMOMGLLXWTFJB` | 32 / 2806 |
| 拼法表·明细 | `DGMOMPTDGMOMGLLXWLGLLJPFB`·`...MX` | 62·76 / 3.2万·13.7万 |
| 排料计划明细 | `DGMOMPTMOMGLLJWLGLPLMXB` | 55 / 4.1万 |
| 拼法工序工时 | `DGMOMPTMOMGLLJJWLGLGXGSB` | 9 / 9.3万 |
| 下料卡(管圈追溯) | `DGMOMPTDGMOMGLLJEJKGLXBK` | 93 / 61.5万 |
| 编号/流程号明细 | `DGMOMPTDGMOMGLHQYSCZXBHBZMX` | 18 / 2.3万（hqy） |

#### H. 技术债 / 升级要点（迁移重点）
1. **3.8 万行上帝类 + 200+接口全车间混杂**：必须按 车间(101~106) × 职责(原料/编制/算法交互/落料单/生成派工/审批) 垂直拆分为独立聚合服务。
2. **工艺计算知识散落在 `MaterialScheduleGenerator`（移植自 CAD .cs）**：磨光/倒角/通球直径(DG1133-2014)/弯头识别/焊接类型判定——这是宝贵领域知识，迁移时应固化为**独立的"排料工艺计算领域服务" + 可配置规则表**（不锈钢材质表、通球系数表、倒角规则表现全硬编码）。
3. **算法参数全硬编码**（利用率0.9925/最小焊缝500/相邻距离150/倒角100/最大焊点2000）→ 工艺参数字典 + 按规格/项目配置。
4. **算法交互靠"提交后轮询"**(`nest_sub_id_bg`→`get_nest_id_result`)，同步阻塞、易超时 → 改异步回调/消息，request_id 关联。
5. **手写 JDBC + `StringBuilder` 拼海量 SQL**（含多表 LEFT JOIN 拼 IN、`conversionDataForIn`），SQL 注入 + 不可维护 → MyBatis-Plus/XML。
6. **算法/工时/产线 URL 硬编码常量** → 配置中心；异常处理粗糙(`"操作失败！未知原因"`)。
7. **迁移建议**：排料域拆为「原料管理 / 排料任务(问题-结果聚合) / 排料工艺计算 / 落料单 / 拼法→派工生成」5 个聚合；算法调用抽 `NestingClient`(端点+参数可配)；排料完成/拼法生成用领域事件驱动订单状态流转与派工生成，替代散落 update SQL。

**岗位分工（物料员/技术员）**：代码层无硬编码角色分支，排料人统一落 `MOMDISCHARGER`/`MOMDISCHARGERID`；推测物料员管原料导入/落料单、技术员管排料编制/拼法/派工，由前端菜单+权限区分（需前端 lx 页面侧确认）。

### ③ 基础数据（fgm） — 已读

**取源（两套并存）：**
- **iGIX 正式版**：`fgm/1_DGMOMGL/DGMOMGLFGMJKLOG/.../fgmjk/Bom/`（`BomServiceImpl`/`ProcessRoute`/`ProcessRouteMx`）——生产在跑的接口日志版。
- **SpringBoot 移植版（结构参考底稿，逻辑最全）**：`fgm/5_dsrw/springboot-webservice/`（SpringBoot + MyBatis-Plus + `@Scheduled` 定时任务），作者 fgm。**基础数据解析主战场在此。**

**102 基础数据解析真实编排（`TimingTask102.doAllTask`，每天 19:00，串行 `SerialTaskExecutor`，每步独立事务 REQUIRES_NEW，失败不阻断下一步）：**
```
1. getComponentListDCJ("102")            零件清单接口 → 零件清单临时表(CAPP_COMPONENTS_LIST_IF_TEMP)，含102特殊重构
2. tempComponentListToComponentList103   临时表→正式表(DGMOMPTDGFGMCOMPONENT)：补长/宽/材质/规格/零件类别
                                          + componentListToBzComponentList 转标准物料 + SEQNO→UDA2C
3. wxww                                    外协外委处理(findAllComponentList)
4. componentListToBom("102")              零件清单→BOM表(DGMOMPTDGFGMBOM) + toUpdateBomType(0自制/1借用/2标准件)
5. toGenerateProcessRoute("102")          BOM → 工艺路线主表(DGMOMPTDGFGMPROCESSROUTE)
6. toMomFindMomFileNumbersGP("102")       102 管屏文件号获取
```
另有独立定时：`momSupplementalPartType`(每8h,补部件计划生产/质量类型)、`jxwlxh`(每6h,102工序物料消耗解析:管屏工序 S811151300 按BOM解析管圈→生成工序物料消耗)。

**关键实体与主数据表：**
| 领域 | 表 | 说明 |
|---|---|---|
| 零件清单 | `DGMOMPTDGFGMCOMPONENT`（DgFgmComponent） | 图号DRAWING/所属部件SSBJGUID/版本SSBJBB/材质MRL/规格/长宽/零件类别LJLB/路线线路ROUTELINE/车间FARM |
| BOM | `DGMOMPTDGFGMBOM`（DgFgmBom） | 层级码MOMLEVELCODE/父子/用量/提前期/`MOMBOMID`/`MOMBY9`零件类型(0自/1借/2标)/`MOMBY10` |
| 工艺路线主表 | `DGMOMPTDGFGMPROCESSROUTE`（DgFgmProcessRoute） | `MOMBY10=BOMID`关联、`MOMFILENUMBERS`文件号(逗号+@车间)、componentGid、版本 |
| 工艺路线明细 | `DGMOMPTDGFGMPROCESSROUTEMX`（DgFgmProcessRouteMx） | 逐工序：序号/编码/名称/内容/准结工时/合计工时/单件工时/控制点(H/W)/工种/工装/设备/焊材 |
| 工艺流转卡 | `DGMOMPTDGFGMPROCESSFLOWCARD`（视图） | 明细的数据来源，含工时/控制点/材料等 |
| 文件汇总 | `DGMOMPTDGFGMFILESUMMARY` | 文件名/类型(工艺流转卡)/件号 |

**工艺路线生成核心（`DgMomFgmProcessRouteServiceImpl`）：**
- `toGenerateProcessRoute`：未转化 BOM → 建工艺路线主表(每次200条)，新部件(SsbjGuid含"MX-")匹配 PLM 工艺文件号。
- `toGenerateProcessRouteMX`：有文件号无明细的主表 → 按文件号查工艺流转卡 → 逐工序建明细。**零件类型分流**：标件(TGP/NC)取最大版本；借用件(MOMBY9=1)取最大版本；自制件按 SsbjGuid 精确匹配。
- `clGs1/clGs2`：工时处理，从工艺卡回写单件/准结/合计工时到明细，标记 `momby2='工时已处理'`。

**★ 关键结论（打通 ①③ 链路）：**
> **派工单展开的直接数据源 = 工艺路线明细 `DgMomFgmProcessRouteMx`**。
> ① 订单层的"派工单 = 分批订单 × 工艺路线明细逐工序"，其工艺路线明细正是 ③ 在此生成。
> **102 基础数据是自动流水线**（PLM接口→临时表→清洗→BOM→工艺路线→工时），与 103 手动"一屏一卡"(吕霞开发)不同。

**技术债 / 升级要点：**
1. **海量硬编码 SQL 拼接**（`StringBuilder` 拼 Oracle SQL，含 CASE WHEN 批量更新工时），SQL 注入风险 + 不可维护。
2. 全流程靠 `@Scheduled` 定时轮询"临时表→正式表"状态流转，非事件驱动，时效差（每天19点整批）。
3. `MOMBY1~MOMBY10` 等**预留字段承载业务语义**（如 MOMBY9=零件类型、MOMBY10=BOMID、momby2=工时标记），语义隐晦。
4. 车间用 `SUBSTR(FARM,1,3)='101'` 等魔法字符串判断，散落。
5. 大量 `111/222/333` 后缀重构方法（长管/短管/管段缺失/管屏借用），逻辑碎片化。
6. 迁移建议：解析流程改**事件/消息驱动 + 状态机**；SQL 换 MyBatis-Plus/QueryWrapper 或 XML 管理；预留字段还原为具名列 + 字典表；零件清单/BOM/工艺路线建为清晰主数据聚合。

> **待确认 → 已查实（连库 2026-07-22，VPN）**：
> 1. **零件清单接口来源 = CAPP 工艺系统**。`CAPP_COMPONENTS_LIST_IF_TEMP`（836万行）字段注释完整：`IS_ACTIVE`同步标识(0未同步/1已同步)、`CAPPREVISION`工艺文件版本、`SSBJGUID/SSLJGUID`部件/零件GUID、`FILEGUID`CAPP工艺文件GUID、`ROUTE_LINE`工艺路线、`FARM`出产车间。→ **上游是 CAPP（工艺设计），非 PLM**；PLM 走 `MOM_ROUTE_FLOW_IF_JK`(933万,工艺流程)/`DGMOMPTMOMDGFGMPLM*`。
> 2. **辅助工艺数据落点已定位**（数据量小=102精细数据）：`DGMOMPTDGMOMGLFGMJCSJWLXH`工序物料消耗(1.4万) + `DGMOMPTDGMOMFGMHFHCXH`焊材/焊媒(1013)。sym/lj 的 PLM 明细在支线（管子工艺、工序焊缝/工装/工步）。
>
> **表结构全量见 `07-basedata-plm-schema.md`（30张表，含字段/类型/注释/行数）。**

**fgm iGIX BO 模块全景（`dgmompt/dgmomgl/` 下，按 java 文件量）：**
| 文件数 | 模块 | 说明 |
|---|---|---|
| 312 | `dgmomglfgmjklog` | 接口日志（基础数据解析主体，Bom/工艺路线正式版） |
| 280 | `dgmomglljjwlglplgl` | 接长+物料管理+排料 PLGL |
| 92 | `dgmomgllxgykbd` | lx 吕霞 工艺卡标定（② 排料候选源） |
| 41 | `dgmomglfgmscadatomom` | SCADA→MOM 上报 |
| 29 | `dgmomglfgmdsj` | 定时任务（= SpringBoot 移植版原型来源） |
| 29 | `dgmomgllxryfzhx` | lx 吕霞 人员分组核销 |
| 9 | `dgmomglyjyjcsjbzgx` | 基础数据-标准工序（辅助工艺数据候选） |
| 6 | `dgmomglfgmjcsjbom` | 基础数据-BOM |
| 5 | `dgmomglfgmjcsjgylx` | 基础数据-工艺路线 |
| 3 | `dgmomglyjyjcsjljlb` | 基础数据-零件类别 |
| 2 | `dgmomglsympbjhgl` | sym 宋宜蔓 部件号管理（⑦ 热处理作者线索） |
| 1 | `dgmomglyjyjcsjhmys` | 基础数据-焊媒/焊材 |

> **③ 收尾待办**：用户将提供具体表名 → 定位"辅助工艺数据生成"逻辑并读取，然后 ③ 完结进入 ② 排料。

---

## 五、表-代码对照总表（①②③ 已读，连库查实 2026-07-22）

> 真实行数来自生产库 `10.81.132.32:1521/orcl` (bfdev0)。表结构全量见 `07-basedata-plm-schema.md`。

### ① 订单层（gzy，源码 `02-legacy-code/src/gzy/`）
| 主线实体 | 真实表 | 字段/行数 | 核心源码类 |
|---|---|---|---|
| 部件订单 | `DGMOMPTDGMOMGLCLFSCGL` | 137 / 8594 | `ComponentOrderServiceImpl`、`DGMOMGLCLFSCGLxiafaMgrAction`（下发） |
| 零件订单 | `DGMOMPTCOMPONENTORDER` | 85 / 100万 | `ComponentOrderServiceImpl.generateComponentsOrder` |
| 零件分批订单 | `DGMOMPTCOMPONENTBATCHORDER` | 104 / 125万 | `handleDivideBatch`/`handleCombinedBatch` |
| 派工单 | `DGMOMPTDISPATCHORDER` | 119 / **391万** | `GenerateDispatchOrderServiceImpl.saveDispatchOrderByBcoIds` |
| 派工单明细 | `DGMOMPTDISPATCHORDERDETAIL` | 73 / 186万 | 同上（分批订单×工艺路线明细逐工序展开） |

### ③ 基础数据（fgm，源码 `02-legacy-code/src/fgm/5_dsrw/springboot-webservice/`）
| 主线实体 | 真实表 | 字段/行数 | 核心源码类 |
|---|---|---|---|
| 零件清单接口临时(CAPP) | `CAPP_COMPONENTS_LIST_IF_TEMP` | 89 / **836万** | `ComponentListJkServiceImpl.extractComponentListDCJ` |
| 零件清单临时 | `DGMOMPTDGFGMCOMPONENTTEMP` | 80 / 475万 | `DgMomFgmComponentTempService` |
| 零件清单正式 | `DGMOMPTDGFGMCOMPONENT` | 85 / 480万 | `DgMomFgmComponentServiceImpl.tempComponentListToComponentList103` |
| 标准物料 | `DGMOMPTDGFGMBZCOMPONENT` | 32 / 101万 | `DgMomFgmBzComponentService` |
| BOM | `DGMOMPTDGFGMBOM` | 35 / 471万 | `DgMomFgmBomServiceImpl.componentListToBom`+`toUpdateBomType` |
| 工艺路线主表 | `DGMOMPTDGFGMPROCESSROUTE` | 24 / 465万 | `DgMomFgmProcessRouteServiceImpl.toGenerateProcessRoute` |
| 工艺路线明细 | `DGMOMPTDGFGMPROCESSROUTEMX` | 56 / **732万** | `toGenerateProcessRouteMX`（★派工单展开源） |
| 工艺流转卡 | `DGMOMPTDGFGMPROCESSFLOWCARD` | 80 / 539万 | `DgMomFgmProcessFlowCardService.findProcessFlowCardList` |
| 工艺卡(工时) | `DGMOMPTDGFGMPROCESSCARD` | 34 / 662万 | `clGs1`/`clGs2`/`updateProcessRouteMxGs` |
| 辅助-工序物料消耗 | `DGMOMPTDGMOMGLFGMJCSJWLXH` | 24 / 1.4万 | `DgMomPtFgmJcsjwlxhServiceImpl`（102精细数据） |
| 辅助-焊材/焊媒 | `DGMOMPTDGMOMFGMHFHCXH` | 46 / 1013 | `DgMomFgmWeldMaterial` |

### ④ 机焊(手氩)：计划(lj) + 执行(fgm)
| 主线实体 | 真实表 | 字段/行数 | 核心源码类/方法 |
|---|---|---|---|
| 接长计划/班计划 | `DGMOMPTDGMOMGLLJSCZXJCBJH` | 64 / 3.5万 | `ExtensionPlanServiceImpl.saveSelectionData102`/`issued`（lj） |
| 报工记录 | `DGMOMPTDGMOMGLSCZXBZBG` | 79 / **168万** | `ExtensionPlanServiceImpl102.extensionPlanReportWork`（fgm） |
| 在制品管圈库存 | `DGMOMPTDGMOMGLLJEJKGLXBK` | 93 / 61.5万 | `ExtensionPlanSql.insertZzpKcsql111`（FORM 0-8 物料形式，与②下料卡同表） |
| 虚拟线边库 | `DGMOMPTDGMOMGLFGMXNXBK` | 94 / 1172 | `extensionPlanReportWorkXn`（虚拟报工） |
| ★公用段主表 | `DGMOMPTDGMOMGLLJJGYDB` | 27 / 3217 | `MachineWeldingServiceImpl.saveData`(insertGYD)/`commonSectionData` |
| ★公用段明细 | `DGMOMPTDGMOMGLLJJGYDBMX` | 23 / 4418 | `insertGYDMX`/`selectTotalNumber`/`selectUseNumber`(超派校验) |
| SCADA→MOM 报工 | `DGMOMPTDGMOMFGMSCADATOMOMH` | 23 / 22.8万 | `ScadaReportWorkToMom` + `DgMomFgmScadaToMomServiceImpl` |
| 派工单/明细 | `DGMOMPTDISPATCHORDER`/`...DETAIL` | 119·73 / 391万·186万 | 接长工序 PROCESSNO M214011110/S20231101001 |

> **④ 结论**：机焊/手氩把 ② 拼法落成班计划(3.5万)→下发SCADA→逐焊口报工(报工记录168万)，每焊口一条 `ScadaReportWorkToMom`(barcode+焊口顺序+焊接参数)，生成管圈级在制品(FORM=0机焊后管圈)，**焊缝级追溯以 barcode 为核**。计划(lj `ExtensionPlanServiceImpl` 3265行)与执行(fgm 报工 4600+行)分属两作者、逻辑跨 BO，是迁移重灾区。


| 用途 | 真实表 | 字段/行数 | 归属 |
|---|---|---|---|
| CAPP 需求接口 | `CAPP_TNY_REQUIRE_IF` | 31 / 79万 | fgm |
| PLM 工艺流程接口 | `MOM_ROUTE_FLOW_IF_JK` | 76 / **933万** | fgm |
| PLM 工艺卡/明细 | `DGMOMPTMOMDGFGMPLMGYK`/`...MX` | 49 / 12万,217万 | fgm |
| PLM 零件清单 | `DGMOMPTMOMDGFGMPLMLJQD` | 70 / 144万 | fgm |
| sym 管子工艺主/明细 | `DGMOMPTDGMOMGLSYMNPLMGZGY`/`...MX` | / 5237,12万 | ⑦热处理线索 |
| lj 工序焊缝/工装/工步临时 | `DGMOMPTDGMOMGLLJPLMGXHF/GXGZ/GBXX TEMP` | / 40万,4.4万,74万 | ④机焊/⑧线索 |

### ② 排料（lx 吕霞，源码 `.../DGMOMGLLJJWLGLPLGL/.../dgmomwlgl/`；上帝类 `MaterialMangementServiceImpl` 3.8万行）
| 主线实体 | 真实表 | 字段/行数 | 核心源码类/方法 |
|---|---|---|---|
| 排料记录主表 | `DGMOMPTMOMGLLJWLGLPLJLB` | 55 / 3347 | `saveRawMaterials`（新建排料任务） |
| 排料问题分解表 | `DGMOMPTDGMOMGLLXWTFJB` | 32 / 2806 | `createAndSubmitProblem`（构问题JSON+提交算法）、`getNestIdResult`（取结果） |
| 排料/拼料表·明细 | `DGMOMPTDGMOMGLLXWLGLLJPFB`·`...MX` | 62·76 / 3.2万·13.7万 | 接长拼料方案 |
| 下料卡(管圈追溯) | `DGMOMPTDGMOMGLLJEJKGLXBK` | 93 / 61.5万 | 二级库管，管圈级追溯 |
| ↳回写:分批订单排料状态 | `DGMOMPTCOMPONENTBATCHORDER.LAYOUTSTATUS` | — | `updateComponentBatchOrderLayoutStatus` |
| ↳回写:部件订单排料状态 | `DGMOMPTDGMOMGLCLFSCGL.LAYOUTSTATUS` | — | `updatePartPlanLayoutStatus`（1部分/2全部） |

> **外部算法服务**：`http://10.81.132.7:8080`（Python），端点 `/comp_bg`·`/disasm`·`/nest_sub*`·`/get_nest*_result`·`/merge`·`/pure_comp_id_bg`。**MES 仅编排+存取，算法在外部。**

**★ ①②③ 闭环结论：** 派工单(391万) = 分批订单(125万) × 工艺路线明细(732万)逐工序展开；工艺路线明细来自 CAPP 接口(836万+933万)经"临时表→清洗→BOM→工艺路线→工时"批处理生成；**② 排料结果驱动分批/部件订单 LAYOUTSTATUS 流转，是"订单可派工"的前置闸门**。老架构三大瓶颈：海量接口表每天19点批清洗、3.8万行排料上帝类、算法参数硬编码+轮询交互——迁移优先改增量/事件驱动 + 拆分聚合 + 参数字典化。

---

## 六、落盘状态

| 内容 | 文档 | 状态 |
|---|---|---|
| 主线总纲 + ①②③ 详解 | `06-102-main-line-map.md`（本文件） | ✅ |
| 39张表真实结构 | `07-basedata-plm-schema.md` | ✅ |
| 排料早期分析 | `03-102-plgl-material-nesting.md` | ✅（② 已复核） |
| 机焊早期分析 | `04-102-machine-welding.md` | ✅（④ 细读时复核） |
| 迁移范围/源码定位 | `05-migration-scope-source-code.md` | ✅ |

**①②③ 已完全落盘闭环。** 下一步：④ 机焊(手氩)：计划(lj) + 执行(fgm) 细读。

---

### ④ 机焊(手氩)：计划(lj) + 执行(fgm) — 已读（2026-07-22）

> **机焊/手氩是 102 生产执行的第一道现场工序**（工序状态 FORM=0 机焊后管圈）。它把 ② 排料的"拼法方案"落成**产线班计划(接长计划)**，下发 SCADA，再由现场扫码/SCADA 回传逐焊口报工，生成**管圈级在制品库存 + 焊缝级追溯**。分两层：**计划(lj)** + **执行报工(fgm)**。

#### A. 代码归属
| 层 | 作者 | iGIX BO(生产版) | SpringBoot 移植版(读源) |
|---|---|---|---|
| 计划(接长计划/机焊排产) | lj | `DGMOMGLLJJSCZXBJH`(生产执行中心-班计划) | `lj/2_dgzdy/spring-boot-mybatis/.../lj/`（`ExtensionPlanServiceImpl` 3265行 + `machineWelding102/MachineWeldingServiceImpl`） |
| 执行(报工/SCADA回传) | fgm | `DGMOMGLFGMJKLOG`(接口日志) | `fgm/6_dgzdy/dgzdy/.../fgmjk/ExtensionPlan/ExtensionPlanServiceImpl102`（报工）+ `fgm/5_dsrw/.../DgMomFgmScadaToMom*`（SCADA→MOM） |

> 计划 102/103 共用一套 `ExtensionPlanService`（方法名 `xxx102`/`xxx103` 区分车间）；机焊执行界面 `MachineWeldingService`（首页/明细/拼法/扫码识物/转码/返修贴码）。

#### B. 计划侧主流程（lj）
```
拼法(② 排料结果 DGMOMPTDGMOMGLLXWLGLLJPFB)
  → getMachineWeldingSpellingData：按机焊(type=0)/手氩(type=1)过滤拼法段(看左右焊口 MOMLEFTWELD/MOMRIGHTWELD)，查库存/弯头
  → saveData(共用段合并派工)：
       · 组 NOS 串(单段 dNos / 拼段 lNos)，全转 fullTurn 判定
       · 正向+反向匹配共用段(SPELLINGFORM/SPELLINGFORMR)，写共用段主/明细 DGMOMPT..GYD
       · 超派校验(可派量 = 计划量 - 已用量)
       · 组 ExtensionData → 调 ExtensionPlanServiceImpl.saveSelectionData102(conn, saveVo)
  → saveSelectionData102(接长派工核心)：
       · 回写零件订单 DGMOMPTCOMPONENTORDER.DELIVERYSTATUS='1' + 计划完工日
       · 关联分批订单 → 查派工单 DGMOMPTDISPATCHORDER(PROCESSNO='M214011110'/'S20231101001'=接长工序)
       · 更新派工单数量/状态 + 新增派工单明细 DGMOMPTDISPATCHORDERDETAIL(班计划)
  → issued(下发)：update DGMOMPTDGMOMGLLJSCZXJCBJH.MomIssued='1'(按 momBatNo 批次)
  → getResult / postToScada：ESB `PostMaterialPlanOrder`(SM3 时间戳签名) 把班计划推给 SCADA 产线
  → withdrawJK/withdraw102/withdrawProducing102：集控/生产撤回；kitting 接长齐套校验
```

#### C. 执行报工侧主流程（fgm `extensionPlanReportWork`）
```
现场扫码/SCADA 回传 ScadaReportWorkToMom(见下)
  → checkExtensionPlanReportWork 参数校验（每次只报1件，num 恒=1）
  → 查接长计划完工量 i=已完工+1；i>计划量→拒绝重复报工；i==计划量→productionstatus=2(完工) 否则 1(生产中)
  → 更新接长计划 DGMOMPTDGMOMGLLJSCZXJCBJH 完工量+状态
  → 插入报工记录 DGMOMPTDGMOMGLSCZXBZBG(完工数量=1，报工人/时间，头码/尾码/焊接方向)
  → ★ 生成在制品管圈库存 DGMOMPTDGMOMGLLJEJKGLXBK：按 MOMMATERIALFORM 打物料形式标签
       0机焊后管圈/1弯管后管圈/2装配管屏/3热处理管屏/4水压管屏/5油包管屏/6备料管段/7共用段管圈/8非整圈弯管后
       整圈/非整圈 + 机焊/弯管 组合判定 → 条码校验(头码/尾码不能重复、头尾颠倒也禁止)
  → 级联更新派工单明细 DISPATCHORDERDETAIL 报工量+1/完工状态、记录派工单报工人时间
  → extensionPlanReportWorkXn(虚拟/循环)、extensionPlanReportWorkBB(补报,带 bbyy 补报原因)
```

#### D. ★ 焊缝级追溯载荷 `ScadaReportWorkToMom`（fgm）
SCADA 每焊完一道口回传一条，字段：`barcode`(焊接条码)、`plan_id`(接长计划)、`order_id`(派工单明细)、`task_id`(生产订单分批)、`line_id`(产线)、`num`(恒=1)、`task_type`(0进行中/1完工)、`peportingworkerid`(报工人)、`endtime`、**`welding_des`(焊口顺序信息 List)**、**`welding`(焊接参数 List<Map>)**、`weldingdirection`(焊接方向)、`part_no`/`part_drawing_no`/`drawingnum`、`zzpid`(在制品ID)、`bbyy`(补报原因)。
> **这就是"焊缝级追溯"的数据基石**：条码唯一 + 焊口顺序 + 焊接参数逐口留痕，串起零件→拼法→管圈→焊口。

#### ★ G. 公用段(共用段)逻辑 —— 计划下发最复杂的核心（深挖）

> **业务本质**：一根蛇形管由多个管段拼焊而成。**同一排料任务(MOMPLJLBID)下的不同拼法/管屏，其中一段连续的拼焊组合(材质+规格+倒角+长度+焊口 完全相同)可以"公用"**——即一次备料/一段半成品可被多个管屏共享，避免重复备料与重复焊接。这是 102 排产提利用率、降在制品的关键，也是计划下发里逻辑最绕的一块。

**涉及两张专用表：**
| 表 | 说明 |
|---|---|
| `DGMOMPTDGMOMGLLJJGYDB`(公用段主表 GYDB) | 一条公用段记录：MomSpllingId(拼法)/MomPartNo(=NOS 序号集)，唯一确定一组可公用的连续段 |
| `DGMOMPTDGMOMGLLJJGYDBMX`(公用段明细 GYDBMX) | ParentID→主表；MomSpellingId+MomNos 定位到每个拼法里对应的段；momqty 累计公用量 |

**G1. 公用段识别（`commonSectionData` 共用排产弹窗）：**
```
1. selectPFDataSqlById   查当前拼法 pid 的全部明细段(CommonSection：长度/材质/规格/左右倒角/内镗/磨光/焊口)
2. selectPFDataSqlByPLJLBId 查同一排料任务(MOMPLJLBID)下【所有拼法】的明细段
3. 对"其它拼法"逐个拼接成特征串 com = Σ(长度+材质+规格+左倒角+左内镗+左磨光+左焊口+右倒角+右磨光+右焊口+右内镗)
4. 对"当前拼法"做【连续子序列】枚举(i..j 双层循环)，拼出 comp 特征串 + no 序号集
   若 com.contains(comp) → 命中公用段 → map.put(no, comp)
   ★ 即：当前拼法的某段连续组合，只要在别的拼法里出现过相同特征，就是可公用段
5. 命中的公用段写入 GYDB 主表(insertGYDBSql)；返回前端可派量：
   - 公用已排量 MOMPUBLICSCHEDULEDPRODUCTION  = 该 NOS 已下的班计划量之和
   - 公用未排量 MOMUNPUBLICSCHEDULEDPRODUCTION = 需求量 - 公用已排量
   - MOMISFULLTURN='0'(非整圈=公用段) / '1'(整圈=非公用完整管圈)
```

**G2. 公用段派工保存（`MachineWeldingServiceImpl.saveData`，正反双向匹配）：**
```
1. 组 NOS：单段进 dNos、拼段(含+)进 lNos，并拼成 nos="(a+b)+c+..." 形式
2. fullTurn 判定：去掉括号后的 NOS == 该拼法完整 NOS(getNos LISTAGG) → fullTurn=1(整圈)，否则 0(公用段)
3. 【仅 fullTurn=0 公用段】：
   a. getGYD 查同一 MOMPLJLBID 下全部段的 SPELLINGFORM(正向) 与 SPELLINGFORMR(反向拼接串)
      正向 = 材质+规格+左倒角+长度+右倒角+左焊口+右焊口
      反向 = 材质+规格+右倒角+长度+左倒角+右焊口+左焊口   ← 管段可掉头焊，故需反向匹配
   b. 按拼法 ID 分组，对每组做正向(i→i+n)和反向(i→i-n)两轮 SPELLINGFORM 全等比较
      命中 → addNos.put(no, "0"正向/"1"反向)
   c. selectGYD 查公用段主表是否已存在：
      不存在→insertGYD 建主表 + 逐条 insertGYDMX 明细(momqty=派发量, MomBy1=正/反标记)
      已存在→updateGYDMX 累加 momqty
   d. ★★ 超派双重校验：
      - selectTotalNumber(公用段总可造量=Σmomrootnumber) - selectUseNumber(已用班计划量) < 本次派发量 → 抛"请查看其他共用段是否超派!"
      - 再按每个原始管段 NO 逐一核 selectNos/getDisQtyAndMomby9(正/反焊 momby1 分别累计) → 超出 → 抛"原始管段派工量超出可派发量!"
4. 组 ExtensionData(NOS/拼法明细/是否整圈 MOMISFULLTURN/机焊类型) → saveSelectionData102 落班计划
```
> **难点总结**：① 连续子序列枚举识别公用段；② 正/反向(掉头焊)双向 SPELLINGFORM 全等匹配；③ 公用段总量 与 每个原始管段 双层超派校验，防止多个管屏抢用同一批公用段导致超造。全部靠字符串拼接+全等比较实现，无结构化模型。

#### ★ H. 接长报工 —— 逐管圈报工 + 公用段焊缝去重（深挖 `extensionPlanReportWork`）

**H1. 主流程（每次报 1 件，num 恒=1）：**
```
0. checkExtensionPlanReportWork：校验必填(接长计划/派工单明细/头尾码/焊接方向)
1. 完工量推进：查接长计划完工量 i=已完工+1
   i>计划量→"已完成不能重复报工"；i==计划量→计划状态=2(完工) 否则=1(生产中)；更新 JCBJH
2. 派工单明细 DISPATCHORDERDETAIL 报工量+1、按 计划量==报工量 置完工状态；记录派工单报工人/时间(去重按"人,日期")
3. 【仅整圈 fullTurn=1】联动更新派工单 DISPATCHORDER 完工数量/状态
4. 插报工记录 DGMOMPTDGMOMGLSCZXBZBG(完工数=1/头码/尾码/焊接方向/接长计划/派工单/派工单明细/在制品ID zzpId)
5. ★ 焊缝任务/探伤触发(见 H2)
6. ★ 生成在制品管圈库存(见 H3)
7. ★ 库存扣减：原料/在制品(见 H4)
```

**H2. ★ 公用段焊缝去重（报工与公用段的联动，核心难点）：**
```
若 momnos 含括号 "(a+b)+c"：说明括号内(a+b)是公用段，已在之前公用段报工时焊好
  → 提取括号内相邻焊接关系 pphList(如 a,b)
  → 去括号后算全部相邻焊接关系 pphAllList(a,b / b,c)
  → pphAllList.removeAll(pphList) → 只对【括号外新焊口】(b,c) 触发 toGenerateWeldTask
  ★ 避免公用段焊缝被重复探伤/重复占用
否则(无括号)：对全部相邻段触发 toGenerateWeldTask
```
`toGenerateWeldTask`：按拼法明细两两相邻组"焊接关系"(材质1/2、规格1/2、右坡口、右焊口、焊口位置序号)，当 `MOMFLAWDETECTIONVERIFICATION=0`(需探伤) 时逐焊口 `findHFInfo` 生成/占用**焊缝任务+探伤任务**——这是焊缝级追溯落地到探伤的接点。

**H3. ★ 在制品管圈库存生成（FORM 物料形式精确判定）：**
```
在制品 DgMomZzmKc(→DGMOMPTDGMOMGLLJEJKGLXBK)：数量=1、物料类型=1(在制品)、总长=Σ段长、
   头码/尾码、焊接方向(正焊MOMBY11=0/反焊=1)、MOMBY3=全部管圈条码去重集(精准追溯)
物料形式 MOMMATERIALFORM 判定(整圈/公用段 × 是否上料弯管件)：
   fullTurn=0 公用段：默认 7(共用段管圈)；上料件含弯管(8)→ 8(非整圈弯管后管圈)
   fullTurn=1 整圈  ：默认 0(机焊后管圈)；上料件含弯管(8)→ 1(整圈弯管后管圈)
条码防重：findBarcodeCF2 校验 头码/尾码不重复、头尾颠倒也禁止 → 重复即"报工失败，条码重复"
```

**H4. 库存扣减（拼法特征串驱动 + 上料精准扣减）：**
```
解析接长形式 momspellingdetail "(1000U+U1000)+U1000" → 拆出各段特征 articlesinprocesstrait
- 非上料段：findZzpTzKc111(工号+部件图号+特征) 查在制品 → 数量-1，剩>0置"使用中"1/=0置"已使用"2
- 上料段(extensionPlanInfoList)：finXbkkc(planInfo.id) 精准定位被扫码上料的那条在制品 → 数量-1
  → 同时 updateHfmxbsql/updateHfTaskList 把焊缝明细&焊缝任务绑定到最新在制品 zzpId(串起追溯链)
```

**H5. 报工三变体：**
| 方法 | 场景 | 差异 |
|---|---|---|
| `extensionPlanReportWork` | 现场正常报工 | 全套：完工推进+焊缝任务+在制品+扣减 |
| `extensionPlanReportWorkXn` | 虚拟报工(补历史/线外) | 落**虚拟线边库** `DGMOMPTDGMOMGLFGMXNXBK`，`toGenerateWeldTaskXN`/`findHFInfoXN` |
| `extensionPlanReportWorkBB` | 补报 | 多 `bbyy` 补报原因，`checkExtensionPlanReportWorkBB` |

> **★ 公用段 ↔ 报工 闭环**：公用段在计划期靠"连续子序列+正反向匹配"识别并做双层超派校验；到报工期靠"括号标记(a+b)"识别公用段已焊部分，`removeAll` 去重只焊新焊口，避免公用焊缝重复探伤。**这条"计划识别→报工去重"的公用段主线，是 102 接长业务最难、最易错、也最有迁移价值的领域逻辑。**

#### E. 关键表（连库实测行数见 §五）
| 领域 | 真实表 | 说明 |
|---|---|---|
| 接长计划/班计划 | `DGMOMPTDGMOMGLLJSCZXJCBJH`(64/3.5万) | 生产执行中心班计划，`MomIssued` 下发标记/`momBatNo` 批次 |
| 派工单/明细 | `DGMOMPTDISPATCHORDER`/`...DETAIL` | 接长工序 PROCESSNO M214011110/S20231101001 |
| 报工记录 | `DGMOMPTDGMOMGLSCZXBZBG`(79/**168万**) | 班组报工：头码/尾码/焊接方向/接长计划/派工单明细 |
| 在制品管圈库存 | `DGMOMPTDGMOMGLLJEJKGLXBK`(93/61.5万) | ★管圈级(=②下料卡同表)：物料形式 FORM 0-8 + 头尾条码 |
| 虚拟线边库 | `DGMOMPTDGMOMGLFGMXNXBK`(94/1172) | 虚拟报工 extensionPlanReportWorkXn |
| SCADA→MOM 上报 | `DGMOMPTDGMOMFGMSCADATOMOMH`(23/22.8万) | 回传报工载荷落地表 |

#### F. 技术债 / 升级要点
1. **`ExtensionPlanServiceImpl` 3265 行 + 报工实现 4600+ 行**，102/103 混杂、大量注释掉的历史逻辑（生产订单/分批更新整段注释），必须按车间+职责拆分并清理死代码。
2. **共用段匹配算法 (`saveData`) 极度复杂**（正/反向双重循环 + 字符串拼 NOS + SPELLINGFORM 全等比较），是宝贵领域逻辑但可读性差 → 迁移抽"共用段识别领域服务" + 单测覆盖。
3. **全程手写 JDBC + `StringBuilder` 拼 SQL + `getStringIds` 手工拼 IN**（如 `MomIssued in ('a','b')`），SQL 注入风险。
4. **工序号硬编码**（接长 `M214011110`/`S20231101001`）、**物料形式 FORM 0-8 魔法数字**散落判断 → 字典表 + 工序编码配置。
5. **SCADA 交互靠 ESB HTTP + SM3 签名**，URL/clientId/OperationCode 硬编码在 `HttpUtil` 常量；回传报工无幂等键（靠条码不重复兜底）→ 迁移加幂等 + 配置中心 + 消息队列削峰。
6. **报工量恒定=1 逐件报工**：高并发下 `synchronized` 单机锁不可靠 → 分布式锁/乐观锁 + 事件驱动。
7. 迁移建议：机焊域拆为「机焊排产(拼法→班计划) / 接长派工 / 现场报工 / 在制品管圈 / SCADA网关」聚合；焊缝追溯以 `barcode` 为聚合根固化焊口顺序+参数；派工/报工用领域事件驱动订单与库存状态流转。

**待确认**：手氩(type=1)与机焊(type=0)在同一 `machineWelding102` 界面按 `MOMMACHINEWELDTYPE` 切换，手氩多一步弯头库存拆分(`getXbkQtySY` 按 IsElbow 展开)；两者是否共用同一产线/班组需现场核。

---

### ⑤ 弯管（gzy，`assemblyplan` BO / `ElbowClassPlanService`）— 已读（2026-07-22）

> **弯管与装配同属 gzy `assemblyplan` BO**：弯管=`ElbowClassPlanService`(班计划+报工)，装配=`AssemblyPlanService`。作者 guozy。弯管把机焊后管圈(FORM=0)加工成弯管后管圈(FORM=1)。

#### A. 接口全貌（`ElbowClassPlanService` `/ep`）
- 计划：`getMonthlyPlan`(月计划树)、`saveElbowClassPlan`(存弯管班计划)、`elbowClassPlanAndReport`(计划+报工一体)、`revokeElbowClassPlan`(撤销)。
- 弯管件补料：`getElbowComponent`/`getReplenishElbowComponent`/`replenishElbowComponent`（弯管需额外的弯头件）。
- 线边库：`lineEdgeLibraryOutbound`(出库)/`revokeOutbound`、`scanCode`/`nonePlanScanCode`(扫码识管圈)/`getScanCodes`、`elbowComponentStock`(弯头件库存)。
- 报工：`report`(计划报工)、`scadaReport`(SCADA回传)、`nonePlanReport`(无计划报工)、`reportRecord`(报工记录)。

#### B. ★ 弯管报工主流程（`report` → handleElbowClassPlan + handleXbk）
```
report(ElbowReportDto: 弯管计划id/momNos/拼法id/reportNum/xbkIds(消耗的机焊管圈)/reportWorkers)
  1. handleElbowClassPlan：更新报工记录+明细 → 更新派工单明细/派工单/生产订单分批/生产订单（复用①订单链）
  2. handleXbk：更新在制品(见 C)
scadaReport：SCADA 回传 ElbowReportScada(plan_id/momNos/num/peportingworkerid[]) → 转 ElbowReportDto，多报工人按 num*100 均摊工时
nonePlanReport：无计划报工，禁传计划id，按扫码 xbk 反查派工单明细补报
```

#### C. ★★ 关键差异：弯管在制品是"原地改 FORM"，不是"消旧产新"（`updateAndSaveXbk`）
```
遍历 xbkIds(选中的机焊后管圈 WIP)：
  · 校验：物料状态必须=0(未用)、数量必须=1、FORM 必须∈sourceMaterialForms(计划报工只允许0；无计划允许0/7)
  · 打弯管工 momElbowWorker + 弯管时间 momElbowWorkTime
  · ★ 同一条 WIP 记录直接改物料形式： 0→1(机焊后管圈→弯管后管圈)， 7→8(共用段→非整圈弯管后)
  · save 覆盖(不新增行、不扣减、不消旧产新)
```
> **与④机焊对比**：机焊报工=**新增**一条 FORM=0 的 WIP + 扣减上游；弯管报工=**原地把 FORM 0→1**（同一条记录、同一头尾码延续）。**说明 WIP 生命周期不是全工序统一"消旧产新"——机焊/装配产生形态跃迁(新增)，弯管是同一实体的属性演进(改FORM)。** 这直接影响本体 WIP 建模（见 `08` 文档修订）。

#### D. 弯管特有：弯头件(Elbow Component) 补料
- 弯管除了消耗机焊管圈，还要装弯头件。`ElbowComponentStock`/`replenishElbowComponent` 管理弯头件库存与补料，是弯管独有的物料消耗支线（机焊无）。

#### E. 关键表
| 领域 | 真实表/实体 | 说明 |
|---|---|---|
| 弯管班计划 | `ElbowClassPlan`(BO实体) | COMPONENTDRAWINGNUMBER/QTY/DISPATCHORDERID，关联派工单 |
| 在制品(共用) | `DGMOMGLLJEJKGLXBK` | 与④同表：弯管原地改 MOMMATERIALFORM 0→1/7→8，加 momElbowWorker/momElbowWorkTime |
| 弯头件库存 | `ElbowComponentStock` | 弯管特有补料 |
| 报工记录 | `ReportRecord`+明细 | 头尾码取自被弯管的机圈 WIP |

#### F. 技术债 / 升级要点
1. 弯管/装配挤在同一 `assemblyplan` BO，`ElbowClassPlanServiceImpl` 1500+ 行，报工/计划/线边库/弯头件混杂 → 拆分。
2. WIP 处理方式与机焊不一致（改FORM vs 新增），老系统靠三元表达式 `0→1/7→8` 硬编码 → 本体需显式区分"形态演进"与"形态跃迁"策略。
3. FORM 魔法数字散落；BQL 拼接硬编码。
4. 报工同样复用①订单链的"派工单明细→派工单→分批→生产订单"级联更新，与④机焊各写一套 → 归一到报工本体统一副作用编排。

**待确认**：弯管是否触发焊缝/探伤任务（弯管一般不新增焊缝，代码未见 toGenerateWeldTask，倾向"否"，装配读取时复核）；`scada/report` 工时按 num×100 均摊的业务含义（百分比工时？）。

### ⑥ 装配（gzy，`assemblyplan` BO / `AssemblyPlanService`）— 已读（2026-07-22）

> **装配与弯管同属 gzy `assemblyplan` BO**（作者 guozy）。装配把多根「管圈」(机焊后 FORM=0 / 弯管后 FORM=1 / 共用段 7/8) 组装成一个「管屏」(FORM=2)。这是 102 里唯一的 **多→一「形态跃迁·合成」** 工序。

#### A. 接口全貌（`AssemblyPlanService` `/ap`）
- 计划：`getMonthlyPlanNum`(月计划量)、`getComponentOrder`(取管屏/管件订单)、`generateAssemblyPlan`(生成装配计划)、`save`(存装配计划)、`partsProcessLoad`+`balance`(工序负载均衡)。
- 激光放样：`laserLofting`。
- 扫码组屏（关键）：`scanCode`/`getScanCodes`(扫码识管圈)、`confirmed`(确认组屏=绑定管圈到装配零件行并置为使用中)、`withdraw`(撤回)。
- 报工：`report`(计划报工)、`externalReport`(SCADA/外部回传)、`reportRecord`(报工记录)。
- 其他：`updateMaterialConsumption`、`partsReportStatus`、`upGradedOrder101/104`(101/104 升级订单查询，跨车间)。

#### B. ★ 装配报工主流程（`report`）
```
report(AssemblyPlanReport: 装配计划id / assemblyBatchNo[管屏集合] / reportWorkers / batchReport)
  按 管屏(AssemblyBatchNo) → 工序(AssemblyProcess) 两层遍历：
    1. handleAssemblyProcess：更新装配工序表报工状态(+报工人)
    2. handleDispatchOrderAndReportRecord：更新派工单明细→派工单→(整屏完工时)零件分批→零件订单 + 写报工记录/明细（复用①订单链）
    3. handleXbk：消耗被组装的管圈 WIP（见 C）
  整屏所有工序都完工(getGpUnFinishCount==0)时：
    · 置管屏批次 hasFinishReport/decorationFinish/weldingFinish = 1
    · updateAssemblyReportStatus：按日排产量累计报工量，达标则装配计划 productionStatus=2
  否则：仅按工序组(装点 S05 / 正反面焊 S32/S33)单独更新管屏完工标志
externalReport：SCADA/外部回传报工入口。
```

#### C. ★★ 关键：装配是「多管圈消耗 → 新增一条管屏 WIP」的**合成跃迁**
```
消耗（handleXbk → updateAndSaveXbk，同表 DGMOMGLLJEJKGLXBK）：
  遍历被组屏管圈 xbkIds：
    · 校验 momNumber==1、FORM ∈ {0,1,7,8}（机焊后/弯管后/共用段变体）
    · ★ 置 MOMMATERIALSTATE=2(已用)  —— 消耗掉，不改 FORM
产新（管屏 WIP）：
    · addGpXbk() 方法体已被注释、直接 return false —— 未在此新增
    · 实际经 saveAssemblyLineEdgeLibrary()：新增一条 MOMMATERIALFORM='2'(装配管屏)、
      MOMNUMBER=1、MOMRELATEDPROCESSES='装配' 的 WIP，并写 BdQcDetail(xbkId)
```
> **三种 WIP 模式至此全部厘清（贯穿④⑤⑥）**：
> - **④机焊 = 新增(单产出)**：报工新增一条 FORM=0 管圈 + 扣减上游 → 产生实体。
> - **⑤弯管 = 原地改 FORM(演进)**：同一条 WIP 0→1 / 7→8，不新增不扣减。
> - **⑥装配 = 消旧产新·合成(多→一跃迁)**：N 根管圈置「已用」+ 新增 1 条 FORM=2 管屏。
>
> 这正是 `08 本体`需要统一的 WIP 生命周期三态：**产生 / 演进 / 合成**。

#### D. ★ 断码追溯的桥梁：消耗关系挂在「装配零件行 AssemblyComponent」上
```
扫码组屏 confirmed → updateAssemblyComponent：
  AssemblyComponent(装配计划零件行).xbkIds = 选中的管圈 xbkId 逗号串
                                 .xbkQrCode = 管圈二维码串
                                 .hasMatch = '1'
withdraw：清空 xbkIds/xbkQrCode、hasMatch='0'
```
> **这是"管屏↔管圈"消耗关系的唯一载体**：条码只到管圈(④⑤)，装配后管屏(FORM=2)无独立条码，靠 `AssemblyComponent.xbkIds` 记住"本管屏消耗了哪几根管圈"。
> **缺陷**：`AssemblyComponentReport.consumptionQty` 取到即丢弃(未落库)；无独立"管屏-管圈消耗关系表"，追溯只能反查装配零件行字符串串接 → **升级要点：显式建"消耗关系"边（管屏 WIP → 管圈 WIP 多对一）**。

#### E. 关键表
| 领域 | 真实表/实体 | 说明 |
|---|---|---|
| 装配计划 | `AssemblyPlan`(DGMOMPTASSEMBLYPLAN) | lineId/componentOrderId/dailyDischargeNum/reportNum/productionStatus |
| 管屏批次 | `AssemblyBatchNo`(DGMOMPTASSEMBLYBATCHNO) | batchNo/realBatchNo/decorationFinish/weldingFinish |
| 装配工序 | `AssemblyProcess`(DGMOMPTASSEMBLYPROCESS) | processGroupCode(S05装点/S32-33正反焊)/hasFinishReport/dispatchOrderId |
| 装配零件行(消耗载体) | `AssemblyComponent` | xbkIds/xbkQrCode/hasMatch — ★管屏↔管圈消耗关系 |
| 在制品(共用) | `DGMOMGLLJEJKGLXBK` | 管圈消耗置 STATE=2；新增管屏 FORM=2 |
| 报工记录 | `DGMOMPTDGMOMGLSCZXBZBG`+明细`DGMOMPTDGMOMHQYBZBGDMX` | 同④报工记录表 |

#### F. 技术债 / 升级要点
1. 弯管/装配挤在同一 `assemblyplan` BO，`AssemblyPlanServiceImpl` 2500+ 行；`addGpXbk` 死代码(注释后 return false)未清 → 拆分、清死代码。
2. 消耗关系仅靠 `AssemblyComponent.xbkIds` 字符串串接，`consumptionQty` 取值即丢 → **本体需显式"消耗关系聚合"（管屏 WIP → N×管圈 WIP）承接断码后的层级追溯**。
3. 报工同样复用①订单链级联更新（与④⑤各写一套）→ 归一到报工本体统一副作用编排。
4. FORM 魔法数字(0/1/2/7/8)、工序组码(S05/S32/S33)硬编码；BQL/SQL 大量拼接。

**待确认**：装配是否触发/关闭质检任务(`qcTaskUpdate` 已被注释)——现场核装配后的焊缝质检任务由谁流转；`externalReport` 与计划报工的差异（是否允许无计划）。

### ⑦ 热处理（sym 宋宜蔓，`DGMOMGLHQYWGZX` BO / `HeatTreatmentServiceImpl`）— 已读（2026-07-22）

> **代码位置纠偏**：热处理不在焊材烘焙(`HBJH/bakingPlan`)，而在 `DGMOMGLHQYWGZX`(HQY外管执行) 的 `pipelinesectioninformation_mfrm/service/impl/HeatTreatmentServiceImpl`（1.7 万行上帝类，同目录还有 `HardnessCheckServiceImpl` 硬度检验、`IQualityNavigationServiceImpl` 质量导航）。后台表关键字 **RCL（热处理）**。把装配后管屏(FORM=2)进炉热处理成 FORM=3。

#### A. ★ 热处理 RCL 三表（炉次聚合）
| 逻辑 | 真实表 | 说明 |
|---|---|---|
| 炉次主表 | `DGMOMGLSYMRCLLCB` | 炉设备`MomEquipmentId`/标准卡`MomStandardCardId`(工艺曲线)/方法`MomHeatTreatmentMethod`/状态`MomHeatTreatmentStatus`/进炉时间/完成时间/操作工 |
| 炉次明细 | `DGMOMGLSYMRCLLCMXB` | 装炉的管屏行：关联派工单`MomDispatcherOrderId`、在制品`XBKID`、materialForm、数量 |
| 炉次装出/自检 | `DGMOMGLSYMRCLLCZCB` | 装炉自检关联 |

#### B. ★ 进炉（`startHeatTreatment` / 101 / 201 各一套）
```
startHeatTreatment(HeatTreatmentAppMainVo: 炉设备/标准卡/方法 + 明细[派工单+XBK管屏])
  1. IsReportedXBK 校验选中管屏未报过工（防重复进炉）
  2. 建/取炉次主表 RCLLCB + 编码规则生成炉次号
  3. processHeatTreatment：
     · 强制校验质检任务(DGMOMPTWELDQCTASK)：QCTASKTYPE=3(装炉自检) + =2(检验报告) 必须存在，否则报错"请联系质检建模"
     · 生成炉次明细 RCLLCMXB（每根装炉管屏一行，回写 MomRcllcId 到 XBK）
```
> **热处理强绑质检**：没有"装炉自检表单+检验报告表单"直接拒绝进炉 —— 质检前置是硬约束（对应用户要的"质检模板+执行"改造）。

#### C. ★★ 出炉完工（`completeHeatTreatment102`）— WIP 第 4 种模式：**clone 产新、不动旧行**
```
completeHeatTreatment102(明细[炉次明细id/派工单id/XBKID/热处理数量])
  1. 炉次主表 MomHeatTreatmentStatus=1(完成) + MomCompleteTime + 完工人
  2. 逐明细：
     · 更新派工单报工人 reportingWorker(追加"姓名,日期")、productionStatus=2、finishedNum=1
     · 新增报工记录 ReportWork + 明细 DGMOMHQYBZBGDMX（复用①订单链报工表）
     · ★ WIP：zzLcp.clone(旧XBK FORM=2装配管屏) → 新行，改 MomMaterialForm='3'(热处理管屏)、
       MomRelatedProcesses='热处理'、MomNumber=热处理数量、复制材质/规格/延伸形式
       —— 旧管屏行未见扣减/置已用（与④⑤⑥又不同！）
```
> **★★ WIP 生命周期第 4 种真实写法（clone 型）**：热处理是 `clone` 旧 WIP 成新行改 FORM=2→3，**但没扣减旧行**。至此四道工序四种写法：
> - ④机焊=新增+扣上游　⑤弯管=原地改FORM　⑥装配=消耗多个+新增一个　**⑦热处理=clone一个+不动旧**
> **进一步坐实"老系统 WIP 处理毫无统一、每工序各写一套"** → 更凸显 `08 本体`用「WIP+加工事件」归一的必要（热处理归 EVOLVE 演进，clone 只是老系统实现瑕疵，会导致 FORM=2 旧行残留=脏数据）。

#### D. 多车间分叉
`startHeatTreatment`/`completeHeatTreatment` 都按 101/102/201 各写一份（`*101`/`*102`/`*201`），101 无派工单详情、直接生成炉次明细；102 走派工单链。**大量复制粘贴**，是升级重点（策略归一）。

#### E. 关键表
| 领域 | 真实表/实体 | 说明 |
|---|---|---|
| 炉次主/明细/装出 | `DGMOMGLSYMRCLLCB`/`RCLLCMXB`/`RCLLCZCB` | 见 A |
| 在制品(共用) | 在制品 BE(`ZZMETAID`, 即 DGMOMGLLJEJKGLXBK) | clone 产 FORM=3 |
| 报工记录 | `DGMOMPTDGMOMGLSCZXBZBG`+明细`DGMOMHQYBZBGDMX` | 同④⑥ |
| 质检任务 | `DGMOMPTWELDQCTASK` | type=3装炉自检/2检验报告，进炉强校验 |
| 炉设备 | `getFurnaceEquipment` | 炉设备主数据 |

#### F. 技术债 / 升级要点
1. `HeatTreatmentServiceImpl` 1.7 万行上帝类；101/102/201 三套复制 → 拆分+车间策略归一。
2. WIP `clone` 产 FORM=3 但不扣旧行 → 旧装配管屏(FORM=2)残留脏数据；本体统一为 EVOLVE 演进（同一 WIP 改 FORM，见 `08`）。
3. 全 SQL 手拼 `StringConvertUtil.listConvertInString`，注入风险。
4. 质检强前置(自检+检验报告)硬编码 QCTASKTYPE 2/3 → 归入质检模板体系。

**待确认（连库后补 RCL 三表真实字段）**：VPN 断，`dump_basedata_schema.py` 已加 RCL 三表，连上后跑一次补 `07` 文档；炉次"标准卡 MomStandardCardId"是否即工艺曲线模板；201/106 等其它车间热处理是否也走本类。

### ⑧ 水压/油包（lj，`DGMOMGLLJJSCZXBJH` BO / `packing` 包）— 已读（2026-07-22）

> **代码位置**：`DGMOMGLLJJSCZXBJH`(生产执行班计划) BO 下 `packing/` 包 —— `HydraulicService101Impl`(水压/包号)。同 BO 的 `piggingData/` 是 **"通球基础数据"**(工作压力/试验压力/管子规格/弯管半径参数维护，CRUD，非工序报工)。`2_dgzdy` 是同逻辑的原始 SpringBoot 版(`WaterPressurePlanServiceImpl`)。把热处理管屏(FORM=3)水压试验后变成水压管屏(FORM=4)。

#### A. ★ 水压接口（`HydraulicService101` `/Hydraulic101`）
- `getPackingNo`(取/生成水压包号)、`getXBKData`(查可水压的在制品管屏)、`getPackingData`(查包号列表)、`pullDown`(下拉)、`savePackingData`(保存包号=水压报工)、`saveHydraulicData201`/`commitHydraulicData201`(201车间水压保存/提交)。

#### B. ★ 水压报工主流程（`savePackingData` / `commitHydraulicData201`）
```
savePackingData(PackingVo: 包号/水压工momPackers/momIsHydraulic/packings[管屏行:派工单DID/XBK的XID/数量])
  1. 校验包号唯一 → 建/更新 水压包号记录主表 BHJLB
  2. 批量插 包号明细 BHMXB（每个水压管屏一行：派工单+XBK+数量）
  3. ★ 触发质检任务 updateZJSql（WELDQCTASK 按 packageNo 建模，否则"请联系质检人员"）
  4. 逐管屏：
     · 派工单/派工单明细：finishedNum+=num、productionStatus(全完=2/部分=1)
     · ★ WIP：updateXBKSql 旧热处理管屏(FORM=3) momnumber -= num（扣减）
              insertXBKSql 新增一条 FORM='4'(水压管屏)、MomRelatedProcesses='水压'、STATE=0 的 WIP
     · 报工记录 DGMOMPTDGMOMGLSCZXBZBG + 明细 DGMOMHQYBZBGDMX（每个水压工一行，工时 BASETOTALMANHOUR）
```

#### C. ★★ WIP 第 5 种老写法：扣旧 + 新增（`updateXBKSql`+`insertXBKSql`）
```
· 扣旧：update ...XBK set momnumber = momnumber - ? where id=?   （FORM=3 热处理管屏减量，不删行）
· 产新：insert ...XBK ... MOMMATERIALFORM='4','水压' ...          （新增 FORM=4 水压管屏行）
```
> **五道工序五种 WIP 写法（④~⑧）**：④机焊=新增+扣上游｜⑤弯管=原地改FORM｜⑥装配=多个置已用+新增一个｜⑦热处理=clone不动旧｜**⑧水压=旧行减量+新增**。
> 又一种！老系统 WIP 处理彻底各写各的（有的置 STATE=2、有的减 momnumber、有的 clone、有的原地改）。**→ 本体统一「WIP+加工事件」，水压归 EVOLVE 演进（FORM 3→4，同一管屏），见 `08`。**

#### D. 油包（FORM=5）现状
- lj 里**没有独立的"油包"工序报工实现**。"油包"在老系统主要以**排料物料类别**出现（`油包管/长管油包管/短管油包管/油包长管接头`，见 `MaterialMangementServiceImpl` 的 ljlb 分类）。
- 本体 FORM 表虽保留 5=油包管屏，但老系统未见独立油包报工链 → **待用户确认油包工序是走通用报工、并入水压包、还是尚未上线**。

#### E. 关键表
| 领域 | 真实表 | 说明 |
|---|---|---|
| 水压包号主表 | `DGMOMPTDGMOMGLLJJSCZXBHJLB` | 包号/水压工MOMPACKER/是否水压/工厂 |
| 水压包号明细 | `DGMOMPTDGMOMGLLJJBHMXB` | 派工单/XBK/数量/包主表parentid |
| 在制品(共用) | `DGMOMPTDGMOMGLLJEJKGLXBK` | 扣旧FORM=3 + 新增FORM=4 |
| 报工记录 | `DGMOMPTDGMOMGLSCZXBZBG`+`DGMOMPTDGMOMHQYBZBGDMX` | 同④⑥⑦ |
| 质检任务 | `DGMOMPTWELDQCTASK` | 按 packageNo 建模，强前置 |
| 组装配置 | `DGMOMPTDGMOMGLSYMZZPPZ` | 按 MOMPROCESSTYPE 决定水压可选哪些上游 FORM |

#### F. 技术债 / 升级要点
1. 全程手写 `JDBCUtils` + `PackingSql` 拼接 SQL、FORM/工序名硬编码('水压'/'4') → 参数注入风险、难维护。
2. "水压"叫 packing/包号，术语与 UI 不符；`piggingData`(通球基础数据) 塞在同 BO 易混淆 → 命名规范化。
3. 101/201 各写 save/commit → 车间策略归一。
4. WIP 又一种写法(减量+新增) → 本体 EVOLVE 统一。
5. 油包工序缺失 → 需求确认后补全或并入。

**待确认**：油包(FORM=5)工序是否上线/在哪；`momIsHydraulic` 标志的业务分支（水压 vs 非水压包）；`commitHydraulicData201` 与 `savePackingData` 的差异（201 是否只提交不建包）。

---

## 三、辅助业务补充读取（2026-07-23）

### ⑨ 质量管理（gzy，`qcperform` BO / `WeldQcTaskService` + `InspectTaskService`）— 已读

> **代码位置**：`gzy/com/.../qcperform/qcperform/back/inner/`。作者 guozy。`qcperform` 是 102 乃至全厂的**焊缝质检/探伤/检验执行**核心 BO。

#### A. 接口全貌（`WeldQcTaskService` `/weldQcTask` + `InspectTaskService` `/inspect`）

**WeldQcTaskService（焊缝质检任务）**——覆盖焊缝质检全生命周期：
| 功能块 | API | 说明 |
|---|---|---|
| 通球检查 | `ballDiameter`/`saveBallDiameter`/`typeInBallDiameter` | 管屏通球直径录入 |
| 零件查询 | `getComponentsByCode`(按炉次号/包号查零件) | 热处理炉次/水压包号 → 零件映射 |
| 探伤录入 | `postXDetection`(RT/UT 录入)、`flawDetectModelTypeIn`(探伤模型录入)、`normalTypeIn`(常规录入)、`weldTypeIn`(焊缝录入) | 各类检验结果填写 |
| 探伤切片 | `weldPreSlice`/`weldDoSlice`/`weldDefaultDoSlice`/`weldDoTubeSlice` | 焊缝拍片位自动/手动切片 |
| 探伤反馈 | `feedback`/`qcFeedback` | 合格/不合格反馈 |
| 返修 | `repair` | 不合格 → 返修任务(含返修记录+缺陷图片+焊工/工位) |
| 签到/销检 | `weldCheckIn`/`weldCheckInOther`/`weldGqCheckIn` | 焊缝检入/管件检入 |
| 报检 | `reportForInspection` | 报工完成 → 报检 |
| 委托下发 | `delegateIssue101`/`delegatePlan101` | 探伤任务委托给外部检测站(自贡/德阳) |
| 质检派工 | `qcDispatch` | 质检员分配 |
| 报告 | `generateReport`/`revokeReport`/`externalReport` | 生成/撤回检验报告；外部系统同步 |
| 批量操作 | `batchEdit`/`copyWeldQcTask` | 批量修改状态/复制 |
| SOP | `sopFile`/`sop`/`sopViewRecords` | SOP 文件关联与查看记录 |
| 完工特检(101) | `specialFinalQc` | 101 完工特殊检查 |
| 部件齐套 | `orderQtAction` | 部件/零件齐套设置 |

**InspectTaskService（检查任务）**：
- `configAdd`/`configUpdate`(检查任务配置)、`inspectTaskAdd`(新增检查任务)
- `typeIn`(录入)、`exceptionTypeIn`(异常录入)
- `jobNumber`/`partDrawingNumber`/`componentDrawingNumber`(按工号→部件→零件三级下钻)
- `queryBatchOrder`(查分批订单关联)

#### B. 关键表
| 领域 | 真实表 | 说明 |
|---|---|---|
| 质检任务主表 | `DGMOMPTWELDQCTASK` | 质检类型(QCTASKTYPE:1焊缝探伤/2检验报告/3装炉自检/自互专)、状态(TASKSTATUS)、抽检比(samplingProportion)、焊缝编号、探伤节点(FLAWNODE:热处理前/后)、探伤类型(FLAWTYPE:RT/UT)、委托(delegateIssue/entrustId)、管屏批次(assemblyBatchNo)、在制品关联(ZZPID) |
| 切片位 | `WeldSliceBit` | 焊缝拍片位、录入/销检状态 |
| 通球径配置 | `DGMOMPTBALLDIAMETERCONFIG` | 工号/部件/零件→通球直径 |
| 探伤简图 | `DGMOMGLLJTSJT` | 焊缝图/坡口图 |
| 检验标准 | `DGMOMGLYJYZZJY` | 验证依据/等级代码 |
| 探伤数据(落料单) | `DGMOMGLLJJWLGLLDSJB` | 焊缝类型/通球径(排料阶段生成) |
| 完工特检 | `SpecialFinalQc` | 101完工特检实体 |
| 返修任务 | `RepairTask`/`RepairTaskDetail` | 缺陷→返修工单 |
| 质检执行单 | `QcPerformDocument`(qcperformdoc) | 质检执行文档 |

#### C. 与主线的交汇点
- **④机焊报工** → `toGenerateWeldTask` 自动触发质检任务(探伤)
- **⑥装配报工** → `qcTaskUpdate`(注释掉) 更新质检任务状态
- **⑦热处理进炉** → 强校验 QCTASKTYPE=3(装炉自检)+2(检验报告)
- **⑧水压** → 触发质检(`updateZJSql` 按 packageNo 建模)
- **返修** → 返修后需重新报工/重新探伤（闭环）

#### D. 技术债 / 升级要点
1. `WeldQcTaskServiceImpl` 上帝类，SQL 大量拼接（含焊缝+零件多表关联查询）。
2. 质检类型(1/2/3/自/互/专)硬编码 → 用户要的"质检模板+表单化执行"改造的核心对象。
3. 委托下发按车间(101/201/104)分支硬编码委托单位 → 配置化。
4. `specialQcStatus` 只针对 101，其余车间无 → 统一完工检查模型。

#### E. ★★ 质检表单·标准·建模体系（`qcformtemplate` BO）

> **独立 BO**：`gzy/code/comp/.../qcformtemplate/`，是质量管理的**配置/建模层**，决定"检什么、用什么模板、按什么标准"。

**三层架构**：

| 层级 | Service | 核心实体 | 说明 |
|---|---|---|---|
| 1. 质检表单模板 | `QcFormTemplateService` `/qcFormTemplate` | `QcFormTemplate`(模板主体)、`QcItemGroup`(分组)、`QcItem`(检验项)、`QcDataTemplate`(数据模板)、`QcDefaultTemplateVo`(默认模板) | 定义**检什么** — 具体检验项/分组结构；`upsertQcFormTemplate`/`upsertQcItem`/`upsertQcDataTemplate` 维护 |
| 2. 质检点模板 | `QcPointTemplateService` `/qcPointTemplate` | `QcPointTemplate`(id/name/processTemplateId)、`QcPointTemplateDetail`(工序→5种质检表单映射) | 定义**在哪个工序检** — 将工艺路线模板的工序绑定自检/互检/首检/专检/抽检各自对应的表单模板(qcPointType: H/W) |
| 3. 项目建模 | `ProjectModelingService` `/projectModeling` | `QcProjectModel`(项目模型)、`WeldQcTaskDto`/`CreateWeldTask`/`CreateWeldTaskPlan`(焊缝任务)、`FlawDetectModelVo`(探伤模型)、`ComponentGroupVo` | 定义**具体订单检** — 把模板实例化到具体工号/部件订单 → 生成 WeldQcTask 质检任务 |
| 4. FPIS(工厂产品检验标准) | `FpisService` `/fpis` | `Fpis`(主体)、`FpisDetail`(明细,按部件类型/工厂标准) | 工厂级检验标准配置 → 关联到建模 |

**关键接口**：
- `projectModeling/createWeldQcTask` / `generateWeldTask` / `planGenerateWeldTask`：**建模→生成质检任务** 的核心入口
- `synchronizedWeldModel104` / `synchronizedSaveWeldModel` / `asynSaveWeldModel`：焊缝模型同步(跨车间104/103)
- `alreadyModeled`：检查是否已建模（防重复）
- `revocationByQcTaskType`：按类型撤销建模
- `unconventionalWeldSave`：非常规焊缝建模保存
- `dispatchOrderEdit`：派工单关联编辑
- `queryFlawDetectModel` / `synchronizedFlawDetectModel`：探伤模型查询/同步

**`QcPointTemplateDetail` 数据模型（关键）**：
```
每个工序(processId) → 配置5种质检类型对应的表单模板ID：
  · spotQcTemplateId     抽检表单
  · specialQcTemplateId  专检表单
  · selfQcTemplateId     自检表单
  · firstQcTemplateId    首检表单
  · mutualQcTemplateId   互检表单
  · qcPointType          质检点类型(H/W)
```

**与执行层(qcperform)的关系**：
- 建模层(qcformtemplate) **生成** 质检任务 → 写入 `DGMOMPTWELDQCTASK`
- 执行层(qcperform) **消费** 质检任务 → 录入/反馈/返修/报告

**数据模型 & 物理表（从 NameSpaceEnum 推断）**：

| 概念实体 | 物理表/BO命名空间 | MetaId | 说明 |
|---|---|---|---|
| 质检表单模板 | `QcFormTemplate` (BE) | f40777b9 | performType(1检查/2探伤/3生产/4缺陷/5评片)、partTypeId/Name、reportUrl |
| 检验标准主表 | `QcTemplateQcStandard` (BE) | a1f72a5f | 表单→检验标准桥接(qcFormTemplateId → qcStandardNames) |
| 表单项次 | `QcTemplateItem` (BE) | 824c6a3c | 检验标准→项次(itemId+sortNo+resultSetsNum) |
| 检验项(原子) | `QcItem` (BE) | 28ee7fab | name/qcType(定性/定量/自定义)/moduleType(输入框/数字/单选/多选/文件)/itemValue/precisionNum |
| 项次分组 | `DGMOMQUALITYDATAXCFZ` (BE) | d5c9f241 | momItemGrouping/momGroupingType |
| 数据模板 | `QcDataTemplate` (BE) | — | qcTemplateQcStandardId → 数据模板(录入预设) |
| 默认值 | `QdtDefault` (BE) | 32e73124 | defaultValue/upperLimits/lowerLimits/precisionNum/dynamicValue/dataSql(可SQL动态取值) |
| 标准-检验标准关联 | `QtQsDetail` (BE) | eff1a685 | qcTemplateQcStandardId → qcStandardId (检验标准详情绑定) |
| 质检点模板 | `QcPointTemplate` (BE) | f14083a2 | name/processTemplateId(关联标准工序模板) |
| 质检点模板明细 | `QcTemplateDetail` (BE) | 2b0c86c1 | processId→5种QcTemplateId(自/互/首/专/抽) |
| FPIS(制造标准关联) | `Fpis` (BE) | c9a4cb1a | 工厂产品检验标准总纲 |
| FPIS明细 | `FpisDetail` (BE) | 3319c089 | 按部件类型/工厂标准→具体检验项 |
| 项目建模 | `QcProjectModel` (BE) | a9272a5f | 部件订单→质检建模关联 |
| 建模-标准工序-模板 | `QpmQptQt` (BE) | 8d04ee68 | 建模关联标准工序模板质检模板 |
| 建模-派工单-模板 | `QpmDoQt` (BE) | 2cf348fa | 建模关联派工单质检模板 |
| 标准工序模板 | `DGMOMGLLJBZGXMB` (BE) | 9717922d | 标准工序模板(与质检点模板配合) |
| 检验标准 | `DGMOMGLYJYZZJY` (BE) | 808bb9d8 | 制造检验标准(momLevelName) |
| 抽检比例 | `DGMOMGLLXCJBL` (BE) | 96cbf6ce | 工序→抽检比例 |
| 探伤计划104 | `WeldTaskPlan104` (BE) | 2f928389 | 104车间焊缝探伤计划 |
| 探伤配置 | `FlawDetectConfig` (BE) | 30aab96c | 焊缝类型→探伤方式/节点/比例 |
| 焊缝建模配置104 | `WeldModelingConfig` (BE) | ecca938e | 焊缝建模(母材/焊缝号/探伤描述节点) |
| 部件探伤方式标准 | `PartsFdStandard` (BE) | 3a3d4b79 | 部件→探伤方式标准配置 |
| 焊缝产品信息 | `WeldProductionMsg` (BE) | 694152bc | 焊缝生产信息 |
| 抽检比例规则 | `DGMOMSamRatiTsgz`/`DGMOMSampRatioWjTswh` | a3187f60/e654a7d4 | 探伤节点规则/比例维护 |
| 探伤方式 | `DgMomFgmTSmethod` (BE) | c2c8ce88 | 探伤方式基础数据 |
| 探伤节点 | `DgMomFgmTSnode` (BE) | f906b991 | 探伤节点基础数据 |
| 焊缝表 | `DGMOMGLLXHFB`/`DGMOMGLLXHFMXB` | 507f60a2 | 焊缝主/明细(含QCSYNCWELD同步标记) |
| 质检执行(WeldQcTask) | `WeldQcTask` (BE) | aa5a09e2 | 质检任务(执行层消费) |
| 焊缝片位明细 | `WeldSliceBit` (BE) | 4227c8e5 | 拍片切片位 |
| 录入检查记录 | `QcReportRecord` (BE) | 84baaebb | 质检录入数据记录 |
| 质检录入结果 | `QcTypeInResult` (BE) | d03f69bb | 录入最终结果 |
| 巡检任务(InspectTask) | `InspectTaskConfig` | — | 巡检周期/频次/工序/表单(周期性质检) |

**`QcFormTemplate` 完整字段模型**：
```
id, name, performType(1检查/2探伤/3生产/4缺陷/5评片), approvalSignature(0/1),
flawDetecTypeId/Name(探伤专用), partTypeId/Name(逗号分隔多值),
hasDisable, momWorkshopId, hasDisplay, hasArchive, reportUrl,
→ children: QcStandardMains[] (检验标准主表)
  → children: QcItems[] (该标准下的检验项次, 含sortNo+resultSetsNum)
  → children: QtQsDetails[] (该标准关联的检验标准列表)
```

**`QcItem` 完整字段模型**（最小粒度的检验项）：
```
id, name, performType(同上), groupId/groupName(分组),
partTypeId/partTypeName(部件类型), qcType(1定性/2定量/3自定义),
moduleType(1字符串输入/2数字输入/3单选/4多选/5文件上传),
technicalFile, itemValue(多选值逗号分隔), precisionNum(小数精度)
```

**`QdtDefault`（默认值/预设）机制**：
- `dynamicValue=1` + `sourceDataId为空` + `dataSql非空` → 运行时执行 SQL 动态取值填入表单
- `dynamicValue=1` + `sourceDataId非空` → 引用数据源取值
- 有 `SqlValidator.isSafeSelectSql` 做安全校验(但仍然不够严格)

**`ProjectModelingServiceImpl`（3900行上帝类）核心流程**：
1. `upsertProjectModeling`（异步事务）：
   - 删除旧建模(QcProjectModel + QpmQptQt + QpmDoQt + 已生成WeldQcTask)
   - 新增建模(saveProjectModelAndRelation)
   - 更新派工单质检信息(5种模板ID写入派工单)
   - `generateQcTask` → 遍历派工单 → 取检验标准 → `qcTaskGenerate` → 按5种模板分别生成任务
   - 去重(删除重复质检任务)
   - `sendTaskToOtherSys`(推送给 QMS 外部系统)
   - 如102车间 → 触发弯管抽检(ElbowSampling)
2. `generateWeldTask`/`planGenerateWeldTask`：焊缝级质检任务生成(按焊缝明细→探伤模型→匹配抽检比例)
3. `synchronizedWeldModel104`：104车间焊缝建模同步(跨车间共享)

**升级核心**：用户要的"质检模板从列表式→表单式"改造 = **重写 QcFormTemplate 的渲染和数据结构**，从当前"质检项列表"改为"可配置表单"（区别：列表式只有结果列，表单式有完整输入控件+布局+校验）。

---

### ⑩ 焊材管理（sym，`DGMOMGLHQYHJGL` BO / 焊材烘焙 + 焊材回收）— 已读

> **代码位置**：`sym/.../DGMOMGLHQYHJGL/bo-dgmomglhqyhjgl-front/` VOAction 模式。前端动作类实现业务逻辑。
> 焊材管理 = **焊条/焊剂/焊丝** 的领用→入库→烘焙(烘机管理)→保温→发放→回收 全链条。

#### A. 核心 VOAction
| 动作 | 文件 | 说明 |
|---|---|---|
| 开始/完成烘焙 | `StartCompleteBakingTimeVOAction` | flag=0 开始(更新库存明细+新增烘焙记录卡+烘机状态→烘焙中)；flag=1 完成(结束时间+烘机状态→保温) |
| 暂停烘焙 | `PauseBakingVOAction` | 烘焙暂停(异常/检修) |
| 结束烘焙 | `EndBakingTimeVOAction` | 最终结束烘焙(区别于 flag=1 完成) |
| 保存烘焙记录 | `SaveHBJLKVOAction` | 保存焊材烘焙记录卡(HBJLK) |
| 检修 | `OverhaulVOAction` | 烘机检修状态变更 |
| 仓库/库区过滤 | `FilterCKInfoVOAction`/`FilterReservoirAreaIdVOAction` | 按仓库、库区筛选 |
| 消息通知 | `SendMessageCommonMethods` | 烘焙开始后异步发消息给"作业段+用户" |

#### B. ★ 焊材烘焙主流程
```
开始烘焙(flag=0)：
  1. 按仓库+库区查库存明细(DGMOMGLLJJCKGLKCMX, physicalInventory>0)
  2. 校验烘焙次数 < 最大烘焙次数(物料基础数据 DGMOMGLLJJCKGLJCSJWH 的常规/核电最大次数)
  3. 更新库存明细：MomStartBakingTime=now、MomBakingCount+1、MomIsGrant=0(未发放)
  4. 新增 烘焙记录卡(HBJLK beId=2bc4bd0b)：关联烘机+库存明细+操作工+烘焙状态=1+数量+检验号
  5. 烘机管理 MomDryingMachineStatus=1(烘焙中)
  → 发消息通知

完成烘焙(flag=1)：
  1. 更新库存明细 MomEndBakingTime=now
  2. 烘机管理 MomDryingMachineStatus=2(保温)

暂停/结束/检修 → 状态变更
```

#### C. 关键表
| 领域 | 真实表/beId | 说明 |
|---|---|---|
| 库存明细 | `DGMOMPTDGMOMGLLJJCKGLKCMX`(KCMXMETAID) | 仓库+库区+物料+实物库存+烘焙次数+开始/结束时间+IsGrant |
| 烘机管理 | `DGMOMPTDGMOMGLSYMHJGL`(HJGLMETAID) | 仓库+库区+烘机类型(0常规/1核电)+状态(0空闲/1烘焙中/2保温) |
| 物料基础数据 | `DGMOMPTDGMOMGLLJJCKGLJCSJWH`(WLJCSJWHMETAID) | 物料→最大烘焙次数(常规/核电) |
| 烘焙记录卡 | HBJLK(beId=`2bc4bd0b-...`) | 烘机+库存明细+操作工+烘焙时间+状态+数量+检验号 |
| 换炉明细 | `HLMXJLMETAID` | 焊材换炉跟踪 |
| 仓库/库区/货位 | `CKXXMETAID`/`KQXXMETAID`/`HWXXMETAID` | 仓储基础数据 |

#### D. 技术债 / 升级要点
1. 逻辑在**前端 VOAction**（不是后端 service），无法独立测试、无法 API 化 → 迁移时全部归后端。
2. 烘焙次数校验靠"常规/核电"二分法 → 用户要的"质检模板"改造可吸收为焊材烘焙规则模板。
3. 烘机类型(0/1)、状态(0/1/2) 硬编码魔法数字。
4. SQL 注入风险（拼接 ckId/kqId）。

---

### ⑪ 零件二级库管理（sym，`DGMOMGLFGMLJEJKLJCRK` BO / `PartsWarehousingService`）— 已读

> **代码位置**：`sym/.../DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-back/.../dgmomljcrksym/service/`。作者 sym。
> 零件二级库 = 零件（管屏/管圈成品半成品）的**出库→入库→借还→盘点→转跨**管理。

#### A. 接口（`PartsWarehousingService` `/wareHousing`）
| API | 说明 |
|---|---|
| `insertOrUpdateWareHousing` | 新增/编辑入库信息 |
| `getWareHouses` | 查入库仓库列表 |
| `getPeopleInfo` | 查人员 |
| `getProductionManagementInfo` | 查工号/部件图号/名称(生产管理) |
| `getGoodsAllocationInfo` | 查货位信息 |
| `getPartInformation` | 查零件信息 |
| `getDefaultLoginPeople` | 默认登录人 |
| `copyData` | 复制入库数据 |

> **主体是 CRUD 入库管理**，无复杂业务流程。

#### B. 全部实体枚举(`EntityIdEnum`)揭示的 sym 完整业务范围
sym 除零件出入库外还管理（从枚举看）：
- **工具工装**：出入库/明细/基础信息/库存/借用还回（`GJGZCRK*`系列）
- **仪器配置**：`YQPZMETAID`
- **盘点任务**：`PDRWMETAID`
- **出库转跨**：`CKZKRWMETAID`
- **零件借出还回**：`LJJCHHJLMETAID`
- **短管备料**：`DGBLMETAID`/`DGBLNEWMETAID`
- **物流管理**：`WLGLBMETAID`
- **厂商线边库**：`CSXBKMETAID`
- **协作人员**：`XZRYMETAID`
- **质量保证书**：`ZLBZSMETAID`

#### C. 关键表
| 领域 | 真实表/ID | 说明 |
|---|---|---|
| 零件出入库 | `LJCRKMETAID` / 对应 dbo:`DGMOMPTDGMOMLJCRKSYM` | 出入库主表(工号/部件/零件/仓库/货位/数量/状态) |
| 零件出入库明细 | `DGMOMPTDGMOMLJCRKMXSYM` | 出入库行明细 |
| 参数管理 | `DGMOMPTDGMOMGLSYMCSGL` | sym 参数配置 |
| 零件报表 | `DGMOMPTDGMOMGLSYMLJCRKBB`(BBMETAID) | 入库报表/汇总 |
| 外借零件异库 | `DGMOMPTDGMOMGLWJLJYKMX` | 外借零件异库明细 |
| 零件借出还回 | `LJJYHHJL`/`LJJCHHJLMETAID` | 零件借用还回记录 |

#### D. 技术债 / 升级要点
1. 纯 CRUD 薄逻辑，迁移难度低；关键是与 WIP（在制品表 `DGMOMGLLJEJKGLXBK`）的关联：水压/热处理完工后管屏入零件库的衔接。
2. 工具工装出入库(GJGZCRK) 与零件出入库混在同一 sym 模块 → 拆分为独立域或独立 BO。
3. 枚举 ID 硬编码（如 102 车间 ID = `14720016-...`） → 配置化。
