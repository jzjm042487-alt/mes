# 代码总地图（前后端）— D:\BaiduNetdiskDownload\2026-06-29

> 本文档记录网盘 `2026-06-29` 中**全部前后端代码**的组织结构，作为"每个模块从哪读"的总索引。
> 提取产物位置：后端 `02-legacy-code/src/`，前端 `02-legacy-code/src-frontend/`（仅源码，已排除 node_modules/dist/构建产物）。

## 一、来源结构（网盘原始）

```
2026-06-29/
├── 后端代码集合/
│   ├── fgm/   1_DGMOMGL.7z 2_DGMOMGL.7z 3_DGMOMGL.7z 4_DGMOMGL.7z 5_dsrw.7z 6.dgzdy.7z
│   ├── gzy/   （空，待放入 gzy 包）
│   ├── lj/    1_DGMOMPT.rar 2_dgzdy.rar
│   ├── lx/    1-DGMOMGL.zip
│   └── sym/   momigix.zip
└── 前端代码集合/
    ├── clf/   102_Discharge_J.zip  APP.zip  Discharge.zip  web.zip
    ├── hqy/   DGMOMPT.zip  自定义代码.zip
    ├── lxd/   MOM.zip
    └── yjy/   vue2Js-Web-DG.zip  vue3Ts-App-DG.zip
```

> 命名按**开发人员**分（clf/hqy/lxd/yjy/fgm/gzy/lj/lx/sym），非按业务分。

## 二、后端（已解压到 `src/`）

| 目录 | 平台/类型 | 说明 |
|---|---|---|
| `fgm/1~4_DGMOMGL` | Inspur iGIX BO（`com.inspur.gs`） | iGIX 正式版业务，含接长 `fgmjk/ExtensionPlan`、接口日志 JKLOG |
| `fgm/5_dsrw` | SpringBoot（`com.yuejun.plm`） | 定时任务/数据同步；含 `plm/gzy`（焊接/热处理/WPS 主数据 Sync） |
| `fgm/6_dgzdy` | SpringBoot（`com.yuejun.springboot`） | 自定义代码，接长 102/103 的 SpringBoot 移植版 |
| `lj/1_DGMOMPT` | iGIX BO | 排料 PLGL、机焊 machineWelding102、探伤 flawDetectionPlan102、质检 gzyzj 等 |
| `lj/2_dgzdy` | SpringBoot+MyBatis | lj 侧自定义 SpringBoot 版 |
| `lx/DGMOMGL` | iGIX BO | 排料 PLGL 副本（与 lj 基本一致） |
| `sym/momigixcodecopy-master` | iGIX | 蛇形管本体、弯管执行 bendExecution 等 |
| `gzy/` | iGIX BO（`com.inspur.gs`） | **已归档**（java.zip，723 java）。含 7 个 BO：`dgmomglclfscgl`(scgl 生产管理)、`dgmomglljdd`/`dgmomglljfpdd`(接长订单/接长分派订单)、`assemblyplan`(装配计划)、`outsourcing`(外委)、`qcperform`/`qcformtemplate`(质检执行/模板) |

## 三、前端（已解压到 `src-frontend/`）

| 包 | 框架 | 规模 | 说明 |
|---|---|---|---|
| `clf/web` | Vue2 | 152 vue | **主前端**，`src/views` 按车间号分：101/101jj/102/103/104/106/201/General |
| `clf/Discharge` | Vue2 | 12 vue | 排料专用前端（tubei 管坯、home） |
| `clf/102_Discharge_J` | Vue2 | 10 vue | 102 排料前端 |
| `clf/APP` | Vue | 151 vue | 移动/APP 端 |
| `hqy/DGMOMPT` | iGIX 前端 | 4402 文件 | iGIX 低代码前端元数据（json/js/ts 为主） |
| `lxd/MOM` | Vue | 334 vue | MOM 前端 |
| `yjy/vue2Js-Web-DG` | Vue2 JS | 88 vue | Web 端 |
| `yjy/vue3Ts-App-DG` | Vue3 TS | 24 vue | APP 端（Vue3+TS，最新技术栈参考） |

### clf/web 车间页面分布（`src/views/<车间>`）

- **102（本次迁移车间）**：`AttachmentWeld`(附件焊)、`Componentbalance`(构件平衡)、`delegationandissuance102`(委托下发)、`GQTS102`、`Pipecirclerepair`(管圈修复)、`PipeWeldingRecord`(管子焊接记录)、`wlglcly102`(物料领用)
- 101 / 101jj / 103 / 104 / 201：各车间派工(Task_assignment)/报工(Task_report)/委托下发/探伤委托等
- 106：`dischargeNew`(新排料)、CNC 下料、备料计划等
- **General（通用）**：`Automatic_welding_plan`(自动焊计划)、`ComponentPlan`(构件计划)、`Executesectionplan`(执行分段计划)、`Screen_splicing_format`(拼版格式)、SOP、质检模板等

## 四、待办 / 待确认

- [x] 后端 `gzy/` 已归档到 `src/gzy/`（723 java，7 个 BO 模块）
- [ ] scgl 首迁模块 = `gzy/dgmomglclfscgl`（53 java），待深入分析
- [ ] `hqy/DGMOMPT` 含大量 iGIX 元数据，若需读页面逻辑再定向提取

## 五、gzy 包模块清单（`src/gzy/.../dgmomgl/<模块>`）

| BO 模块 | java 数 | 说明 |
|---|---|---|
| `outsourcing` | 153 | 外委/外协管理 |
| `assemblyplan` | 137 | 装配计划 |
| `qcperform` | 135 | 质检执行 |
| `qcformtemplate` | 125 | 质检表单模板 |
| `dgmomglljfpdd` | 103 | 接长分派订单 |
| `dgmomglclfscgl` | 53 | **scgl 生产管理（首个迁移目标）** |
| `dgmomglljdd` | 17 | 接长订单 |
