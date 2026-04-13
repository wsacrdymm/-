package com.seuic.model;

public class PanKuTotal {
    private long autonum = 0l;
    private String ID = "";
    private String materialName = "";
    private long kuid = 0l;
    private String yingKui = "";
    private Boolean isDelete = false;

    public long getAutonum() {
        return this.autonum;
    }
    public void setAutonum(long autonum) {this.autonum = autonum;}

    public String getID() {
        return this.ID;
    }
    public void setID(String ID) {this.ID = ID;}

    public String getMaterialName() {
        return this.materialName;
    }
    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public long getKuid() {
        return this.kuid;
    }
    public void setKuid(long kuid) {this.kuid = kuid;}

    public String getYingKui() {
        return this.yingKui;
    }
    public void setYingKui(String yingKui) {this.yingKui = yingKui;}

    public Boolean getIsDelete () {
        return this.isDelete;
    }
    public void setIsDelete(Boolean isDelete) {
        this.isDelete = isDelete;
    }

    //数据库端获取数据时的初始化
    public PanKuTotal(long autonum, String ID, String materialName, long kuid, String yingKui, int isDelete){
        this.autonum = autonum;
        this.ID = ID;
        this.materialName = materialName;
        this.kuid = kuid;
        this.yingKui = yingKui;
        this.isDelete = isDelete == 1 ? true : false;
    }

    //数据库端获取数据时的初始化
    public PanKuTotal(String materialName, long kuid, String yingkui){
        this.materialName = materialName;
        this.kuid = kuid;
        this.yingKui = yingkui;
    }
}
