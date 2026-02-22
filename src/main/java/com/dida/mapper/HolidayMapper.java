package com.dida.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dida.entity.Holiday;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
 * 节假日Mapper
 * 
 * @author dida
 * @since 1.0
 */
@Mapper
public interface HolidayMapper extends BaseMapper<Holiday> {
    
    /**
     * 根据年份获取节假日列表
     * 
     * @param year 年份
     * @return 节假日列表
     */
    @Select("SELECT date, name FROM holiday WHERE year = #{year} AND deleted = 0")
    List<Map<String, String>> getHolidaysByYear(@Param("year") Integer year);
    
    /**
     * 根据日期范围获取节假日列表
     * 
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 节假日列表
     */
    @Select("SELECT date, name FROM holiday WHERE date BETWEEN #{startDate} AND #{endDate} AND deleted = 0")
    List<Map<String, String>> getHolidaysByDateRange(@Param("startDate") String startDate, @Param("endDate") String endDate);
}