package com.dida.config;

import com.dida.service.BuildInfoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class BuildInfoPrinter implements ApplicationListener<ApplicationReadyEvent> {
    
    private final BuildInfoService buildInfoService;
    
    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        buildInfoService.printBuildInfo();
    }
}
