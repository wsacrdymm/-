package com.seuic;

public class string2025 {
    private static String BASE_URL = "http://192.168.1.41:8080";

    public static String getBASE_URL(){
        return BASE_URL;
    }

    private static String Destroyer;  // 销毁人,运保人
    private static String Deliverer;  // 交接人

    public static String getDestroyer() {
        return Destroyer;
    }

    public static void setDestroyer(String destroyer) {
        Destroyer = destroyer;
    }

    public static String getDeliverer() {
        return Deliverer;
    }

    public static void setDeliverer(String deliverer) {
        Deliverer = deliverer;
    }
}
