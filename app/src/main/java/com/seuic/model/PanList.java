package com.seuic.model;

import android.os.Parcel;
import android.os.Parcelable;

public class PanList implements Parcelable {
    private long autonum = 0l;
    private int panCount = 0;
    private int ying  = 0;
    private int kui  = 0;
    private String kuName = "";
    private String panKuPerson1 = "";
    private String panKuPerson2 = "";
    private String createTime = "";
    private String createBy = "";
    private Boolean isDelete = false;
    private Boolean isFinal = false;

    public PanList() {

    }

    public long getAutonum() {
        return this.autonum;
    }
    public void setAutonum(long autonum) {this.autonum = autonum;}

    public int getPanCount() {
        return this.panCount;
    }
    public void setPanCount(int panCount) {this.panCount = panCount;}

    public int getYing() {
        return this.ying;
    }
    public void setYing(int ying) {this.ying = ying;}

    public int getKui() {
        return this.kui;
    }
    public void setKui(int kui) {this.kui = kui;}

    public String getKuName() {
        return this.kuName;
    }
    public void setKuName(String kuName) {
        this.kuName = kuName;
    }

    public String getPanKuPerson1() {
        return this.panKuPerson1;
    }
    public void setPanKuPerson1(String panKuPerson1) {this.panKuPerson1 = panKuPerson1;}

    public String getPanKuPerson2() {
        return this.panKuPerson2;
    }
    public void setPanKuPerson2(String panKuPerson2) {this.panKuPerson2 = panKuPerson2;}

    public String getCreateTime() {
        return this.createTime;
    }
    public void setCreateTime(String CreateTime) {this.createTime = CreateTime;}

    public String getCreateBy() {
        return this.createBy;
    }
    public void setCreateBy(String CreateBy) {this.createBy = CreateBy;}

    public Boolean getIsDelete () {
        return this.isDelete;
    }
    public void setIsDelete(Boolean isDelete) {
        this.isDelete = isDelete;
    }

    public Boolean getIsFinal () {
        return this.isFinal;
    }
    public void setIsFinal(Boolean isFinal) {
        this.isFinal = isFinal;
    }

    //数据库端获取数据时的初始化
    public PanList(long autonum, int panCount, int ying, int kui, String kuName, String panKuPerson1, String panKuPerson2, String createTime, String createBy, int isDelete, int isFinal){
        this.autonum = autonum;
        this.panCount = panCount;
        this.ying = ying;
        this.kui = kui;
        this.kuName = kuName;
        this.panKuPerson1 = panKuPerson1;
        this.panKuPerson2 = panKuPerson2;
        this.createTime = createTime;
        this.createBy = createBy;
        this.isDelete = isDelete == 1;
        this.isFinal = isFinal == 1;
    }

    //利用Intent传参时使用的初始化方法
    protected PanList(Parcel in) {
        this.autonum = in.readLong();
        this.panCount = in.readInt();
        this.ying = in.readInt();
        this.kui = in.readInt();
        this.kuName = in.readString();
        this.panKuPerson1 = in.readString();
        this.panKuPerson2 = in.readString();
        this.createTime = in.readString();
        this.createBy = in.readString();
        this.isDelete = in.readBoolean();
        this.isFinal = in.readBoolean();
    }

    // 当你实现Parcelable接口时，你需要提供一个名为CREATOR的静态字段，这个字段是实现Parcelable.Creator<T>接口的一个实例
    public static final Creator<PanList> CREATOR = new Creator<PanList>() {
        @Override
        public PanList createFromParcel(Parcel in) {
            return new PanList(in);
        }

        @Override
        public PanList[] newArray(int size) {
            return new PanList[size];
        }
    };
    @Override
    public int describeContents() {
        return 0;
    }
    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(autonum);
        dest.writeInt(panCount);
        dest.writeInt(ying);
        dest.writeInt(kui);
        dest.writeString(kuName);
        dest.writeString(panKuPerson1);
        dest.writeString(panKuPerson2);
        dest.writeString(createTime);
        dest.writeString(createBy);
        dest.writeBoolean(isDelete);
        dest.writeBoolean(isFinal);
    }
}
