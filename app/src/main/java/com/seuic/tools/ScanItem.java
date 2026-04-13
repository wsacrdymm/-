package com.seuic.tools;

public class ScanItem {

    private String code;
    public ScanItem(String code) { this.code = code; }
    public String getCode() { return code; }
    /* ÏÔÊ¾ÎÄ×Ö£ºĞòºÅ + ÌõÂë */
    public String getShowText(int index) {
        return (index + 1) + ": " + code;
    }
}
