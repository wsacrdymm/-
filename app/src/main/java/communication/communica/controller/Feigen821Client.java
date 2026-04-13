package communication.communica.controller;

import communication.communica.Model.Feigen821Model;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.seuic.string2025;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * 不依赖Spring框架的Feigen821Controller客户端工具类
 * 使用Java原生HttpURLConnection和Jackson处理JSON
 */
public class Feigen821Client {
    // 服务器基础URL
    private static final String Feigen_URL = string2025.getBASE_URL() + "/Feigen821";
    // Jackson对象映射器，用于JSON序列化和反序列化
    private final ObjectMapper objectMapper;
    public Feigen821Client() {
        this.objectMapper = new ObjectMapper();
    }


    private String sendPostString(String urlPath, Object requestBody) throws Exception {
        URL url = new URL(Feigen_URL+ urlPath);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        try {
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            connection.setRequestProperty("Accept", "*/*"); // 接受任意类型响应
            connection.setDoOutput(true);
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            // 发送请求体
            if (requestBody != null) {
                try (OutputStream os = connection.getOutputStream()) {
                    byte[] input = objectMapper.writeValueAsString(requestBody).getBytes(StandardCharsets.UTF_8);
                    os.write(input, 0, input.length);
                }
            }

            // 处理响应
            int responseCode = connection.getResponseCode();
            if (responseCode < 200 || responseCode >= 300) {
                throw new IOException("请求失败，响应码: " + responseCode);
            }

            // 读取原始字符串响应
            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    response.append(line);
                }
                return response.toString();
            }
        } finally {
            connection.disconnect();
        }
    }

    /**
     * 发送POST请求通用方法（返回JSON并解析为指定类型）
     */
    private <T, R> R sendPostJson(String urlPath, T requestBody, TypeReference<R> typeReference) throws Exception {
        String jsonResponse = sendPostString(urlPath, requestBody);
        // 处理空响应（如果响应为空，返回null）
        if (jsonResponse == null || jsonResponse.trim().isEmpty()) {
            return null;
        }
        return objectMapper.readValue(jsonResponse, typeReference);
    }

    // 1. 单条插入（服务器返回字符串）
    public String insert(Feigen821Model entity) throws Exception {
        return sendPostString("/insert", entity);
    }

    // 2. 批量插入（服务器返回字符串）
    public String inserts(List<Feigen821Model> entities) throws Exception {
        return sendPostString("/inserts", entities);
    }

    // 3. 删除（服务器返回字符串）
    public String deleteByAutonum(int autonum) throws Exception {
        return sendPostString("/deleteByAutonum", autonum);
    }

    // 4. 更新（服务器返回字符串）

    public String update(Feigen821Model entity) throws Exception {
        return sendPostString("/update", entity);
    }

    // 5. 根据autonum查询（服务器返回JSON对象）
    public Feigen821Model findByAutonum(Integer autonum) throws Exception {
        return sendPostJson(
                "/findByAutonum",
                autonum,
                new TypeReference<Feigen821Model>() {}
        );
    }

    // 6. 查询所有（服务器返回JSON数组）
    public List<Feigen821Model> findAll(int flag) throws Exception {
        return sendPostJson(
                "/findAll",
                flag,
                new TypeReference<List<Feigen821Model>>() {}
        );
    }
}