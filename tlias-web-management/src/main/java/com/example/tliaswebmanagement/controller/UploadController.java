package com.example.tliaswebmanagement.controller;

import com.example.tliaswebmanagement.pojo.Result;
import com.example.tliaswebmanagement.utils.AliOSSUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {
//本地存储
//    @PostMapping("/upload")
//    public Result upload(String username, Integer age, MultipartFile image) throws Exception {
//        log.info("文件上传：{}，{}，{}", username, age, image);
//        //获取原始文件名
//        String originalFilename = image.getOriginalFilename();
//        //构建新的文件名
//        String newFileName = UUID.randomUUID().toString() + originalFilename.substring(originalFilename.lastIndexOf("."));
//        image.transferTo(new File("D:\\IdeaProject\\testFiles\\" + newFileName));
//        return Result.success();
//    }

    @Autowired
    private AliOSSUtils aliOSSUtils;

    @PostMapping("/upload")
    public Result upload(MultipartFile image) throws IOException {
        log.info("文件上传，文件名：{}",image.getOriginalFilename());
        //调用阿里云oss类进行文件上传
        String url = aliOSSUtils.upload(image);
        log.info("文件上传完成，文件url：{}",url);
        return Result.success(url);
    }
}
