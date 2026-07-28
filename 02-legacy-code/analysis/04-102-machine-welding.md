# 102 车间 · 机器焊（machineWelding102）业务分析

> 模块：`DGMOMGLLJJSCZXBJH`（生产执行班计划）下 `machineWelding102`
> 结构：规范分层 entity / service / impl / sql / vo（作者 LJ，2024）
> 核心：`MachineWeldingServiceImpl`（866行）+ `MachineWeldingSql`（38KB，SQL集中管理）
> 分析日期：2026-07-20

## 一、业务本质

机器焊 102 = **机焊工段的生产执行**：把排料产生的"拼法(Spelling)"按计划派工到焊接设备/工作中心，
工人焊接后**扫码报工**，绑定管圈的物理头码/尾码，形成可追溯的机焊记录。

数据链：**排料(PLGL) → 拼法Spelling → 机焊计划 → 派工 → 扫码报工(头码/尾码) → 完成量**

## 二、★ 重大发现：蛇形管全流程工序状态编码

`getMessageByCode` 中 `FORM` 字段的取值，揭示了蛇形管从投料到成品的**完整工序链**：

| FORM 编码 | 工序阶段 | 产物形态 |
|---|---|---|
| 6 | 备料 | 备料管排 |
| 0 | 机焊 | 机焊后管圈 |
| 1 | 弯管 | 弯管后管圈 |
| 7 | （共用） | 共用段管圈 |
| 2 | 装配 | 装配管屏 |
| 3 | 热处理 | 热处理管屏 |
| 4 | 水压试验 | 水压管屏 |
| 5 | 油包 | 油包管屏 |

**推断的主生产流程**：
```
备料管排(6) → 机焊管圈(0) → 弯管管圈(1) → 装配管屏(2) → 热处理管屏(3) → 水压管屏(4) → 油包管屏(5)
                                              ↑ 共用段管圈(7) 参与装配
```
> 注意：形态从"管圈/管段"(单根) 演进到"管屏"(多根组装成的蛇形排)。这与蛇形管产品定义吻合。
> 此编码表是理解整个 MES 的钥匙，需与用户确认准确工序顺序。

## 三、接口清单（REST）

| 接口 | 作用 |
|---|---|
| `getMachineWeldingHomePageData` / `HomeDetailData` | 机焊计划首页/明细 |
| `getMachineWeldingSpellingData` | 查拼法数据 |
| `getMachineWeldingDeviceData/{type}` | 设备查询 |
| `getMachineWeldingWorkCenterData` | 工作中心下拉 |
| `saveData`（synchronized） | 保存机焊计划/派工 |
| `getMessageByCode/{code}` | 转码（据码查图号/形式/头尾码） |
| `saveByCode` | 转码保存（写入头码 HEADCODE / 尾码 TAILCODE） |
| `saveByRepairCode` | 返修贴码保存（尾码追加历史链 beforeCode） |
| `queryIdentifyByCode/{code}` | 扫码识物 |
| `queryIdentifyByCode103/{code}` | 扫码识物103（带探伤+通球状态） |

## 四、核心数据对象

### Spelling（拼法）—— 排料结果在车间的落地形态
- 段号NO / 连续管段NOS / 材质 / 规格 / 长度
- **左焊口 MOMLEFTWELD / 右焊口 MOMRIGHTWELD**（焊缝位置）
- 左倒角 / 右倒角、弯头数量 MOMBENDNUMBER、是否弯管 ISELBOW
- 拼法形式 SPELLINGFORM、拼法明细(正/反) SPELLINGDETAIL/SPELLINGFORMR
- 落料单号 BLANKNO、是否共用料 ISSHARE、代用情况 SUBSTITUTE
- 设计/库存/已派工/剩余可派工 数量

### MachineWelding（机焊计划主表）
- 拼法id PFID、计划时间、工作中心、工号、零件/部件图号、元件图号 TUBECOILNO
- 需求量/计划量/派发量 HASDISPQTY/完成量 COMPLETEQTY、机焊类型、下发状态 MOMXFSTATUS

### ScanCode（扫码报工记录）—— 追溯落点
- **头码 MOMTUBECOILTAILCODE / 尾码 MOMTUBECOILTOPCODE**
- 工号、部件图号、零件图号、no号、连续段号
- **机焊时间、机焊报工人**（谁、何时焊的）
- 焊接方式 MOMISFULLTURN(是否满圈)、弯管人、弯管时间、使用状态

### 扫码识物103 关联
- 带出 `Flawdetection`（探伤记录列表）+ `MOMPASSBALLSTATUS`（通球合格/不合格）
- 说明**扫一个管圈码，能查到它的探伤、通球全部质量状态** —— 追溯闭环

## 五、技术债（与排料模块一致）

1. 手写 JDBC + 手动事务（`getConnection`/`setAutoCommit(false)`/`dataRollback`）
2. SQL 集中在 `MachineWeldingSql`（枚举式，38KB）—— 比上帝类稍好，但仍是硬编码 SQL
3. 工序形态(FORM)、状态用魔法数字 0-7，散落代码，无枚举/字典表
4. 异常处理靠 try-catch + JSONObject 手工塞 status，无统一异常体系

## 六、重构启示

1. **工序状态(FORM 0-7)应建为标准工序字典/状态机**，是全局主数据，不能散落。
2. **扫码报工是追溯的数据入口**：头码/尾码 = 管圈物理标识，绑定 人/时间/设备/参数。
   新系统应把"物理编码 ↔ 工序记录 ↔ 焊缝"建成清晰的追溯聚合。
3. **拼法(Spelling) 是排料与焊接的衔接对象**，含焊口/倒角信息，是焊缝追溯的上游来源。
4. 返修贴码的"尾码历史链(beforeCode 逗号拼接)"——新系统应建规范的编码变更历史表。

## 七、待与用户确认

- FORM 0-7 工序编码是否就是标准工序顺序？各工序在 102/103/106 哪个车间？
- 头码/尾码的编码规则（管圈物理二维码/条码含义）
- 机焊与"焊缝级追溯"的关系：机焊报工是否记录到单条焊缝，还是管圈级？
- Spelling 的 SPELLINGDETAIL（拼法明细）数据结构
