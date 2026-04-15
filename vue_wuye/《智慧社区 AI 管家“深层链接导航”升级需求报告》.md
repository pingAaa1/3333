# 📋 智慧社区 AI 管家“深层链接导航”升级需求报告

## 一、 项目背景与现状分析

当前项目是一个基于 Spring Boot + 原生前端（HTML+Vanilla JS+Vue CDN）的智慧社区物业管理系统。 目前已实现初级的 AI 客服功能，其特点如下：

1. **前端 (`users/aichat.js`)**：通过原生 JS 动态插入悬浮窗，负责调用接口并渲染对话。当前消息渲染逻辑使用 `escapeHtml` 进行了纯文本转义，**不支持渲染链接或按钮**。
2. **后端 (`AiChatController.java`)**：对接了大模型 API（兼容 DeepSeek 等），当前 `SYSTEM_PROMPT` 是写死的纯文本引导（如：“报修请去『我的报修』模块提交”），AI 只能“动嘴”无法给出直接入口。
3. **路由结构 (`users/index.html`)**：系统通过多个相对路径的 HTML 页面进行跳转（例如：`addrepair.html` 为报修页面，`mycharge.html` 为缴费页面）。

## 二、 升级目标（中级：深层链接型“向导”）

当用户询问具体业务（如“我要报修”、“怎么缴费”、“车位在哪”）时，AI 能够识别意图，并在回复的文本中嵌入**可直接点击跳转的深层链接（按钮样式）**，点击后直接在当前页面或新窗口打开对应功能模块。

## 三、 详细改造需求与执行步骤（致 Claude / AI 编程助手）

请按照以下三个步骤修改系统代码：

### 任务 1：重构大模型 System Prompt (后端修改)

**目标文件：** `src/main/java/com/boot/controller/AiChatController.java` **修改要求：**

1. 将原有的 `SYSTEM_PROMPT` 常量修改为一个更详细的“人设+路由表”指令。
2. 明确要求大模型在遇到特定业务询问时，必须使用 **Markdown 格式的链接** `[按钮名称](页面相对路径)` 来返回操作入口。
3. **系统路由表映射参考（提取自 index.html）：**
   - 报修/故障：`addrepair.html`
   - 报修记录：`myrepair.html`
   - 缴纳物业费/查看费用：`mycharge.html`
   - 个人停车位：`myparks.html`
   - 意见反馈/投诉：`addcomplains.html`
   - 个人信息/我的：`userinfo.html`
   - 修改密码：`editpwd.html`

**Prompt 建议文案参考：**

> "你现在是本智慧社区的专属 AI 物业管家。请用专业、热情的语气回答问题。本社区物业费 2.5元/平米。 当用户询问如何进行系统操作时，请务必直接提供操作按钮链接，格式必须为严格的 Markdown 链接，如 `[立即报修](addrepair.html)`。 以下是本系统的功能路由表： 报修故障请提供：`[立即去报修](addrepair.html)`； 缴纳费用请提供：`[立即去缴费](mycharge.html)`； 意见反馈请提供：`[填写意见反馈](addcomplains.html)`； 车位查询请提供：`[查看我的车位](myparks.html)`； 不知道的问题请引导用户联系物业前台。请自然地将链接嵌入到你的回复对话中。"

### 任务 2：扩展前端 CSS 样式，增加按钮 UI (前端修改)

**目标文件：** `src/main/resources/static/users/aichat.js` **修改要求：** 在 `style.innerHTML` 注入的 CSS 字符串中，新增针对解析后深层链接（`.ai-deep-link`）的样式。 **样式要求：**

- 显示为 `inline-block` 的按钮样式。
- 背景色与主题色一致（如 `#4a88ce`），白色文字，圆角（`border-radius: 4px`），适当的 `padding` 和 `margin-top`。
- `hover` 效果需有交互感（如加深背景色、消除下划线）。

### 任务 3：升级前端 Markdown 解析引擎 (前端修改)

**目标文件：** `src/main/resources/static/users/aichat.js` **修改要求：**

1. 找到 `addBotMsg(text)` 方法。
2. 现有的处理逻辑是：`var formatted = escapeHtml(text).replace(/\n/g, '<br>');`。
3. **新增正则替换逻辑**：在转义 HTML 和替换换行符之后，添加一段正则表达式，专门捕获 Markdown 链接语法 `\[(.*?)\]\((.*?\.html)\)`。
4. 将捕获到的 Markdown 链接替换为带有指定 class（如 `.ai-deep-link`）的 HTML `<a>` 标签。
   - *注意：正则匹配需在 escapeHtml 之后执行，因此需要确保解析机制不会被转义字符破坏，或者自定义转义逻辑跳过 Markdown 符号。*
   - 替换规则示例：`<a href="$2" class="ai-deep-link" target="_self">$1 ➔</a>` (加入一个向右的箭头增加按钮点击感)。

## 四、 预期交付标准与测试用例

1. **代码健壮性**：`aichat.js` 不引入额外的外部 Markdown 库，仅通过精简的正则替换实现中级跳转，保证原生 JS 轻量化。

2. **安全性**：原有的防 XSS (`escapeHtml`) 机制不得被破坏，仅允许特定格式的内部相对路径 (`.html`) 被解析为可执行标签。

3. **测试对话用例**：

   - 用户输入：“我家水管漏水了怎么办？”

   - AI 回复预期：“您好，水管漏水请及时报修，请点击下方按钮提交您的报修信息：

     <a href="addrepair.html" class="ai-deep-link">立即去报修 ➔</a>”

------

### 💡 给你的额外建议：

你可以直接在终端中唤醒 Claude Code 并输入： `"请读取我当前目录下的 AiChatController.java 和 aichat.js，并严格按照我提供的这份《智慧社区 AI 管家“深层链接导航”升级需求报告》的指示，帮我修改代码。"`

它会自动完成正则编写、CSS注入和 Java 里的 Prompt 更新。