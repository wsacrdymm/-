package feian;

import android.os.Parcel;
import android.os.Parcelable;

public class Personid {
    private String id;
    private String name;
    private String section;

    public String getId() {
        return this.id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public  String getName() {return this.name;}
    public void setName(String name) {
        this.name = name;
    }
    public String getSection() {
        return this.section;
    }
    public void setSection(String section) {
        this.section = section;
    }

    public Personid(String id, String name, String section){
        this.id = id;
        this.name = name;
        this.section = section;
    }

    public Personid() {
        this.id = "";
        this.name = "";
        this.section = "";
    }

}
