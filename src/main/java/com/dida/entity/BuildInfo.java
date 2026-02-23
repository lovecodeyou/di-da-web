package com.dida.entity;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "build")
public class BuildInfo {
    
    private String version;
    private String artifact;
    private String name;
    private String group;
    private String time;
    
    private String gitBranch;
    private String gitCommitId;
    private String gitCommitIdAbbrev;
    private String gitCommitTime;
    private String gitCommitAuthor;
    private String gitCommitMessage;
    
    private String buildHost;
    private String buildIp;
    private String buildOs;
    private String buildUser;
    private String buildTime;
}
