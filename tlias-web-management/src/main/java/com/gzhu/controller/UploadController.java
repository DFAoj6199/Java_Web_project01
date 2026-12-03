package com.gzhu.controller;

import com.aliyun.sdk.service.oss2.encryption.RsaMasterCipher;
import com.gzhu.pojo.Result;
import com.gzhu.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {

    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    /**
     * 文件保存至本地
     */
//    @PostMapping("/upload")
//    public Result upload(String name, Integer age, @RequestParam("file") MultipartFile multipartFile) throws Exception{
//        log.info("接收参数：{} {} {}", name, age, multipartFile);
//        // 1. 获取原始文件名
//        String originalName = multipartFile.getOriginalFilename();
//
//        // 2. 生成唯一文件名（UUID）
//        String uniqueName = UUID.randomUUID() + originalName.substring(originalName.lastIndexOf('.'));
//
//        // 3. 保存到指定文件夹
//        multipartFile.transferTo(new File("D://files/" + uniqueName));
//        return Result.success();
//    }

    /**
     * 保存图片至CSS
     */
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        log.info("接收图片：{}", file);
        String url = aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        log.info("图片链接：{}", url);
        return Result.success(url);
    }
}
