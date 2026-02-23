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
        refresh: () => API.post(`/statistics/refresh?userId=${UserState.getUserId()}`)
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
        $('.user-name').text(currentUser.nickname || currentUser.username);
        const avatarEl = $('.user-avatar');
        if (currentUser.avatar) {
            const avatarSrc = currentUser.avatar + (currentUser.avatar.includes('?') ? '&' : '?') + 't=' + Date.now();
            avatarEl.html(`<img src="${avatarSrc}" alt="头像" style="width:100%;height:100%;object-fit:cover;border-radius:50%;" onerror="this.parentElement.innerHTML='${(currentUser.nickname || currentUser.username).charAt(0).toUpperCase()}'">`);
        } else {
            avatarEl.text((currentUser.nickname || currentUser.username).charAt(0).toUpperCase());
        }
    };
    
    const user = Auth.getUser();
    if (user) {
        updateNavUser(user);
        API.users.getMe()
            .then((freshUser) => {
                Auth.setAuth(Auth.getToken(), freshUser);
                updateNavUser(freshUser);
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
