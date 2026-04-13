package com.seuic.DAL;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.seuic.model.BanChengPinList;
import com.seuic.tools.DBAssist;

import java.util.ArrayList;
import java.util.List;

public class BanChengPinListDAL {
    //数据库名称
    private static final String DATATABLE_NAME = "banchengpinlist";
    private final Context mContext;
    private static DBAssist dbAssist;

    public BanChengPinListDAL(Context context){
        this.mContext = context;
        dbAssist = DBAssist.getInstance(mContext);
        SQLiteDatabase sqLiteDatabase = dbAssist.getReadableDatabase();
        String createTableSql = "CREATE TABLE IF NOT EXISTS "+ DATATABLE_NAME +" (" +
                "autonum INTEGER PRIMARY KEY AUTOINCREMENT," +
                "batchName TEXT," +
                "personName1 TEXT," +
                "personName2 TEXT," +
                "muDiDi TEXT," +
                "huoWuType TEXT," +
                "chuRuKu TEXT," +
                "batchCount INTEGER DEFAULT 0," +
                "isDelete INTEGER DEFAULT 0)";
        sqLiteDatabase.execSQL(createTableSql);
    }

    private static BanChengPinListDAL instance;
    public synchronized static BanChengPinListDAL getInstance(Context context){
        if (instance == null){
            instance = new BanChengPinListDAL(context);
        }
        return instance;
    }

    // 增加一条数据
    public long addOne(BanChengPinList banChengPinList) {
        ContentValues cv = new ContentValues();
        cv.put("batchName", banChengPinList.getBatchName());
        cv.put("personName1", banChengPinList.getPersonName1());
        cv.put("personName2", banChengPinList.getPersonName2());
        cv.put("muDiDi", banChengPinList.getMuDiDi());
        cv.put("huoWuType", banChengPinList.getHuoWuType());
        cv.put("chuRuKu", banChengPinList.getChuRuKu());
        cv.put("batchCount", banChengPinList.getBatchCount());
        cv.put("isDelete", banChengPinList.getIsDelete());

        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
        long number = sqLiteDatabase.insert(DATATABLE_NAME,null, cv);
        sqLiteDatabase.close();
        return number;
    }

    // 修改当前批次中的条码数目
    public int updatabatchCount(long autonum,int batchCount){
        ContentValues cv = new ContentValues();
        cv.put("batchCount", batchCount);
        String[] a = {String.valueOf(autonum)};
        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
        int number = sqLiteDatabase.update(DATATABLE_NAME,cv,"autonum=?", a);
        sqLiteDatabase.close();
        return number;
    }

    public int deleteByName(long autonum) {
        ContentValues cv = new ContentValues();
        cv.put("isDelete", 1);
        String[] a = {String.valueOf(autonum)};
        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
        int number = sqLiteDatabase.update(DATATABLE_NAME,cv,"autonum=?", a);
        sqLiteDatabase.close();
        return number;
    }

    // 获取所有批次

    public List<BanChengPinList> getAll(){
        List<BanChengPinList> list = new ArrayList<>();
        SQLiteDatabase sqLiteDatabase = dbAssist.getReadableDatabase();
        String orberBy = "batchName DESC";
        Cursor cursor = sqLiteDatabase.query(
                DATATABLE_NAME, // 表名
                null,  //返回的列名（null表示返回所有列
                "isDelete = 0",  // where子句
                null,  //占位符数组，用来取代where子句中的占位符“？”
                null,  // GROUP BY子句
                null,  // HAVING子句
                orberBy  // ORDER BY子句
        );

        while (cursor.moveToNext()){
            BanChengPinList banChengPinList = new BanChengPinList(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4),
                    cursor.getString(5),
                    cursor.getString(6),
                    cursor.getInt(7),
                    cursor.getInt(8)
            );
            list.add(banChengPinList);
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
