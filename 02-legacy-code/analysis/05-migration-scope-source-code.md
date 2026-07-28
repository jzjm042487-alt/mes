# 迁移范围原始代码清单：排料管理 + 接长派工 + 接长报工

> 本次迁移范围（用户确认）：**排料管理**、**接长派工**、**接长报工** 三块。
> 本文档定位这三块功能在旧代码库（`02-legacy-code/src`）中的**全部原始代码位置**，作为迁移取源依据。

---

## 0. 关键结论（先看这里）

1. **本次迁移目标车间 = 102 车间。** 103 相关代码（`ExtensionPlan103`、`extensiosnPlan103`）不在迁移范围，仅作对照参考。
2. **"接长"= Extension**：把多段管段焊接接长成整根蛇形管。102 主逻辑在 `fgm/.../fgmjk/ExtensionPlan/`（**无 `103` 后缀即 102**）；lj 侧实体/VO 在 `.../back/machineWelding102/`。
3. **接长派工 + 接长报工是同一套接口** `ExtensionPlanService`，不需要分两个模块迁移。派工（下发）方法和报工方法都在同一个接口/实现里。
4. **命名坑（务必注意）**：
   - `ExtensionPlan` 目录 / `ExtensionPlanServiceImpl.java` / `scadaReportWorkToMom` = **102**（我们要的）
   - `ExtensionPlan103` 目录 / `ExtensionPlanServiceImpl103.java` / `scadaReportWorkToMom103` = 103（不迁）
   - lj 侧 102 实体在 `machineWelding102`；`extensiosnPlan103` 是 103 的实体，不要取。
4. **代码存在多份并存副本**：
   - PLGL 排料在 `fgm/2_DGMOMGL`、`lj/1_DGMOMPT`、`lx/` 三处几乎完全相同（实体数 137/146/146）→ **迁移以 `lj` 一份为准**。
   - 接长在 `fgm/1_DGMOMGL/...JKLOG`（iGIX 生产正式版，`com.inspur.gs`）与 `dgzdy`（独立 SpringBoot 移植版，`com.yuejun.springboot`）两套并存。
5. **迁移取源建议**：
   - **业务逻辑 / SQL 真相**：以 `com.inspur.gs` 的 iGIX 正式版为准（当前生产在跑）。
   - **SpringBoot 骨架参考**：`dgzdy` 版已是 SpringBoot + MyBatis 结构，可作为新系统代码结构的直接参考底稿。

---

## 1. 排料管理（PLGL / 物料排料）

外部 Python 排料算法服务 + MES 侧生成排料问题、提交、轮询解析结果。详见 `03-102-plgl-material-nesting.md`。

### 1.1 主实现（iGIX 正式版，取源以此为准）
- BO 模块根：`src/lj/1_DGMOMPT/DGMOMGL/DGMOMGLLJJWLGLPLGL/bo-dgmomglljjwlglplgl-back/.../back/`
- 核心包：
  - `dgmomwlgl/entity`（146 个实体）— 排料领域实体
  - `dgmomwlgl/service` + `service/serviceImpl` — 业务服务（含 God 类 `MaterialMangementServiceImpl`，约 3.8 万行）
  - `dgmomwlgl/vo`（58）、`dgmomwlgl/utils`（22）、`dgmomwlgl/layout`（19，排版/布局）、`dgmomwlgl/conver`（11）、`dgmomwlgl/message`、`dgmomwlgl/inner/component`、`dgmomwlgl/sql`、`dgmomwlgl/dao`
  - `dgmomglljplgl` + `dgmomglljplgl/common` — 下发/回传/结算等（`GetDischargeResult`、`QueryDischargeResult`、`ResendToScada`、`SyncSettlementDetail`、`WithdrawInspection` 等）
  - `momglgzypgdsc` — 工作元排产相关

### 1.2 并存副本（内容基本相同，迁移不重复取）
- `src/fgm/2_DGMOMGL/DGMOMGLLJJWLGLPLGL/...`（137 实体）
- `src/lx/DGMOMGL/DGMOMGLLJJWLGLPLGL/...`（146 实体）

### 1.3 106 车间排料（相关）
- `src/fgm/1_DGMOMGL/DGMOMGLFGMJKLOG/.../back/fgmjk/PLGl106`（12 java，iGIX）
- `src/fgm/6_dgzdy/.../springboot/fgmjk/PLGl106`（12 java，SpringBoot 版）

---

## 2 + 3. 接长派工 + 接长报工（Extension Plan，**102 车间**）

**同一套 `ExtensionPlanService` 接口承载派工与报工全部方法。以下只列 102，`*103` 方法不在迁移范围。**

### 2.1 接口定义（派工/报工方法全清单）
`src/fgm/1_DGMOMGL/DGMOMGLFGMJKLOG/bo-dgmomglfgmjklog-back/.../back/fgmjk/ExtensionPlan/ExtensionPlanService.java`

| 方法 | 分类 | 说明 |
|---|---|---|
| `findExtensionPlanList` | 派工 | 接长计划任务查询（分页） |
| `findExtensionPlanListWXF` | 派工 | 任务查询（接口下发） |
| `xfExtensionPlanListWXF` | 派工 | 接长计划下发（接口下发） |
| `updateMomproductionlines` | 派工 | 产线变更 |
| `findExtensionPlanSchedulingJL` | 派工 | 查询排产记录 |
| `findProductionLineInfoList` | 派工 | 产线下拉信息 |
| `findExtensionPlanDetailList` / `findPfMxListByID` | 派工 | 拼法明细查询 |
| `findZzpInfo` / `findZzpInfoByCode` | 派工/报工 | 按计划或条码查在制品 |
| `extensionPlanReportWork` | 报工 | 接长计划报工 |
| `extensionPlanReportWorkBB` | 报工 | 报工补报 |
| `extensionPlanReportWorkXn` | 报工 | 虚拟报工 |
| `scadaReportWorkToMom` | 报工 | 102 自动组焊线 SCADA 报工 |
| `scadaReportWorkToMom103` | 报工 | 103 自动组焊线 SCADA 报工 |
| `scadaReportWorkToMomCancel` | 报工 | 102 报工撤回 |
| `scadaReportWorkToMomBb` | 报工 | 102 补报转发 |
| `checkScanCodeToLoadMaterial` | 报工前置 | 校验是否需扫码上料 |
| `scanCodeToLoadMaterial` / `qZscanCodeToLoadMaterial` | 报工前置 | 扫码上料 / 强制上料 |
| `getHeadAndTailCode` | 报工前置 | 请求剥标机获取头尾码 |

> **焊缝级追溯落点**：报工载荷 `ScadaReportWorkToMom` 携带 `welding_des`（焊口顺序）→ `WeldingDetails` → `WeldingProcess`（焊接参数），报工即写入焊缝级记录。

### 2.2 主实现（iGIX 正式版，102，取源以此为准）
BO 模块：`src/fgm/1_DGMOMGL/DGMOMGLFGMJKLOG/bo-dgmomglfgmjklog-back/.../back/fgmjk/`
- `ExtensionPlan/`（**102，无后缀**）
  - `ExtensionPlanService.java` 接口
  - `ExtensionPlanServiceImpl.java` 实现（约 5035 行）
  - `ExtensionPlanSql.java` SQL（约 1633 行）
  - `ExtensionPlanInfo.java`、`SavePlJlRequest.java`、`LineManagement.java` DTO/参数
  - `ScadaReportWorkToMom.java`、`WeldingDetails.java`、`WeldingProcess.java` 报工载荷
  - 关联实体：`DgMomgllxwlglljpfbmx`、`DgMomhfmxb`、`DgMomllxhfb`、`DgMomZdhBg`、`DgMomZzmKc`
- `ExtensionPlan103/`（103，**不迁**，仅对照）

### 2.3 派工/在制品实体与 VO（lj 侧 BO，**102 取 `machineWelding102`**）
`src/lj/1_DGMOMPT/DGMOMGL/DGMOMGLLJJSCZXBJH/bo-dgmomglljjsczxbjh-back/.../back/`
- `machineWelding102/`（102 车间接长/机焊实体所在）
  - `entity/`（10 个）：`MachineWelding`、`MachineWeldingDetail`、`Spelling`（拼法）、`CodeMessage`、`ScanCode`、`Flawdetection`（探伤）、`IsElbow`、`Nos`、`Device` 等
  - `service/MachineWeldingService.java` + `service/impl/MachineWeldingServiceImpl.java`
  - `sql/`、`vo/`（2）
- `flawDetectionPlan102/`（102 探伤计划配套：entity 5 / dto / service / impl / sql / vo）
- ~~`extensiosnPlan103/`~~ → **这是 103 的实体，不在迁移范围**

### 2.4 独立 SpringBoot 移植版（102，新系统结构参考底稿）
- `src/fgm/6_dgzdy/dgzdy/.../springboot/fgmjk/ExtensionPlan/`（102）
  - `ExtensionPlanController102.java`、`ExtensionPlanServiceImpl102.java`（约 5171 行）、`ExtensionPlanSql.java`、`Welds.java` 等
- `src/lj/2_dgzdy/spring-boot-mybatis/.../springboot/lj/machineWelding102/`（102 实体/服务/VO，同 2.3 结构）
- `src/lj/2_dgzdy/spring-boot-mybatis/.../springboot/lj/flawDetectionPlan102/`（102 探伤配套）
- （`ExtensionPlan103`、`extensiosnPlan103` 为 103，不迁）

---

## 4. 迁移取源优先级建议

| 目的 | 取哪份 | 路径关键字 |
|---|---|---|
| 排料管理业务/SQL 真相 | iGIX 正式版 | `lj/1_DGMOMPT/.../DGMOMGLLJJWLGLPLGL/.../dgmomwlgl` |
| 接长派工/报工业务/SQL 真相（102） | iGIX 正式版 | `fgm/1_DGMOMGL/.../DGMOMGLFGMJKLOG/.../fgmjk/ExtensionPlan`（无 103 后缀） |
| 接长派工实体/VO 真相（102） | iGIX 正式版 | `lj/1_DGMOMPT/.../DGMOMGLLJJSCZXBJH/.../machineWelding102`（+ `flawDetectionPlan102`） |
| 新系统 SpringBoot 结构参考 | dgzdy 移植版 | `fgm/6_dgzdy/.../ExtensionPlan`、`lj/2_dgzdy/.../machineWelding102` |

> 迁移时忽略：`node_modules/`、`target/`、`*.class`、`-front/metadata` 前端构建产物。
> **不迁范围**：所有 `103` 命名的目录/类/方法（`ExtensionPlan103`、`extensiosnPlan103`、`scadaReportWorkToMom103` 等）。
