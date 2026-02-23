/**
 * TaskFlow 国际化模块
 * 支持中英文切换
 */
const I18n = {
    // 当前语言
    currentLang: 'zh-CN',
    
    // 支持的语言
    supportedLangs: ['zh-CN', 'en'],
    
    // 语言包
    translations: {
        'zh-CN': {
            // 通用
            common: {
                save: '保存',
                cancel: '取消',
                confirm: '确定',
                delete: '删除',
                edit: '编辑',
                add: '添加',
                close: '关闭',
                loading: '加载中...',
                success: '成功',
                error: '错误',
                warning: '警告',
                info: '提示',
                logout: '退出',
                profile: '个人信息',
                freeBadge: '免费版',
                freeBanner: '<strong>TaskFlow 完全免费</strong> · 无广告 · 无隐藏收费 · 所有功能永久开放',
                forceRefresh: '强制刷新缓存',
                forceRefreshConfirm: '确定要强制刷新页面缓存吗？这将重新加载所有资源。',
                forceRefreshSuccess: '缓存已清除，页面即将刷新...',
                viewProfile: '查看个人信息',
                refreshCache: '刷新缓存'
            },
            
            // 导航
            nav: {
                tasks: '任务',
                focus: '专注',
                habits: '习惯',
                statistics: '统计',
                reminders: '提醒',
                updates: '更新',
                feedback: '反馈'
            },
            
            // 导航提示
            navTips: {
                tasks: '管理待办任务，设置优先级和截止日期',
                focus: '番茄工作法专注计时，提升工作效率',
                habits: '养成好习惯，每日打卡记录进度',
                statistics: '数据可视化分析，查看任务完成情况',
                reminders: '设置提醒事项，避免遗忘重要事件',
                updates: '查看系统版本更新历史和新功能',
                feedback: '提交问题反馈或功能建议'
            },
            
            // 登录页
            login: {
                title: 'TaskFlow',
                subtitle: '专业任务管理平台，让工作更高效',
                freeBadge: '完全免费 · 无广告 · 永久免费',
                username: '用户名',
                password: '密码',
                rememberMe: '记住我',
                forgotPassword: '忘记密码？',
                loginBtn: '登录',
                registerBtn: '注册',
                noAccount: '还没有账号？',
                hasAccount: '已有账号？',
                registerNow: '立即注册',
                backToLogin: '返回登录',
                nickname: '昵称（可选）',
                confirmPassword: '确认密码',
                passwordMismatch: '两次输入的密码不一致',
                networkError: '网络错误，请稍后重试',
                loginFailed: '登录失败',
                registerFailed: '注册失败',
                secureEncryption: '安全加密',
                cloudSync: '云端同步',
                multiDevice: '多端支持'
            },
            
            // 任务页
            tasks: {
                title: '任务列表',
                addTask: '添加任务',
                editTask: '编辑任务',
                taskTitle: '任务标题',
                taskTitlePlaceholder: '输入任务标题...',
                taskDesc: '任务描述',
                taskDescPlaceholder: '输入任务描述...',
                priority: '优先级',
                dueDate: '截止时间',
                priorityLow: '低优先级',
                priorityNormal: '普通',
                priorityHigh: '高优先级',
                priorityUrgent: '紧急',
                filterAll: '全部',
                filterPending: '待办',
                filterInProgress: '进行中',
                filterCompleted: '已完成',
                emptyTitle: '暂无任务',
                emptySubtitle: '点击上方按钮添加新任务',
                todayTasks: '今日任务',
                pending: '待完成',
                overdue: '已逾期',
                completed: '已完成',
                taskCompleted: '任务已完成',
                taskCreated: '任务已创建',
                taskUpdated: '任务已更新',
                taskDeleted: '任务已删除',
                confirmDelete: '确定删除此任务？',
                loadFailed: '加载任务失败',
                saveFailed: '保存失败',
                deleteFailed: '删除失败',
                titleRequired: '请输入任务标题'
            },
            
            // 习惯页
            habits: {
                title: '我的习惯',
                addHabit: '添加习惯',
                editHabit: '编辑习惯',
                templates: '习惯模板',
                habitName: '习惯名称',
                habitNamePlaceholder: '输入习惯名称...',
                icon: '图标',
                color: '颜色',
                description: '描述',
                descriptionPlaceholder: '习惯描述...',
                frequency: '频率',
                frequencyDaily: '每天',
                frequencyWeekly: '每周',
                frequencyMonthly: '每月',
                targetDays: '目标天数',
                totalHabits: '习惯总数',
                todayCheckin: '今日打卡',
                longestStreak: '最长连续',
                completionRate: '完成率',
                checked: '已打卡',
                consecutiveDays: '连续 {days} 天',
                checkinSuccess: '打卡成功！',
                todayMood: '今天的心情',
                moodGreat: '😊 很棒',
                moodGood: '🙂 还行',
                moodNormal: '😐 一般',
                moodTired: '😫 累了',
                noteOptional: '备注（可选）',
                notePlaceholder: '记录一下...',
                done: '完成',
                calendar: '打卡日历',
                exportData: '导出数据',
                checkinLog: '打卡日志',
                refresh: '刷新',
                selectHabitOrDate: '请选择一个习惯或点击日历中的日期查看打卡日志',
                noCheckinRecords: '本月暂无打卡记录',
                emptyTitle: '还没有习惯',
                emptySubtitle: '从模板选择或创建自定义习惯开始你的成长之旅',
                selectTemplate: '选择习惯模板',
                startFocus: '开始专注',
                confirmDeleteHabit: '确定要删除习惯 "{name}" 吗？',
                loadCheckinFailed: '加载打卡日志失败',
                habitNotFound: '习惯信息不存在',
                habitCreated: '习惯已创建',
                habitUpdated: '习惯已更新',
                habitDeleted: '习惯已删除',
                habitAdded: '习惯已添加',
                loadFailed: '加载习惯失败',
                checkinFailed: '打卡失败',
                saveFailed: '保存失败',
                deleteFailed: '删除失败',
                addFailed: '添加失败',
                nameRequired: '请输入习惯名称'
            },
            
            // 番茄钟页
            pomodoro: {
                title: '番茄专注',
                readyToFocus: '准备专注',
                focusing: '专注中...',
                paused: '已暂停',
                shortBreak: '短休息',
                longBreak: '长休息',
                startFocus: '开始专注',
                pause: '暂停',
                resume: '继续',
                stop: '结束',
                whiteNoise: '白噪音',
                preview: '试听',
                stopPreview: '停止',
                noiseNone: '无',
                noiseRain: '雨声',
                noiseForest: '森林',
                noiseOcean: '海浪',
                noiseFire: '壁炉',
                noiseCafe: '咖啡馆',
                focusMinutes: '专注分钟',
                completedPomodoros: '完成番茄',
                todayRecord: '今日记录',
                noRecord: '暂无专注记录',
                selectTask: '选择专注任务（可选）',
                taskNamePlaceholder: '输入任务名称...',
                focusDuration: '专注时长',
                minutes15: '15 分钟',
                minutes25: '25 分钟（标准）',
                minutes30: '30 分钟',
                minutes45: '45 分钟',
                minutes60: '60 分钟',
                minutes90: '90 分钟',
                custom: '自定义...',
                customDuration: '自定义时长（分钟，支持小数如0.1=6秒）',
                customPlaceholder: '输入分钟数',
                skip: '跳过',
                confirmStart: '开始专注',
                focusComplete: '专注完成！',
                greatJob: '做得太棒了，继续保持！',
                thisFocus: '本次专注(分钟)',
                todayComplete: '今日完成(个)',
                whatNext: '接下来想做什么？',
                takeBreak: '休息一下',
                continueNext: '继续专注',
                cancelAction: '取消',
                startNextRound: '开始下一轮',
                longBreakMinutes: '{minutes}分钟长休息',
                shortBreakMinutes: '{minutes}分钟短休息',
                readyForNext: '准备好了吗？开始新一轮专注吧！',
                notificationTitle: '专注完成！',
                notificationBody: '太棒了！你完成了 {minutes} 分钟的专注',
                startFailed: '启动失败',
                saveFailed: '保存失败',
                invalidDuration: '请输入有效的时长',
                selectNoiseFirst: '请先选择一个白噪音'
            },
            
            // 统计页
            statistics: {
                title: '数据统计',
                todayOverview: '今日概览',
                totalTasks: '总任务数',
                completed: '已完成',
                weekFocus: '本周专注(分钟)',
                completionRate: '完成率',
                focusMinutes: '专注分钟',
                habitCheckins: '习惯打卡',
                completedTasks: '完成任务',
                weeklyTrend: '本周趋势',
                focusDistribution: '专注时间分布',
                dataExport: '数据导出',
                exportHabits: '导出习惯',
                exportCheckins: '导出打卡记录',
                exportPomodoro: '导出专注记录',
                exportTasks: '导出任务',
                exportData: '导出数据',
                startDate: '开始日期',
                endDate: '结束日期',
                exporting: '正在导出...',
                selectDateRange: '请选择日期范围',
                loadFailed: '加载统计数据失败'
            },
            
            // 提醒页
            reminders: {
                title: '智能提醒',
                myReminders: '我的提醒',
                addReminder: '添加提醒',
                reminderType: '提醒类型',
                relatedType: '关联类型',
                reminderTime: '提醒时间',
                advanceReminder: '提前提醒',
                noAdvance: '不提前',
                advance5min: '提前5分钟',
                advance15min: '提前15分钟',
                advance30min: '提前30分钟',
                advance1hour: '提前1小时',
                advance1day: '提前1天',
                reminderMethod: '提醒方式',
                methodNotification: '应用通知',
                methodPersistent: '持续提醒',
                methodEmail: '邮件提醒',
                persistentReminder: '持续提醒（响铃直到处理）',
                typeOnce: '单次提醒',
                typeRepeat: '重复提醒',
                typeEbbinghaus: '艾宾浩斯提醒',
                typeLocation: '位置提醒',
                relatedTask: '任务',
                relatedHabit: '习惯',
                relatedPomodoro: '专注',
                baseDate: '基准日期',
                baseDateTip: '系统将根据艾宾浩斯曲线自动设置复习提醒',
                locationName: '位置名称',
                locationPlaceholder: '例如：公司、家',
                locationTip: '到达该位置时触发提醒（需要移动端支持）',
                filterAll: '全部',
                filterOnce: '普通提醒',
                filterRepeat: '重复提醒',
                filterEbbinghaus: '艾宾浩斯',
                filterLocation: '位置提醒',
                persistent: '持续',
                reviewNumber: '第{n}次复习',
                emptyTitle: '暂无提醒',
                emptySubtitle: '创建提醒，不错过重要事项',
                confirmDelete: '确定删除此提醒？',
                reminderCreated: '提醒已创建',
                reminderUpdated: '提醒已更新',
                reminderDeleted: '提醒已删除',
                loadFailed: '加载提醒失败',
                saveFailed: '保存失败',
                deleteFailed: '删除失败',
                ebbinghausTitle: '艾宾浩斯记忆曲线',
                ebbinghausDesc: '基于艾宾浩斯遗忘曲线，在最佳时间点提醒复习，帮助长期记忆。',
                day1: '1天',
                day2: '2天',
                day4: '4天',
                day7: '7天',
                day15: '15天',
                day30: '30天',
                review1: '第一次复习',
                review2: '第二次复习',
                review3: '第三次复习',
                review4: '第四次复习',
                review5: '第五次复习',
                review6: '第六次复习'
            },
            
            // 个人信息页
            profile: {
                title: '个人信息',
                avatar: '头像',
                changeAvatar: '更换头像',
                nickname: '昵称',
                nicknamePlaceholder: '输入昵称',
                email: '邮箱',
                emailPlaceholder: '输入邮箱',
                wechatId: '微信OpenID',
                wechatPlaceholder: '用于微信提醒推送',
                saveInfo: '保存信息',
                changePassword: '修改密码',
                currentPassword: '当前密码',
                newPassword: '新密码',
                confirmNewPassword: '确认新密码',
                updatePassword: '更新密码',
                passwordMismatch: '两次输入的新密码不一致',
                fillAllFields: '请填写所有密码字段',
                infoUpdated: '信息已更新',
                passwordUpdated: '密码已更新',
                updateFailed: '更新失败',
                uploadFailed: '上传失败'
            },
            
            // 反馈页
            feedback: {
                title: '用户反馈',
                subtitle: '遇到问题或有建议？请告诉我们，我们会尽快处理',
                submitFeedback: '提交反馈',
                feedbackType: '反馈类型',
                typeBug: '问题反馈',
                typeFeature: '功能建议',
                typeQuestion: '使用问题',
                typeOther: '其他',
                content: '反馈内容',
                contentPlaceholder: '请描述您的问题或建议...',
                titlePlaceholder: '请简要描述您的问题或建议',
                contact: '联系方式（可选）',
                contactPlaceholder: '邮箱或手机号',
                priority: '优先级',
                priorityNormal: '一般',
                priorityHigh: '重要',
                priorityUrgent: '紧急',
                myFeedback: '我的反馈',
                submit: '提交',
                emptyTitle: '暂无反馈记录',
                emptySubtitle: '提交您的建议，帮助我们改进',
                submitSuccess: '反馈已提交，感谢您的建议！',
                submitFailed: '提交失败',
                contentRequired: '请输入反馈内容',
                titleRequired: '请输入标题',
                loadFailed: '加载失败，请稍后重试',
                expandMore: '展开更多',
                collapse: '收起',
                officialReply: '官方回复',
                statusPending: '待处理',
                statusReplied: '已回复'
            },
            
            // 更新日志页
            changelog: {
                title: '更新日志',
                subtitle: '查看系统的版本更新记录和新功能介绍',
                version: '版本',
                releaseDate: '发布日期',
                features: '新功能',
                fixes: '修复',
                improvements: '改进',
                loadFailed: '加载失败，请稍后重试',
                noVersions: '暂无更新记录',
                noVersionsDesc: '系统暂未发布任何版本'
            },
            
            // 时间相关
            time: {
                second: '秒',
                minute: '分钟',
                hour: '小时',
                day: '天',
                week: '周',
                month: '月',
                year: '年',
                today: '今天',
                yesterday: '昨天',
                tomorrow: '明天',
                monday: '周一',
                tuesday: '周二',
                wednesday: '周三',
                thursday: '周四',
                friday: '周五',
                saturday: '周六',
                sunday: '周日',
                jan: '1月',
                feb: '2月',
                mar: '3月',
                apr: '4月',
                may: '5月',
                jun: '6月',
                jul: '7月',
                aug: '8月',
                sep: '9月',
                oct: '10月',
                nov: '11月',
                dec: '12月'
            }
        },
        
        'en': {
            // Common
            common: {
                save: 'Save',
                cancel: 'Cancel',
                confirm: 'Confirm',
                delete: 'Delete',
                edit: 'Edit',
                add: 'Add',
                close: 'Close',
                loading: 'Loading...',
                success: 'Success',
                error: 'Error',
                warning: 'Warning',
                info: 'Info',
                logout: 'Logout',
                profile: 'Profile',
                freeBadge: 'Free',
                freeBanner: '<strong>TaskFlow is Free Forever</strong> · No Ads · No Hidden Fees · All Features Available',
                forceRefresh: 'Force Refresh Cache',
                forceRefreshConfirm: 'Are you sure you want to force refresh the page cache? This will reload all resources.',
                forceRefreshSuccess: 'Cache cleared, page will refresh...',
                viewProfile: 'View Profile',
                refreshCache: 'Refresh Cache'
            },
            
            // Navigation
            nav: {
                tasks: 'Tasks',
                focus: 'Focus',
                habits: 'Habits',
                statistics: 'Stats',
                reminders: 'Reminders',
                updates: 'Updates',
                feedback: 'Feedback'
            },
            
            // Navigation tips
            navTips: {
                tasks: 'Manage to-do tasks with priorities and deadlines',
                focus: 'Pomodoro technique for better productivity',
                habits: 'Build good habits with daily check-ins',
                statistics: 'Data visualization and task analytics',
                reminders: 'Set reminders to never miss important events',
                updates: 'View system version history and new features',
                feedback: 'Submit issues or feature suggestions'
            },
            
            // Login page
            login: {
                title: 'TaskFlow',
                subtitle: 'Professional task management for higher productivity',
                freeBadge: 'Free Forever · No Ads · Always Free',
                username: 'Username',
                password: 'Password',
                rememberMe: 'Remember me',
                forgotPassword: 'Forgot password?',
                loginBtn: 'Login',
                registerBtn: 'Register',
                noAccount: "Don't have an account?",
                hasAccount: 'Already have an account?',
                registerNow: 'Register now',
                backToLogin: 'Back to login',
                nickname: 'Nickname (optional)',
                confirmPassword: 'Confirm password',
                passwordMismatch: 'Passwords do not match',
                networkError: 'Network error, please try again',
                loginFailed: 'Login failed',
                registerFailed: 'Registration failed',
                secureEncryption: 'Secure Encryption',
                cloudSync: 'Cloud Sync',
                multiDevice: 'Multi-device'
            },
            
            // Tasks page
            tasks: {
                title: 'Task List',
                addTask: 'Add Task',
                editTask: 'Edit Task',
                taskTitle: 'Task Title',
                taskTitlePlaceholder: 'Enter task title...',
                taskDesc: 'Description',
                taskDescPlaceholder: 'Enter task description...',
                priority: 'Priority',
                dueDate: 'Due Date',
                priorityLow: 'Low',
                priorityNormal: 'Normal',
                priorityHigh: 'High',
                priorityUrgent: 'Urgent',
                filterAll: 'All',
                filterPending: 'Pending',
                filterInProgress: 'In Progress',
                filterCompleted: 'Completed',
                emptyTitle: 'No Tasks',
                emptySubtitle: 'Click the button above to add a new task',
                todayTasks: 'Today',
                pending: 'Pending',
                overdue: 'Overdue',
                completed: 'Completed',
                taskCompleted: 'Task completed',
                taskCreated: 'Task created',
                taskUpdated: 'Task updated',
                taskDeleted: 'Task deleted',
                confirmDelete: 'Delete this task?',
                loadFailed: 'Failed to load tasks',
                saveFailed: 'Failed to save',
                deleteFailed: 'Failed to delete',
                titleRequired: 'Please enter task title'
            },
            
            // Habits page
            habits: {
                title: 'My Habits',
                addHabit: 'Add Habit',
                editHabit: 'Edit Habit',
                templates: 'Templates',
                habitName: 'Habit Name',
                habitNamePlaceholder: 'Enter habit name...',
                icon: 'Icon',
                color: 'Color',
                description: 'Description',
                descriptionPlaceholder: 'Habit description...',
                frequency: 'Frequency',
                frequencyDaily: 'Daily',
                frequencyWeekly: 'Weekly',
                frequencyMonthly: 'Monthly',
                targetDays: 'Target Days',
                totalHabits: 'Total Habits',
                todayCheckin: 'Today Check-ins',
                longestStreak: 'Longest Streak',
                completionRate: 'Completion Rate',
                checked: 'Checked',
                consecutiveDays: '{days} days streak',
                checkinSuccess: 'Check-in successful!',
                todayMood: "Today's mood",
                moodGreat: '😊 Great',
                moodGood: '🙂 Good',
                moodNormal: '😐 Normal',
                moodTired: '😫 Tired',
                noteOptional: 'Note (optional)',
                notePlaceholder: 'Write something...',
                done: 'Done',
                calendar: 'Check-in Calendar',
                exportData: 'Export Data',
                checkinLog: 'Check-in Log',
                refresh: 'Refresh',
                selectHabitOrDate: 'Please select a habit or click a date in the calendar to view check-in log',
                noCheckinRecords: 'No check-in records this month',
                emptyTitle: 'No Habits Yet',
                emptySubtitle: 'Choose from templates or create custom habits to start your journey',
                selectTemplate: 'Select Habit Template',
                startFocus: 'Start Focus',
                confirmDeleteHabit: 'Are you sure you want to delete habit "{name}"?',
                loadCheckinFailed: 'Failed to load check-in log',
                habitNotFound: 'Habit not found',
                habitCreated: 'Habit created',
                habitUpdated: 'Habit updated',
                habitDeleted: 'Habit deleted',
                habitAdded: 'Habit added',
                loadFailed: 'Failed to load habits',
                checkinFailed: 'Check-in failed',
                saveFailed: 'Failed to save',
                deleteFailed: 'Failed to delete',
                addFailed: 'Failed to add',
                nameRequired: 'Please enter habit name'
            },
            
            // Pomodoro page
            pomodoro: {
                title: 'Pomodoro Focus',
                readyToFocus: 'Ready to Focus',
                focusing: 'Focusing...',
                paused: 'Paused',
                shortBreak: 'Short Break',
                longBreak: 'Long Break',
                startFocus: 'Start Focus',
                pause: 'Pause',
                resume: 'Resume',
                stop: 'Stop',
                whiteNoise: 'White Noise',
                preview: 'Preview',
                stopPreview: 'Stop',
                noiseNone: 'None',
                noiseRain: 'Rain',
                noiseForest: 'Forest',
                noiseOcean: 'Ocean',
                noiseFire: 'Fireplace',
                noiseCafe: 'Cafe',
                focusMinutes: 'Focus Minutes',
                completedPomodoros: 'Completed',
                todayRecord: "Today's Record",
                noRecord: 'No focus records yet',
                selectTask: 'Select Focus Task (Optional)',
                taskNamePlaceholder: 'Enter task name...',
                focusDuration: 'Focus Duration',
                minutes15: '15 minutes',
                minutes25: '25 minutes (Standard)',
                minutes30: '30 minutes',
                minutes45: '45 minutes',
                minutes60: '60 minutes',
                minutes90: '90 minutes',
                custom: 'Custom...',
                customDuration: 'Custom duration (minutes, decimals allowed e.g. 0.1=6s)',
                customPlaceholder: 'Enter minutes',
                skip: 'Skip',
                confirmStart: 'Start Focus',
                focusComplete: 'Focus Complete!',
                greatJob: 'Great job, keep it up!',
                thisFocus: 'This Session (min)',
                todayComplete: 'Today Total',
                whatNext: 'What would you like to do next?',
                takeBreak: 'Take a Break',
                continueNext: 'Continue Focus',
                cancelAction: 'Cancel',
                startNextRound: 'Start next round',
                longBreakMinutes: '{minutes} min long break',
                shortBreakMinutes: '{minutes} min short break',
                readyForNext: 'Ready? Start a new focus session!',
                notificationTitle: 'Focus Complete!',
                notificationBody: 'Great! You completed {minutes} minutes of focus',
                startFailed: 'Failed to start',
                saveFailed: 'Failed to save',
                invalidDuration: 'Please enter a valid duration',
                selectNoiseFirst: 'Please select a white noise first'
            },
            
            // Statistics page
            statistics: {
                title: 'Statistics',
                todayOverview: "Today's Overview",
                totalTasks: 'Total Tasks',
                completed: 'Completed',
                weekFocus: 'Week Focus (min)',
                completionRate: 'Completion Rate',
                focusMinutes: 'Focus Minutes',
                habitCheckins: 'Habit Check-ins',
                completedTasks: 'Completed Tasks',
                weeklyTrend: 'Weekly Trend',
                focusDistribution: 'Focus Time Distribution',
                dataExport: 'Data Export',
                exportHabits: 'Export Habits',
                exportCheckins: 'Export Check-ins',
                exportPomodoro: 'Export Focus Records',
                exportTasks: 'Export Tasks',
                exportData: 'Export Data',
                startDate: 'Start Date',
                endDate: 'End Date',
                exporting: 'Exporting...',
                selectDateRange: 'Please select date range',
                loadFailed: 'Failed to load statistics'
            },
            
            // Reminders page
            reminders: {
                title: 'Smart Reminders',
                myReminders: 'My Reminders',
                addReminder: 'Add Reminder',
                reminderType: 'Reminder Type',
                relatedType: 'Related Type',
                reminderTime: 'Reminder Time',
                advanceReminder: 'Advance Notice',
                noAdvance: 'No advance',
                advance5min: '5 minutes before',
                advance15min: '15 minutes before',
                advance30min: '30 minutes before',
                advance1hour: '1 hour before',
                advance1day: '1 day before',
                reminderMethod: 'Reminder Method',
                methodNotification: 'Notification',
                methodPersistent: 'Persistent',
                methodEmail: 'Email',
                persistentReminder: 'Persistent reminder (rings until handled)',
                typeOnce: 'One-time',
                typeRepeat: 'Recurring',
                typeEbbinghaus: 'Ebbinghaus',
                typeLocation: 'Location',
                relatedTask: 'Task',
                relatedHabit: 'Habit',
                relatedPomodoro: 'Focus',
                baseDate: 'Base Date',
                baseDateTip: 'System will auto-set review reminders based on Ebbinghaus curve',
                locationName: 'Location Name',
                locationPlaceholder: 'e.g., Office, Home',
                locationTip: 'Triggers when arriving at location (requires mobile app)',
                filterAll: 'All',
                filterOnce: 'One-time',
                filterRepeat: 'Recurring',
                filterEbbinghaus: 'Ebbinghaus',
                filterLocation: 'Location',
                persistent: 'Persistent',
                reviewNumber: 'Review #{n}',
                emptyTitle: 'No Reminders',
                emptySubtitle: 'Create reminders to never miss important events',
                confirmDelete: 'Delete this reminder?',
                reminderCreated: 'Reminder created',
                reminderUpdated: 'Reminder updated',
                reminderDeleted: 'Reminder deleted',
                loadFailed: 'Failed to load reminders',
                saveFailed: 'Failed to save',
                deleteFailed: 'Failed to delete',
                ebbinghausTitle: 'Ebbinghaus Memory Curve',
                ebbinghausDesc: 'Based on the Ebbinghaus forgetting curve, reminds you to review at optimal times for long-term memory.',
                day1: 'Day 1',
                day2: 'Day 2',
                day4: 'Day 4',
                day7: 'Day 7',
                day15: 'Day 15',
                day30: 'Day 30',
                review1: '1st Review',
                review2: '2nd Review',
                review3: '3rd Review',
                review4: '4th Review',
                review5: '5th Review',
                review6: '6th Review'
            },
            
            // Profile page
            profile: {
                title: 'Profile',
                avatar: 'Avatar',
                changeAvatar: 'Change Avatar',
                nickname: 'Nickname',
                nicknamePlaceholder: 'Enter nickname',
                email: 'Email',
                emailPlaceholder: 'Enter email',
                wechatId: 'WeChat OpenID',
                wechatPlaceholder: 'For WeChat notifications',
                saveInfo: 'Save Info',
                changePassword: 'Change Password',
                currentPassword: 'Current Password',
                newPassword: 'New Password',
                confirmNewPassword: 'Confirm New Password',
                updatePassword: 'Update Password',
                passwordMismatch: 'New passwords do not match',
                fillAllFields: 'Please fill all password fields',
                infoUpdated: 'Info updated',
                passwordUpdated: 'Password updated',
                updateFailed: 'Update failed',
                uploadFailed: 'Upload failed'
            },
            
            // Feedback page
            feedback: {
                title: 'User Feedback',
                subtitle: 'Have a problem or suggestion? Let us know and we will handle it as soon as possible',
                submitFeedback: 'Submit Feedback',
                feedbackType: 'Feedback Type',
                typeBug: 'Bug Report',
                typeFeature: 'Feature Request',
                typeQuestion: 'Usage Question',
                typeOther: 'Other',
                content: 'Content',
                contentPlaceholder: 'Please describe your issue or suggestion...',
                titlePlaceholder: 'Please briefly describe your issue or suggestion',
                contact: 'Contact (Optional)',
                contactPlaceholder: 'Email or phone',
                priority: 'Priority',
                priorityNormal: 'Normal',
                priorityHigh: 'High',
                priorityUrgent: 'Urgent',
                myFeedback: 'My Feedback',
                submit: 'Submit',
                emptyTitle: 'No Feedback Records',
                emptySubtitle: 'Submit your suggestions to help us improve',
                submitSuccess: 'Feedback submitted, thank you!',
                submitFailed: 'Submission failed',
                contentRequired: 'Please enter feedback content',
                titleRequired: 'Please enter title',
                loadFailed: 'Failed to load, please try again later',
                expandMore: 'Show more',
                collapse: 'Collapse',
                officialReply: 'Official Reply',
                statusPending: 'Pending',
                statusReplied: 'Replied'
            },
            
            // Changelog page
            changelog: {
                title: 'Changelog',
                subtitle: 'View system version history and new feature introductions',
                version: 'Version',
                releaseDate: 'Release Date',
                features: 'New Features',
                fixes: 'Bug Fixes',
                improvements: 'Improvements',
                loadFailed: 'Failed to load, please try again later',
                noVersions: 'No update records yet',
                noVersionsDesc: 'No versions have been released yet'
            },
            
            // Time related
            time: {
                second: 'second',
                minute: 'minute',
                hour: 'hour',
                day: 'day',
                week: 'week',
                month: 'month',
                year: 'year',
                today: 'Today',
                yesterday: 'Yesterday',
                tomorrow: 'Tomorrow',
                monday: 'Mon',
                tuesday: 'Tue',
                wednesday: 'Wed',
                thursday: 'Thu',
                friday: 'Fri',
                saturday: 'Sat',
                sunday: 'Sun',
                jan: 'Jan',
                feb: 'Feb',
                mar: 'Mar',
                apr: 'Apr',
                may: 'May',
                jun: 'Jun',
                jul: 'Jul',
                aug: 'Aug',
                sep: 'Sep',
                oct: 'Oct',
                nov: 'Nov',
                dec: 'Dec'
            }
        }
    },
    
    /**
     * 初始化国际化
     */
    init() {
        // 从本地存储读取语言设置
        const savedLang = localStorage.getItem('taskflow-lang');
        if (savedLang && this.supportedLangs.includes(savedLang)) {
            this.currentLang = savedLang;
        } else {
            // 根据浏览器语言自动设置
            const browserLang = navigator.language || navigator.userLanguage;
            this.currentLang = browserLang.startsWith('zh') ? 'zh-CN' : 'en';
        }
        
        // 更新页面语言属性
        document.documentElement.lang = this.currentLang;
        
        return this;
    },
    
    /**
     * 切换语言
     * @param {string} lang 语言代码
     */
    setLang(lang) {
        if (!this.supportedLangs.includes(lang)) {
            console.warn(`Language ${lang} is not supported`);
            return false;
        }
        
        this.currentLang = lang;
        localStorage.setItem('taskflow-lang', lang);
        document.documentElement.lang = lang;
        
        // 触发语言变更事件
        window.dispatchEvent(new CustomEvent('langchange', { detail: { lang } }));
        
        return true;
    },
    
    /**
     * 获取当前语言
     */
    getLang() {
        return this.currentLang;
    },
    
    /**
     * 翻译
     * @param {string} key 翻译键，格式为 "category.key"
     * @param {object} params 替换参数
     */
    t(key, params = {}) {
        const keys = key.split('.');
        let value = this.translations[this.currentLang];
        
        for (const k of keys) {
            if (value && typeof value === 'object' && k in value) {
                value = value[k];
            } else {
                // 如果找不到翻译，尝试从中文获取
                value = this.translations['zh-CN'];
                for (const k2 of keys) {
                    if (value && typeof value === 'object' && k2 in value) {
                        value = value[k2];
                    } else {
                        console.warn(`Translation not found: ${key}`);
                        return key;
                    }
                }
                break;
            }
        }
        
        if (typeof value !== 'string') {
            return key;
        }
        
        // 替换参数
        return value.replace(/\{(\w+)\}/g, (match, paramKey) => {
            return params[paramKey] !== undefined ? params[paramKey] : match;
        });
    },
    
    /**
     * 翻译并返回HTML（用于带HTML的翻译）
     */
    tHtml(key, params = {}) {
        return this.t(key, params);
    },
    
    /**
     * 更新页面上所有带 data-i18n 属性的元素
     */
    updatePageTranslations() {
        // 更新文本内容
        document.querySelectorAll('[data-i18n]').forEach(el => {
            const key = el.getAttribute('data-i18n');
            const translation = this.t(key);
            if (translation !== key) {
                el.textContent = translation;
            }
        });
        
        // 更新HTML内容
        document.querySelectorAll('[data-i18n-html]').forEach(el => {
            const key = el.getAttribute('data-i18n-html');
            const translation = this.t(key);
            if (translation !== key) {
                el.innerHTML = translation;
            }
        });
        
        // 更新placeholder
        document.querySelectorAll('[data-i18n-placeholder]').forEach(el => {
            const key = el.getAttribute('data-i18n-placeholder');
            const translation = this.t(key);
            if (translation !== key) {
                el.placeholder = translation;
            }
        });
        
        // 更新title
        document.querySelectorAll('[data-i18n-title]').forEach(el => {
            const key = el.getAttribute('data-i18n-title');
            const translation = this.t(key);
            if (translation !== key) {
                el.title = translation;
            }
        });
    },
    
    /**
     * 格式化日期（本地化）
     */
    formatDate(date, format = 'short') {
        const d = new Date(date);
        const options = {
            short: { month: 'short', day: 'numeric' },
            long: { year: 'numeric', month: 'long', day: 'numeric' },
            full: { year: 'numeric', month: 'long', day: 'numeric', weekday: 'long' },
            time: { hour: '2-digit', minute: '2-digit' },
            datetime: { year: 'numeric', month: 'short', day: 'numeric', hour: '2-digit', minute: '2-digit' }
        };
        
        const locale = this.currentLang === 'zh-CN' ? 'zh-CN' : 'en-US';
        return d.toLocaleDateString(locale, options[format] || options.short);
    },
    
    /**
     * 格式化相对时间
     */
    formatRelativeTime(date) {
        const now = new Date();
        const d = new Date(date);
        const diffMs = now - d;
        const diffSec = Math.floor(diffMs / 1000);
        const diffMin = Math.floor(diffSec / 60);
        const diffHour = Math.floor(diffMin / 60);
        const diffDay = Math.floor(diffHour / 24);
        
        if (diffDay > 7) {
            return this.formatDate(date, 'short');
        } else if (diffDay > 0) {
            return `${diffDay} ${this.t('time.day')}${this.currentLang === 'en' && diffDay > 1 ? 's' : ''} ago`;
        } else if (diffHour > 0) {
            return `${diffHour} ${this.t('time.hour')}${this.currentLang === 'en' && diffHour > 1 ? 's' : ''} ago`;
        } else if (diffMin > 0) {
            return `${diffMin} ${this.t('time.minute')}${this.currentLang === 'en' && diffMin > 1 ? 's' : ''} ago`;
        } else {
            return this.currentLang === 'zh-CN' ? '刚刚' : 'Just now';
        }
    }
};

// 快捷翻译函数
function t(key, params) {
    return I18n.t(key, params);
}

// 初始化
I18n.init();

