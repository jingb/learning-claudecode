# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Repository Purpose

This is a **personal AI learning methodology framework** designed to transform AI learning into reusable engineering assets. The repository captures learning sessions with checkpoint persistence, mastery evidence, and verifiable claims through experiments/evaluations.

## Core Philosophy (from README.md)

- **Checkpoint Continuity**: `SESSION_STATE.md` records current Phase, focus, and next actions for seamless resumption
- **Verifiable Learning Loop**: Progress via "Concept Map → Pattern → Minimum Experiment → Eval" to avoid passive consumption
- **Evidence-Based Mastery**: `learning-log/mastery/` + Socratic Check transforms "I think I understand" into traceable mastery records (✅/🔄/⏳)

## Session Startup Protocol (WORKFLOW.md)

Every new AI session must follow this sequence:

1. **Read SESSION_STATE.md** - Understand the last checkpoint/continuation point
2. **Read roadmap/README.md** - Check overall progress
3. **Recover Context** - Resume dialogue state from "Active Context"
4. **Propose Session Plan** - Present 3-5 step learning plan, wait for Learner confirmation

## Session End Protocol

When Learner says "总结本次学习" (summarize this session), execute:

1. Generate `learning-log/YYYY-MM-DD-*.md` from template
2. Update `roadmap/README.md` (Phase completion percentages, topic states)
3. Update `SESSION_STATE.md` (latest state, blockers, next actions)
4. Update `knowledge-base/` files if new concepts were learned
5. Update `learning-log/mastery/<keyword>.md` (Learner's explanations + Socratic Check answers) with bidirectional links to KB
6. Converge `learning-log/INBOX.md` entries into proper locations
7. Write learning feedback (what went well, what to improve, system suggestions)
8. Commit with message format: `docs(log): [YYYY-MM-DD] <topic> summary`

## Mandatory Practices During Sessions

### Concept Introduction (Step 2, WORKFLOW.md)

For any new concept, must provide **3 mandatory + 2 optional**:
- **What**: One-sentence definition
- **Why**: One-sentence pain point it solves
- **How**: 3-5 step explanation of how it works
- **Failure Modes & Guardrails** (optional): 1-2 common failures + mitigations
- **When/Not When** (optional): Usage guidance

### Immediate Capture (Step 2.5, WORKFLOW.md)

Immediately write to `learning-log/INBOX.md` when any of these occur:
- New mental models/frameworks (one-sentence reusable analogies)
- Key definitions/boundaries (what it is/isn't, misconceptions, counterexamples)
- Decisions/trade-offs (directions, priorities, evaluation criteria)
- Pits & learnings (root cause + fix + prevention)
- Reusable assets (prompt templates, eval cases, checklists)

Format: **One-sentence conclusion** + **Use case** + (optional) **Counterexample/Boundary** + (optional) **Reference link**

### Evidence-First Protocol (Step 2.6, WORKFLOW.md)

Must search and cite authoritative sources for:
- Concrete facts (versions, defaults, API behavior, performance numbers, paper conclusions, best practices)
- Claims needing authoritative backing (architecture recommendations, engineering standards, model capability boundaries)

Minimum standard: 1 official/paper/authoritative doc source; 2+ sources for controversial points. If cannot verify now, mark as **"未验证"** and add TODO to INBOX.

### Terminology Protocol (Step 2.7, WORKFLOW.md)

When new terms/abbreviations appear, update `knowledge-base/concepts/llm-glossary.md` with 4-column table:
- **English Term | IPA (AmE) | Chinese Translation | One-sentence explanation**

Mark IPA as "未验证" if cannot verify online, add to INBOX TODO.

### Mastery Evidence (Step 2.8, WORKFLOW.md)

After explaining key concepts, perform 2-3 Socratic Check questions. Only mark concept as ✅ when Learner can:
- Restate in own words (What/Why/How)
- Pass self-test questions
- Provide examples

Update `learning-log/mastery/<keyword>.md` with:
- Learner's restatement
- Self-test answers
- Mentor feedback (what's correct, what needs refinement)
- Current status (⏳/🔄/✅)

Must create bidirectional links: mastery file ↔ KB entry.

## File Structure (What Goes Where)

- `roadmap/`: Learning roadmap and planning
- `learning-log/`: Session records and periodic reviews
  - `INBOX.md`: Temporary capture buffer for session-time insights
  - `mastery/`: Mastery evidence files (one per concept)
- `knowledge-base/`: Structured reusable knowledge
  - `foundations/`: Core principles/intuitions (Transformer, training, scaling)
  - `patterns/`: Application patterns (RAG, Agents, Prompting)
  - `concepts/`: Concept disambiguation (terms, boundaries, misconceptions)
  - `resources/`: External references (official docs, papers, blogs)
- `ai-intuition/`: AI-generated intuitive cognitions and mental models
- `experiments/`: Verification experiments (minimum viable, focus on verifiability over perfection)

## Git Workflow (Step 4, WORKFLOW.md)

- **Always work on `main` branch** - do not create temporary branches
- **Auto-commit after every response** that makes file changes
- **Commit message format**:
  - Docs: `docs(kb): [YYYY-MM-DD] add/update <topic>`
  - Logs: `docs(log): [YYYY-MM-DD] <topic>`
  - Experiments: `exp: [YYYY-MM-DD] <topic>`
  - Workflow: `docs(workflow): [YYYY-MM-DD] <topic>`

If environment blocks auto-commit/merge, explain reason and output intended commit message.
