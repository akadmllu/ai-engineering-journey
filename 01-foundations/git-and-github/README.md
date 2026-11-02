# Git And GitHub

A comprehensive, hands-on learning roadmap covering Git fundamentals, Git internals, branching strategies, remote repositories, GitHub collaboration, advanced Git techniques, and professional development workflows.

The objective is to understand Git deeply, use GitHub effectively, and develop the version control skills required in professional software engineering teams.

---

## Learning Objectives

By completing this learning track, you will be able to:

- Understand version control systems and distributed version control.
- Understand Git architecture and its internal working.
- Work with repositories, staging areas, commits, and branches.
- Understand Git objects, blobs, trees, commits, and HEAD.
- Perform branching, merging, rebasing, and cherry-picking.
- Resolve merge conflicts and recover lost changes.
- Work with remote repositories and tracking branches.
- Collaborate through GitHub pull requests and code reviews.
- Use advanced Git commands and debugging techniques.
- Understand Git Flow, GitHub Flow, and Trunk-Based Development.
- Apply professional commit, branching, and release practices.
- Handle Git and GitHub interview questions confidently.

---

## Prerequisites

### Technical Prerequisites

- Basic command-line knowledge.
- Basic software development knowledge.
- Familiarity with files and directories.
- Understanding of software development lifecycle.

### Required Tools

- Git
- GitHub account
- Windows Terminal / PowerShell / Git Bash
- Visual Studio Code or IntelliJ IDEA
- GitHub CLI (optional)

### Installation Verification

```bash
git --version
```

### Initial Git Configuration

```bash
git config --global user.name "Your Name"
git config --global user.email "your-email@example.com"
```

Verify configuration:

```bash
git config --list
```

---

## Topics

### Phase 1: Git Fundamentals

**Level:** Beginner

- Version Control Systems.
- Centralized vs Distributed Version Control.
- Introduction to Git.
- Git installation and configuration.
- Repository creation and initialization.
- Working directory, staging area, and repository.
- Git lifecycle.
- Adding files and committing changes.
- Git status, log, and diff.
- Git configuration.
- `.gitignore`.
- Commit history and best practices.

### Phase 2: Git Internals

**Level:** Intermediate

- Git internal architecture.
- Git object database.
- Blob objects.
- Tree objects.
- Commit objects.
- HEAD and references.
- Git index and staging internals.
- Exploring the `.git` directory.
- SHA-1 object identification.
- Content-addressable storage.
- Commit graph and parent relationships.

### Phase 3: Branching and Integration

**Level:** Intermediate

- Branching fundamentals.
- Creating, switching, and deleting branches.
- Branch pointers.
- Branch naming conventions.
- Fast-forward merging.
- Three-way merging.
- Merge commits.
- Rebasing.
- Interactive rebase.
- Cherry-picking.
- Squashing commits.
- Merge vs Rebase.

### Phase 4: Conflict Resolution and Recovery

**Level:** Intermediate

- Understanding merge conflicts.
- Causes of merge conflicts.
- Manual conflict resolution.
- Conflict markers.
- Merge tools.
- Git reset: soft, mixed, and hard.
- Git revert.
- Git restore.
- Git reflog.
- Recovering deleted branches.
- Recovering lost commits.
- Undoing incorrect commits.
- Reset vs Revert vs Restore.

### Phase 5: Remote Repositories

**Level:** Intermediate

- Local vs remote repositories.
- GitHub remote repositories.
- Git remote.
- Git clone.
- Git fetch.
- Git pull.
- Git push.
- Upstream branches.
- Tracking branches.
- Origin and upstream.
- Remote branch management.
- Push rejection handling.
- Fetch vs Pull.

### Phase 6: GitHub Collaboration

**Level:** Intermediate

- GitHub fundamentals.
- Public and private repositories.
- Forking repositories.
- Pull request lifecycle.
- Code reviews.
- Review comments and approvals.
- GitHub Issues.
- Labels and milestones.
- GitHub Projects.
- Branch protection rules.
- Fork-based collaboration.
- Open-source contribution workflow.

### Phase 7: Advanced Git

**Level:** Advanced

- Interactive rebase.
- Advanced cherry-picking.
- Git bisect.
- Git stash.
- Git worktree.
- Git tags.
- Release management.
- Git hooks.
- Commit signing.
- Advanced reflog usage.
- Repository maintenance.
- Git garbage collection.
- Git submodules.
- Git LFS.

### Phase 8: Professional Workflows

**Level:** Industry / Interview

- Git Flow.
- GitHub Flow.
- Trunk-Based Development.
- Feature branch workflow.
- Release branch strategy.
- Hotfix workflow.
- Conventional Commits.
- Semantic Versioning.
- Commit message best practices.
- Pull request best practices.
- Code review practices.
- GitHub Actions introduction.
- CI/CD integration.
- Protected branches and repository policies.
- Monorepo vs Multi-repository.
- Git security best practices.

---

## Practical Exercises

The following practical exercises will reinforce the concepts covered in each phase.

| No. | Exercise | Phase |
|---|---|---|
| 1 | Create a Git repository and manage commit history | Fundamentals |
| 2 | Explore Git objects inside `.git` | Internals |
| 3 | Create branches and perform different merge strategies | Branching |
| 4 | Simulate and resolve merge conflicts | Recovery |
| 5 | Recover deleted commits and branches using reflog | Recovery |
| 6 | Connect a local repository to GitHub | Remote Repositories |
| 7 | Synchronize local and remote branches | Remote Repositories |
| 8 | Fork a repository and submit a pull request | Collaboration |
| 9 | Perform a code review and address review comments | Collaboration |
| 10 | Use interactive rebase and Git bisect | Advanced Git |
| 11 | Create version tags and simulate a release | Advanced Git |
| 12 | Implement a professional feature branch workflow | Professional Workflows |
| 13 | Configure a basic GitHub Actions CI workflow | Professional Workflows |

Each exercise should contain:

- Objective.
- Prerequisites.
- Step-by-step instructions.
- Commands executed.
- Expected output.
- Observations.
- Key learnings.

---

## Interview Questions

Interview preparation will be organized into four categories.

### Beginner

- What is Git?
- What is version control?
- What is the difference between Git and GitHub?
- What is a repository?
- What is the staging area?
- What is the difference between `git add` and `git commit`?
- What is `.gitignore`?
- What is the purpose of `git status`?

### Intermediate

- Explain Git's internal architecture.
- What are blobs, trees, and commits?
- What is HEAD?
- What is the difference between merge and rebase?
- Explain fast-forward merging.
- What is cherry-picking?
- What is a merge conflict?
- What is the difference between fetch and pull?
- What is an upstream branch?
- What is the difference between reset and revert?

### Advanced

- Explain interactive rebase.
- How does Git bisect work?
- How can you recover a deleted branch?
- What is reflog?
- Explain Git stash.
- What are Git hooks?
- What is Git worktree?
- Explain Git submodules.
- How does Git garbage collection work?
- How do you maintain a clean commit history?

### Scenario-Based

- How would you recover a commit deleted accidentally?
- How would you undo a commit already pushed to a shared branch?
- How would you resolve conflicts between two feature branches?
- How would you synchronize a fork with its upstream repository?
- How would you handle a rejected push?
- How would you revert a production release?
- How would you identify the commit that introduced a bug?
- Which branching strategy would you recommend for a large development team?

---

## Revision Notes

Maintain concise revision notes for every phase.

The revision notes should include:

- Important Git concepts.
- Frequently used Git commands.
- Command syntax and examples.
- Git internal architecture.
- Differences between similar commands.
- Common errors and their solutions.
- Real-world scenarios.
- Interview questions and answers.

### Revision Resources

- `revision-notes/git-command-cheatsheet.md`
- `revision-notes/git-concepts.md`
- `revision-notes/git-comparisons.md`
- `revision-notes/troubleshooting.md`
- `revision-notes/interview-revision.md`

---

## Completion Criteria

This learning track will be considered complete when the following criteria are satisfied.

### Conceptual Understanding

- [ ] Understand all eight learning phases.
- [ ] Explain Git architecture and internal objects.
- [ ] Understand branching, merging, and rebasing.
- [ ] Understand remote repository synchronization.
- [ ] Understand GitHub collaboration workflows.

### Practical Implementation

- [ ] Complete all phase-wise exercises.
- [ ] Resolve merge conflicts independently.
- [ ] Recover lost commits using reflog.
- [ ] Complete a GitHub pull request workflow.
- [ ] Perform interactive rebase and cherry-picking.
- [ ] Implement a professional branching strategy.
- [ ] Complete at least one end-to-end practical project.

### Interview Readiness

- [ ] Answer beginner-level questions.
- [ ] Answer intermediate-level questions.
- [ ] Answer advanced-level questions.
- [ ] Solve scenario-based Git problems.

---

## Progress

- **Status:** Not Started
- **Current Phase:** None
- **Completed Phases:** 0 / 8

### Phase-wise Progress

- [ ] Phase 1 – Git Fundamentals
- [ ] Phase 2 – Git Internals
- [ ] Phase 3 – Branching and Integration
- [ ] Phase 4 – Conflict Resolution and Recovery
- [ ] Phase 5 – Remote Repositories
- [ ] Phase 6 – GitHub Collaboration
- [ ] Phase 7 – Advanced Git
- [ ] Phase 8 – Professional Workflows

---

## Learning Philosophy

**Understand deeply. Practice consistently. Apply professionally.**

The objective is not simply to memorize Git commands but to understand how Git works internally and how professional engineering teams use Git and GitHub to build, maintain, collaborate, and release software reliably.

**Let's master Git and GitHub, one phase at a time!**