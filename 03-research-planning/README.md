# 03 - 调研记录与规划

存放重构前的调研记录、行业最佳实践研究、既有处理逻辑沉淀、方案推演与关键决策。

## 内容规划

- `best-practices/` — 行业最佳实践调研（MES 架构、生产追溯、物料管理等）
- `legacy-logic/` — 团队既有处理逻辑沉淀（从 sql-agent 已有方案迁移整理）
  - 小管物料追溯系统方案
  - 焊材业务方案
  - 集控系统物料消耗自动回写方案
  - MOM-SAP 集成方案
- `decisions/` — 技术选型与架构决策记录（ADR：技术栈、目标数据库等）
- `migration-strategy.md` — 数据迁移策略调研
- `research-log.md` — 调研过程流水记录

## 说明

本目录是重构的"思考区"。已在 `sql-agent/oracle_dgmompt/` 中沉淀的方案文档，
可作为 `legacy-logic/` 的核心输入，重构方案在此收敛后再落到 `04-project-docs/`。
