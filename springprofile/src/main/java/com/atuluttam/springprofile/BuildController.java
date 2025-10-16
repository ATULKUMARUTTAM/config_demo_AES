package com.atuluttam.springprofile;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RefreshScope
public class BuildController
{
    private final BuildInfo buildInfo;
    public BuildController(BuildInfo buildInfo) {
        this.buildInfo = buildInfo;
    }

    @GetMapping("/buildinfo")
    public String getBuildInfo() {
        return "Id: " + buildInfo.getId() +
                " Name: " + buildInfo.getName() +
                " Version: " + buildInfo.getVersion();
    }
}
