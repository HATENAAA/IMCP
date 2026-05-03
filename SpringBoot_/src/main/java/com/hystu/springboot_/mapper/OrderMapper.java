package com.hystu.springboot_.mapper;

import com.hystu.springboot_.entity.Order;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderMapper {

    @Insert("INSERT INTO orders (productName, quantity, factoryName) " +
            "VALUES (#{productName}, #{quantity}, #{factoryName})")
    void insert(Order order);

    @Select("SELECT * FROM orders WHERE id = #{id}")
    Order findById(Long id);

    @Select("SELECT * FROM orders")
    List<Order> findAll();

    @Update("UPDATE orders SET productName = #{productName}, quantity = #{quantity}, factoryName = #{factoryName} " + // 更新更新语句
            "WHERE id = #{id}")
    void update(Order order);

    @Delete("DELETE FROM orders WHERE id = #{id}")
    void delete(Long id);
}
