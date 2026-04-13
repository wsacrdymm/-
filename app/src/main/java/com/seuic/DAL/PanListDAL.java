package com.seuic.DAL;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.seuic.model.PanList;
import com.seuic.tools.DBAssist;

import java.util.ArrayList;
import java.util.List;

public class PanListDAL {

    //数据库名称
    private static final String DATATABLE_NAME = "panlist";
    private final Context mContext;
    private static DBAssist dbAssist;

    // 构造函数
    public PanListDAL(Context context){
        this.mContext = context;
        dbAssist = DBAssist.getInstance(mContext);
        SQLiteDatabase sqLiteDatabase = dbAssist.getReadableDatabase();
        String createTableSql = "CREATE TABLE IF NOT EXISTS "+ DATATABLE_NAME +" (" +
                "autoNum INTEGER PRIMARY KEY AUTOINCREMENT," +
                "panCount INTEGER DEFAULT 0," +
                "ying INTEGER DEFAULT 0," +
                "kui INTEGER DEFAULT 0," +
                "kuName TEXT," +
                "panKuPerson1 TEXT," +
                "panKuPerson2 TEXT," +
                "createTime TEXT," +
                "createBy TEXT," +
                "isDelete INTEGER DEFAULT 0," +
                "isFinal INTEGER DEFAULT 0" +
                ")";
        sqLiteDatabase.execSQL(createTableSql);
    }
    private static PanListDAL instance;
    public synchronized static PanListDAL getInstance(Context context){
        if (instance == null){
            instance = new PanListDAL(context);
        }
        return instance;
    }

    public List<PanList> getAll(boolean i) {
        List<PanList> list = new ArrayList<>();
        SQLiteDatabase sqLiteDatabase = dbAssist.getReadableDatabase();
        StringBuffer wheres = new StringBuffer();
        wheres.append("isDelete = 0 ");
        if(i){
            wheres.append("and kuName <> '空盘' ");
        }else{
            wheres.append("and isFinal = 1 ");
        }
        String orberBy = "createTime DESC";
        Cursor cursor = sqLiteDatabase.query(
                DATATABLE_NAME, // 表名
                null,  //返回的列名（null表示返回所有列
                wheres.toString(),  // where子句
                null,  //占位符数组，用来取代where子句中的占位符“？”
                null,  // GROUP BY子句
                null,  // HAVING子句
                orberBy  // ORDER BY子句
        );

        while (cursor.moveToNext()){
            PanList panList = new PanList(
                    cursor.getLong(0),
                    cursor.getInt(1),
                    cursor.getInt(2),
                    cursor.getInt(3),
                    cursor.getString(4),
                    cursor.getString(5),
                    cursor.getString(6),
                    cursor.getString(7),
                    cursor.getString(8),
                    cursor.getInt(9),
                    cursor.getInt(10)
            );
            list.add(panList);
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

    public int deleterecord(long autonum){
        ContentValues cv = new ContentValues();
        cv.put("isDelete", 1);
        String[] a = {String.valueOf(autonum)};
        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
        int number = sqLiteDatabase.update(DATATABLE_NAME,cv,"autonum=?", a);
        sqLiteDatabase.close();
        return number;
    }

    public int finalPanKu(PanList panList){
        ContentValues cv = new ContentValues();
        cv.put("kui", panList.getKui());
        cv.put("ying", panList.getYing());
        cv.put("panKuPerson1", panList.getPanKuPerson1());
        cv.put("panKuPerson2", panList.getPanKuPerson2());
        cv.put("isFinal", 1);
        String[] a = {String.valueOf(panList.getAutonum())};
        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
        int number = sqLiteDatabase.update(
                DATATABLE_NAME,
                cv,
                "autonum=?",
                a
        );
        sqLiteDatabase.close();
        return number;
    }

    public long setOne(PanList panList) {
        ContentValues cv = new ContentValues();
        cv.put("kuName", "空盘");
        cv.put("createTime", panList.getCreateTime());
        cv.put("createBy", panList.getCreateBy());

        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
        long number = sqLiteDatabase.insert(DATATABLE_NAME,null, cv);
        sqLiteDatabase.close();
        return number;
    }

    public void noFinalPanKu(PanList panList) {
        ContentValues cv = new ContentValues();
        cv.put("kui", 0);
        cv.put("ying", 0);
        cv.put("panKuPerson1", "");
        cv.put("panKuPerson2", "");
        cv.put("isFinal", 0);
        String[] a = {String.valueOf(panList.getAutonum())};
        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
        int number = sqLiteDatabase.update(
                DATATABLE_NAME,
                cv,
                "autonum=?",
                a
        );
        sqLiteDatabase.close();
    }
}
