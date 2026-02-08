package edu.biwu.orderfeignconsumer.feign;


import edu.biwu.orderfeignconsumer.pojo.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * 我们通过@FeignClient注解实现了一个Feign客户端，
 * 在@FeignClient中指定服务的id(applicaton name),接口中定义的方法其实就相当于服务提供者controller中方法的抽象
 * path属性类似provider的@RequestMapping
 */
@FeignClient(value = "user-feign-provider",path = "/user")
public interface UserFeignService {
    @GetMapping("/{id}")
    User queryById(@PathVariable("id") Long id);
}
