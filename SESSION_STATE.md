# 当前会话存档 (Session State)

> 💡 **AI 导师指令**: 每次开启新对话时，**必须**首先读取此文件，以恢复上下文。

## 📍 当前状态 (Current Status)
- **Last Updated**: 2026-01-18
- **Roadmap Phase**: Phase 1: 基础功能快速熟悉
- **Focus Topic**: **Claude Code 核心架构与基础工具**
- **Current Goal**: 快速建立 Claude Code 的全局认知，掌握基础工具使用，为深入学习 Skills 打基础

## ⚙️ 用户偏好 (User Preferences)
- **Project Goal**: 学习 Claude Code 核心功能，最大化利用其能力提高效率
- **Not Goal**: 深入研究 LLM 底层原理（已有独立学习路径）
- **Proactive Documentation**: ✅ 开启
- **学习风格**：
  - 边学边做（Learn by doing）
  - 利用后端经验做类比理解
  - 需要具体例子和最小实验
  - 重视可复用 Pattern 的积累

## 🧠 用户背景
- **技术经验**: 10 年后端开发经验
- **AI 工具经验**: 使用过 Cursor IDE，接触 Claude Code 1 天
- **已有实践**: 做过一个简单的 Skill
- **学习动机**: 研究 Skills 功能（近期热门），提高日常编程效率
- **学习方法**: 采用"用 Claude Code 学习 Claude Code"的元学习方法论

## ⏭️ 待办接力 (Next Action)

**当前焦点**：Phase 1.1 - 理解 Claude Code 的定位与核心架构

- [ ] 创建 `knowledge-base/patterns/claude-code-positioning.md`
  - Claude Code vs ChatGPT vs Cursor 的对比
  - CLI 模式 vs IDE 集成的使用场景
  - 模型能力边界（能做什么/不能做什么）
- [ ] 创建 `knowledge-base/patterns/builtin-tools.md`
  - 核心工具的使用场景（Read/Edit/Write/Bash/Grep/Glob）
  - 工具选择的决策树
  - 常见组合模式
- [ ] 完成第一个最小实验
  - 目标：用 Claude Code 完成一个简单的文件操作任务
  - 记录过程到 `experiments/phase1-first-task/`
- [ ] 建立 mastery 记录
  - `learning-log/mastery/claude-code.md`
  - `learning-log/mastery/tool-calling.md`

## 🧠 活跃上下文 (Active Context)
- 用户刚完成仓库的清理和初始化
- 已创建 roadmap（3 个 Phase）和概念地图
- 下一步应该从"理解 Claude Code 是什么"开始
- 需要快速建立全局认知，然后进入 Skills 深度学习（Phase 2）

## 📚 已产出文档
- `roadmap/README.md` - Claude Code 学习路线图（3 个 Phase）
- `knowledge-base/patterns/claude-code-concept-map.md` - 概念地图和术语表
- `docs/USAGE_GUIDE.md` - 仓库使用指南
- `CLAUDE.md` - Claude Code 上下文指导

## 🎯 下次会话建议

当你准备开始第一次学习会话时：

1. **告诉我你想从哪里开始**：
   - 选项 A：按 roadmap 顺序，从"Claude Code 定位与边界"开始
   - 选项 B：直接跳到 Skills（因为你已经做过简单的 Skill）
   - 选项 C：从你最困惑的概念开始

2. **我会**：
   - 读取本文件（SESSION_STATE.md）
   - 检查 roadmap/README.md 确认进度
   - 为本次会话制定 3-5 个具体步骤
   - 等你确认后再开始

3. **本次会话结束时**：
   - 生成学习日志（learning-log/YYYY-MM-DD-*.md）
   - 更新 roadmap 进度
   - 更新本文件（SESSION_STATE.md）
   - 提交到 Git
