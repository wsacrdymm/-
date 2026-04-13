package com.seuic.tools;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.TelephonyManager;

import java.lang.reflect.Method;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.List;

public class Utils {
    @SuppressLint("MissingPermission")
    public static String getMeid(Context ctx) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            TelephonyManager tm =
                    (TelephonyManager) ctx.getSystemService(Context.TELEPHONY_SERVICE);
            return tm.getMeid();          // 8.0+
        } else {
            try {                         // 5.0-7.x 反射
                Class<?> c = Class.forName("android.os.SystemProperties");
                Method get = c.getMethod("get", String.class, String.class);
                return (String) get.invoke(null, "ril.cdma.meid", "");
            } catch (Exception e) {
                return "";
            }
        }
    }
    @SuppressLint("HardwareIds")
    public static String getWifiMac(Context ctx) {
//        // Android 10 之前
//        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
//            try {
//                WifiManager wm = (WifiManager) ctx.getApplicationContext()
//                        .getSystemService(Context.WIFI_SERVICE);
//                return wm.getConnectionInfo().getMacAddress();
//            } catch (Exception ignore) {}
//        }

        // Android 10+ 走 NetworkInterface
        try {
            List<NetworkInterface> nis =
                    Collections.list(NetworkInterface.getNetworkInterfaces());
            for (NetworkInterface ni : nis) {
                if (!ni.getName().equalsIgnoreCase("wlan0")) continue;
                byte[] addr = ni.getHardwareAddress();
                if (addr == null || addr.length == 0) return "";
                StringBuilder sb = new StringBuilder();
                for (byte b : addr) {
                    sb.append(String.format("%02X:", b));
                }
                if (sb.length() > 0) sb.deleteCharAt(sb.length() - 1);
                return sb.toString();
            }
        } catch (Exception ignore) {}
        return "";
    }

}