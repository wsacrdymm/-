package com.seuic.model;

import android.os.Parcel;
import android.os.Parcelable;

public class MoveGoods{
    private long autonum = 0l;
    private String materialName = "";
    private String personName1 = "";
    private String personName2 = "";
    private String muDiDi = "";
    private String huoWuType = "";
    private String chuRuKu = "";
    private String batchName = "";
    private Boolean isDelete = false;

    public long getAutonum() {
        return this.autonum;
    }
    public void setAutonum(long autonum) {this.autonum = autonum;}

    public String getMaterialName() {
        return this.materialName;
    }
    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getPersonName1() {
        return this.personName1;
    }
    public void setPersonName1(String personName1) {this.personName1 = personName1;}

    public String getPersonName2() {
        return this.personName2;
    }
    public void setPersonName2(String personName2) {
        this.personName2 = personName2;
    }

    public String getMuDiDi() {
        return this.muDiDi;
    }
    public void setMuDiDi(String muDiDi) {
        this.muDiDi = muDiDi;
    }

    public String getHuoWuType() {
        return this.huoWuType;
    }
    public void setHuoWuType(String huoWuType) {
        this.huoWuType = huoWuType;
    }

    public String getChuRuKu() {
        return this.chuRuKu;
    }
    public void setChuRuKu(String chuRuKu) {
        this.chuRuKu = chuRuKu;
    }

    public String getBatchName() {
        return this.batchName;
    }
    public void setBatchName(String batchName) {
        this.batchName = batchName;
    }

    public Boolean getIsDelete () {
        return this.isDelete;
    }
    public void setIsDelete(Boolean isDelete) {
        this.isDelete = isDelete;
    }

    //数据库端获取数据时的初始化
    public MoveGoods(long autonum, String materialName, String personName1, String personName2,
                     String muDiDi, String huoWuType, String chuRuKu, String batchName, int isDelete){
        this.setAutonum(autonum);
        this.setMaterialName(materialName);
        this.setPersonName1(personName1);
        this.setPersonName2(personName2);
        this.setMuDiDi(muDiDi);
        this.setHuoWuType(huoWuType);
        this.setChuRuKu(chuRuKu);
        this.setBatchName(batchName);
        this.setIsDelete(isDelete == 1 ? true : false);
    }

    //获取批次数据进行初始化
    public MoveGoods(BatchList batchList) {
        this.setAutonum(0);
        this.setMaterialName("");
        this.setPersonName1(batchList.getPersonName1());
        this.setPersonName2(batchList.getPersonName2());
        this.setMuDiDi(batchList.getMuDiDi());
        this.setHuoWuType(batchList.getHuoWuType());
        this.setChuRuKu(batchList.getChuRuKu());
        this.setBatchName(batchList.getBatchName());
        this.setIsDelete(false);
    }

}


//    // boolean初始化
//    public MoveGoods(long autonum, String materialName, String personName1, String personName2,
//                     String muDiDi, String huoWuType, String chuRuKu, String batchName, Boolean isDelete){
//        this.setAutonum(autonum);
//        this.setMaterialName(materialName);
//        this.setPersonName1(personName1);
//        this.setPersonName2(personName2);
//        this.setMuDiDi(muDiDi);
//        this.setHuoWuType(huoWuType);
//        this.setChuRuKu(chuRuKu);
//        this.setBatchName(batchName);
//        this.setIsDelete(isDelete);
//    }
