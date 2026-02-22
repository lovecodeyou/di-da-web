package com.dida.service;

import com.dida.entity.Holiday;
import com.dida.mapper.HolidayMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 节假日服务
 * 
 * @author dida
 * @since 1.0
 */
@Service
@RequiredArgsConstructor
public class HolidayService {
    
    private final HolidayMapper holidayMapper;
    
    /**
     * 根据年份获取节假日信息
     * 
     * @param year 年份
     * @return 节假日信息，key为日期，value为节假日名称
     */
    public Map<String, String> getHolidaysByYear(Integer year) {
        List<Map<String, String>> holidays = holidayMapper.getHolidaysByYear(year);
        Map<String, String> result = new HashMap<>();
        for (Map<String, String> holiday : holidays) {
            result.put(holiday.get("date"), holiday.get("name"));
        }
        return result;
    }
    
    /**
     * 根据日期范围获取节假日信息
     * 
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 节假日信息，key为日期，value为节假日名称
     */
    public Map<String, String> getHolidaysByDateRange(String startDate, String endDate) {
        List<Map<String, String>> holidays = holidayMapper.getHolidaysByDateRange(startDate, endDate);
        Map<String, String> result = new HashMap<>();
        for (Map<String, String> holiday : holidays) {
            result.put(holiday.get("date"), holiday.get("name"));
        }
        return result;
    }
    
    /**
     * 添加节假日
     * 
     * @param holiday 节假日信息
     * @return 添加成功返回true，否则返回false
     */
    public boolean addHoliday(Holiday holiday) {
        return holidayMapper.insert(holiday) > 0;
    }
    
    /**
     * 更新节假日
     * 
     * @param holiday 节假日信息
     * @return 更新成功返回true，否则返回false
     */
    public boolean updateHoliday(Holiday holiday) {
        return holidayMapper.updateById(holiday) > 0;
    }
    
    /**
     * 删除节假日
     * 
     * @param id 节假日ID
     * @return 删除成功返回true，否则返回false
     */
    public boolean deleteHoliday(Long id) {
        return holidayMapper.deleteById(id) > 0;
    }
}