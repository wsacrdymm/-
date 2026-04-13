package feian;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.seuic.tools.DBAssist;

import java.util.ArrayList;
import java.util.List;

public class ScanRecordDAL {

    //数据库名称
    private String DATATABLE_NAME = "test2";
    private final Context mContext;
    private static DBAssist dbAssist;

    // 构造函数
    public ScanRecordDAL(Context context){
        this.mContext = context;
        dbAssist = DBAssist.getInstance(mContext);
        SQLiteDatabase sqLiteDatabase = dbAssist.getReadableDatabase();
        String createTableSql = "CREATE TABLE IF NOT EXISTS "+ DATATABLE_NAME +" (" +
                "autoNumber INTEGER PRIMARY KEY," +
                "personName1 TEXT," +
                "personName2 TEXT," +
                "personid1 TEXT," +
                "personid2 TEXT," +
                "personBuMen1 TEXT," +
                "personBuMen2 TEXT," +
                "muDiDi TEXT," +
                "huoWuType TEXT," +
                "chuRuKu TEXT," +
                "fileName TEXT," +
                "number INTEGER)";
        sqLiteDatabase.execSQL(createTableSql);
    }

    private static ScanRecordDAL instance;
    public synchronized static ScanRecordDAL getInstance(Context context){
        if (instance == null){
            instance = new ScanRecordDAL(context);
        }
        return instance;
    }

    public String addone(ScanRecord scanRecord){
        ContentValues cv = new ContentValues();
        cv.put("personName1", scanRecord.getPersonName1());
        cv.put("personName2", scanRecord.getPersonName2());
        cv.put("personid1", scanRecord.getPersonid2());
        cv.put("personid2", scanRecord.getPersonid2());
        cv.put("personBuMen1", scanRecord.getPersonBuMen1());
        cv.put("personBuMen2", scanRecord.getPersonBuMen2());
        cv.put("muDiDi", scanRecord.getMuDiDi());
        cv.put("huoWuType", scanRecord.getHuoWuType());
        cv.put("chuRuKu", scanRecord.getChuRuKu());
        cv.put("fileName", scanRecord.getFileName());
        cv.put("number", scanRecord.getNumber());

        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
        long number = sqLiteDatabase.insert(DATATABLE_NAME,null, cv);
        sqLiteDatabase.close();
        if(number == -1){
            return "fail";
        }
        else {
            return "success";
        }
    }

    public String deleteoneByAutonum(int autoNumber){
        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
        int number = sqLiteDatabase.delete(DATATABLE_NAME, "autoNumber=?", new String[autoNumber]);
        sqLiteDatabase.close();
        if(number == 0){
            return "fail";
        }
        else {
            return "success";
        }
    }

    public String updataByAutonum(ScanRecord scanRecord){
        ContentValues cv = new ContentValues();
        cv.put("personName1", scanRecord.getPersonName1());
        cv.put("personName2", scanRecord.getPersonName2());
        cv.put("personid1", scanRecord.getPersonid2());
        cv.put("personid2", scanRecord.getPersonid2());
        cv.put("personBuMen1", scanRecord.getPersonBuMen1());
        cv.put("personBuMen2", scanRecord.getPersonBuMen2());
        cv.put("muDiDi", scanRecord.getMuDiDi());
        cv.put("huoWuType", scanRecord.getHuoWuType());
        cv.put("chuRuKu", scanRecord.getChuRuKu());
        cv.put("fileName", scanRecord.getFileName());
        cv.put("number", scanRecord.getNumber());

        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
        int number = sqLiteDatabase.update(DATATABLE_NAME,cv,"autoNumber=?", new String[scanRecord.getAutoNumber()]);
        sqLiteDatabase.close();
        if(number == 0){
            return "fail";
        }
        else {
            return "success";
        }
    }

    public List<ScanRecord> getAll(){
        List<ScanRecord> list = new ArrayList<>();
        SQLiteDatabase sqLiteDatabase = dbAssist.getReadableDatabase();
        Cursor cursor = sqLiteDatabase.query(
                DATATABLE_NAME, // 表名
                null,  //返回的列名（null表示返回所有列
                null,  // where子句
                null,  //占位符数组，用来取代where子句中的占位符“？”
                null,  // GROUP BY子句
                null,  // HAVING子句
                null  // ORDER BY子句
        );

        while (cursor.moveToNext()){
            ScanRecord scanRecord = new ScanRecord(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4),
                    cursor.getString(5),
                    cursor.getString(6),
                    cursor.getString(7),
                    cursor.getString(8),
                    cursor.getString(9),
                    cursor.getString(10),
                    cursor.getInt(11)
                    );
            list.add(scanRecord);
        }
        cursor.close();
        sqLiteDatabase.close();

        if(list.size() == 0){
            return null;
        }
        else {
            return list;
        }
    }
}
