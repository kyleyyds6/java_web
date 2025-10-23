package com.learning.mapper;


import com.learning.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserMapper {

    @Select("select id, username, email, password_hash, phone, role, status, last_login_ip, last_login_at, created_at, updated_at from users")
    public List<User> list();


}
