# 基础数据域（Master Data）— 表结构设计 V1

> **设计目标**：用 MOM 本体思路重新建模，适用全车间（101/102/103/104/106/201），不绑定任何具体工序。
> **设计原则**：聚合边界清晰 / 版本化 / 来源可追溯 / 通用不冗余。
> **数据库**：PostgreSQL。命名规范：`mes_` 前缀，snake_case。

---

## 一、聚合划分

```
┌─────────────────────────────────────────────────────────────────┐
│                    基础数据域 (Master Data)                       │
│                                                                  │
│  聚合1: 产品结构 (Product Structure)                              │
│    聚合根: mes_product           产品/部件定义                    │
│    实体:   mes_component         零件清单(BOM节点)                │
│    实体:   mes_bom_relation      BOM父子关系                     │
│                                                                  │
│  聚合2: 工艺路线 (Process Route)                                  │
│    聚合根: mes_process_route     工艺路线主表                     │
│    实体:   mes_process_route_step 工序步骤(明细)                  │
│                                                                  │
│  聚合3: 工序定义 (Process Definition) — 独立聚合，被路线引用       │
│    聚合根: mes_process           标准工序定义                     │
│                                                                  │
│  聚合4: 车间/工位 (Workshop & Workstation)                        │
│    聚合根: mes_workshop          车间                            │
│    实体:   mes_workstation       工位/产线                       │
│                                                                  │
└─────────────────────────────────────────────────────────────────┘
```

---

## 二、表结构详细设计

### 聚合1: 产品结构

#### `mes_product` — 产品/部件定义（聚合根）

> 一个"产品"= 一个部件图号（如"蛇形管过热器 SH-001"），是 BOM 树的顶层入口。

| 字段 | 类型 | 必填 | 说明 |
|---|---|---|---|
| id | bigint PK | ✓ | 雪花ID |
| product_code | varchar(64) | ✓ | 产品编码（部件图号，唯一） |
| product_name | varchar(200) | ✓ | 产品名称（部件图号名称） |
| product_type | varchar(32) | | 产品类型（蛇形管/集箱/联箱/省煤器等） |
| plm_guid | varchar(64) | | PLM系统唯一标识（老系统 SSBJGUID） |
| version | varchar(20) | ✓ | 当前生效版本号 |
| status | char(1) | ✓ | 0草稿 1生效 2作废 |
| source_system | varchar(32) | | 数据来源（PLM/CAPP/MANUAL） |
| remark | varchar(500) | | 备注 |
| tenant_id | varchar(20) | | 租户ID |
| create_by / create_time / update_by / update_time | — | | 审计字段 |

**唯一约束**：`(product_code, version, tenant_id)`

---

#### `mes_component` — 零件清单（BOM 节点实体）

> 描述一个具体零件的工程属性。一个零件可能出现在多个产品的 BOM 中。

| 字段 | 类型 | 必填 | 说明 |
|---|---|---|---|
| id | bigint PK | ✓ | 雪花ID |
| component_code | varchar(64) | ✓ | 零件编码/图号 |
| component_name | varchar(200) | ✓ | 零件名称 |
| category | varchar(32) | | 零件类别（管段/弯头/三通/法兰/封头…） |
| material | varchar(100) | | 材质（如 12Cr1MoVG, SA-213 T91） |
| specification | varchar(100) | | 规格描述（Φ51×5.5） |
| outer_diameter | numeric(10,2) | | 外径(mm) |
| wall_thickness | numeric(8,2) | | 壁厚(mm) |
| length | numeric(10,2) | | 长度(mm) |
| weight | numeric(10,3) | | 单件重量(kg) |
| unit | varchar(10) | | 单位（件/根/组） |
| plm_guid | varchar(64) | | PLM唯一标识 |
| plm_name | varchar(200) | | PLM原始名称 |
| source_system | varchar(32) | | 数据来源 |
| status | char(1) | ✓ | 0正常 1停用 |
| remark | varchar(500) | | |
| tenant_id | varchar(20) | | 租户ID |
| create_by / create_time / update_by / update_time | — | | |

**唯一约束**：`(component_code, tenant_id)`

---

#### `mes_bom_relation` — BOM 父子关系

> 表达零件之间的装配层级。一行 = "父零件X 包含 子零件Y × N个"。

| 字段 | 类型 | 必填 | 说明 |
|---|---|---|---|
| id | bigint PK | ✓ | |
| product_id | bigint | ✓ | 所属产品ID（mes_product.id） |
| parent_component_id | bigint | | 父零件ID（顶层为null） |
| child_component_id | bigint | ✓ | 子零件ID |
| qty | integer | ✓ | 数量 |
| seq_no | integer | | 排列序号 |
| level_code | varchar(50) | | 层级路径（如 1.2.3） |
| version | varchar(20) | ✓ | BOM版本（与 product.version 一致） |
| is_deleted | char(1) | | 0正常 1删除 |
| tenant_id | varchar(20) | | |

**索引**：`(product_id, version)` / `(parent_component_id)` / `(child_component_id)`

---

### 聚合2: 工艺路线

#### `mes_process_route` — 工艺路线（聚合根）

> 一个零件/部件的一套完整工艺流程。支持版本化（同一零件可有多个版本路线，只有一个生效）。

| 字段 | 类型 | 必填 | 说明 |
|---|---|---|---|
| id | bigint PK | ✓ | |
| route_code | varchar(64) | ✓ | 工艺路线编码 |
| route_name | varchar(200) | | 工艺路线名称 |
| product_id | bigint | | 关联产品ID（部件级路线） |
| component_id | bigint | | 关联零件ID（零件级路线） |
| version | varchar(20) | ✓ | 版本号 |
| status | char(1) | ✓ | 0草稿 1生效 2作废 |
| step_count | integer | | 工序数量 |
| source_system | varchar(32) | | 来源（CAPP/MANUAL） |
| effective_date | date | | 生效日期 |
| obsolete_date | date | | 作废日期 |
| remark | varchar(500) | | |
| tenant_id | varchar(20) | | |
| create_by / create_time / update_by / update_time | — | | |

**唯一约束**：`(route_code, version, tenant_id)`
**业务规则**：同一 component_id 只能有一条 status=1（生效）的路线。

---

#### `mes_process_route_step` — 工序步骤（路线明细）

> 工艺路线中的每一道工序。是派工单展开的基础。

| 字段 | 类型 | 必填 | 说明 |
|---|---|---|---|
| id | bigint PK | ✓ | |
| route_id | bigint | ✓ | 所属路线ID（mes_process_route.id） |
| process_id | bigint | ✓ | 引用标准工序ID（mes_process.id） |
| seq_no | integer | ✓ | 工序顺序号 |
| workshop_id | bigint | | 执行车间ID |
| workstation_id | bigint | | 执行工位/产线ID |
| setup_time | numeric(8,2) | | 准备工时(分钟) |
| unit_time | numeric(8,2) | | 单件工时(分钟) |
| control_point | char(1) | | 质检点类型（H停检/W巡检/空=无） |
| is_key_process | char(1) | | 关键工序（0否/1是） |
| is_outsource | char(1) | | 外协（0否/1是） |
| overlap_qty | integer | | 搭接数量（流水搭接） |
| remark | varchar(500) | | |
| tenant_id | varchar(20) | | |

**索引**：`(route_id, seq_no)`

---

### 聚合3: 工序定义

#### `mes_process` — 标准工序（聚合根）

> 全厂统一的工序字典。工艺路线步骤引用此表。

| 字段 | 类型 | 必填 | 说明 |
|---|---|---|---|
| id | bigint PK | ✓ | |
| process_code | varchar(64) | ✓ | 工序编码（全局唯一） |
| process_name | varchar(100) | ✓ | 工序名称（如：机焊/手氩焊/弯管/装配/热处理/水压试验） |
| process_category | varchar(32) | | 工序大类（焊接/成型/装配/热处理/试验/检验/表面处理） |
| default_workshop_id | bigint | | 默认执行车间 |
| control_point_type | char(1) | | 默认质检点（H/W/空） |
| is_report_barcode | char(1) | | 是否条码报工（0否/1是） |
| is_scada_dispatch | char(1) | | 是否SCADA派工（0否/1是） |
| status | char(1) | ✓ | 0正常 1停用 |
| sort_order | integer | | 排序 |
| remark | varchar(500) | | |
| tenant_id | varchar(20) | | |

**唯一约束**：`(process_code, tenant_id)`

---

### 聚合4: 车间/工位

#### `mes_workshop` — 车间（聚合根）

| 字段 | 类型 | 必填 | 说明 |
|---|---|---|---|
| id | bigint PK | ✓ | |
| workshop_code | varchar(32) | ✓ | 车间编码（101/102/103/104/106/201） |
| workshop_name | varchar(100) | ✓ | 车间名称 |
| workshop_type | varchar(32) | | 类型（生产/辅助/仓储） |
| status | char(1) | ✓ | 0正常 1停用 |
| sort_order | integer | | |
| remark | varchar(500) | | |
| tenant_id | varchar(20) | | |

**唯一约束**：`(workshop_code, tenant_id)`

---

#### `mes_workstation` — 工位/产线

| 字段 | 类型 | 必填 | 说明 |
|---|---|---|---|
| id | bigint PK | ✓ | |
| workshop_id | bigint | ✓ | 所属车间ID |
| station_code | varchar(64) | ✓ | 工位编码 |
| station_name | varchar(100) | ✓ | 工位名称 |
| station_type | varchar(32) | | 类型（设备/手工/混合） |
| capacity | integer | | 日产能（件/天） |
| status | char(1) | ✓ | 0正常 1停用 |
| remark | varchar(500) | | |
| tenant_id | varchar(20) | | |

**唯一约束**：`(station_code, tenant_id)`

---

## 三、聚合间关系 ER

```
mes_product (产品/部件)
    │
    │ 1:N (一个产品有多个BOM节点)
    ▼
mes_bom_relation (BOM父子关系)
    │
    │ N:1 parent_component_id / child_component_id
    ▼
mes_component (零件清单) ◄────────────────────────┐
    │                                              │
    │ 1:N (一个零件可有多条路线，仅一条生效)        │
    ▼                                              │
mes_process_route (工艺路线)                        │
    │                                              │
    │ 1:N (路线下有多个工序步骤)                    │
    ▼                                              │
mes_process_route_step (工序步骤)                   │
    │                                              │
    │ N:1 引用                                     │
    ▼                                              │
mes_process (标准工序) ←── 全厂统一字典             │
                                                   │
mes_workshop (车间) ──1:N──► mes_workstation (工位) │
    │                                              │
    └──── 被 route_step / process 引用 ────────────┘
```

---

## 四、与老系统映射对照

| 新表 | 老表 | 差异说明 |
|---|---|---|
| `mes_product` | `DGMOMPTDGMOMGLCLFSCGL`(部件订单)的部件维度 | 老系统无独立"产品"表，产品定义混在订单里；新系统独立建模 |
| `mes_component` | `DGMOMPTDGFGMCOMPONENT` | 老表按 SSBJGUID 分组，无全局唯一零件概念；新系统 component_code 全局唯一 |
| `mes_bom_relation` | `DGMOMPTDGFGMBOM` (471万) | 老表用 MOMCOMPONENTGID+MOMLEVELCODE 表达层级；新系统显式 parent/child + 版本 |
| `mes_process_route` | `DGMOMPTDGFGMPROCESSROUTE` (465万) | 老表无版本、无状态；新系统加 version + status + effective_date |
| `mes_process_route_step` | `DGMOMPTDGFGMPROCESSROUTEMX` (732万) | 老表 = 路线展开的每道工序，字段基本对应；新系统增加标准工序引用 |
| `mes_process` | `DGMOMPTDGYJYSTANDARDPROCESS` + 散落硬编码 | 老系统工序编码散落在各处；新系统统一为字典表 |
| `mes_workshop` | `DGMOMPTGCJMSYMGCGL`(工厂管理) | 老系统用 MOMFACTORYSHORTNAME(101~201)；新系统标准化 |
| `mes_workstation` | 无（老系统无工位概念，设备散落在SCADA） | 新增 |

---

## 五、设计决策说明

### 为什么 product 和 component 分开？
- **product** = 部件/成品级定义（BOM树的根），是"要生产什么"
- **component** = 零件级定义（BOM树的节点），是"由什么组成"
- 一个 component 可以被多个 product 引用（通用零件复用）

### 为什么 BOM 单独一张关系表？
- 老系统 BOM 和 Component 混在一起（BOM表存了零件属性+层级），导致 471 万行巨表
- 新系统：Component 只存工程属性（无层级），BOM 只存父子关系 → 职责分离，查询高效

### 为什么工序是独立聚合？
- 工序是全厂共享的"字典"，不从属于任何路线
- 路线步骤"引用"工序，不"拥有"工序
- 新增工序（如新增一种焊接方法）不需要改任何路线表

### 版本化策略
- **product + bom_relation**：通过 version 字段控制，同一 product 可有多版本 BOM
- **process_route**：独立版本 + 生效状态，同一零件同时只有一条生效路线
- 未来 ECN（工艺变更单）挂在 process_route 的版本变更上

---

## 六、待你确认的问题

1. **product 和 component 的粒度** — 老系统按 SSBJGUID（部件GUID）组织所有零件，新系统我拆成了 product(部件) + component(零件)，你认同这个拆法吗？
2. **工序定义的粒度** — 你们全厂大概有多少种标准工序？是几十种还是几百种？
3. **车间/工位** — 老系统没有工位概念，你是否需要工位级管理？还是车间级足够？
4. **BOM 版本** — 你们 BOM 是否有版本需求？还是 PLM 推送就直接覆盖？
5. **是否需要"标准物料"表**（原材料定义：管材规格/材质/供应商）？还是放到后续的物料管理增强域里？
