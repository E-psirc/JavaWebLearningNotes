package com.example.springbootwebreqresp.controller;

import com.example.springbootwebreqresp.pojo.Emp;
import com.example.springbootwebreqresp.pojo.Result;
import com.example.springbootwebreqresp.service.EmpService;
import com.example.springbootwebreqresp.service.impl.EmpServiceA;
import com.example.springbootwebreqresp.utils.XmlParserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController("EmpController")
public class EmpController {

    @Autowired
    EmpService empService;

    @RequestMapping("/listEmp")
    public Result list(){

        List<Emp> empList = empService.listEmp();

        return Result.success(empList);
    }


//    @RequestMapping("/listEmp")
//    public Result list(){
//
//        //1.加载并解析emp.xml
//        String file = this.getClass().getClassLoader().getResource("emp.xml").getFile();
//        System.out.println(file);
//        List<Emp> empList = XmlParserUtils.parse(file, Emp.class);
//
//        //2.对数据进行转换处理
//        empList.stream().forEach(emp -> {
//            String gender = emp.getGender();
//            if ("1".equals(gender)){
//                emp.setGender("男");
//            }else if("2".equals(gender)){
//                emp.setGender("女");
//            }
//
//            String job = emp.getJob();
//            if ("1".equals(job)){
//                emp.setJob("讲师");
//            }else if("2".equals(job)){
//                emp.setJob("班主任");
//            }else if("3".equals(job)){
//                emp.setJob("就业指导");
//            }
//
//        });
//
//        return Result.success(empList);
//    }

}
