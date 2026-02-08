package edu.biwu.orderfeignconsumer.web;

import edu.biwu.orderfeignconsumer.pojo.Order;
import edu.biwu.orderfeignconsumer.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/{orderId}")
    public Order queryOrderByUserId(@PathVariable("orderId") Long orderId,
                                    @RequestHeader(name = "age",required = false) String age,
                                    String date) {
        System.out.println("age=" + age);
        System.out.println("date=" + date);
        //根据id查询订单信息及关联的用户信息
        return orderService.queryOrderByUserId(orderId);
    }
}
