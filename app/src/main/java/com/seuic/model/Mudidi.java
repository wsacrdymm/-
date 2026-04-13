package com.seuic.model;

public class Mudidi {
    private Long autonum = 0l;
    private String type = "";
    private String menutype = "";
    private String mudidi = "";
    private Boolean isDelete = false;

    public Long getAutonum() {
        return this.autonum;
    }
    public void setAutonum(Long autonum) {this.autonum = autonum;}

    public String getType() {
        return this.type;
    }
    public void setType(String type) {this.type = type;}

    public String getMenutype() {
        return this.menutype;
    }
    public void setMenutype(String menutype) {this.menutype = menutype;}

    public String getMudidi() {
        return this.mudidi;
    }
    public void setMudidi(String mudidi) {this.mudidi = mudidi;}

    public Boolean getIsDelete() {
        return this.isDelete;
    }
    public void setIsDelete(Boolean isDelete) {this.isDelete = isDelete;}

    public Mudidi(Long autonum, String menutype, String type, String mudidi, int isDelete) {
        this.autonum = autonum;
        this.menutype = menutype;
        this.type = type;
        this.mudidi = mudidi;
        this.isDelete = isDelete == 1 ? true : false;
    }
}
