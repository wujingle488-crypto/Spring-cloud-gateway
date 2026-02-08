package edu.biwu.userfeignprovider;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("edu.biwu.userfeignprovider.mapper")
@SpringBootApplication
public class UserFeignProviderApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserFeignProviderApplication.class, args);
    }

}
