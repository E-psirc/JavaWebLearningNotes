package com.itheima.mapper;

import com.itheima.pojo.Emp;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface EmpMapper {
    @Delete("delete from emp where id = #{id}")
    public int delete(Integer id);//返回改变的记录数量

    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("insert into emp(username, name, gender, image, job, entrydate, dept_id, create_time, update_time) " +
            "VALUES (#{username},#{name},#{gender},#{image},#{job},#{entrydate},#{deptId},#{createTime},#{updateTime})")
    public void insert(Emp emp);

    @Update("update emp set username = #{username},name=#{name},gender=#{gender},image=#{image}," +
            "job=#{job},entrydate=#{entryDate},dept_id=#{deptId},update_time=#{updateTime} where id =#{id}")
    public void update(Emp emp);

    @Select("select * from emp where id = #{id}")
    public Emp getById(Integer id);

//    @Select("select * from emp where name like concat('%',#{name},'%') and gender=#{gender} and entrydate between #{begin} and #{end} order by update_time desc")
//    public List<Emp> list(String name, Short gender, LocalDate begin, LocalDate end);

    public List<Emp> list(String name, Short gender, LocalDate begin, LocalDate end);

    //动态更新emp
    public void update2(Emp emp);

    //批量删除
    public void deleteByIds(List<Integer> ids);

}

