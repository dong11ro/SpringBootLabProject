package com.inspirecamp7.myspringboot4labproject.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "myprop")
@Getter @Setter
public class MyPropProperties {
    private String name;
    private int age;
    private String fullName;
}
