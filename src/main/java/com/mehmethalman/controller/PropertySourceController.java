package com.mehmethalman.controller;

import com.mehmethalman.configuration.ConfigurationProperties;
import com.mehmethalman.configuration.DataSource;
import com.mehmethalman.configuration.GlobalProperties;
import com.mehmethalman.configuration.Server;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("rest/api/property")
public class PropertySourceController {

    @Autowired
    private ConfigurationProperties configurationProperties;

    @Autowired
    private GlobalProperties globalProperties;

    @GetMapping("/datasource")
    public DataSource getDataSource(){
        DataSource dataSource = new DataSource();
        dataSource.setUrl(globalProperties.getUrl());
        dataSource.setUserName(globalProperties.getUserName());
        dataSource.setPasword(globalProperties.getPassword());
        return dataSource;
    }

    @GetMapping("/getserver")
    public List<Server> getServer(){
        return configurationProperties.getServers();
    }
}
