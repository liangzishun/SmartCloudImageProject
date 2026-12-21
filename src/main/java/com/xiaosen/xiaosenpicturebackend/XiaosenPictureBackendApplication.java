package com.xiaosen.xiaosenpicturebackend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@MapperScan("com.xiaosen.xiaosenpicturebackend.mapper")
@EnableAspectJAutoProxy(exposeProxy = true)
public class XiaosenPictureBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(XiaosenPictureBackendApplication.class, args);
    }

}
