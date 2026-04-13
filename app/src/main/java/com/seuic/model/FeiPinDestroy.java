package com.seuic.model;

public class FeiPinDestroy {

    private long autonum = 0l;
    private String materialName = "";
    private String personName1 = "";
    private String personName2 = "";
    private String operateType = "";
    private String batchName = "";
    private Boolean isDelete = false;

    public long getAutonum() {
        return autonum;
    }
    public void setAutonum(long autonum) {
        this.autonum = autonum;
    }

    public String getMaterialName(){
        return this.materialName;
    }
    public void setMaterialName(String materialName){
        this.materialName = materialName;
    }

    public String getPersonName1() {
        return personName1;
    }
    public void setPersonName1(String personName1) {
        this.personName1 = personName1;
    }

    public String getPersonName2() {
        return personName2;
    }
    public void setPersonName2(String personName2) {
        this.personName2 = personName2;
    }

    public String getOperateType() {
        return operateType;
    }
    public void setOperateType(String operateType) {
        this.operateType = operateType;
    }

    public String getBatchName() {
        return batchName;
    }
    public void setBatchName(String batchName) {
        this.batchName = batchName;
    }

    public Boolean getIsDelete() {
        return isDelete;
    }
    public void setIsDelete(Boolean delete) {
        isDelete = delete;
    }


    //数据库端获取数据时的初始化
    public FeiPinDestroy(long autonum, String materialName, String personName1, String personName2, String operateType, String batchName, int isDelete){
        this.setAutonum(autonum);
        this.setMaterialName(materialName);
        this.setPersonName1(personName1);
        this.setPersonName2(personName2);
        this.setOperateType(operateType);
        this.setBatchName(batchName);
        this.setIsDelete(isDelete == 1 ? true:false);
    }
    //获取批次数据进行初始化
    public FeiPinDestroy(FeiPinDestroyList FeiPinDestroyList){
        this.setAutonum(0);
        this.setMaterialName("");
        this.setPersonName1(FeiPinDestroyList.getPersonName1());
        this.setPersonName2(FeiPinDestroyList.getPersonName2());
        this.setOperateType(FeiPinDestroyList.getOperateType());
        this.setBatchName(FeiPinDestroyList.getBatchName());
        this.setIsDelete(false);
    }
}
