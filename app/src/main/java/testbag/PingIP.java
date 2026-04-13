package testbag;

import android.util.Log;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class PingIP {
    void pingIP(){
        //ping IP和ping 网关
        Log.d("正在ping网关","a");
        new Thread(() -> {
            try {
                Process process = Runtime.getRuntime().exec("ping -c 4 192.168.1.254");
                BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                String line;
                while ((line = reader.readLine()) != null) {
                    Log.d("Ping", line);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            Log.d("正在ping网关","a");
        }).start();
    }
}
