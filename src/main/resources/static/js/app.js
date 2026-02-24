// 全局配置
const CONFIG = {
    API_BASE: '/api'
};

// 语言切换组件
const LangSwitcher = {
    // 创建语言切换器HTML
    create() {
        return `
            <div class="lang-switcher">
                <button class="lang-btn ${I18n.getLang() === 'zh-CN' ? 'active' : ''}" data-lang="zh-CN">
                    <span class="lang-flag">🇨🇳</span>
                    <span class="lang-text">中文</span>
                </button>
                <button class="lang-btn ${I18n.getLang() === 'en' ? 'active' : ''}" data-lang="en">
                    <span class="lang-flag">🇺🇸</span>
                    <span class="lang-text">EN</span>
                </button>
            </div>
        `;
    },
    
    // 绑定事件
    bindEvents() {
        $(document).on('click', '.lang-btn', function() {
            const lang = $(this).data('lang');
            if (I18n.setLang(lang)) {
                // 更新按钮状态
                $('.lang-btn').removeClass('active');
                $(`.lang-btn[data-lang="${lang}"]`).addClass('active');
                
                // 更新页面翻译
                I18n.updatePageTranslations();
                
                // 刷新页面以应用所有翻译
                location.reload();
            }
        });
    },
    
    // 初始化
    init() {
        // 在用户信息区域后面添加语言切换器
        if ($('.user-info').length && !$('.lang-switcher').length) {
            $('.user-info').after(this.create());
        }
        this.bindEvents();
    }
};

// 头像右键菜单组件
const AvatarContextMenu = {
    create() {
        const isEnglish = typeof I18n !== 'undefined' && I18n.getLang() === 'en';
        return `
            <div class="avatar-context-menu" id="avatar-context-menu">
                <div class="context-menu-item" data-action="profile">
                    <i class="fas fa-user"></i>
                    <span>${isEnglish ? 'View Profile' : '查看个人信息'}</span>
                </div>
                <div class="context-menu-item" data-action="settings">
                    <i class="fas fa-cog"></i>
                    <span>${isEnglish ? 'Settings' : '设置'}</span>
                </div>
                <div class="context-menu-item" data-action="support">
                    <i class="fas fa-headset"></i>
                    <span>${isEnglish ? 'Support' : '支持'}</span>
                </div>
                <div class="context-menu-divider"></div>
                <div class="context-menu-item context-menu-danger" data-action="refresh">
                    <i class="fas fa-sync-alt"></i>
                    <span>${isEnglish ? 'Force Refresh Cache' : '强制刷新缓存'}</span>
                </div>
                <div class="context-menu-divider"></div>
                <div class="context-menu-item context-menu-danger" data-action="logout">
                    <i class="fas fa-sign-out-alt"></i>
                    <span>${isEnglish ? 'Logout' : '退出登录'}</span>
                </div>
            </div>
        `;
    },
    
    bindEvents() {
        // 右键头像显示菜单
        $(document).on('contextmenu', '.user-avatar-link, .user-avatar', (e) => {
            e.preventDefault();
            e.stopPropagation();
            
            const $menu = $('#avatar-context-menu');
            
            // 更新菜单位置
            const menuWidth = $menu.outerWidth();
            const menuHeight = $menu.outerHeight();
            
            let left = e.pageX;
            let top = e.pageY;
            
            // 确保菜单不超出屏幕
            if (left + menuWidth > $(window).width()) {
                left = $(window).width() - menuWidth - 10;
            }
            if (top + menuHeight > $(window).height()) {
                top = $(window).height() - menuHeight - 10;
            }
            
            $menu.css({ left, top }).addClass('show');
        });
        
        // 点击其他地方关闭菜单
        $(document).on('click', (e) => {
            if (!$(e.target).closest('#avatar-context-menu').length) {
                $('#avatar-context-menu').removeClass('show');
            }
        });
        
        // 菜单项点击
        $(document).on('click', '#avatar-context-menu .context-menu-item', async (e) => {
            const action = $(e.currentTarget).data('action');
            $('#avatar-context-menu').removeClass('show');
            
            switch (action) {
                case 'profile':
                    window.location.href = 'profile.html';
                    break;
                case 'settings':
                    NavMenuSettings.open();
                    break;
                case 'support':
                    SupportModal.open();
                    break;
                case 'refresh':
                    await this.forceRefreshCache();
                    break;
                case 'logout':
                    handleLogout();
                    break;
            }
        });
    },
    
    async forceRefreshCache() {
        const isEnglish = typeof I18n !== 'undefined' && I18n.getLang() === 'en';
        const confirmMsg = isEnglish 
            ? 'Are you sure you want to force refresh the page cache? This will reload all resources.'
            : '确定要强制刷新页面缓存吗？这将重新加载所有资源。';
        
        if (await Utils.confirm(confirmMsg)) {
            const successMsg = isEnglish 
                ? 'Cache cleared, page will refresh...'
                : '缓存已清除，页面即将刷新...';
            Utils.showToast(successMsg, 'success');
            Storage.set('globalCacheBust', { active: true, expire: Date.now() + 60000 });
            
            setTimeout(() => {
                // 清除 Service Worker 缓存
                if ('caches' in window) {
                    caches.keys().then(names => {
                        names.forEach(name => caches.delete(name));
                    });
                }
                
                // 强制刷新页面（等同于 Ctrl+F5）
                window.location.reload(true);
            }, 800);
        }
    },
    
    init() {
        // 添加菜单样式
        if (!$('#avatar-context-menu-styles').length) {
            $('head').append(`
                <style id="avatar-context-menu-styles">
                    .avatar-context-menu {
                        position: fixed;
                        background: var(--bg-white, #ffffff);
                        border-radius: var(--radius-sm, 6px);
                        box-shadow: 0 8px 24px rgba(26, 54, 93, 0.15);
                        padding: 8px 0;
                        min-width: 180px;
                        z-index: 10000;
                        opacity: 0;
                        visibility: hidden;
                        transform: scale(0.95) translateY(-5px);
                        transition: all 0.2s cubic-bezier(0.4, 0, 0.2, 1);
                        pointer-events: none;
                    }
                    .avatar-context-menu.show {
                        opacity: 1;
                        visibility: visible;
                        transform: scale(1) translateY(0);
                        pointer-events: auto;
                    }
                    .context-menu-item {
                        display: flex;
                        align-items: center;
                        gap: 10px;
                        padding: 10px 16px;
                        cursor: pointer;
                        transition: background 0.15s ease;
                        font-size: 0.9rem;
                        color: var(--text-primary, #1a202c);
                    }
                    .context-menu-item:hover {
                        background: var(--bg-secondary, #edf2f7);
                    }
                    .context-menu-item i {
                        width: 16px;
                        text-align: center;
                        color: var(--text-secondary, #4a5568);
                    }
                    .context-menu-item.context-menu-danger {
                        color: var(--danger-color, #e53e3e);
                    }
                    .context-menu-item.context-menu-danger i {
                        color: var(--danger-color, #e53e3e);
                    }
                    .context-menu-item.context-menu-danger:hover {
                        background: rgba(229, 62, 62, 0.08);
                    }
                    .context-menu-divider {
                        height: 1px;
                        background: var(--border-color, #e2e8f0);
                        margin: 6px 0;
                    }
                </style>
            `);
        }
        
        // 立即创建菜单DOM（而不是在第一次点击时创建）
        if (!$('#avatar-context-menu').length) {
            $('body').append(this.create());
        }
        
        this.bindEvents();
    }
};

function applyNavMenuPreferences(currentUser) {
    try {
        let prefs = null;
        if (currentUser && currentUser.navMenu) {
            prefs = JSON.parse(currentUser.navMenu);
        }
        if (!prefs) {
            const localUser = Auth.getUser();
            if (localUser && localUser.navMenu) {
                prefs = JSON.parse(localUser.navMenu);
            }
        }
        if (!prefs || !prefs.menu) return;
        
        const m = prefs.menu;
        const order = prefs.order || ['focus', 'habits', 'statistics', 'tasks', 'reminders', 'updates', 'feedback'];
        
        // 菜单映射关系
        const menuMap = {
            'focus': 'a[href="pomodoro.html"]',
            'habits': 'a[href="habits.html"]',
            'statistics': 'a[href="statistics.html"]',
            'tasks': 'a[href="index.html"]',
            'reminders': 'a[href="reminders.html"]',
            'updates': 'a[href="changelog.html"]',
            'feedback': 'a[href="feedback.html"]'
        };
        
        const $navMenu = $('.nav-menu');
        const $originalItems = $navMenu.find('li').clone();
        
        // 添加过渡动画样式
        if (!$('#menu-transition-styles').length) {
            $('head').append(`
                <style id="menu-transition-styles">
                    .nav-menu {
                        transition: opacity 0.3s ease, transform 0.3s ease;
                    }
                    .nav-menu.fade-out {
                        opacity: 0;
                        transform: translateY(10px);
                    }
                    .nav-menu.fade-in {
                        opacity: 1;
                        transform: translateY(0);
                    }
                </style>
            `);
        }
        
        // 开始淡出动画
        $navMenu.removeClass('fade-in').addClass('fade-out');
        
        setTimeout(() => {
            // 在动画完成后重建菜单
            $navMenu.empty();
            
            // 按顺序重新排列菜单项
            order.forEach(key => {
                const selector = menuMap[key];
                if (selector) {
                    const $a = $originalItems.find(selector);
                    if ($a.length) {
                        const $li = $a.closest('li');
                        // 检查是否需要显示
                        if (m[key] !== false) {
                            $navMenu.append($li);
                        }
                    }
                }
            });
            
            // 强制重绘
            $navMenu[0].offsetHeight;
            
            // 开始淡入动画
            $navMenu.removeClass('fade-out').addClass('fade-in');
        }, 300); // 等待淡出动画完成
    } catch (e) {
        console.error('Failed to apply nav menu preferences:', e);
    }
}

const NavMenuSettings = {
    ensureModal() {
        if (!$('#nav-settings-modal').length) {
            const isEnglish = typeof I18n !== 'undefined' && I18n.getLang() === 'en';
            const html = `
                <div class="modal" id="nav-settings-modal">
                    <div class="modal-content" style="max-width: 600px;">
                        <div class="modal-header">
                            <h3 class="modal-title">${isEnglish ? 'Navigation Settings' : '导航菜单设置'}</h3>
                            <button class="modal-close" id="close-nav-settings">&times;</button>
                        </div>
                        <div class="modal-body">
                            <div class="form-group">
                                <label class="form-label">${isEnglish ? 'Menu Order & Visibility' : '菜单顺序与可见性'}</label>
                                <p class="form-text" style="margin-bottom:16px;">${isEnglish ? 'Drag to reorder, check to show' : '拖拽调整顺序，勾选显示菜单'}</p>
                                <div id="nav-settings-list" class="nav-settings-list">
                                    <div class="nav-settings-item" data-key="focus" draggable="true">
                                        <div class="drag-handle"><i class="fas fa-bars"></i></div>
                                        <input type="checkbox" data-key="focus">
                                        <span>${isEnglish ? 'Focus' : '专注'}</span>
                                    </div>
                                    <div class="nav-settings-item" data-key="habits" draggable="true">
                                        <div class="drag-handle"><i class="fas fa-bars"></i></div>
                                        <input type="checkbox" data-key="habits">
                                        <span>${isEnglish ? 'Habits' : '习惯'}</span>
                                    </div>
                                    <div class="nav-settings-item" data-key="statistics" draggable="true">
                                        <div class="drag-handle"><i class="fas fa-bars"></i></div>
                                        <input type="checkbox" data-key="statistics">
                                        <span>${isEnglish ? 'Statistics' : '统计'}</span>
                                    </div>
                                    <div class="nav-settings-item" data-key="tasks" draggable="true">
                                        <div class="drag-handle"><i class="fas fa-bars"></i></div>
                                        <input type="checkbox" data-key="tasks">
                                        <span>${isEnglish ? 'Tasks' : '任务'}</span>
                                    </div>
                                    <div class="nav-settings-item" data-key="reminders" draggable="true">
                                        <div class="drag-handle"><i class="fas fa-bars"></i></div>
                                        <input type="checkbox" data-key="reminders">
                                        <span>${isEnglish ? 'Reminders' : '提醒'}</span>
                                    </div>
                                    <div class="nav-settings-item" data-key="updates" draggable="true">
                                        <div class="drag-handle"><i class="fas fa-bars"></i></div>
                                        <input type="checkbox" data-key="updates">
                                        <span>${isEnglish ? 'Updates' : '更新'}</span>
                                    </div>
                                    <div class="nav-settings-item" data-key="feedback" draggable="true">
                                        <div class="drag-handle"><i class="fas fa-bars"></i></div>
                                        <input type="checkbox" data-key="feedback">
                                        <span>${isEnglish ? 'Feedback' : '反馈'}</span>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="modal-footer">
                            <button class="btn btn-outline" id="btn-nav-settings-cancel">${isEnglish ? 'Cancel' : '取消'}</button>
                            <button class="btn btn-primary" id="btn-nav-settings-save">${isEnglish ? 'Save' : '保存'}</button>
                        </div>
                    </div>
                </div>`;
            $('body').append(html);
            
            // 添加样式
            if (!$('#nav-settings-styles').length) {
                $('head').append(`
                    <style id="nav-settings-styles">
                        .nav-settings-list {
                            border: 2px dashed var(--border-color);
                            border-radius: var(--radius-sm);
                            padding: 10px;
                            min-height: 200px;
                        }
                        .nav-settings-item {
                            display: flex;
                            align-items: center;
                            gap: 10px;
                            padding: 10px;
                            margin-bottom: 8px;
                            background: var(--bg-primary);
                            border-radius: var(--radius-sm);
                            cursor: move;
                            transition: all 0.2s ease;
                        }
                        .nav-settings-item:hover {
                            background: var(--bg-secondary);
                        }
                        .nav-settings-item.dragging {
                            opacity: 0.5;
                            transform: scale(1.02);
                        }
                        .drag-handle {
                            cursor: grab;
                            color: var(--text-muted);
                            padding: 0 8px;
                        }
                        .nav-settings-item input[type="checkbox"] {
                            margin-right: 8px;
                            cursor: pointer;
                        }
                        .form-text {
                            font-size: 0.85rem;
                            color: var(--text-muted);
                            margin-top: -8px;
                        }
                    </style>
                `);
            }
            
            // 拖拽排序功能
            let draggedItem = null;
            
            $('#nav-settings-list').on('dragstart', '.nav-settings-item', function(e) {
                draggedItem = this;
                setTimeout(() => {
                    $(this).addClass('dragging');
                }, 0);
                e.dataTransfer.effectAllowed = 'move';
                e.dataTransfer.setData('text/plain', this.dataset.key);
            });
            
            $('#nav-settings-list').on('dragend', '.nav-settings-item', function() {
                $(this).removeClass('dragging');
                draggedItem = null;
            });
            
            $('#nav-settings-list').on('dragover', function(e) {
                e.preventDefault();
                const afterElement = getDragAfterElement(this, e.clientY);
                const draggable = document.querySelector('.dragging');
                if (draggable) {
                    if (afterElement == null) {
                        this.appendChild(draggable);
                    } else {
                        this.insertBefore(draggable, afterElement);
                    }
                }
            });
            
            $('#nav-settings-list').on('dragenter', function(e) {
                e.preventDefault();
            });
            
            $('#nav-settings-list').on('dragleave', function(e) {
                e.preventDefault();
            });
            
            $('#nav-settings-list').on('drop', function(e) {
                e.preventDefault();
            });
            
            function getDragAfterElement(container, y) {
                const draggableElements = [...container.querySelectorAll('.nav-settings-item:not(.dragging)')];
                
                return draggableElements.reduce((closest, child) => {
                    const box = child.getBoundingClientRect();
                    const offset = y - box.top - box.height / 2;
                    if (offset < 0 && offset > closest.offset) {
                        return { offset: offset, element: child };
                    } else {
                        return closest;
                    }
                }, { offset: Number.NEGATIVE_INFINITY }).element;
            }
            
            $(document).on('click', '#close-nav-settings, #btn-nav-settings-cancel', () => {
                $('#nav-settings-modal').removeClass('active');
            });
            
            $(document).on('click', '#btn-nav-settings-save', async () => {
                const user = Auth.getUser();
                if (!user) return;
                
                const menu = {};
                const order = [];
                
                // 收集菜单可见性和顺序
                $('#nav-settings-list .nav-settings-item').each(function() {
                    const key = $(this).data('key');
                    order.push(key);
                    menu[key] = $(this).find('input[type="checkbox"]').is(':checked');
                });
                
                const prefs = { menu, order };
                
                try {
                    const res = await API.users.update(user.id, { navMenu: JSON.stringify(prefs) });
                    const updated = Object.assign({}, user, { navMenu: JSON.stringify(prefs) });
                    Auth.setAuth(Auth.getToken(), updated);
                    applyNavMenuPreferences(updated);
                    Utils.showToast('已保存', 'success');
                } catch (e) {
                    Utils.showToast('保存失败', 'error');
                }
                $('#nav-settings-modal').removeClass('active');
            });
        }
    },
    open() {
        this.ensureModal();
        const user = Auth.getUser();
        let prefs = null;
        try {
            if (user && user.navMenu) prefs = JSON.parse(user.navMenu);
        } catch {}
        
        const defaults = { 
            menu: { focus:true, habits:true, statistics:true, tasks:true, reminders:true, updates:true, feedback:true },
            order: ['focus', 'habits', 'statistics', 'tasks', 'reminders', 'updates', 'feedback']
        };
        
        const menu = prefs && prefs.menu ? Object.assign(defaults.menu, prefs.menu) : defaults.menu;
        const order = prefs && prefs.order ? prefs.order : defaults.order;
        
        // 设置复选框状态
        $('#nav-settings-list .nav-settings-item input[type="checkbox"]').each(function() {
            const k = $(this).data('key');
            $(this).prop('checked', !!menu[k]);
        });
        
        // 按顺序排列菜单项
        const list = $('#nav-settings-list');
        order.forEach(key => {
            const item = list.find(`.nav-settings-item[data-key="${key}"]`);
            if (item.length) {
                list.append(item);
            }
        });
        
        $('#nav-settings-modal').addClass('active');
    }
};

// 支持弹窗组件
const SupportModal = {
    ensureModal() {
        if (!$('#support-modal').length) {
            const isEnglish = typeof I18n !== 'undefined' && I18n.getLang() === 'en';
            const html = `
                <div class="modal" id="support-modal">
                    <div class="modal-content" style="max-width: 480px;">
                        <div class="modal-header">
                            <h3 class="modal-title">${isEnglish ? 'Support' : '支持'}</h3>
                            <button class="modal-close" id="close-support-modal">&times;</button>
                        </div>
                        <div class="modal-body">
                            <div class="support-options">
                                <a href="feedback.html" class="support-option">
                                    <div class="support-icon">
                                        <i class="fas fa-comment-dots"></i>
                                    </div>
                                    <div class="support-info">
                                        <div class="support-title">${isEnglish ? 'Submit Feedback' : '提交反馈'}</div>
                                        <div class="support-desc">${isEnglish ? 'Report bugs or suggest features' : '报告问题或提出功能建议'}</div>
                                    </div>
                                    <i class="fas fa-chevron-right support-arrow"></i>
                                </a>
                                <div class="support-option" id="support-docs">
                                    <div class="support-icon">
                                        <i class="fas fa-book"></i>
                                    </div>
                                    <div class="support-info">
                                        <div class="support-title">${isEnglish ? 'Documentation' : '使用文档'}</div>
                                        <div class="support-desc">${isEnglish ? 'View user guide and FAQs' : '查看使用指南和常见问题'}</div>
                                    </div>
                                    <i class="fas fa-chevron-right support-arrow"></i>
                                </div>
                                <div class="support-option" id="support-about">
                                    <div class="support-icon">
                                        <i class="fas fa-info-circle"></i>
                                    </div>
                                    <div class="support-info">
                                        <div class="support-title">${isEnglish ? 'About TaskFlow' : '关于 TaskFlow'}</div>
                                        <div class="support-desc">${isEnglish ? 'Version info and credits' : '版本信息与致谢'}</div>
                                    </div>
                                    <i class="fas fa-chevron-right support-arrow"></i>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="modal" id="support-about-modal">
                    <div class="modal-content" style="max-width: 400px;">
                        <div class="modal-header">
                            <h3 class="modal-title">${isEnglish ? 'About TaskFlow' : '关于 TaskFlow'}</h3>
                            <button class="modal-close" id="close-about-modal">&times;</button>
                        </div>
                        <div class="modal-body text-center">
                            <div style="font-size: 3rem; color: var(--primary-color); margin-bottom: 16px;">
                                <i class="fas fa-cube"></i>
                            </div>
                            <h2 style="margin-bottom: 8px;">TaskFlow</h2>
                            <p class="text-muted" style="margin-bottom: 20px;" id="app-version-info">v1.0.0</p>
                            <p style="color: var(--text-secondary); margin-bottom: 20px; line-height: 1.6;">
                                ${isEnglish ? 'A free, ad-free task management tool designed to help you stay focused and productive.' : '一款免费、无广告的任务管理工具，帮助你保持专注和高效。'}
                            </p>
                            <div class="about-links" style="display: flex; justify-content: center; gap: 16px; flex-wrap: wrap;">
                                <a href="changelog.html" class="btn btn-outline btn-sm">
                                    <i class="fas fa-history"></i> ${isEnglish ? 'Changelog' : '更新日志'}
                                </a>
                            </div>
                        </div>
                    </div>
                </div>`;
            $('body').append(html);
            
            // 添加样式
            if (!$('#support-modal-styles').length) {
                $('head').append(`
                    <style id="support-modal-styles">
                        .support-options {
                            display: flex;
                            flex-direction: column;
                            gap: 12px;
                        }
                        .support-option {
                            display: flex;
                            align-items: center;
                            gap: 16px;
                            padding: 16px;
                            background: var(--bg-primary, #f7fafc);
                            border-radius: var(--radius-sm, 6px);
                            cursor: pointer;
                            transition: all 0.2s ease;
                            text-decoration: none;
                            color: inherit;
                            border: 2px solid transparent;
                        }
                        .support-option:hover {
                            background: var(--bg-secondary, #edf2f7);
                            border-color: var(--primary-light, #2c5282);
                            transform: translateX(4px);
                        }
                        .support-icon {
                            width: 44px;
                            height: 44px;
                            border-radius: 50%;
                            background: linear-gradient(135deg, var(--primary-color, #1a365d), var(--primary-light, #2c5282));
                            display: flex;
                            align-items: center;
                            justify-content: center;
                            flex-shrink: 0;
                        }
                        .support-icon i {
                            font-size: 1.2rem;
                            color: white;
                        }
                        .support-info {
                            flex: 1;
                            min-width: 0;
                        }
                        .support-title {
                            font-weight: 600;
                            color: var(--text-primary, #1a202c);
                            margin-bottom: 4px;
                        }
                        .support-desc {
                            font-size: 0.85rem;
                            color: var(--text-muted, #718096);
                        }
                        .support-arrow {
                            color: var(--text-muted, #718096);
                            font-size: 0.9rem;
                        }
                        .text-muted {
                            color: var(--text-muted, #718096);
                        }
                        .text-center {
                            text-align: center;
                        }
                    </style>
                `);
            }
            
            // 绑定事件
            $(document).on('click', '#close-support-modal', () => {
                $('#support-modal').removeClass('active');
            });
            
            $(document).on('click', '#close-about-modal', () => {
                $('#support-about-modal').removeClass('active');
            });
            
            $(document).on('click', '#support-docs', async () => {
                $('#support-modal').removeClass('active');
                try {
                    const config = await API.config.get('docsUrl');
                    const docsUrl = config?.value || 'https://gitee.com/changenen/di-da-web';
                    window.open(docsUrl, '_blank');
                } catch (e) {
                    Utils.showToast(typeof I18n !== 'undefined' && I18n.getLang() === 'en' 
                        ? 'Failed to get docs URL, using default' 
                        : '获取文档链接失败，使用默认地址', 'warning');
                    window.open('https://gitee.com/changenen/di-da-web', '_blank');
                }
            });
            
            $(document).on('click', '#support-about', async () => {
                $('#support-modal').removeClass('active');
                // 获取版本信息
                try {
                    const v = await API.versions.latest();
                    if (v && v.version) {
                        $('#app-version-info').text(v.version);
                    }
                } catch (e) {}
                $('#support-about-modal').addClass('active');
            });
        }
    },
    
    open() {
        this.ensureModal();
        $('#support-modal').addClass('active');
    }
};

// 工具函数
const Utils = {
    // 格式化日期
    formatDate(date, format = 'YYYY-MM-DD') {
        const d = new Date(date);
        const year = d.getFullYear();
        const month = String(d.getMonth() + 1).padStart(2, '0');
        const day = String(d.getDate()).padStart(2, '0');
        const hours = String(d.getHours()).padStart(2, '0');
        const minutes = String(d.getMinutes()).padStart(2, '0');
        
        return format
            .replace('YYYY', year)
            .replace('MM', month)
            .replace('DD', day)
            .replace('HH', hours)
            .replace('mm', minutes);
    },
    
    // 格式化时长（支持国际化）
    formatDuration(minutes) {
        // 支持小数，保留1位小数
        const mins = parseFloat(minutes) || 0;
        const isEnglish = typeof I18n !== 'undefined' && I18n.getLang() === 'en';
        
        if (mins < 1) {
            const secs = Math.round(mins * 60);
            return isEnglish ? `${secs}s` : `${secs}秒`;
        }
        if (mins < 60) {
            // 小于60分钟，显示分钟（保留1位小数）
            return isEnglish ? `${mins.toFixed(1)} min` : `${mins.toFixed(1)}分钟`;
        }
        const hours = Math.floor(mins / 60);
        const remainMins = mins % 60;
        if (isEnglish) {
            return remainMins > 0 ? `${hours}h ${remainMins.toFixed(1)}m` : `${hours}h`;
        }
        return remainMins > 0 ? `${hours}小时${remainMins.toFixed(1)}分钟` : `${hours}小时`;
    },
    
    // 格式化专注分钟（保留2位小数）
    formatFocusMinutes(minutes) {
        const mins = parseFloat(minutes) || 0;
        return mins.toFixed(2);
    },
    
    // 格式化倒计时
    formatCountdown(seconds) {
        const mins = Math.floor(seconds / 60);
        const secs = seconds % 60;
        return `${String(mins).padStart(2, '0')}:${String(secs).padStart(2, '0')}`;
    },
    
    // 获取今天的日期字符串
    today() {
        return this.formatDate(new Date());
    },
    
    // 获取本周开始日期
    weekStart() {
        const now = new Date();
        const day = now.getDay() || 7;
        now.setDate(now.getDate() - day + 1);
        return this.formatDate(now);
    },
    
    // 显示提示
    showToast(message, type = 'info') {
        const safeMessage = message && String(message).trim() ? String(message) : '操作成功';
        const toast = $(`
            <div class="toast toast-${type}">
                <i class="fas fa-${type === 'success' ? 'check-circle' : type === 'error' ? 'exclamation-circle' : 'info-circle'}"></i>
                <span style="color:#333;font-size:0.95rem;"></span>
            </div>
        `);
        toast.find('span').text(safeMessage);
        
        if (!$('#toast-container').length) {
            $('body').append('<div id="toast-container"></div>');
        }
        
        $('#toast-container').append(toast);
        
        setTimeout(() => toast.addClass('show'), 10);
        setTimeout(() => {
            toast.removeClass('show');
            setTimeout(() => toast.remove(), 300);
        }, 3000);
    },
    
    // 显示确认对话框（支持国际化）
    confirm(message) {
        const isEnglish = typeof I18n !== 'undefined' && I18n.getLang() === 'en';
        const cancelText = isEnglish ? 'Cancel' : '取消';
        const confirmText = isEnglish ? 'Confirm' : '确定';
        
        return new Promise((resolve) => {
            const modal = $(`
                <div class="modal active" id="confirm-modal">
                    <div class="modal-content" style="max-width: 400px;">
                        <div class="modal-body text-center">
                            <p style="margin-bottom: 20px; font-size: 1.1rem;">${message}</p>
                            <div class="flex gap-10" style="justify-content: center;">
                                <button class="btn btn-outline" id="confirm-cancel">${cancelText}</button>
                                <button class="btn btn-primary" id="confirm-ok">${confirmText}</button>
                            </div>
                        </div>
                    </div>
                </div>
            `);
            
            $('body').append(modal);
            
            modal.find('#confirm-ok').on('click', () => {
                modal.remove();
                resolve(true);
            });
            
            modal.find('#confirm-cancel').on('click', () => {
                modal.remove();
                resolve(false);
            });
        });
    }
};

// 认证管理
const Auth = {
    getToken() {
        return localStorage.getItem('token');
    },
    
    getUser() {
        const userStr = localStorage.getItem('user');
        return userStr ? JSON.parse(userStr) : null;
    },
    
    isLoggedIn() {
        return !!this.getToken();
    },
    
    setAuth(token, user) {
        localStorage.setItem('token', token);
        localStorage.setItem('user', JSON.stringify(user));
    },
    
    clearAuth() {
        localStorage.removeItem('token');
        localStorage.removeItem('user');
    },
    
    logout() {
        this.clearAuth();
        window.location.href = '/login.html';
    },
    
    requireAuth() {
        if (!this.isLoggedIn()) {
            window.location.href = '/login.html';
            return false;
        }
        return true;
    },
    
    getAuthHeaders() {
        const token = this.getToken();
        const headers = {
            'Content-Type': 'application/json'
        };
        if (token) {
            headers['Authorization'] = 'Bearer ' + token;
        }
        return headers;
    }
};

// API 服务
const API = {
    request(method, url, data = null) {
        return new Promise((resolve, reject) => {
            const token = Auth.getToken();
            const options = {
                url: CONFIG.API_BASE + url,
                method: method,
                contentType: 'application/json',
                headers: token ? { 'Authorization': 'Bearer ' + token } : {},
                success: resolve,
                error: (xhr) => {
                    console.error('API Error:', xhr);
                    
                    // 401 未授权，跳转登录
                    if (xhr.status === 401) {
                        Auth.logout();
                        return;
                    }
                    
                    try {
                        const response = JSON.parse(xhr.responseText);
                        reject(response.message || '请求失败');
                    } catch {
                        reject('请求失败');
                    }
                }
            };
            
            if (data && method !== 'GET') {
                options.data = JSON.stringify(data);
            }
            
            if (data && method === 'GET') {
                options.data = data;
            }
            
            $.ajax(options);
        });
    },
    
    get(url, params = {}) {
        return this.request('GET', url, params);
    },
    
    post(url, data = {}) {
        return this.request('POST', url, data);
    },
    
    put(url, data = {}) {
        return this.request('PUT', url, data);
    },
    
    delete(url) {
        return this.request('DELETE', url);
    },
    
    // 任务相关
    tasks: {
        getAll: () => API.get('/tasks', { userId: UserState.getUserId() }),
        getById: (id) => API.get(`/tasks/${id}`),
        getByStatus: (status) => API.get(`/tasks/status/${status}`, { userId: UserState.getUserId() }),
        create: (task) => API.post('/tasks', { ...task, userId: UserState.getUserId() }),
        update: (id, task) => API.put(`/tasks/${id}`, task),
        complete: (id) => API.put(`/tasks/${id}/complete`),
        delete: (id) => API.delete(`/tasks/${id}`),
        getStats: () => API.get('/tasks/stats', { userId: UserState.getUserId() })
    },
    
    // 习惯相关
    habits: {
        getAll: () => API.get('/habits', { userId: UserState.getUserId() }),
        getActive: () => API.get('/habits/active', { userId: UserState.getUserId() }),
        getById: (id) => API.get(`/habits/${id}`),
        create: (habit) => API.post('/habits', { ...habit, userId: UserState.getUserId() }),
        createFromTemplate: (templateId) => API.post(`/habits/from-template/${templateId}?userId=${UserState.getUserId()}`),
        update: (id, habit) => API.put(`/habits/${id}`, habit),
        delete: (id) => API.delete(`/habits/${id}`),
        checkin: (id, note, mood) => API.post(`/habits/${id}/checkin?userId=${UserState.getUserId()}`, { note, mood }),
        getHistory: (id, start, end) => API.get(`/habits/${id}/history`, { userId: UserState.getUserId(), start, end }),
        getTodayCheckins: () => API.get('/habits/checkins/today', { userId: UserState.getUserId() }),
        getCheckinsByRange: (userId, start, end) => API.get('/habits/checkins/range', { userId, start, end }),
        getTemplates: () => API.get('/habits/templates'),
        getTemplatesByCategory: (category) => API.get(`/habits/templates/category/${category}`)
    },
    
    // 番茄钟相关
    pomodoro: {
        getAll: () => API.get('/pomodoro', { userId: UserState.getUserId() }),
        getToday: () => API.get('/pomodoro/today', { userId: UserState.getUserId() }),
        getByDate: (date) => API.get('/pomodoro/date', { userId: UserState.getUserId(), date }),
        getById: (id) => API.get(`/pomodoro/${id}`),
        startFocus: (data) => API.post(`/pomodoro/start/focus?userId=${UserState.getUserId()}`, data),
        startBreak: (longBreak) => API.post(`/pomodoro/start/break?userId=${UserState.getUserId()}&longBreak=${longBreak || false}`),
        complete: (id, actualSeconds) => API.put(`/pomodoro/${id}/complete?actualSeconds=${actualSeconds || ''}`),
        cancel: (id) => API.put(`/pomodoro/${id}/cancel`),
        getTodayStats: () => API.get('/pomodoro/stats/today', { userId: UserState.getUserId() }),
        getStatsByDate: (date) => API.get('/pomodoro/stats/date', { userId: UserState.getUserId(), date }),
        getSettings: () => API.get('/pomodoro/settings')
    },
    
    // 提醒相关
    reminders: {
        getAll: () => API.get('/reminders', { userId: UserState.getUserId() }),
        getById: (id) => API.get(`/reminders/${id}`),
        create: (reminder) => API.post('/reminders', { ...reminder, userId: UserState.getUserId() }),
        createTaskReminder: (taskId, reminderTime, advanceMinutes, persistent) => 
            API.post(`/reminders/task?userId=${UserState.getUserId()}&taskId=${taskId}&reminderTime=${reminderTime}&advanceMinutes=${advanceMinutes || ''}&persistent=${persistent || false}`),
        createEbbinghaus: (relatedType, relatedId, baseDate) =>
            API.post(`/reminders/ebbinghaus?userId=${UserState.getUserId()}&relatedType=${relatedType}&relatedId=${relatedId}&baseDate=${baseDate}`),
        update: (id, reminder) => API.put(`/reminders/${id}`, reminder),
        delete: (id) => API.delete(`/reminders/${id}`),
        getEbbinghausIntervals: () => API.get('/reminders/ebbinghaus/intervals')
    },
    
    // 统计相关
    statistics: {
        getToday: () => API.get('/statistics/today', { userId: UserState.getUserId() }),
        getRange: (start, end) => API.get('/statistics/range', { userId: UserState.getUserId(), start, end }),
        getOverview: () => API.get('/statistics/overview', { userId: UserState.getUserId() }),
        getWeeklyTrend: () => API.get('/statistics/trend/weekly', { userId: UserState.getUserId() }),
        getHabitCalendar: (year, month) => API.get('/statistics/habit-calendar', { userId: UserState.getUserId(), year, month }),
        refresh: (date) => API.post(`/statistics/refresh?userId=${UserState.getUserId()}${date ? `&date=${date}` : ''}`)
    },
    
    // 导出相关
    export: {
        habits: async () => {
            try {
                const token = Auth.getToken();
                const url = `${CONFIG.API_BASE}/export/habits?userId=${UserState.getUserId()}`;
                if (token) {
                    const xhr = new XMLHttpRequest();
                    xhr.open('GET', url, true);
                    xhr.setRequestHeader('Authorization', 'Bearer ' + token);
                    xhr.responseType = 'blob';
                    xhr.onload = function() {
                        if (this.status === 200) {
                            const blob = new Blob([this.response], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' });
                            const url = URL.createObjectURL(blob);
                            const a = document.createElement('a');
                            a.href = url;
                            a.download = `habits_${new Date().toISOString().split('T')[0]}.xlsx`;
                            document.body.appendChild(a);
                            a.click();
                            setTimeout(() => {
                                document.body.removeChild(a);
                                URL.revokeObjectURL(url);
                            }, 100);
                        }
                    };
                    xhr.send();
                }
            } catch (error) {
                console.error('导出失败:', error);
                Utils.showToast('导出失败', 'error');
            }
        },
        checkins: async (start, end) => {
            try {
                const token = Auth.getToken();
                const url = `${CONFIG.API_BASE}/export/checkins?userId=${UserState.getUserId()}&start=${start}&end=${end}`;
                if (token) {
                    const xhr = new XMLHttpRequest();
                    xhr.open('GET', url, true);
                    xhr.setRequestHeader('Authorization', 'Bearer ' + token);
                    xhr.responseType = 'blob';
                    xhr.onload = function() {
                        if (this.status === 200) {
                            const blob = new Blob([this.response], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' });
                            const url = URL.createObjectURL(blob);
                            const a = document.createElement('a');
                            a.href = url;
                            a.download = `checkins_${start}_${end}.xlsx`;
                            document.body.appendChild(a);
                            a.click();
                            setTimeout(() => {
                                document.body.removeChild(a);
                                URL.revokeObjectURL(url);
                            }, 100);
                        }
                    };
                    xhr.send();
                }
            } catch (error) {
                console.error('导出失败:', error);
                Utils.showToast('导出失败', 'error');
            }
        },
        pomodoro: async (start, end) => {
            try {
                const token = Auth.getToken();
                const url = `${CONFIG.API_BASE}/export/pomodoro?userId=${UserState.getUserId()}&start=${start}&end=${end}`;
                if (token) {
                    const xhr = new XMLHttpRequest();
                    xhr.open('GET', url, true);
                    xhr.setRequestHeader('Authorization', 'Bearer ' + token);
                    xhr.responseType = 'blob';
                    xhr.onload = function() {
                        if (this.status === 200) {
                            const blob = new Blob([this.response], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' });
                            const url = URL.createObjectURL(blob);
                            const a = document.createElement('a');
                            a.href = url;
                            a.download = `pomodoro_${start}_${end}.xlsx`;
                            document.body.appendChild(a);
                            a.click();
                            setTimeout(() => {
                                document.body.removeChild(a);
                                URL.revokeObjectURL(url);
                            }, 100);
                        }
                    };
                    xhr.send();
                }
            } catch (error) {
                console.error('导出失败:', error);
                Utils.showToast('导出失败', 'error');
            }
        },
        tasks: async (start, end) => {
            try {
                const token = Auth.getToken();
                const url = `${CONFIG.API_BASE}/export/tasks?userId=${UserState.getUserId()}&start=${start}&end=${end}`;
                if (token) {
                    const xhr = new XMLHttpRequest();
                    xhr.open('GET', url, true);
                    xhr.setRequestHeader('Authorization', 'Bearer ' + token);
                    xhr.responseType = 'blob';
                    xhr.onload = function() {
                        if (this.status === 200) {
                            const blob = new Blob([this.response], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' });
                            const url = URL.createObjectURL(blob);
                            const a = document.createElement('a');
                            a.href = url;
                            a.download = `tasks_${start}_${end}.xlsx`;
                            document.body.appendChild(a);
                            a.click();
                            setTimeout(() => {
                                document.body.removeChild(a);
                                URL.revokeObjectURL(url);
                            }, 100);
                        }
                    };
                    xhr.send();
                }
            } catch (error) {
                console.error('导出失败:', error);
                Utils.showToast('导出失败', 'error');
            }
        }
    },
    
    // 节假日相关
    holidays: {
        getByYear: (year) => API.get(`/holidays/year/${year}`),
        getByRange: (startDate, endDate) => API.get('/holidays/range', { startDate, endDate })
    },
    
    // 用户相关
    users: {
        getMe: () => API.get('/users/me'),
        getById: (id) => API.get(`/users/${id}`),
        update: (id, data) => API.put(`/users/${id}`, data),
        changePassword: (id, oldPassword, newPassword) => API.put(`/users/${id}/password`, { oldPassword, newPassword })
    },
    
    // 文件上传相关
    upload: {
        avatar: (formData) => {
            return new Promise((resolve, reject) => {
                const token = Auth.getToken();
                $.ajax({
                    url: CONFIG.API_BASE + '/upload/avatar',
                    type: 'POST',
                    data: formData,
                    processData: false,
                    contentType: false,
                    headers: token ? { 'Authorization': 'Bearer ' + token } : {},
                    success: resolve,
                    error: (xhr) => {
                        console.error('Upload Error:', xhr);
                        try {
                            const response = JSON.parse(xhr.responseText);
                            reject(response);
                        } catch {
                            reject({ message: '上传失败' });
                        }
                    }
                });
            });
        },
        file: (formData) => {
            return new Promise((resolve, reject) => {
                const token = Auth.getToken();
                $.ajax({
                    url: CONFIG.API_BASE + '/upload/file',
                    type: 'POST',
                    data: formData,
                    processData: false,
                    contentType: false,
                    headers: token ? { 'Authorization': 'Bearer ' + token } : {},
                    success: resolve,
                    error: (xhr) => {
                        console.error('Upload Error:', xhr);
                        try {
                            const response = JSON.parse(xhr.responseText);
                            reject(response);
                        } catch {
                            reject({ message: '上传失败' });
                        }
                    }
                });
            });
        }
    }
};

// 系统配置
API.config = {
    get: (key) => API.get(`/config/${key}`),
    getAll: () => API.get('/config')
};

// 版本信息
API.versions = {
    latest: () => API.get('/versions/latest')
};

// 本地存储
const Storage = {
    get(key) {
        try {
            const value = localStorage.getItem(key);
            return value ? JSON.parse(value) : null;
        } catch {
            return null;
        }
    },
    
    set(key, value) {
        try {
            localStorage.setItem(key, JSON.stringify(value));
        } catch (e) {
            console.error('Storage error:', e);
        }
    },
    
    remove(key) {
        localStorage.removeItem(key);
    },
    
    clear() {
        localStorage.clear();
    }
};

// 用户状态
const UserState = {
    getUserId() {
        const user = Auth.getUser();
        return user ? user.id : null;
    },
    
    getUser() {
        return Auth.getUser();
    },
    
    getNickname() {
        const user = this.getUser();
        return user ? (user.nickname || user.username) : '用户';
    }
};

// 导航栏切换组件
const NavbarToggle = {
    $navbar: null,
    $toggleBtn: null,
    $floatingBtn: null,
    storageKey: 'navbarHidden',
    initialized: false,
    
    init() {
        this.$navbar = $('.navbar');
        this.$toggleBtn = $('#menuToggle');
        
        if (this.$navbar.length === 0) return;
        
        this.createFloatingBtn();
        
        const isHidden = localStorage.getItem(this.storageKey) === 'true';
        if (isHidden) {
            this.hide();
        }
        
        this.bindEvents();
        this.initialized = true;
    },
    
    createFloatingBtn() {
        if ($('#navbarFloatingBtn').length > 0) {
            this.$floatingBtn = $('#navbarFloatingBtn');
            return;
        }
        
        $('body').append(`
            <button class="navbar-toggle-btn" id="navbarFloatingBtn" title="显示导航栏">
                <i class="fas fa-chevron-down"></i>
            </button>
        `);
        this.$floatingBtn = $('#navbarFloatingBtn');
    },
    
    bindEvents() {
        const self = this;
        
        if (this.$toggleBtn.length > 0) {
            this.$toggleBtn.on('click', function() {
                self.toggle();
            });
        }
        
        if (this.$floatingBtn && this.$floatingBtn.length > 0) {
            this.$floatingBtn.on('click', function() {
                self.show();
            });
        }
    },
    
    toggle() {
        if (this.$navbar.hasClass('navbar-hidden')) {
            this.show();
        } else {
            this.hide();
        }
    },
    
    show() {
        if (!this.$navbar || this.$navbar.length === 0) return;
        this.$navbar.removeClass('navbar-hidden');
        if (this.$floatingBtn && this.$floatingBtn.length > 0) {
            this.$floatingBtn.removeClass('visible');
        }
        if (this.$toggleBtn && this.$toggleBtn.length > 0) {
            this.$toggleBtn.removeClass('active');
        }
        localStorage.setItem(this.storageKey, 'false');
    },
    
    hide() {
        if (!this.$navbar || this.$navbar.length === 0) return;
        this.$navbar.addClass('navbar-hidden');
        if (this.$floatingBtn && this.$floatingBtn.length > 0) {
            this.$floatingBtn.addClass('visible');
        }
        if (this.$toggleBtn && this.$toggleBtn.length > 0) {
            this.$toggleBtn.addClass('active');
        }
        localStorage.setItem(this.storageKey, 'true');
    },
    
    isHidden() {
        return this.$navbar && this.$navbar.hasClass('navbar-hidden');
    }
};

function initMenuToggle() {
    NavbarToggle.init();
}

// 页面初始化
$(document).ready(function() {
    // 检查登录状态（登录页面除外）
    const isLoginPage = window.location.pathname.endsWith('login.html');
    if (!isLoginPage) {
        if (!Auth.requireAuth()) {
            return;
        }
        
        // 初始化语言切换器
        if (typeof LangSwitcher !== 'undefined') {
            LangSwitcher.init();
        }
        
        // 初始化头像右键菜单
        AvatarContextMenu.init();
        
        // 加载最新版本号徽标（统一插入在品牌文字后，确保各页面一致）
        (async () => {
            try {
                const v = await API.versions.latest();
                if (v && v.version) {
                    const $brand = $('.navbar-brand');
                    if ($brand.length) {
                        const $brandText = $brand.find('span').first();
                        if (!$brand.find('.version-badge').length) {
                            const $badge = $(`<span class="version-badge" title="${v.title || ''}"></span>`);
                            $brandText.after($badge);
                        }
                        // 统一位置：放在品牌文字后面
                        $brand.find('.version-badge').insertAfter($brandText).text(v.version);
                    }
                }
            } catch (e) {}
        })();
        
        const bust = Storage.get('globalCacheBust');
        if (bust && bust.active && Date.now() < bust.expire) {
            if ('caches' in window) {
                caches.keys().then(names => {
                    names.forEach(name => caches.delete(name));
                });
            }
        } else if (bust && Date.now() >= bust.expire) {
            Storage.remove('globalCacheBust');
        }
        
        // 更新页面翻译
        if (typeof I18n !== 'undefined') {
            I18n.updatePageTranslations();
        }
    }
    
    // 初始化导航高亮
    const currentPage = window.location.pathname.split('/').pop() || 'index.html';
    $(`.nav-menu a[href="${currentPage}"]`).addClass('active');
    
    // 更新用户信息显示
    const updateNavUser = (currentUser) => {
        if (!currentUser) {
            return;
        }
        const fullName = currentUser.nickname || currentUser.username;
        $('.user-name').text(fullName.length > 8 ? fullName.substring(0, 8) + '...' : fullName);
        $('.user-name').attr('title', fullName.length > 8 ? fullName : '');
        
        const avatarEl = $('.user-avatar');
        if (currentUser.avatar) {
            const avatarSrc = currentUser.avatar + (currentUser.avatar.includes('?') ? '&' : '?') + 't=' + Date.now();
            avatarEl.html(`<img src="${avatarSrc}" alt="头像" style="width:100%;height:100%;object-fit:cover;border-radius:50%;" onerror="this.parentElement.innerHTML='${fullName.charAt(0).toUpperCase()}'">`);
        } else {
            avatarEl.text(fullName.charAt(0).toUpperCase());
        }
    };
    
    const user = Auth.getUser();
    if (user) {
        updateNavUser(user);
        applyNavMenuPreferences(user);
        API.users.getMe()
            .then((freshUser) => {
                Auth.setAuth(Auth.getToken(), freshUser);
                updateNavUser(freshUser);
                applyNavMenuPreferences(freshUser);
            })
            .catch(() => {});
    }
    
    // 添加Toast样式
    if (!$('#toast-styles').length) {
        $('head').append(`
            <style id="toast-styles">
                #toast-container {
                    position: fixed;
                    top: 20px;
                    right: 20px;
                    z-index: 9999;
                    display: flex;
                    flex-direction: column;
                    gap: 10px;
                }
                .toast {
                    display: flex;
                    align-items: center;
                    gap: 10px;
                    padding: 12px 20px;
                    background: white;
                    border-radius: 8px;
                    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
                    transform: translateX(100%);
                    opacity: 0;
                    transition: all 0.3s ease;
                }
                .toast.show {
                    transform: translateX(0);
                    opacity: 1;
                }
                .toast-success { border-left: 4px solid #4caf50; }
                .toast-error { border-left: 4px solid #f44336; }
                .toast-info { border-left: 4px solid #2196f3; }
                .toast-success i { color: #4caf50; }
                .toast-error i { color: #f44336; }
                .toast-info i { color: #2196f3; }
            </style>
        `);
    }
});

// 退出登录
function handleLogout() {
    Auth.logout();
}
