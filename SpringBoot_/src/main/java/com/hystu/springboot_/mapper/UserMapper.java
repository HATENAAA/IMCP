package com.hystu.springboot_.mapper;

import com.hystu.springboot_.entity.User;
import org.apache.ibatis.annotations.*;
import java.util.List;
@Mapper
public interface UserMapper {

    @Insert("INSERT INTO users(username, password, role, factoryName, factoryDescription, contactEmail, realName) VALUES(#{username}, #{password}, #{role}, #{factoryName}, #{factoryDescription}, #{contactEmail}, #{realName})")
    void insert(User user);

    @Select("SELECT * FROM users WHERE username = #{username} AND password = #{password}")
    User findByUsernameAndPassword(@Param("username") String username, @Param("password") String password);

    @Select("SELECT * FROM users WHERE username = #{username}")
    User findByUsername(@Param("username") String username);


    @Select("SELECT COUNT(*) FROM users WHERE username = #{username}")
    int existsByUsername(@Param("username") String username);

    @Select("SELECT * FROM users")
    List<User> findAll();





}
