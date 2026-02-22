package com.dida.controller;

import com.dida.entity.Holiday;
import com.dida.service.HolidayService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 节假日控制器
 * 
 * @author dida
 * @since 1.0
 */
@RestController
@RequestMapping("/api/holidays")
@RequiredArgsConstructor
@Tag(name = "节假日管理", description = "节假日相关接口")
public class HolidayController {
    
    private final HolidayService holidayService;
    
    /**
     * 根据年份获取节假日信息
     * 
     * @param year 年份
     * @return 节假日信息，key为日期，value为节假日名称
     */
    @Operation(summary = "根据年份获取节假日信息")
    @GetMapping("/year/{year}")
    public ResponseEntity<Map<String, String>> getHolidaysByYear(@PathVariable Integer year) {
        return ResponseEntity.ok(holidayService.getHolidaysByYear(year));
    }
    
    /**
     * 根据日期范围获取节假日信息
     * 
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 节假日信息，key为日期，value为节假日名称
     */
    @Operation(summary = "根据日期范围获取节假日信息")
    @GetMapping("/range")
    public ResponseEntity<Map<String, String>> getHolidaysByDateRange(
            @RequestParam String startDate,
            @RequestParam String endDate) {
        return ResponseEntity.ok(holidayService.getHolidaysByDateRange(startDate, endDate));
    }
    
    /**
     * 添加节假日
     * 
     * @param holiday 节假日信息
     * @return 添加成功返回true，否则返回false
     */
    @Operation(summary = "添加节假日")
    @PostMapping
    public ResponseEntity<Boolean> addHoliday(@RequestBody Holiday holiday) {
        return ResponseEntity.ok(holidayService.addHoliday(holiday));
    }
    
    /**
     * 更新节假日
     * 
     * @param holiday 节假日信息
     * @return 更新成功返回true，否则返回false
     */
    @Operation(summary = "更新节假日")
    @PutMapping
    public ResponseEntity<Boolean> updateHoliday(@RequestBody Holiday holiday) {
        return ResponseEntity.ok(holidayService.updateHoliday(holiday));
    }
    
    /**
     * 删除节假日
     * 
     * @param id 节假日ID
     * @return 删除成功返回true，否则返回false
     */
    @Operation(summary = "删除节假日")
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteHoliday(@PathVariable Long id) {
        return ResponseEntity.ok(holidayService.deleteHoliday(id));
    }
}