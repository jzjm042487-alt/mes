# 04 - 本项目文档

存放重构后新 MES 系统的正式项目文档。

## 内容规划

- `architecture.md` — 系统架构设计
- `data-model.md` — 新系统数据模型（语义化建模，替代老库拼接式命名）
- `migration-plan.md` — 数据迁移方案（老库 → 新库映射与迁移步骤）
- `api-design.md` — 接口设计
- `modules/` — 各业务模块设计文档
- `progress.md` — 项目进度记录

## 说明

本目录是重构的"输出区"，承载最终确定的正式方案与设计。
调研阶段（`03-research-planning/`）收敛后的结论沉淀于此。

技术栈与目标数据库确定后，新系统代码目录（如 `src/`、`backend/`、`frontend/`）
按最终选型另行创建。
