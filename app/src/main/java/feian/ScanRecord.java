package feian;

import android.os.Parcel;
import android.os.Parcelable;

import org.json.JSONException;
import org.json.JSONObject;

public class ScanRecord  extends BiaoTou implements Parcelable{
    private int autoNumber;
    private String fileName;
    private int number;

    public int getAutoNumber() {
        return this.autoNumber;
    }
    public void setAutoNumber(int autoNumber) {this.autoNumber = autoNumber;}
    public String getFileName() {
        return this.fileName;
    }
    public void setFileName(String fileName) {this.fileName = fileName;}
    public int getNumber() {
        return this.number;
    }
    public void setNumber(int number) {this.number = number;}

    // 正常的初始化
    public ScanRecord() {
        super();
        setAutoNumber(0);
        setFileName("");
        setNumber(0);
    }

    // 正常的初始化
    public ScanRecord(String jieShouRen1, String jieShouRen2, String muDiDi, String huoWuType, String chuRuKu){
        super(jieShouRen1,jieShouRen2,muDiDi,huoWuType,chuRuKu);
        setAutoNumber(0);
        setFileName("");
        setNumber(0);
    }

    public ScanRecord(int autoNumber, String personName1, String personName2, String personid1, String personid2, String persongxname1, String persongxname2, String muDiDi, String huoWuType, String chuRuKu, String fileName, int number) {
        super(personName1,personName2,personid1,personid2,persongxname1,persongxname2,muDiDi,huoWuType,chuRuKu);
        setAutoNumber(autoNumber);
        setFileName(fileName);
        setNumber(number);
    }

    //利用Intent传参时使用的初始化方法
    protected ScanRecord(Parcel in) {
        super(in);
        autoNumber = in.readInt();
        fileName = in.readString();
        number = in.readInt();
    }

    // 当你实现Parcelable接口时，你需要提供一个名为CREATOR的静态字段，这个字段是实现Parcelable.Creator<T>接口的一个实例
    public static final Creator<ScanRecord> CREATOR = new Creator<ScanRecord>() {
        @Override
        public ScanRecord createFromParcel(Parcel in) {
            return new ScanRecord(in);
        }

        @Override
        public ScanRecord[] newArray(int size) {
            return new ScanRecord[size];
        }
    };
    @Override
    public int describeContents() {
        return 0;
    }
    @Override
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest,flags);
        dest.writeInt(autoNumber);
        dest.writeString(fileName);
        dest.writeInt(number);
    }

    //使用JsonObject对象进行初始化（json格式的逆序列化）
    public ScanRecord(JSONObject jsonObject) {
        super(jsonObject);
        setAutoNumber(jsonObject.optInt("autoNumber"));
        setFileName(jsonObject.optString("fileName"));
        setNumber(jsonObject.optInt("number"));
    }

    // 对象的序列化
    public JSONObject toJSONObject() throws JSONException {
        JSONObject jsonObject = super.toJSONObject();
        jsonObject.put("autoNumber", this.getAutoNumber());
        jsonObject.put("fileName", this.getFileName());
        jsonObject.put("number", this.getNumber());
        return jsonObject;
    }
}
