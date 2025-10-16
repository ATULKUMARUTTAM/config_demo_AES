package com.atuluttam.springprofile;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "build")
@RefreshScope
@Data
public class BuildInfo {
    private String id;
    private String name;
    private String version;
}
