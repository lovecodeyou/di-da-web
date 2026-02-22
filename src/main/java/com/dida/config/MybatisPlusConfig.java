package com.dida.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * MyBatis-Plus配置
 */
@Configuration
public class MybatisPlusConfig implements MetaObjectHandler {
    
    /**
     * 分页插件
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
        return interceptor;
    }
    
    /**
     * 日期时间格式化器
     */
    private static final SimpleDateFormat DATE_TIME_FORMATTER = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    
    /**
     * 自动填充创建时间
     */
    @Override
    public void insertFill(MetaObject metaObject) {
        String now = DATE_TIME_FORMATTER.format(new Date());
        this.strictInsertFill(metaObject, "createdAt", String.class, now);
        this.strictInsertFill(metaObject, "updatedAt", String.class, now);
    }
    
    /**
     * 自动填充更新时间
     */
    @Override
    public void updateFill(MetaObject metaObject) {
        String now = DATE_TIME_FORMATTER.format(new Date());
        this.strictUpdateFill(metaObject, "updatedAt", String.class, now);
    }
}
