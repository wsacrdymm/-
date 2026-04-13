package feian;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/*
 * 这个文件的类没什么用
 */
// 解析json文件的静态类和静态方法
public class JsonParser {

    public static String[] parseJsonToArray(String filePath) {
        List<String> jsonList = new ArrayList<>();
        String line;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            while ((line = reader.readLine()) != null) {
                jsonList.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return jsonList.toArray(new String[0]);
    }

    public static void main(String[] args) {
        String filePath = "path/to/your/json/file.json"; // 替换为你的JSON文件路径
        String[] jsonArray = parseJsonToArray(filePath);

        for (String json : jsonArray) {
            System.out.println(json);
        }
    }
}
