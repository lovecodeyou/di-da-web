package com.dida.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dida.entity.VersionHistory;
import com.dida.mapper.VersionHistoryMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VersionHistoryService {
    
    private final VersionHistoryMapper versionHistoryMapper;
    
    public List<VersionHistory> getAllVersions() {
        LambdaQueryWrapper<VersionHistory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(VersionHistory::getStatus, 1)
               .orderByDesc(VersionHistory::getReleaseDate);
        return versionHistoryMapper.selectList(wrapper);
    }
    
    public VersionHistory getLatestVersion() {
        LambdaQueryWrapper<VersionHistory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(VersionHistory::getStatus, 1)
               .orderByDesc(VersionHistory::getReleaseDate)
               .last("LIMIT 1");
        return versionHistoryMapper.selectOne(wrapper);
    }
    
    public VersionHistory getById(Long id) {
        return versionHistoryMapper.selectById(id);
    }
    
    public boolean addVersion(VersionHistory version) {
        return versionHistoryMapper.insert(version) > 0;
    }
    
    public boolean updateVersion(VersionHistory version) {
        return versionHistoryMapper.updateById(version) > 0;
    }
    
    public boolean deleteVersion(Long id) {
        return versionHistoryMapper.deleteById(id) > 0;
    }
}
