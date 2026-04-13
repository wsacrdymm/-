package com.seuic.DAL;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import androidx.annotation.NonNull;

import com.seuic.model.BanChengPin;
import com.seuic.model.FeiPinDestroy;
import com.seuic.tools.DBAssist;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import communication.communica.Model.ScrapManageModel;

public class FeiPinDestroyDAL {

    private static final String DATATABLE_NAME = "feipindestroy";
    private final Context mContext;
    private static DBAssist dbAssist;

    // 构造函数
    public FeiPinDestroyDAL(Context context){
        this.mContext = context;
        dbAssist = DBAssist.getInstance(mContext);
        SQLiteDatabase sqLiteDatabase = dbAssist.getReadableDatabase();
        String createTableSql = "CREATE TABLE IF NOT EXISTS "+ DATATABLE_NAME +" (" +
                "autoNum INTEGER PRIMARY KEY AUTOINCREMENT," +
                "materialName TEXT," +
                "personName1 TEXT," +
                "personName2 TEXT," +
                "operateType TEXT," +
                "batchName TEXT," +
                "isDelete INTEGER DEFAULT 0)";
        sqLiteDatabase.execSQL(createTableSql);
    }

    private static FeiPinDestroyDAL instance;
    public synchronized static FeiPinDestroyDAL getInstance(Context context){
        if (instance == null){
            instance = new FeiPinDestroyDAL(context);
        }
        return instance;
    }

    public boolean addOne(@NonNull FeiPinDestroy feiPinDestroy){
        ContentValues cv = new ContentValues();
        cv.put("materialName", feiPinDestroy.getMaterialName());
        cv.put("personName1", feiPinDestroy.getPersonName1());
        cv.put("personName2", feiPinDestroy.getPersonName2());
        cv.put("operateType", feiPinDestroy.getOperateType());
        cv.put("batchName", feiPinDestroy.getBatchName());
        cv.put("isDelete", feiPinDestroy.getIsDelete());
        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
        long number = sqLiteDatabase.insert(DATATABLE_NAME,null, cv);
        sqLiteDatabase.close();
        if(number == -1){
            return false;
        }
        else {
            return true;
        }
    }

    public int deleteOne(String materialName, String batchName){
        ContentValues cv = new ContentValues();
        cv.put("isDelete", 1);
        String[] a ={materialName,batchName};
        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
        int number = sqLiteDatabase.update(DATATABLE_NAME,cv,"materialName = ? AND batchName = ?",a);
        sqLiteDatabase.close();
        return number;
    }

    public List<FeiPinDestroy> getAll(){
        List<FeiPinDestroy> list = new ArrayList<>();
        SQLiteDatabase sqLiteDatabase = dbAssist.getReadableDatabase();
        Cursor cursor = sqLiteDatabase.query(
                DATATABLE_NAME, // 表名
                null,  //返回的列名（null表示返回所有列
                "isDelete = 0",  // where子句
                null,  //占位符数组，用来取代where子句中的占位符“？”
                null,  // GROUP BY子句
                null,  // HAVING子句
                null  // ORDER BY子句
        );

        while (cursor.moveToNext()){
            FeiPinDestroy FeiPinDestroy = new FeiPinDestroy(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4),
                    cursor.getString(5),
                    cursor.getInt(6)
            );
            list.add(FeiPinDestroy);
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

    public List<String> getByName(String batchName) {
        List<String> list = new ArrayList<>();
        SQLiteDatabase sqLiteDatabase = dbAssist.getReadableDatabase();
        String[] column = {"materialName"};
        String where = "batchName = ? and isDelete = 0";
        String[] placeHolder = {batchName};
        Cursor cursor = sqLiteDatabase.query(
                DATATABLE_NAME, // 表名
                column,  //返回的列名（null表示返回所有列
                where,  // where子句
                placeHolder,// ,  //占位符数组，用来取代where子句中的占位符“？”
                null,  // GROUP BY子句
                null,  // HAVING子句
                null  // ORDER BY子句
        );

        while (cursor.moveToNext()){
            list.add(cursor.getString(0));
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


    public int deleteByName(String batchName) {
        ContentValues cv = new ContentValues();
        cv.put("isDelete", 1);
        String[] a = {batchName};
        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
        int number = sqLiteDatabase.update(DATATABLE_NAME,cv,"batchName=?", a);
        sqLiteDatabase.close();
        return number;
    }
    public int deleteByMaterialName(String materialName) {
        ContentValues cv = new ContentValues();
        cv.put("isDelete", 1);
        String[] a = {materialName};
        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
        int number = sqLiteDatabase.update(DATATABLE_NAME,cv,"materialName=?", a);
        sqLiteDatabase.close();
        return number;
    }
}
