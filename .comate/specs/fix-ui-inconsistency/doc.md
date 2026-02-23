# 修复页面右上角布局一致性及反馈列表显示问题

## 需求背景
用户反馈两个UI问题：
1. 更新页面(changelog.html)以及反馈页面(feedback.html)的右上角布局与其他页面不一致
2. 我的反馈列表中，点击某个反馈时出现横向滚动条，期望字符过长时前端自适应换行显示

## 现状分析

### 问题1：右上角布局不一致
- **index.html**：navbar 内直接包含 user-info，无 app-container 包裹
- **feedback.html**：使用 `<div class="app-container">` 包裹 navbar + main-content
- **changelog.html**：使用 `<div class="app-container">` 包裹 navbar + main-content
- **其他页面**（pomodoro.html, habits.html, statistics.html, reminders.html）：与 index.html 一致

### 问题2：反馈列表展开问题
- 当前 feedback.html 使用 `-webkit-line-clamp: 2` 限制内容只显示2行
- 没有点击展开全部内容的功能
- 期望：点击反馈项时展开显示完整内容，长文本自动换行

## 修复方案

### 修复1：统一页面布局结构
修改 feedback.html 和 changelog.html，移除 app-container 包裹，使导航栏结构与其他页面保持一致：
- 保持 navbar 结构不变
- 将 main-content 直接放置，与 navbar 同级

### 修复2：反馈列表交互优化
- 移除 `-webkit-line-clamp` 限制，允许内容完全显示
- 点击反馈项时展开/折叠显示
- 添加展开/折叠的视觉提示图标

## 影响文件
1. `src/main/resources/static/feedback.html` - 移除 app-container，优化反馈列表样式
2. `src/main/resources/static/changelog.html` - 移除 app-container

## 实现细节

### feedback.html 修改点：
1. 移除 `<div class="app-container">` 包裹
2. 修改 `.feedback-item-content` 样式：
   - 移除 `-webkit-line-clamp: 2` 限制
   - 默认展开显示
   - 添加点击展开/折叠交互
3. 添加展开/折叠的 CSS 动画效果

### changelog.html 修改点：
1. 移除 `<div class="app-container">` 包裹

## 验收标准
1. feedback.html 和 changelog.html 的右上角（用户头像、用户名、退出按钮）与 index.html 保持一致
2. 点击"我的反馈"中的任意反馈项，内容完全展开显示，长文本自动换行无横向滚动条
3. 页面布局响应式正常，在移动端和桌面端都能正常显示