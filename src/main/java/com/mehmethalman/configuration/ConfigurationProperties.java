package com.mehmethalman.configuration;

import lombok.Data;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@Component
@org.springframework.boot.context.properties.ConfigurationProperties(prefix = "app")
public class ConfigurationProperties {

    private List<Server> servers;
}
