# Claude Code 内置工具详解

> **核心价值**：通过 6 个专用工具，AI 可以安全、高效地操作文件系统、执行命令、搜索代码

---

## 工具总览

| 工具 | 用途 | 典型场景 |
|------|------|---------|
| **Read** | 读取文件内容 | 查看源码、配置文件 |
| **Edit** | 精确修改文件 | 重构代码、修改变量名 |
| **Write** | 创建/覆盖文件 | 生成新文件 |
| **Bash** | 执行 Shell 命令 | Git 操作、运行测试 |
| **Grep** | 搜索文件内容 | 查找函数定义、调用位置 |
| **Glob** | 文件模式匹配 | 查找特定类型的文件 |

---

## 1. Read - 读取文件

### 用途
读取单个文件的完整内容

### 参数
- `file_path`（必需）：文件的绝对路径
- `offset`（可选）：起始行号
- `limit`（可选）：读取行数（默认 2000）

### 返回
文件内容（带行号，类似 `cat -n` 格式）

### 使用场景
✅ 修改前先查看文件内容
✅ 读取配置文件、源代码、文档
✅ 读取图片、PDF（支持多媒体）

❌ 不应该用来读取目录（用 `ls` 或 Glob）

### 最佳实践
- 总是先用 Read 再 Edit（避免盲目修改）
- 大文件用 offset/limit 分批读取

### 示例
```python
Read("/Users/jingb/project/src/app.js")
Read("/Users/jingb/project/config.json", offset=10, limit=50)
```

---

## 2. Edit - 精确修改文件

### 用途
对现有文件进行精确的字符串替换

### 参数
- `file_path`（必需）：文件绝对路径
- `old_string`（必需）：要替换的旧字符串
- `new_string`（必需）：新字符串
- `replace_all`（可选）：是否替换所有匹配项（默认 false）

### 重要限制
- **必须先 Read 文件**（系统会验证）
- `old_string` 必须在文件中**唯一**，否则失败

### 使用场景
✅ 修改现有代码的特定部分
✅ 重构函数、修改变量名、调整逻辑

❌ 不能用来创建新文件（用 Write）

### 最佳实践
- 包含足够的上下文让 `old_string` 唯一
- 保留原始缩进（复制粘贴时注意）
- 优先用 Edit 而非 Write（避免丢失内容）

### 示例
```python
Edit("/Users/jingb/project/src/app.js",
     old_string="console.log('Hello')",
     new_string="logger.info('Hello')")

Edit("/Users/jingb/project/src/app.js",
     old_string="const API_URL = 'old'",
     new_string="const API_URL = 'new'",
     replace_all=True)
```

---

## 3. Write - 创建/覆盖文件

### 用途
创建新文件或完全覆盖现有文件

### 参数
- `file_path`（必需）：文件绝对路径
- `content`（必需）：文件完整内容

### 重要限制
- 如果是**现有文件**，必须先 Read 才能 Write（防止误覆盖）

### 使用场景
✅ 创建全新文件
✅ 完全重写一个文件

❌ 不应该用来修改文件的部分内容（用 Edit）

### 最佳实践
- 新文件创建时，优先用 Write
- 现有文件优先用 Edit，避免丢失内容

### 示例
```python
Write("/Users/jingb/project/new-file.js",
      content="export const foo = 'bar'")

Write("/Users/jingb/project/config.json",
      content='{"port": 3000, "host": "localhost"}')
```

---

## 4. Bash - 执行 Shell 命令

### 用途
执行终端命令（git, npm, docker, 等）

### 参数
- `command`（必需）：要执行的命令
- `timeout`（可选）：超时时间（默认 120s，最大 600s）
- `run_in_background`（可选）：后台运行

### 使用场景
✅ Git 操作（status, commit, push）
✅ 包管理（npm install, pip install）
✅ 运行测试、构建、启动服务

❌ **不应该**用来做文件操作（用 Read/Edit/Write）

### 最佳实践
- **优先用专用工具，不要滥用 Bash**
  - ❌ `cat file.txt` → ✅ Read
  - ❌ `grep "pattern" file` → ✅ Grep
  - ❌ `find . -name "*.js"` → ✅ Glob
- 用绝对路径避免 cd（减少状态管理）
- 多个独立命令并行执行
- 依赖关系用 `&&` 串联

### 示例
```python
Bash("git status")
Bash("npm test && npm run build")
Bash("docker-compose up -d", timeout=180)
```

---

## 5. Grep - 搜索文件内容

### 用途
在文件中搜索文本模式（支持正则表达式）

### 参数
- `pattern`（必需）：正则表达式模式
- `path`（可选）：搜索路径（默认当前目录）
- `glob`（可选）：文件过滤（如 `*.js`, `**/*.ts`）
- `output_mode`（可选）：输出格式
  - `content`：显示匹配行（默认）
  - `files_with_matches`：只显示文件名
  - `count`：显示匹配次数
- `-C`、`-B`、`-A`（可选）：显示上下文行

### 返回
匹配的内容、行号、文件路径

### 使用场景
✅ 查找函数定义、调用位置
✅ 搜索特定变量名、错误信息
✅ 代码审计（找 TODO、FIXME）

### 最佳实践
- 优先用 Grep 而非 Bash + grep
- 搜索前先缩小范围（用 glob 或 path）

### 示例
```python
Grep("function handleUser", glob="*.js")
Grep("TODO|FIXME", output_mode="content")
Grep("console\.log", glob="**/*.js", output_mode="files_with_matches")
```

---

## 6. Glob - 文件模式匹配

### 用途
按文件名模式查找文件（支持通配符）

### 参数
- `pattern`（必需）：glob 模式
  - `*.js`：当前目录所有 JS 文件
  - `**/*.ts`：递归查找所有 TS 文件
  - `src/**/*.test.js`：src 下所有测试文件
- `path`（可选）：搜索路径（默认当前目录）

### 返回
匹配的文件路径列表（按修改时间排序）

### 使用场景
✅ 查找所有 `.js` 文件
✅ 查找特定路径下的所有文件
✅ 批量操作前先定位文件

### 最佳实践
- 优先用 Glob 而非 Bash + find
- 用 Glob 找文件，再用 Read 读取

### 示例
```python
Glob("*.js")
Glob("src/**/*.test.js")
Glob("**/*.md", path="/Users/jingb/project")
```

---

## 工具选择决策树

```
需要操作文件/代码？
    │
    ├─ 需要创建新文件？
    │   └─ ✅ Write
    │
    ├─ 需要修改现有文件？
    │   └─ ✅ Read（先）→ Edit（后）
    │
    ├─ 需要查看文件内容？
    │   └─ ✅ Read
    │
    ├─ 需要查找文件（按文件名）？
    │   └─ ✅ Glob
    │
    ├─ 需要搜索文件内容（按文本）？
    │   └─ ✅ Grep
    │
    └─ 需要执行命令（git/npm/测试）？
        └─ ✅ Bash
```

---

## 常见组合 Pattern

### Pattern 1：文件搜索 + 读取
```
1. Glob("src/**/*.js")        # 找到所有 JS 文件
2. Read("/path/to/file.js")   # 逐个读取内容
```

### Pattern 2：代码修改（Read-Then-Edit）
```
1. Read("/path/to/file.js")   # 必须先读取
2. Edit("/path/to/file.js",   # 然后修改
       old_string="old code",
       new_string="new code")
```

### Pattern 3：批量查找替换
```
1. Grep("console.log", glob="*.js", output_mode="files_with_matches")
2. 逐个 Read + Edit
```

### Pattern 4：Git 工作流
```
# 并行执行独立命令
Bash("git status")
Bash("git diff")
Bash("git log -5")

# 串联执行依赖命令
Bash("git add . && git commit -m 'message' && git push")
```

---

## 后端类比

| Claude Code 工具 | 后端/运维工具类比 |
|-----------------|----------------|
| **Read** | `cat`, `less`, 文件读取 API |
| **Edit** | `sed`, 文件写入 API（部分更新） |
| **Write** | `echo > file`, 文件写入 API（全覆盖） |
| **Bash** | Shell 脚本、CI/CD Pipeline 步骤 |
| **Grep** | `grep`, `rg`, 数据库 LIKE 查询 |
| **Glob** | `find`, shell 通配符, glob 库 |

**理解关键**：
- Claude Code 的工具比 Bash 命令更**结构化**（参数明确、返回值标准化）
- 工具之间有**依赖验证**（如 Edit 前必须 Read）
- 所有工具都可以**并行调用**（提升效率）

---

## 相关链接

- **Tool Calling 机制**：`tool-calling-mechanism.md`
- **最小实验**：`experiments/phase1-tool-calling/`（待补充）
- **掌握证据**：`learning-log/mastery/builtin-tools.md`（待创建）
