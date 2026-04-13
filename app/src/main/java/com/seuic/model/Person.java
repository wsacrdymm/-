package com.seuic.model;

public class Person {
    private Long autonum = 0l;
    private String number = "";
    private String gxname = "";
    private String name = "";
    private Boolean isDelete = false;

    public Long getAutonum() {
        return this.autonum;
    }
    public void setAutonum(Long autonum) {this.autonum = autonum;}

    public String getNumber() {
        return this.number;
    }
    public void setNumber(String number) {this.number = number;}

    public String getGxname() {
        return this.gxname;
    }
    public void setGxname(String gxname) {this.gxname = gxname;}

    public String getName() {
        return this.name;
    }
    public void setName(String name) {this.name = name;}

    public Boolean getIsDelete() {
        return this.isDelete;
    }
    public void setIsDelete(Boolean isDelete) {this.isDelete = isDelete;}

    public Person() {
    }

    public Person(Long autonum, String number, String gxname, String name, int isDelete) {
        this.autonum = autonum;
        this.number = number;
        this.gxname = gxname;
        this.name = name;
        this.isDelete = isDelete == 1 ? true : false;
    }
}
