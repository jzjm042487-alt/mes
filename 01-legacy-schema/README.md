# 01 - 老库数据结构

存放蛇形管 MES 老系统（Oracle `DGMOMPT` 前缀库）的数据结构文档。

## 内容规划

- `schema-full.md` — 全量表结构（556 表，可从 `sql-agent/oracle_dgmompt/schema.md` 同步）
- `schema-core.md` — 核心业务表精简结构
- `table-relations.md` — 表间关系与 JOIN 规则（如 `SCGL.SSBJID = COMPONENT.SSBJGUID`）
- `naming-glossary.md` — 老库命名对照表（表名/字段名 → 业务语义）
- 按业务域拆分的结构文档（生产管理、物料、焊接、质检、仓储等）

## 来源

- 网络可达时：运行 `sql-agent/oracle_dgmompt/connect_oracle.py` 重新导出
- 网络不可达时：基于 `sql-agent` 已导出的 `schema.md` / `schema_common.md` 整理

## 说明

老库表名为拼接式（如 `DGMOMPTDGMOMGLCLFSCGL`），字段为 `MOMJOBNUMBER`、`SSBJID` 等，
可读性差。整理时重点补充**业务语义映射**，为重构阶段的语义化建模做准备。
