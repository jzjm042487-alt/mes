# 老系统后端模块全景（四子系统全扫）

> 扫描日期：2026-07-20
> 范围：已解压源码 `02-legacy-code/src/` 下 sym / fgm / lj / lx 四个子系统
> 说明：BO 模块名为浪潮平台编码（拼音缩写），功能子包名多为英文（代码作者自己写的），
>       英文包名可信度高，拼音 BO 名仅供定位。**业务流程以用户讲解为准**。

## 子系统与压缩包对应

| 子系统 | 来源包 | java数 | 备注 |
|---|---|---|---|
| sym | momigix.zip | 1116 | 最干净，蛇形管主体，BO 命名清晰 |
| fgm | 1/2/3/5/6 .7z | ~1699 | 含 SCADA↔MOM 接口、物料管理、工艺路线 |
| lj | 1_DGMOMPT/2_dgzdy .rar | ~1830 | 生产执行计划最全（LJJSCZXBJH 巨大） |
| lx | 1-DGMOMGL.zip | 760 | 工序卡、WPS、人员分组、合同 |
| gzy | (空) | 0 | 无内容 |

---

## sym 子系统（蛇形管主体）

核心 BO 模块（按规模）：

- **DGMOMGLHQYWGZX**（最大，焊接/在制核心）功能包：
  - `pipelinesectioninformation_mfrm`(管段信息,106) `toolsAndFixtures`(工装夹具,35) `wj`(33)
  - `partsOutbound`(部件出库,32) `assemblyProcess`(组对焊接,25) `logisticsManagement`(物流,21)
  - `discharge`(下料,20) `machiningTask`(加工任务,18) `wallThicknessDetection`(壁厚检测,14)
  - `qualityNavigation`(质量导航,13) `commonInterface`(9) `bakingPlan`(烘焙,8) `dryingMachineManagement`(烘干机,8)
  - `codeFormation`(编码生成,6) `weldingMaterialUnlockingLock`(焊材解锁锁定,6) `taskCancel`(任务取消,6)
  - `attachmentWeld`(附件焊,5) `weldingMaterialCraft`(焊材工艺,4) `inventoryTask`(4) `teamAndGroup`(4)
- **DGMOMGLHQYSCZXBZBG**（班组报工）：`zj`(质检,21) `hqyreportwindow_frm`(14) `digitalTwin`(8) `reportingequipmentnew`(4) `warehouseManagement`(4)
- **DGMOMGLFGMLJEJKLJCRK**（零件二级库进出库）：`ljlyvo`(领料,8) `ljckwh_frm`/`ljrkwh_frm`(出入库维护) 等
- DGMOMGLHQYHJGL（焊接管理）：`dgmomglsymhjgl_frm`(14)
- DGMOMGLHQYHBJH（烘焙计划）：`bakingplanwh_frm`(12) `utils`(13)
- DGMOMGLHQYWGJTWH（外购件/网工套?待确认）、DGMOMGLHQYXTSJGCJM（系统数据-工厂车间）
- DGMOMGLSYMQTSLCRK（其他收料出入库）、DGMOMGLHQYPD（盘点）
- DGMOMGLHQYSYMBZGL（班组管理）、DGMOMGLSYMXTSJSBGL（设备管理）
- MigrationTaskSym（迁移任务）

## fgm 子系统（关键：SCADA 集成 + 物料）

- **dgmomglfgmscadatomom-back**（★ SCADA→MOM 接口）：`fgmjk`(接口,38)
- **dgmomglfgmjklog-back**（接口日志）：`fgmjk`(309) —— 接口调用量很大
- **dgmomglljjwlglplgl-back**（物料管理配料）：`dgmomwlgl`(物料管理,259)
- dgmomgllxgykbd-back（工艺卡编辑）：`WeldingProcedureSpecification`(WPS,7) `QualityCertificate`(质保书,5) `InspectionDocument`(5) `ManHourManagement`(工时,12) `MaterialType`/`PartType`
- dgmomglfgmjcsjbom（BOM）、dgmomglfgmjcsjgylx（工艺路线）：`dgmompipeprocesscardz_frm`(管子工艺卡)
- dgmomgllxryfzhx-back（人员分组划线）：`dgmomryfzxx`(27)
- dgmomglfgmhfhcxxhcxh-back：`dgmomfgmweldmain`(焊接主表,4)
- dgmomglyjyjcsj*（压元/基础数据：标准工序、零件类别、更改因素）

## lj 子系统（生产执行计划最全）

- **DGMOMGLLJJSCZXBJH**（生产执行班计划，巨大，60+功能包）：
  - `dgmomglljzdhzy`(40) `dgmomglljjczx`(29) `dgmomglljbjh`(27) `dgmomglljblgd`(24)
  - `thirdPartyApi`(第三方接口,18) `dgmomglljckglslcrk`(出入库,18) `machineWelding102`(机器焊102,15)
  - `rollweldingplan106`(排焊计划106,15) `extensiosnPlan103`(延伸计划103,13) `manualElbow`(手工弯头,12)
  - `delegationIssuance`(委托下发,11) `flawDetectionPlan102`(探伤计划102,10)
  - `materialpreparationplan106`(备料计划106,9) `problemLedger`(问题台账,9) `packing`(包装,8)
  - `assemblyPlan106`/`assemblyReport106`(组对计划/报工106,8) `chamferPlan103`(倒角计划103,8)
  - `piggingData`(通球数据,8) `turnOverOutboundTask`(周转出库,9) `ShotBlasting103`(抛丸103,7)
  - `spectrumInspect`(光谱检验,5) `shiftHandoverRecord`(交接班,6) `SyncWeldingMaterials`(焊材同步,3)
  - `numericalControlReport106`(数控报工106) `weeklyPlanPreparation106`(周计划106) ...
  - **注意 102/103/106 后缀** —— 应是不同车间/工厂代号（前面质检代码里出现过 FACTORY_SHORT_NAME="103"）
- DGMOMGLLJJZDHZYXQ（自动化作业需求）：`dgmomglljzdhzy`(60)
- DGMOMGLLJJHGLWGJH（弯管计划）：`dgmomglljwgjh`(22) `manualElbow`(12)
- DGMOMGLLJJHGLKZJJH（控制加计划?）、DGMOMGLLJJHGLBLJH（下料计划?）
- dgmomglljjdj-back/front（党建? 含 flawDetectionSketch 探伤草图,processInspection 工序检验）
- DGMOMGLLJJCKGLHCRJK / WLXX / JCZL（仓库管理、物料信息）
- DGMOMGLLJJJCSJWLMX（基础数据物料明细）、DGMOMGLLJJZLGLBZGXMB（标准工序模板）

## lx 子系统

- **DGMOMGLLXGYKBD**（工艺卡编辑，核心）：
  - `contract`(合同,253!) `WeldingProcedureSpecification`(WPS,9) `QualityCertificate`(质保,5)
  - `ManHourManagement`(工时,12) `InspectionDocument`(检验文件,5) `ProcessingPeriod`(加工周期,8)
  - `MaterialType`/`PartType`/`PartChangeInfo`/`FileMaintenance`/`DigitalTwin`
- DGMOMGLLXCJBL（抽检比例）：`dgmomcjbl`(21) —— 前面质检抽检逻辑查的就是这个表
- DGMOMGLLXRYFZHX（人员分组划线）：`dgmomryfzxx`(27)
- DGMOMGLLXWMSJK（外贸数据库?/物料数据库）：`dgmomwmsjk`(22)
- DGMOMGLLXHFRW（回访任务?）

---

## 关键观察（供讨论，非定论）

1. **SCADA 集成在 fgm 子系统**：`dgmomglfgmscadatomom`（SCADA→MOM）+ `fgmjklog`（接口日志309类），
   说明 MES↔SCADA 是双向且高频的独立子系统。
2. **工厂/车间代号 102/103/106**：lj 里大量 `xxx102/103/106` 包，是不同车间的工艺（机器焊/延伸/排焊/抛丸/倒角各车间独立）。
3. **WPS 在多处**：fgm 和 lx 的 `WeldingProcedureSpecification`，sym 的 `weldingMaterialCraft`。
4. **焊缝级数据确认存在**：sym `assemblyProcess`(组对焊接) 的 `SaveWeldingRecordsDto` 含
   WPS号/焊道/实际电流电压/预热层间温度/表面质量 —— 焊缝级追溯老系统已实现（纠正此前误判）。
5. **物料管理规模最大**：fgm/lj/lx 都有 `dgmomwlgl`(259~296)，物料是贯穿全局的主数据。

## 待用户讲解确认的核心问题

- 真实的蛇形管生产主流程与工序顺序（车间 102/103/106 各承担什么）
- 试点"焊接"在整条流程中的位置与上下游
- 上述模块中哪些是本次重构范围
