package com.learning.springbootmybatistest;

import com.learning.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.learning.pojo.User;
import java.util.List;

@SpringBootTest
class SpringbootMybatisTestApplicationTests {

    @Autowired
    private UserMapper userMapper;
    @Test
    void contextLoads() {
        List<User> users = userMapper.list();
        users.stream().forEach(user -> System.out.println(user));
    }

}
