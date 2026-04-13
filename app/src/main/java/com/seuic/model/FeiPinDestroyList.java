package com.seuic.model;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.Date;

public class FeiPinDestroyList implements Parcelable {

    private Long autonum = 0l;

    private String personName1 = ""; // 运保人

    private String personName2 = ""; // 交接人

    private String operateType = ""; //操作类型
    private String batchName = "";  // 批次的名称
    private int batchCount = 0; // 批次处理数据的数量

    private Boolean isDelete = false;

    public long getAutonum() {
        return this.autonum;
    }
    public void setAutonum(long autonum) {
        this.autonum = autonum;
    }

    public String getPersonName1() {
        return this.personName1;
    }
    public void setPersonName1(String personName1) {
        this.personName1 = personName1;
    }

    public String getPersonName2() {
        return this.personName2;
    }
    public void setPersonName2(String personName2) {
        this.personName2 = personName2;
    }

    public String getBatchName() {
        return this.batchName;
    }

    public void setBatchName(String batchName) {
        this.batchName = batchName;
    }

    public int getBatchCount() {
        return this.batchCount;
    }
    public void setBatchCount(int batchCount) {
        this.batchCount = batchCount;
    }

    public Boolean getIsDelete() {
        return this.isDelete;
    }
    public void setIsDelete(Boolean delete) {
        isDelete = delete;
    }

    public String getOperateType(){
        return this.operateType;
    }
    public void setOperateType(String operateType) {
        this.operateType = operateType;
    }

    public FeiPinDestroyList(int autonum, String batchName, String personName1, String personName2, String operateType,  int batchCount, int isDelete){
        this.autonum = Long.valueOf(autonum);
        this.batchName = batchName;
        this.personName1 = personName1;
        this.personName2 = personName2;
        this.operateType = operateType;
        this.batchCount = batchCount;
        this.isDelete = isDelete == 1 ? true: false;
    }

    public FeiPinDestroyList(String personName1, String personName2, String operateType){
        this.setAutonum(0L);
        this.setBatchName("");
        this.setPersonName1(personName1);
        this.setPersonName2(personName2);
        this.setOperateType(operateType);
        this.setBatchCount(0);
        this.setIsDelete(false);
    }

    //利用Intent传参时使用的初始化方法
    protected FeiPinDestroyList(Parcel in) {
        autonum = in.readLong();
        batchName = in.readString();
        personName1 = in.readString();
        personName2 = in.readString();
        operateType = in.readString();
        batchCount = in.readInt();
        isDelete = in.readBoolean();
    }

    public static final Parcelable.Creator<FeiPinDestroyList> CREATOR = new Parcelable.Creator<FeiPinDestroyList>() {
        @Override
        public FeiPinDestroyList createFromParcel(Parcel in) {
            return new FeiPinDestroyList(in);
        }

        @Override
        public FeiPinDestroyList[] newArray(int size) {
            return new FeiPinDestroyList[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(autonum);
        parcel.writeString(batchName);
        parcel.writeString(personName1);
        parcel.writeString(personName2);
        parcel.writeString(operateType);
        parcel.writeInt(batchCount);
        parcel.writeBoolean(isDelete);
    }
}
