# learning-ai

把 AI 学习做成**可复用的工程资产**：每次会话都有断点、每个概念都有掌握证据、每个主张都尽量可实验/可评测。

## 这套系统的亮点（先看这个）

- **断点续航**：`SESSION_STATE.md` 记录当前 Phase、焦点、下一步待办，下次进来直接从断点继续。
- **可验证的学习闭环**：以「概念地图 → Pattern → 最小实验 → Eval」推进，避免只读不练/只聊不落盘。
- **证据化掌握**：`learning-log/mastery/` + Socratic Check，把“我以为懂了”变成可追溯的掌握记录（✅/🔄/⏳）。

## 60 秒开始一次学习会话（推荐流程）

- **开始前**：先读 `SESSION_STATE.md`（断点）与 `roadmap/README.md`（路线与进度）。
- **学习中**：
  - 新概念/边界/反例：写入 `knowledge-base/`
  - 新类比/顿悟/心智模型：写入 `ai-intuition/`
  - 需要验证的想法：做一个最小实验放到 `experiments/`
  - 随手捕捉：先追加到 `learning-log/INBOX.md`，会话结束再收敛
- **结束时**：按 `WORKFLOW.md` 做总结归档（更新日志/路线/断点）。

## 目录结构（放什么、为什么放）

- **[`roadmap/`](./roadmap/)**: 学习路线图与规划。
- **[`learning-log/`](./learning-log/)**: 学习过程的流水账与定期复盘。
- **[`knowledge-base/`](./knowledge-base/)**: 知识库（结构化沉淀，可复用）。
    - `foundations/`: 底层原理与核心直觉（Transformer / 训练范式 / Scaling 等）
    - `patterns/`: 应用落地模式（RAG / Agents / Prompting Patterns 等）
    - `concepts/`: 概念辨析（术语、边界、反例、常见误解）
    - `resources/`: 外部文章与链接（官方文档/论文/高质量博客）
- **[`ai-intuition/`](./ai-intuition/)**: AI 辅助生成的直觉认知与心智模型。
- **[`experiments/`](./experiments/)**: 为验证认知/探索落地而做的实验（不追求工程完美，追求可验证）。

## 写作与产出约定（保证“可复用”）

- **概念优先**：先在概念地图里定位，再深入细节，最后落到 Pattern/实验。
- **证据优先**：涉及具体事实（API/默认值/论文结论）尽量附来源；无法核验就标注“未验证”并留 TODO。
- **输出优先**：每次会话至少沉淀一项可复用资产：概念条目/心智模型/实验/评测/检查清单。

## 核心目标

1. 记录学习全过程，迭代 Roadmap。
2. 构建高质量的 AI 知识库。
3. 沉淀对 AI 的直觉性认知。
