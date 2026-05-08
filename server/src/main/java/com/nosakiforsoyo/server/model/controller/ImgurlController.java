package com.nosakiforsoyo.server.model.controller;

import com.nosakiforsoyo.server.model.config.ImgurlConfig;
import com.nosakiforsoyo.server.model.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/api/imgurl")
public class ImgurlController {

    @Autowired
    private ImgurlConfig imgurlConfig;

    private final RestTemplate restTemplate = new RestTemplate();

    @PostMapping("/upload")
    public Result<String> upload(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return Result.fail("请选择图片文件");
        }

        // 校验文件类型
        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            return Result.fail("只允许上传图片文件");
        }

        try {
            // 构建 multipart 请求体（仅包含文件）
            MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
            body.add("file", new ByteArrayResource(file.getBytes()) {
                @Override
                public String getFilename() {
                    return file.getOriginalFilename();
                }
            });

            // 设置请求头：token 通过 Authorization: Bearer 传递
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);
            headers.setBearerAuth(imgurlConfig.getToken());

            HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

            // 调用 ImgURL API
            ResponseEntity<Map> response = restTemplate.exchange(
                    imgurlConfig.getApi().getUrl(),
                    HttpMethod.POST,
                    requestEntity,
                    Map.class
            );

            Map<String, Object> respBody = response.getBody();
            if (respBody == null) {
                return Result.fail("ImgURL 响应为空");
            }

            int code = ((Number) respBody.getOrDefault("code", -1)).intValue();
            if (code != 200) {
                String msg = (String) respBody.getOrDefault("msg", "上传失败");
                return Result.fail("ImgURL 上传失败: " + msg);
            }

            // 提取图片 URL
            Map<String, Object> data = (Map<String, Object>) respBody.get("data");
            if (data == null) {
                return Result.fail("未获取到图片地址");
            }
            String imgUrl = (String) data.get("url");
            return Result.ok(imgUrl);

        } catch (IOException e) {
            return Result.fail("文件读取失败: " + e.getMessage());
        } catch (Exception e) {
            return Result.fail("上传失败: " + e.getMessage());
        }
    }
}
