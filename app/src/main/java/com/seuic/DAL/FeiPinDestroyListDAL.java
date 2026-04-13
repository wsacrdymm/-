package com.seuic.DAL;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.seuic.model.BanChengPinList;
import com.seuic.model.FeiPinDestroyList;
import com.seuic.tools.DBAssist;

import java.util.ArrayList;
import java.util.List;

public class FeiPinDestroyListDAL {

    private static final String DATATABLE_NAME = "feipindestroylist";
    private final Context mContext;

    private static DBAssist dbAssist;

    public FeiPinDestroyListDAL(Context mContext) {
        this.mContext = mContext;
        dbAssist = DBAssist.getInstance(mContext);
        SQLiteDatabase sqLiteDatabase = dbAssist.getReadableDatabase();
        String createTableSql = "CREATE TABLE IF NOT EXISTS "+ DATATABLE_NAME + "(" +
                "autonum INTEGER PRIMARY KEY AUTOINCREMENT," +
                "batchName TEXT," +
                "personName1 TEXT," +
                "personName2 TEXT," +
                "operateType TEXT," +
                "batchCount INTEGER DEFAULT 0," +
                "isDelete INTEGER DEFAULT 0)";
        sqLiteDatabase.execSQL(createTableSql);
    }
    private static FeiPinDestroyListDAL instance;
    public synchronized static FeiPinDestroyListDAL getInstance(Context context){
        if(instance == null){
            instance = new FeiPinDestroyListDAL(context);
        }
        return instance;
    }

    // 增加一条数据
    public long addOne(FeiPinDestroyList feiPinDestroyList) {
        ContentValues cv = new ContentValues();
        cv.put("batchName", feiPinDestroyList.getBatchName());
        cv.put("personName1", feiPinDestroyList.getPersonName1());
        cv.put("personName2", feiPinDestroyList.getPersonName2());
        cv.put("operateType", feiPinDestroyList.getOperateType());
        cv.put("batchCount", feiPinDestroyList.getBatchCount());
        cv.put("isDelete", feiPinDestroyList.getIsDelete());

        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
        long number = sqLiteDatabase.insert(DATATABLE_NAME,null, cv);
        sqLiteDatabase.close();
        return number;
    }

    // 修改当前批次中的条码数目
    public int updateBatchCount(long autonum,int batchCount){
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

    public List<FeiPinDestroyList> getAll(){
        List<FeiPinDestroyList> list = new ArrayList<>();
        SQLiteDatabase sqLiteDatabase = dbAssist.getReadableDatabase();
        String orderBy = "batchName DESC";
        Cursor cursor = sqLiteDatabase.query(
                DATATABLE_NAME, // 表名
                null,  //返回的列名（null表示返回所有列
                "isDelete = 0",  // where子句
                null,  //占位符数组，用来取代where子句中的占位符“？”
                null,  // GROUP BY子句
                null,  // HAVING子句
                orderBy  // ORDER BY子句
        );

        while (cursor.moveToNext()){
            FeiPinDestroyList feiPinDestroyList = new FeiPinDestroyList(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4),
                    cursor.getInt(5),
                    cursor.getInt(6)
            );
            list.add(feiPinDestroyList);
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
