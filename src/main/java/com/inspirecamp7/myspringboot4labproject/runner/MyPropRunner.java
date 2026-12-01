package com.inspirecamp7.myspringboot4labproject.runner;

import com.inspirecamp7.myspringboot4labproject.properties.MyPropProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class MyPropRunner implements ApplicationRunner {

    private static final Logger logger = LoggerFactory.getLogger(MyPropRunner.class);

    // application.properties 의 myprop.username 값을 주입
    @Value("${myprop.username}")
    private String username;

    // ${random.int(1,100)} 이므로 실행할 때마다 값이 바뀐다
    @Value("${myprop.port}")
    private int port;

    private final MyPropProperties properties;

    // 생성자 주입: 스프링이 MyPropProperties 빈을 넣어 준다
    public MyPropRunner(MyPropProperties properties) {
        this.properties = properties;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        // INFO: 운영(prod)에서도 보여야 하는 값 / DEBUG: 개발(test)에서만 보는 상세 값
        logger.info("myprop.username = {}", username);
        logger.debug("myprop.port = {}", port);

        logger.info("MyPropProperties.getName() = {}", properties.getName());
        logger.debug("MyPropProperties.getAge() = {}", properties.getAge());
        logger.debug("MyPropProperties.getFullName() = {}", properties.getFullName());
    }
}
