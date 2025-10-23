package com.learning.mapper;

import com.learning.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {
    @Select("select * from dept")
    List<Dept> list();

    @Delete("delete from dept where id=#{id}")
    void delete(Long id);

    @Insert("insert into dept(name,create_time,update_time) values(#{name},#{createTime},#{updateTime})")
    void add(Dept dept);

    @Select("select * from tlias.dept where id = #{id}")
    Dept get(Long id);

    @Update("update tlias.dept set name=#{name},update_time=#{updateTime} where id=#{id}")
    void update(Dept dept);
}
