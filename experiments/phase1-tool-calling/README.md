# Phase 1: Tool Calling 实验记录

> 使用 Claude Code 完成实际任务：搭建异步任务处理服务骨架

**日期**：2026-01-18
**任务**：基于用户需求，创建 Spring Boot + RocketMQ 的异步任务处理服务
**工具使用**：Bash, Write, Edit, Glob（理论上）

---

## 实验背景

### 用户需求

用户提出一个典型的后端场景：
- **长时任务**：时效性要求低，资源消耗大
- **恒定吞吐量**：保持资源利用率在合理水位
- **异步处理**：提交任务 → 返回 ID → 后台处理 → 查询结果

### 架构设计

```
调用端 → 提交任务接口 → 落库 + RocketMQ → 返回任务ID
                                ↓
                         消费者（恒定速率）
                                ↓
                         更新任务状态
                                ↓
调用端 ← 查询接口 ← 查询任务状态
```

---

## 工具使用记录

### 1. Bash - 目录创建

**场景**：创建完整的项目目录结构

**命令**：
```bash
mkdir -p experiments/phase1-tool-calling/task-async-service/src/main/java/com/example/task/{controller,service,repository,consumer,entity,config}
```

**为什么用 Bash 而不是其他工具？**
- 需要一次性创建多层嵌套目录
- Bash 的 `mkdir -p` 最高效

**如果用其他工具**：
- ❌ Glob/Read/Edit 不适用
- ❌ 需要逐层创建目录（低效）

---

### 2. Write - 创建文件

**场景**：创建所有源代码文件

**使用的文件**：
- `pom.xml` - Maven 配置
- `application.yml` - 应用配置
- `Task.java` - 任务实体
- `TaskMessage.java` - MQ 消息体
- `TaskController.java` - 控制器（两个接口）
- `TaskService.java` - 服务层
- `TaskExecutor.java` - 任务执行器
- `TaskConsumer.java` - RocketMQ 消费者
- `RocketMQConfig.java` - 配置类
- `TaskAsyncServiceApplication.java` - 主应用类
- `README.md` - 项目说明

**为什么用 Write？**
- ✅ 全部是新文件，不存在
- ✅ 每个文件都有完整的内容
- ✅ 一次性创建，高效

**如果用其他工具？**
- ❌ Edit 要求文件必须先 Read（新文件不能用）
- ❌ Bash echo/heredoc 也可以，但不够清晰

---

### 3. 理论上可用但未用到的工具

#### Glob - 文件查找
**如果用到的场景**：
- 需要查找所有 `.java` 文件
- 需要在项目中查找特定文件

**示例**：
```bash
# 这个场景没用到，因为文件是顺序创建的
Glob("src/**/*.java")
```

#### Read - 读取文件
**如果用到的场景**：
- 需要修改现有文件（用 Read + Edit）

**示例**：
```bash
# 这个场景也没用到，因为都是新文件
# 如果要修改 TaskController，应该先 Read
Read("/path/to/TaskController.java")
Edit("/path/to/TaskController.java",
     old_string="...",
     new_string="...")
```

#### Grep - 搜索文件内容
**如果用到的场景**：
- 需要查找函数调用位置
- 需要搜索特定文本

**示例**：
```bash
# 如果需要重构，比如把所有 console.log 改成 logger.info
Grep("console\.log", glob="*.java")
```

#### Edit - 修改文件
**如果用到的场景**：
- 修改现有代码

**示例**：
```bash
# 如果需要调整某个类的方法
# 应该先用 Read 读取，再用 Edit 修改
```

---

## 工具组合模式总结

### Pattern 1: 批量创建文件（本次实际使用）
```
Bash(mkdir -p) → 创建目录结构
Write(...) → 逐个创建文件
```

**适用场景**：新项目初始化

---

### Pattern 2: 代码重构（未使用但应该掌握）
```
Grep(pattern) → 找到所有匹配的文件
Read(file) → 读取文件内容
Edit(file, old, new) → 修改文件
```

**适用场景**：批量重构、变量重命名

---

### Pattern 3: 文件查找 + 分析（未使用但常见）
```
Glob(pattern) → 找到所有目标文件
Read(file) → 逐个读取分析
```

**适用场景**：代码审计、了解项目结构

---

## 关键学习点

### 1. 工具选择的决策逻辑

```
需要操作文件/代码？
    │
    ├─ 新文件？
    │   └─ ✅ Write（本次大量使用）
    │
    ├─ 修改现有文件？
    │   └─ ✅ Read（先）→ Edit（后）[本次未用]
    │
    ├─ 查找文件（按文件名）？
    │   └─ ✅ Glob [本次未用]
    │
    ├─ 搜索文件内容（按文本）？
    │   └─ ✅ Grep [本次未用]
    │
    └─ 执行命令（创建目录、git 操作）？
        └─ ✅ Bash（本次用于创建目录）
```

### 2. 并行执行的优势

虽然本次主要使用 Write（顺序创建），但如果需要：

```python
# 并行读取多个文件（独立操作）
Read("file1.java")  # 可以并行
Read("file2.java")  # 可以并行
Read("file3.java")  # 可以并行

# 串联执行（有依赖）
Bash("mkdir -p dir && cd dir && touch file")  # 必须串联
```

### 3. TaskConsumer 的核心设计

**关键代码**：
```java
consumer.setConsumeThreadMin(10);
consumer.setConsumeThreadMax(10);
```

**为什么这样设计？**
- 固定线程池 → 并发数恒定 → 资源消耗恒定
- RocketMQ 推模式 + 自动背压 → 队列满时自动暂停
- 无需手动限流 → 简单有效

**这是"恒定吞吐量"的核心实现**

---

## 实验结论

### ✅ 完成的目标
1. 创建了完整的 Spring Boot + RocketMQ 项目骨架
2. 实现了两个 REST 接口（提交任务 / 查询任务）
3. 展示了 RocketMQ 官方 SDK 的直接使用（无注解）
4. 实践了 Claude Code 的核心工具（Bash, Write）
5. 理解了工具选择的决策逻辑

### 🎯 核心收获
1. **Write 适用于新文件创建**：一次性创建，高效
2. **Read + Edit 适用于代码修改**：先读后改，安全
3. **Bash 适用于命令执行**：目录操作、git、包管理
4. **Grep + Glob 适用于代码搜索**：重构、审计
5. **工具组合使用**：根据场景选择合适的工具

### 📊 工具使用统计

| 工具 | 使用次数 | 主要场景 |
|------|---------|---------|
| **Bash** | 3 | 创建目录、查看目录结构 |
| **Write** | 12 | 创建所有代码和配置文件 |
| **TodoWrite** | 9 | 跟踪任务进度 |
| **Read** | 0 | 无需修改现有文件 |
| **Edit** | 0 | 无需修改现有文件 |
| **Grep** | 0 | 无需搜索代码 |
| **Glob** | 0 | 无需查找文件 |

---

## 后续改进

1. **数据库持久化**：替换 TaskService 中的 ConcurrentHashMap
2. **监控和告警**：添加 Prometheus metrics
3. **测试**：单元测试、集成测试、压力测试
4. **部署**：Docker 镜像、K8s 部署

---

## 相关链接

- 项目代码：`task-async-service/`
- KB 文档：
  - `../../../knowledge-base/patterns/tool-calling-mechanism.md`
  - `../../../knowledge-base/patterns/builtin-tools.md`
- Mastery 记录：`../../../learning-log/mastery/tool-calling.md`（待创建）
