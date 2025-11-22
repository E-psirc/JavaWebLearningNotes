package com.example.springbootwebreqresp.dao.impl;

import com.example.springbootwebreqresp.dao.EmpDao;
import com.example.springbootwebreqresp.pojo.Emp;
import com.example.springbootwebreqresp.utils.XmlParserUtils;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("EmpDaoA")
public class EmpDaoA implements EmpDao {
    @Override
    public List<Emp> listEmp() {
        //1.加载并解析emp.xml
        String file = this.getClass().getClassLoader().getResource("emp.xml").getFile();
        System.out.println(file);
        List<Emp> empList = XmlParserUtils.parse(file, Emp.class);
        return empList;
    }
}
