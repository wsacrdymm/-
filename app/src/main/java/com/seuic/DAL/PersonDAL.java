package com.seuic.DAL;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.seuic.tools.DBAssist;

public class PersonDAL {
    private static final String DATATABLE_NAME = "personlist";
    private final Context mContext;
    private static DBAssist dbAssist;

    // 构造函数
    public PersonDAL(Context context){
        this.mContext = context;
        dbAssist = DBAssist.getInstance(mContext);
        SQLiteDatabase sqLiteDatabase = dbAssist.getReadableDatabase();
        String createTableSql = "CREATE TABLE IF NOT EXISTS "+ DATATABLE_NAME +" (" +
                "autoNum INTEGER PRIMARY KEY AUTOINCREMENT," +
                "number TEXT," +
                "gxname TEXT," +
                "name TEXT," +
                "isDelete INTEGER DEFAULT 0)";
        sqLiteDatabase.execSQL(createTableSql);
    }

    private static PersonDAL instance;
    public synchronized static PersonDAL getInstance(Context context){
        if (instance == null){
            instance = new PersonDAL(context);
        }
        return instance;
    }

    public Boolean queryPerson(String id){
        SQLiteDatabase sqLiteDatabase = dbAssist.getReadableDatabase();
        String[] w = {id};
        Cursor cursor = sqLiteDatabase.query(
                DATATABLE_NAME, // 表名
                null,  //返回的列名（null表示返回所有列
                "name = ? and isDelete = 0",  // where子句
                w,  //占位符数组，用来取代where子句中的占位符“？”
                null,  // GROUP BY子句
                null,  // HAVING子句
                null,  // ORDER BY子句
                "1"    // limit子句：limit = 1
        );
        if(cursor.getCount() == 0)
            return false;
        else return true;
    }

}
