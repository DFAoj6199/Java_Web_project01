package com.gzhu.utils;

import com.aliyun.sdk.service.oss2.OSSClient;
import com.aliyun.sdk.service.oss2.OSSClientBuilder;
import com.aliyun.sdk.service.oss2.credentials.CredentialsProvider;
import com.aliyun.sdk.service.oss2.credentials.EnvironmentVariableCredentialsProvider;
import com.aliyun.sdk.service.oss2.models.*;
import com.aliyun.sdk.service.oss2.transport.BinaryData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Component
public class AliyunOSSOperator {

        // 1.直接使用@Value
//    @Value("${aliyun.oss.region}")
//    String region;
//    @Value("${aliyun.oss.bucket}")
//    String bucket;

    // 2.封装
    @Autowired
    private AliyunOSSProperties aliyunOSSProperties;

    public String upload(byte[] data, String originalName) throws Exception {
        String region = aliyunOSSProperties.getRegion();
        String bucket = aliyunOSSProperties.getBucket();

        // 路径+名称合成 年/月/UUID名称
        String url = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy/MM"));
        String uniqueName = UUID.randomUUID() + originalName.substring(originalName.lastIndexOf('.'));
        String key = url + "/" + uniqueName;


        CredentialsProvider provider = new EnvironmentVariableCredentialsProvider();
        OSSClientBuilder clientBuilder = OSSClient.newBuilder()
                .credentialsProvider(provider)
                .region(region);

        try (OSSClient client = clientBuilder.build()) {

            PutObjectResult result = client.putObject(PutObjectRequest.newBuilder()
                            .bucket(bucket)
                            .key(key)
                            .body(BinaryData.fromBytes(data))
                    .build());

            System.out.printf("status code:%d, request id:%s, eTag:%s%n",
                    result.statusCode(), result.requestId(), result.eTag());

        } catch (Exception e) {
            System.out.printf("error:%n%s", e);
        }

        return "https://" + bucket + ".oss-" + region + ".aliyuncs.com/" + key;
    }
}