package edu.biwu.orderfeignconsumer.mapper;


import edu.biwu.orderfeignconsumer.pojo.Order;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface OrderMapper {

    @Select("SELECT * FROM tb_order WHERE id= #{orderId}")
    Order queryOrderByUserId(Long orderId);
}
