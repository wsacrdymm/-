package com.seuic.tools;

import android.os.AsyncTask;
import android.util.Log;
import org.json.JSONObject;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;


/**
 * 用于向指定接口发送JSON格式数据的工具类
 * 一共有一个方法一个内部类(一入一出)
 * 一个接受调用处理网络请求类；一个类发送JSON对象方法
 */
public class SendToWindows {
    private static final String TAG = "HttpClient";
    private static final String BASE_URL = "http://192.168.1.52:8080";
    private static final String POST_ENDPOINT = "/postJson";

    // 回调接口，用于处理请求结果
    public interface OnRequestListener {
        void onSuccess(String response);
        void onFailure(String errorMessage);
    }

    /**
     * 发送JSON数据到指定接口
     * @param jsonObject 要发送的JSON对象
     * @param listener 回调监听器
     */
    public void postJson(JSONObject jsonObject, OnRequestListener listener) {
        new PostJsonTask(listener).execute(jsonObject);
    }

    /**
     * 异步任务类，处理网络请求
     */
    private class PostJsonTask extends AsyncTask<JSONObject, Void, String> {
        private OnRequestListener listener;
        private String errorMessage;

        public PostJsonTask(OnRequestListener listener) {
            this.listener = listener;
        }

        @Override
        protected String doInBackground(JSONObject... jsonObjects) {
            if (jsonObjects == null || jsonObjects.length == 0) {
                errorMessage = "没有提供JSON数据";
                return null;
            }

            JSONObject jsonObject = jsonObjects[0];
            HttpURLConnection urlConnection = null;

            try {
                // 创建URL对象
                URL url = new URL(BASE_URL + POST_ENDPOINT);

                // 打开连接
                urlConnection = (HttpURLConnection) url.openConnection();
                urlConnection.setRequestMethod("POST");
                urlConnection.setDoOutput(true);
                urlConnection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                urlConnection.setConnectTimeout(10000); // 10秒连接超时
                urlConnection.setReadTimeout(10000);    // 10秒读取超时

                // 发送JSON数据
                try (OutputStream os = urlConnection.getOutputStream()) {
                    byte[] input = jsonObject.toString().getBytes(StandardCharsets.UTF_8);
                    os.write(input, 0, input.length);
                }

                // 检查响应码
                int responseCode = urlConnection.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    // 读取响应内容
                    try (java.util.Scanner s = new java.util.Scanner(urlConnection.getInputStream()).useDelimiter("\\A")) {
                        return s.hasNext() ? s.next() : "";
                    }
                } else {
                    errorMessage = "服务器响应错误: " + responseCode;
                    return null;
                }
            } catch (Exception e) {
                errorMessage = "请求失败: " + e.getMessage();
                Log.e(TAG, "请求异常", e);
                return null;
            } finally {
                if (urlConnection != null) {
                    urlConnection.disconnect();
                }
            }
        }

        @Override
        protected void onPostExecute(String result) {
            super.onPostExecute(result);
            if (listener != null) {
                if (result != null) {
                    listener.onSuccess(result);
                } else {
                    listener.onFailure(errorMessage);
                }
            }
        }
    }
}
