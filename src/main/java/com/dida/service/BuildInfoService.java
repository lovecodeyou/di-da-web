package com.dida.service;

import com.dida.entity.BuildInfo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class BuildInfoService {
    
    private final BuildInfo buildInfo;
    
    public void printBuildInfo() {
        log.info("======================================================");
        log.info("  应用构建信息");
        log.info("======================================================");
        log.info("  应用名称: {}", buildInfo.getName());
        log.info("  应用版本: {}", buildInfo.getVersion());
        log.info("  构建时间: {}", buildInfo.getBuildTime());
        log.info("------------------------------------------------------");
        log.info("  Git分支: {}", buildInfo.getGitBranch());
        log.info("  Git提交ID: {}", buildInfo.getGitCommitId());
        log.info("  Git提交简码: {}", buildInfo.getGitCommitIdAbbrev());
        log.info("  Git提交时间: {}", buildInfo.getGitCommitTime());
        log.info("  Git提交作者: {}", buildInfo.getGitCommitAuthor());
        log.info("  Git提交信息: {}", truncate(buildInfo.getGitCommitMessage(), 50));
        log.info("------------------------------------------------------");
        log.info("  构建主机: {}", buildInfo.getBuildHost());
        log.info("  构建IP: {}", buildInfo.getBuildIp());
        log.info("  构建系统: {}", buildInfo.getBuildOs());
        log.info("  构建用户: {}", buildInfo.getBuildUser());
        log.info("======================================================");
    }
    
    public BuildInfo getBuildInfo() {
        return buildInfo;
    }
    
    public Map<String, Object> getBuildInfoMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("version", buildInfo.getVersion());
        map.put("artifact", buildInfo.getArtifact());
        map.put("name", buildInfo.getName());
        map.put("group", buildInfo.getGroup());
        map.put("time", buildInfo.getTime());
        map.put("gitBranch", buildInfo.getGitBranch());
        map.put("gitCommitId", buildInfo.getGitCommitId());
        map.put("gitCommitIdAbbrev", buildInfo.getGitCommitIdAbbrev());
        map.put("gitCommitTime", buildInfo.getGitCommitTime());
        map.put("gitCommitAuthor", buildInfo.getGitCommitAuthor());
        map.put("gitCommitMessage", buildInfo.getGitCommitMessage());
        map.put("buildHost", buildInfo.getBuildHost());
        map.put("buildIp", buildInfo.getBuildIp());
        map.put("buildOs", buildInfo.getBuildOs());
        map.put("buildUser", buildInfo.getBuildUser());
        map.put("buildTime", buildInfo.getBuildTime());
        return map;
    }
    
    private String truncate(String str, int maxLength) {
        if (str == null) {
            return "";
        }
        return str.length() <= maxLength ? str : str.substring(0, maxLength) + "...";
    }
}
