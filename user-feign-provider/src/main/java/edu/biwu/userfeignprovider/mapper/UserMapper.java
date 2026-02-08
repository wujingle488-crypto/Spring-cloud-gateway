package edu.biwu.userfeignprovider.mapper;


import edu.biwu.userfeignprovider.pojo.User;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.core.annotation.Order;

import java.util.List;

public interface UserMapper {
    
    @Select("select * from tb_user where id = #{id}")
    User queryById(@Param("id") Long id);
}