package com.example.mybatis.repository;

import com.example.mybatis.dto.request.UserRequest;
import com.example.mybatis.model.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserRepository {

    @Results(id = "userMapper", value={
            @Result(property = "fullName", column = "name")
    })

    @Select("select * from person")
    List<User> getUser();


    @ResultMap("userMapper")
    @Select("""
    insert into person (name, address, salary, age) values (#{user.fullName}, #{user.address}, #{user.salary}, #{user.age} )
    returning *
""")
    User createUser(@Param("user") UserRequest userRequest);

    @ResultMap("userMapper")
    @Select("""
    update person set name=#{req.fullName}, address=#{req.address}, age=${req.age}, salary=#{req.salary}
    where id = #{user_id}
    returning *

""")
    User updateUser(@Param("user_id") Long id, @Param("req") UserRequest userRequest);

    @ResultMap("userMapper")
    @Select("""
    select * from person where id = #{id}
""")
    User getUserById(@Param("id") Integer id);
}