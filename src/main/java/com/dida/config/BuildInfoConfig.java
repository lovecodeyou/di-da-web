package com.dida.config;

import com.dida.entity.BuildInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Slf4j
@Configuration
public class BuildInfoConfig {
    
    @Bean
    public BuildInfo buildInfo(Environment env) {
        BuildInfo info = new BuildInfo();
        
        info.setVersion(env.getProperty("build.version", "unknown"));
        info.setArtifact(env.getProperty("build.artifact", "unknown"));
        info.setName(env.getProperty("build.name", "unknown"));
        info.setGroup(env.getProperty("build.group", "unknown"));
        info.setTime(env.getProperty("build.time", "unknown"));
        
        info.setGitBranch(env.getProperty("git.branch", "unknown"));
        info.setGitCommitId(env.getProperty("git.commit.id.full", 
                          env.getProperty("git.commit.id", "unknown")));
        info.setGitCommitIdAbbrev(env.getProperty("git.commit.id.abbrev", "unknown"));
        info.setGitCommitTime(env.getProperty("git.commit.time", "unknown"));
        info.setGitCommitAuthor(env.getProperty("git.commit.user.name", "unknown"));
        info.setGitCommitMessage(env.getProperty("git.commit.message.full", "unknown"));
        
        String buildHost = getBuildHost();
        String buildIp = getBuildIp();
        String buildOs = System.getProperty("os.name", "unknown");
        String buildUser = System.getProperty("user.name", "unknown");
        String buildTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        
        info.setBuildHost(buildHost);
        info.setBuildIp(buildIp);
        info.setBuildOs(buildOs);
        info.setBuildUser(buildUser);
        info.setBuildTime(buildTime);
        
        return info;
    }
    
    private String getBuildHost() {
        try {
            return java.net.InetAddress.getLocalHost().getHostName();
        } catch (Exception e) {
            return "unknown";
        }
    }
    
    private String getBuildIp() {
        try {
            return java.net.InetAddress.getLocalHost().getHostAddress();
        } catch (Exception e) {
            return "unknown";
        }
    }
}
