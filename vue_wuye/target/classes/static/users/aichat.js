/**
 * 智慧社区 AI 客服悬浮窗组件
 * 引入此文件后，页面右下角自动出现AI客服图标
 * 依赖：axios（需提前引入）
 */
(function () {
    var AI_API = 'http://127.0.0.1:8080/vue_wuye/ai/chat.action';
    var DAILY_LIMIT = 5;

    // 注入样式
    var style = document.createElement('style');
    style.innerHTML = [
        '#ai-fab{position:fixed;right:28px;bottom:40px;z-index:9999;cursor:pointer;}',
        '#ai-fab .ai-btn{width:54px;height:54px;border-radius:50%;background:linear-gradient(135deg,#4a88ce,#6ab0f5);box-shadow:0 4px 14px rgba(74,136,206,.5);display:flex;align-items:center;justify-content:center;color:#fff;font-size:26px;transition:transform .2s;}',
        '#ai-fab .ai-btn:hover{transform:scale(1.1);}',
        '#ai-fab .ai-badge{position:absolute;top:-3px;right:-3px;background:#e74c3c;color:#fff;border-radius:10px;font-size:11px;padding:1px 5px;min-width:18px;text-align:center;display:none;}',
        '#ai-window{position:fixed;right:28px;bottom:108px;z-index:9998;width:350px;background:#fff;border-radius:12px;box-shadow:0 8px 30px rgba(0,0,0,.18);display:none;flex-direction:column;overflow:hidden;font-family:sans-serif;}',
        '#ai-window .ai-header{background:linear-gradient(135deg,#4a88ce,#6ab0f5);color:#fff;padding:12px 16px;display:flex;align-items:center;justify-content:space-between;}',
        '#ai-window .ai-header .ai-title{font-weight:bold;font-size:15px;}',
        '#ai-window .ai-header .ai-close{cursor:pointer;font-size:20px;line-height:1;}',
        '#ai-window .ai-remain{font-size:11px;color:rgba(255,255,255,.8);margin-top:2px;}',
        '#ai-msgs{height:320px;overflow-y:auto;padding:14px;background:#f7f9fc;}',
        '#ai-msgs .msg-row{margin-bottom:12px;display:flex;}',
        '#ai-msgs .msg-row.user{justify-content:flex-end;}',
        '#ai-msgs .msg-row.bot{justify-content:flex-start;}',
        '#ai-msgs .bubble{max-width:240px;padding:9px 12px;border-radius:12px;font-size:13px;line-height:1.6;word-break:break-word;}',
        '#ai-msgs .user .bubble{background:#4a88ce;color:#fff;border-bottom-right-radius:3px;}',
        '#ai-msgs .bot .bubble{background:#fff;color:#333;border:1px solid #e8e8e8;border-bottom-left-radius:3px;}',
        '#ai-msgs .avatar{width:30px;height:30px;border-radius:50%;display:flex;align-items:center;justify-content:center;font-size:14px;flex-shrink:0;}',
        '#ai-msgs .bot .avatar{background:#4a88ce;color:#fff;margin-right:8px;}',
        '#ai-msgs .user .avatar{background:#e8e8e8;color:#666;margin-left:8px;}',
        '#ai-msgs .typing{display:flex;align-items:center;gap:4px;padding:9px 14px;}',
        '#ai-msgs .typing span{width:7px;height:7px;border-radius:50%;background:#aaa;animation:typing 1.2s infinite;}',
        '#ai-msgs .typing span:nth-child(2){animation-delay:.2s;}',
        '#ai-msgs .typing span:nth-child(3){animation-delay:.4s;}',
        '@keyframes typing{0%,100%{opacity:.3;transform:translateY(0)}50%{opacity:1;transform:translateY(-3px)}}',
        '#ai-input-area{padding:10px;border-top:1px solid #eee;display:flex;gap:8px;background:#fff;}',
        '#ai-input-area textarea{flex:1;border:1px solid #ddd;border-radius:8px;padding:8px 10px;font-size:13px;resize:none;outline:none;height:40px;line-height:1.5;font-family:sans-serif;}',
        '#ai-input-area textarea:focus{border-color:#4a88ce;}',
        '#ai-input-area .ai-send{background:#4a88ce;color:#fff;border:none;border-radius:8px;padding:0 14px;cursor:pointer;font-size:13px;white-space:nowrap;}',
        '#ai-input-area .ai-send:hover{background:#3a78be;}',
        '#ai-input-area .ai-send:disabled{background:#aaa;cursor:not-allowed;}',
        '#ai-window .ai-login-tip{padding:30px;text-align:center;color:#999;font-size:13px;}',
        '#ai-window .ai-login-tip a{color:#4a88ce;}',
        '#ai-msgs .ai-deep-link{display:inline-block;background:#4a88ce;color:#fff;border-radius:4px;padding:3px 10px;margin-top:6px;text-decoration:none;font-size:12px;}',
        '#ai-msgs .ai-deep-link:hover{background:#3a78be;text-decoration:underline;}',
    ].join('');
    document.head.appendChild(style);

    // 创建DOM
    var fab = document.createElement('div');
    fab.id = 'ai-fab';
    fab.innerHTML = '<div class="ai-btn" title="AI物业管家">💬</div><div class="ai-badge" id="ai-badge"></div>';

    var win = document.createElement('div');
    win.id = 'ai-window';
    win.innerHTML = [
        '<div class="ai-header">',
        '  <div><div class="ai-title">🏠 AI物业管家</div><div class="ai-remain" id="ai-remain-tip"></div></div>',
        '  <span class="ai-close" id="ai-close-btn">✕</span>',
        '</div>',
        '<div id="ai-msgs"></div>',
        '<div id="ai-input-area">',
        '  <textarea id="ai-textarea" placeholder="请输入您的问题，如：物业费怎么缴纳？"></textarea>',
        '  <button class="ai-send" id="ai-send-btn">发送</button>',
        '</div>',
    ].join('');

    document.body.appendChild(fab);
    document.body.appendChild(win);

    var isOpen = false;
    var remainCount = DAILY_LIMIT;
    var isLoading = false;

    function getUserId() {
        return sessionStorage.getItem('userid') || '';
    }

    function getRealname() {
        return sessionStorage.getItem('realname') || '我';
    }

    function toggleWindow() {
        isOpen = !isOpen;
        win.style.display = isOpen ? 'flex' : 'none';
        if (isOpen) {
            var msgs = document.getElementById('ai-msgs');
            if (msgs.children.length === 0) {
                var uid = getUserId();
                if (!uid) {
                    msgs.innerHTML = '<div class="ai-login-tip">您尚未登录，请先 <a href="login.html">登录</a> 后使用AI客服</div>';
                    document.getElementById('ai-input-area').style.display = 'none';
                } else {
                    addBotMsg('您好！我是本社区的AI物业管家 🏠，有任何关于物业费、报修、社区规则等问题都可以问我哦～');
                }
            }
            scrollToBottom();
        }
    }

    function addUserMsg(text) {
        var msgs = document.getElementById('ai-msgs');
        var row = document.createElement('div');
        row.className = 'msg-row user';
        row.innerHTML = '<div class="bubble">' + escapeHtml(text) + '</div><div class="avatar">我</div>';
        msgs.appendChild(row);
        scrollToBottom();
    }

    function addBotMsg(text) {
        var msgs = document.getElementById('ai-msgs');
        var row = document.createElement('div');
        row.className = 'msg-row bot';
        // 1. 转义HTML，防止XSS（[]()不在转义范围内，Markdown语法不受影响）
        var formatted = escapeHtml(text);
        // 2. 替换换行为<br>
        formatted = formatted.replace(/\n/g, '<br>');
        // 3. 将 Markdown 链接 [文字](xxx.html) 解析为深层链接按钮
        formatted = formatted.replace(/\[([^\]]+)\]\(([^)]+\.html)\)/g, '<a href="$2" class="ai-deep-link" target="_self">$1 →</a>');
        row.innerHTML = '<div class="avatar">AI</div><div class="bubble">' + formatted + '</div>';
        msgs.appendChild(row);
        scrollToBottom();
    }

    function showTyping() {
        var msgs = document.getElementById('ai-msgs');
        var row = document.createElement('div');
        row.className = 'msg-row bot';
        row.id = 'ai-typing';
        row.innerHTML = '<div class="avatar">AI</div><div class="bubble typing"><span></span><span></span><span></span></div>';
        msgs.appendChild(row);
        scrollToBottom();
    }

    function removeTyping() {
        var t = document.getElementById('ai-typing');
        if (t) t.parentNode.removeChild(t);
    }

    function scrollToBottom() {
        var msgs = document.getElementById('ai-msgs');
        msgs.scrollTop = msgs.scrollHeight;
    }

    function escapeHtml(str) {
        return str.replace(/&/g,'&amp;').replace(/</g,'&lt;').replace(/>/g,'&gt;').replace(/"/g,'&quot;');
    }

    function updateRemainTip(remain) {
        remainCount = remain;
        var tip = document.getElementById('ai-remain-tip');
        if (tip) tip.textContent = '今日剩余 ' + remain + ' 次';
    }

    function sendMessage() {
        if (isLoading) return;
        var uid = getUserId();
        if (!uid) {
            alert('请先登录后使用AI客服');
            return;
        }
        var textarea = document.getElementById('ai-textarea');
        var question = textarea.value.trim();
        if (!question) return;

        textarea.value = '';
        addUserMsg(question);
        isLoading = true;
        document.getElementById('ai-send-btn').disabled = true;
        showTyping();

        axios.post(AI_API, { userid: uid, question: question }).then(function(result) {
            removeTyping();
            isLoading = false;
            document.getElementById('ai-send-btn').disabled = false;
            if (result.data.success) {
                addBotMsg(result.data.reply);
                updateRemainTip(result.data.remainCount);
            } else {
                addBotMsg('⚠️ ' + result.data.message);
            }
        }).catch(function() {
            removeTyping();
            isLoading = false;
            document.getElementById('ai-send-btn').disabled = false;
            addBotMsg('⚠️ 网络异常，请稍后重试');
        });
    }

    // 事件绑定
    fab.querySelector('.ai-btn').addEventListener('click', toggleWindow);
    document.getElementById('ai-close-btn').addEventListener('click', function() {
        isOpen = false;
        win.style.display = 'none';
    });
    document.getElementById('ai-send-btn').addEventListener('click', sendMessage);
    document.getElementById('ai-textarea').addEventListener('keydown', function(e) {
        if (e.key === 'Enter' && !e.shiftKey) {
            e.preventDefault();
            sendMessage();
        }
    });
})();
