package edu.biwu.orderfeignconsumer.service;


import edu.biwu.orderfeignconsumer.feign.UserFeignService;
import edu.biwu.orderfeignconsumer.mapper.OrderMapper;
import edu.biwu.orderfeignconsumer.pojo.Order;
import edu.biwu.orderfeignconsumer.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private OrderMapper orderMapper;

    //@Autowired
    //private RestTemplate restTemplate;
    @Autowired
    UserFeignService userFeignService;


    //public Order queryOrderById(Long orderId) {
    //    // 1.查询订单
    //    Order order = orderMapper.findById(orderId);
    //    // 2. 定义请求的URL
    //    //String url = "http://localhost:8081/user/"+order.getUserId();
    //
    //    //根据服务名消费服务
    //    String url = "http://user-nacos-config-provider/user/" + order.getUserId();
    //    // 3. 发送http请求，然后将返回的参数通过反射的方式封装到User对象。
    //    User forObject = restTemplate.getForObject(url, User.class);
    //    order.setUser(forObject);
    //    // 4.返回
    //    return order;
    //}

    public Order queryOrderByUserId(Long orderId) {
        // 1.查询订单
        Order order = orderMapper.queryOrderByUserId(orderId);

        //2.通过Fein调用user-feign-provider中的服务
        User user = userFeignService.queryById(order.getUserId());
        order.setUser(user);

        return order;
    }
}
