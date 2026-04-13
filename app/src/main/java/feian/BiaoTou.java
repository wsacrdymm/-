package feian;

import android.os.Parcel;
import android.os.Parcelable;

import org.json.JSONException;
import org.json.JSONObject;

public class BiaoTou implements Parcelable {
    private String personName1 = "";
    private String personName2 = "";
    private String personBuMen1 = "";
    private String personBuMen2 = "";
    private String personid1 = "";
    private String personid2 = "";
    private String muDiDi = "";
    private String huoWuType = "";
    private String chuRuKu = "";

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

    public String getPersonBuMen1() {
        return this.personBuMen1;
    }
    public void setPersonBuMen1(String personBuMen1) {this.personBuMen1 = personBuMen1;}

    public String getPersonBuMen2() {
        return this.personBuMen2;
    }
    public void setPersonBuMen2(String personBuMen2) {
        this.personBuMen2 = personBuMen2;
    }

    public String getPersonid1() {
        return this.personid1;
    }
    public void setPersonid1(String personid1) {this.personid1 = personid1;}

    public String getPersonid2() {
        return this.personid2;
    }
    public void setPersonid2(String personid2) {
        this.personid2 = personid2;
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

    // 正常的初始化
    public BiaoTou(){
        this.setPersonName1("");
        this.setPersonName2("");
        this.setPersonBuMen1("");
        this.setPersonBuMen2("");
        this.setPersonid1("");
        this.setPersonid2("");
        this.setMuDiDi("");
        this.setHuoWuType("");
        this.setChuRuKu("");
    }

    public BiaoTou(String personName1, String personName2, String personBuMen1, String personBuMen2, String personid1, String personid2, String muDiDi, String huoWuType,String chuRuKu){
        this.setPersonName1(personName1);
        this.setPersonName2(personName2);
        this.setPersonBuMen1(personBuMen1);
        this.setPersonBuMen2(personBuMen2);
        this.setPersonid1(personid1);
        this.setPersonid2(personid2);
        this.setMuDiDi(muDiDi);
        this.setHuoWuType(huoWuType);
        this.setChuRuKu(chuRuKu);
    }

    // ScanRecord类调用的父类的初始化
    public BiaoTou(String personName1, String personName2, String muDiDi, String huoWuType,String chuRuKu){
        this.setPersonName1(personName1);
        this.setPersonName2(personName2);
        this.setPersonBuMen1("");
        this.setPersonBuMen2("");
        this.setPersonid1("");
        this.setPersonid2("");
        this.setMuDiDi(muDiDi);
        this.setHuoWuType(huoWuType);
        this.setChuRuKu(chuRuKu);
    }

    //利用Intent传参时使用的初始化方法
    protected BiaoTou(Parcel in) {
        //这里不能用this.set方法。
        personName1 = in.readString();
        personName2 = in.readString();
        personBuMen1 = in.readString();
        personBuMen2 = in.readString();
        personid1 = in.readString();
        personid2 = in.readString();
        muDiDi = in.readString();
        huoWuType = in.readString();
        chuRuKu = in.readString();
    }

    // 使用JsonObject对象进行初始化（json格式的逆序列化）
    protected BiaoTou(JSONObject jsonObject) {
        this.setPersonName1(jsonObject.optString("personName1"));
        this.setPersonName2(jsonObject.optString("personName2"));
        this.setPersonBuMen1(jsonObject.optString("personBuMen1"));
        this.setPersonBuMen2(jsonObject.optString("personBuMen2"));
        this.setPersonid1(jsonObject.optString("personid1"));
        this.setPersonid2(jsonObject.optString("personid2"));
        this.setMuDiDi(jsonObject.optString("muDiDi"));
        this.setHuoWuType(jsonObject.optString("huoWuType"));
        this.setChuRuKu(jsonObject.optString("chuRuKu"));
    }

    // 对象的序列化
    public JSONObject toJSONObject() throws JSONException {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("personName1", this.getPersonName1());
        jsonObject.put("personName2", this.getPersonName2());
        jsonObject.put("personid1", this.getPersonid1());
        jsonObject.put("personid2", this.getPersonid2());
        jsonObject.put("persongxname1", this.getPersonBuMen1());
        jsonObject.put("persongxname2", this.getPersonBuMen2());
        jsonObject.put("muDiDi", this.getMuDiDi());
        jsonObject.put("huoWuType", this.getHuoWuType());
        jsonObject.put("chuRuKu", this.getChuRuKu());
        return jsonObject;
    }

    public static final Creator<BiaoTou> CREATOR = new Creator<BiaoTou>() {
        @Override
        public BiaoTou createFromParcel(Parcel in) {
            return new BiaoTou(in);
        }

        @Override
        public BiaoTou[] newArray(int size) {
            return new BiaoTou[size];
        }
    };
    @Override
    public int describeContents() {
        return 0;
    }
    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(personName1);
        dest.writeString(personName2);
        dest.writeString(personBuMen1);
        dest.writeString(personBuMen2);
        dest.writeString(personid1);
        dest.writeString(personid2);
        dest.writeString(muDiDi);
        dest.writeString(huoWuType);
        dest.writeString(chuRuKu);
    }
}
