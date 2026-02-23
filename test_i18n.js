/**
 * 国际化功能验证脚本
 * 用于测试各个页面的国际化支持情况
 */

// 测试国际化函数
function testI18n() {
    console.log('=== 国际化功能验证 ===');
    
    // 测试基础翻译功能
    console.log('中文翻译测试:');
    I18n.setLang('zh-CN');
    console.log('开始专注:', t('pomodoro.startFocus'));
    console.log('专注分钟:', t('pomodoro.focusMinutes'));
    console.log('今日概览:', t('statistics.todayOverview'));
    
    console.log('\n英文翻译测试:');
    I18n.setLang('en');
    console.log('Start Focus:', t('pomodoro.startFocus'));
    console.log('Focus Minutes:', t('pomodoro.focusMinutes'));
    console.log("Today's Overview:", t('statistics.todayOverview'));
    
    // 测试带参数的翻译
    console.log('\n带参数翻译测试:');
    console.log('连续天数:', t('habits.consecutiveDays', { days: 5 }));
    
    // 测试页面更新
    console.log('\n页面更新测试...');
    I18n.updatePageTranslations();
    console.log('页面更新完成');
}

// 检查页面上的国际化元素
function checkI18nElements() {
    console.log('\n=== 页面国际化元素检查 ===');
    
    const elements = document.querySelectorAll('[data-i18n], [data-i18n-placeholder], [data-i18n-title], [data-i18n-html]');
    console.log(`找到 ${elements.length} 个国际化元素`);
    
    let missingTranslations = 0;
    
    elements.forEach(el => {
        const key = el.getAttribute('data-i18n') || 
                   el.getAttribute('data-i18n-placeholder') || 
                   el.getAttribute('data-i18n-title') || 
                   el.getAttribute('data-i18n-html');
        
        const translation = t(key);
        if (translation === key) {
            console.warn(`❌ 缺少翻译: ${key}`);
            missingTranslations++;
        }
    });
    
    if (missingTranslations === 0) {
        console.log('✅ 所有国际化元素都有对应的翻译');
    } else {
        console.warn(`⚠️  发现 ${missingTranslations} 个缺少翻译的元素`);
    }
}

// 运行测试
if (typeof I18n !== 'undefined' && typeof t !== 'undefined') {
    testI18n();
    setTimeout(checkI18nElements, 100);
} else {
    console.error('国际化模块未加载');
}