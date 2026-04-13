package com.seuic.model;

import android.os.Parcel;
import android.os.Parcelable;

public class BanChengPinList implements Parcelable {
    private Long autonum = 0l;
    private String batchName = "";
    private String personName1 = "";
    private String personName2 = "";
    private String muDiDi = "";
    private String huoWuType = "";
    private String chuRuKu = "";
    private int batchCount = 0;
    private Boolean isDelete = false;

    public long getAutonum() {
        return this.autonum;
    }
    public void setAutonum(long autonum) {this.autonum = autonum;}

    public String getBatchName() {
        return this.batchName;
    }
    public void setBatchName(String batchName) {this.batchName = batchName;}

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

    public int getBatchCount() {
        return this.batchCount;
    }
    public void setBatchCount(int batchCount) {this.batchCount = batchCount;}

    public Boolean getIsDelete() {
        return this.isDelete;
    }
    public void setIsDelete(Boolean isDelete) {this.isDelete = isDelete;}

    public BanChengPinList() {
    }

    public BanChengPinList(int autonum, String batchName, String personName1, String personName2, String muDiDi, String huoWuType, String chuRuKu, int batchCount, int isDelete) {
        this.autonum = Long.valueOf(autonum);
        this.batchName = batchName;
        this.personName1 = personName1;
        this.personName2 = personName2;
        this.muDiDi = muDiDi;
        this.huoWuType = huoWuType;
        this.chuRuKu = chuRuKu;
        this.batchCount = batchCount;
        this.isDelete = isDelete == 1 ? true : false;
    }

    // Login2活动调用的初始化
    public BanChengPinList(String personName1, String personName2, String chuRuKu){
        this.setAutonum(0);
        this.setPersonName1(personName1);
        this.setPersonName2(personName2);
        this.setMuDiDi("");
        this.setHuoWuType("");
        this.setChuRuKu(chuRuKu);
        this.setBatchName("");
        this.setBatchCount(0);
        this.setIsDelete(false);
    }

    //利用Intent传参时使用的初始化方法
    protected BanChengPinList(Parcel in) {
        //这里不能用this.set方法。
        autonum =in.readLong();
        batchName = in.readString();
        personName1 = in.readString();
        personName2 = in.readString();
        muDiDi = in.readString();
        huoWuType = in.readString();
        chuRuKu = in.readString();
        batchCount = in.readInt();
        isDelete = in.readBoolean();
    }

    public static final Parcelable.Creator<BanChengPinList> CREATOR = new Parcelable.Creator<BanChengPinList>() {
        @Override
        public BanChengPinList createFromParcel(Parcel in) {
            return new BanChengPinList(in);
        }

        @Override
        public BanChengPinList[] newArray(int size) {
            return new BanChengPinList[size];
        }
    };
    @Override
    public int describeContents() {
        return 0;
    }
    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(autonum);
        dest.writeString(batchName);
        dest.writeString(personName1);
        dest.writeString(personName2);
        dest.writeString(muDiDi);
        dest.writeString(huoWuType);
        dest.writeString(chuRuKu);
        dest.writeInt(batchCount);
        dest.writeBoolean(isDelete);
    }
}
