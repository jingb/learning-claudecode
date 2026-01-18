# Claude Code 关键概念地图

> 记录于 2026-01-18
> 目标：用"关键概念 → Pattern → 最小实验 → Eval"驱动学习，系统化掌握 Claude Code 的核心能力。

## 学习顺序总览（建议）

```
【A. 核心架构面】（理解 Claude Code 是什么）
  1) Claude Code 定位与边界（vs ChatGPT vs Cursor）
  2) 交互模式（CLI vs IDE 集成）
  3) 模型能力边界（能做什么/不能做什么）

【B. 工具与交互面】（让 AI "能操作你的代码"）
  4) 内置工具系统（Read/Edit/Write/Bash/Grep/Glob）
  5) Tool Calling 机制（AI 如何调用工具）
  6) 文件上下文管理（给 AI 提供正确的上下文）

【C. 扩展能力面】（让系统 "能做更多事"）
  7) Skills（可复用的能力封装）⭐ 重点
  8) MCP（Model Context Protocol，外部能力扩展）⭐ 重点
  9) Hooks（事件钩子系统）

【D. 最佳实践面】（让工作 "高效可复用"）
  10) Prompt Engineering（如何给 Claude Code 下达指令）
  11) 复杂任务拆解（将大任务分解为可执行步骤）
  12) 常见模式与反模式（避坑指南）
```

## 关键概念清单（最小可用版）

| 概念 | 解决什么问题 | 你要记住的一句话 |
|------|--------------|------------------|
| Claude Code | AI 辅助编程的 CLI 工具 | Claude Code 是"能直接操作你代码库的 AI 助手"，不是聊天机器人 |
| Tool Calling | 让 AI 能执行具体操作 | Tool Calling 是"AI 说要做什么，系统去执行"的桥梁 |
| Skills | 重复性任务的自动化 | Skills 是"可复用的能力封装"，类似于函数/微服务 |
| MCP | 标准化外部能力接入 | MCP 是"AI 与外部系统的通用 API 协议" |
| Hooks | 在特定时机触发自定义逻辑 | Hooks 是"事件监听器"，让你在关键时刻插入自定义行为 |
| Prompt Engineering | 如何正确下达指令 | Prompt 是"任务定义接口"，清晰度决定 AI 的表现 |

## 状态追踪（Phase 1-3）

> 状态说明：✅ 已掌握 | 🔄 进行中 | ⏳ 待学习

### Phase 1: 基础功能快速熟悉

| 主题 | 状态 | 对应沉淀 |
|------|------|----------|
| Claude Code 定位与边界 | ⏳ | `knowledge-base/patterns/claude-code-positioning.md` |
| 内置工具系统 | ⏳ | `knowledge-base/patterns/builtin-tools.md` |
| Tool Calling 机制 | ⏳ | `knowledge-base/patterns/tool-calling.md` |
| 基础工作流 | ⏳ | `knowledge-base/patterns/basic-workflows.md` |

### Phase 2: 核心功能深入学习

| 主题 | 状态 | 对应沉淀 |
|------|------|----------|
| Skills | ⏳ | `knowledge-base/patterns/skills-pattern.md` |
| MCP | ⏳ | `knowledge-base/patterns/mcp-pattern.md` |
| Hooks | ⏳ | `knowledge-base/patterns/hooks-pattern.md` |
| Prompt Engineering | ⏳ | `knowledge-base/patterns/prompt-engineering.md` |

### Phase 3: 最佳实践与工作流优化

| 主题 | 状态 | 对应沉淀 |
|------|------|----------|
| 工作流设计 | ⏳ | `knowledge-base/patterns/workflow-design.md` |
| 复杂任务拆解 | ⏳ | `knowledge-base/patterns/task-decomposition.md` |
| 常见反模式 | ⏳ | `knowledge-base/patterns/anti-patterns.md` |

---

## 学习路线（基于你的背景）

### 起点：你现在的状态
- ✅ 10 年后端经验
- ✅ 使用过 Cursor IDE
- ✅ 做过一个简单的 Skill
- ⏳ 接触 Claude Code 才 1 天

### 推荐学习路径

```
第 1 步：快速建立全局认知（1-2 小时）
  ├─ 理解 Claude Code 的定位（vs ChatGPT vs Cursor）
  ├─ 了解核心交互模式（CLI vs IDE）
  └─ 熟悉内置工具的基本用法

第 2 步：掌握基础工具使用（2-3 小时）
  ├─ Read/Edit/Write/Bash 工具的使用场景
  ├─ 理解 Tool Calling 的机制
  └─ 实践：完成一个简单的文件操作任务

第 3 步：深入学习 Skills（核心重点）（1-2 天）
  ├─ Skills 的设计理念（解决什么问题）
  ├─ Skill 的定义和开发流程
  ├─ 实践：做一个实用 Skill（如代码审查、测试生成）
  └─ 迭代优化并总结 Pattern

第 4 步：掌握 MCP 和 Hooks（可选，按需学习）
  ├─ MCP 协议原理和配置
  ├─ 常见 MCP Server 使用（filesystem, brave-search）
  └─ Hooks 的使用场景和开发

第 5 步：建立个人工作流（1 天）
  ├─ 针对不同任务类型的工作流设计
  ├─ Prompt 模板库积累
  └─ 总结常见反模式
```

---

## 术语表（Glossary）

| 英文术语 | 中文翻译 | 一句话解释 |
|---------|---------|-----------|
| Claude Code | Claude Code | Anthropic 的 AI 辅助编程 CLI 工具 |
| Tool Calling | 工具调用 | AI 通过结构化接口调用外部能力的机制 |
| Skill | 技能 | 可复用的能力封装，类似于函数/微服务 |
| MCP | Model Context Protocol | AI 与外部系统交互的标准化协议 |
| Hook | 钩子 | 在特定事件发生时触发的自定义逻辑 |
| Context Window | 上下文窗口 | 一次对话中 AI 能处理的最大 token 数量 |
| Prompt | 提示词 | 给 AI 的指令或输入 |
| Agent | 智能体 | 具备规划、执行、观察能力的 AI 实体 |

---

## 参考资源

- [Claude Code 官方文档](https://docs.anthropic.com/en/docs/claude-code)（待验证）
- [MCP 协议规范](https://modelcontextprotocol.io/)（待验证）
- [Claude Code GitHub](https://github.com/anthropics/claude-code)（待验证）
