package com.seuic.DAL;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.seuic.model.PanKuTotal;
import com.seuic.tools.DBAssist;

import java.util.ArrayList;
import java.util.List;

public class PanKuTotalDAL {
    //数据库名称
    private static final String DATATABLE_NAME = "pankutotal";
    private final Context mContext;
    private static DBAssist dbAssist;

    public PanKuTotalDAL(Context context){
        this.mContext = context;
        dbAssist = DBAssist.getInstance(mContext);
        SQLiteDatabase sqLiteDatabase = dbAssist.getReadableDatabase();
        String createTableSql = "CREATE TABLE IF NOT EXISTS "+ DATATABLE_NAME +" (" +
                "autonum INTEGER PRIMARY KEY AUTOINCREMENT," +
                "ID TEXT," +
                "materialName TEXT," +
                "kuid INTEGER," +
                "yingkui TEXT," +
                "isDelete INTEGER DEFAULT 0" +
                ")";
        sqLiteDatabase.execSQL(createTableSql);
    }
    private static PanKuTotalDAL instance;
    public synchronized static PanKuTotalDAL getInstance(Context context){
        if (instance == null){
            instance = new PanKuTotalDAL(context);
        }
        return instance;
    }

    //获取所有（不用
    public List<PanKuTotal> getAll() {
        List<PanKuTotal> list = new ArrayList<>();
        SQLiteDatabase sqLiteDatabase = dbAssist.getReadableDatabase();
        String orberBy = "createTime DESC";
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
            PanKuTotal panKuTotal = new PanKuTotal(
                    cursor.getLong(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getLong(3),
                    cursor.getString(4),
                    cursor.getInt(5)
            );
            list.add(panKuTotal);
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

    // 通过库ID获取所有
    public List<PanKuTotal> getBykuid(long autonum, String yingkui) {
        List<PanKuTotal> list = new ArrayList<>();
        SQLiteDatabase sqLiteDatabase = dbAssist.getReadableDatabase();
        String whereas;
        if(yingkui.equals("全部")){
            whereas = "isDelete = 0" +
                    " and kuid = "+ autonum;
        }else{
            whereas = "isDelete = 0" +
                    " and kuid = "+ autonum +
                    " and yingkui = \'"+ yingkui + "\'";
        }
        String orberBy = "autonum ASC";
        Cursor cursor = sqLiteDatabase.query(
                DATATABLE_NAME, // 表名
                null,  //返回的列名（null表示返回所有列
                whereas,  // where子句
                null,  //占位符数组，用来取代where子句中的占位符“？”
                null,  // GROUP BY子句
                null,  // HAVING子句
                orberBy  // ORDER BY子句
        );

        while (cursor.moveToNext()){
            PanKuTotal panKuTotal = new PanKuTotal(
                    cursor.getLong(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getLong(3),
                    cursor.getString(4),
                    cursor.getInt(5)
            );
            list.add(panKuTotal);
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

    // 修改盈亏情况
    public PanKuTotal getoneByName(String materialName, long kuid) {
        SQLiteDatabase sqLiteDatabase = dbAssist.getReadableDatabase();
        //String[] column = {"yingkui"};
        String where =
                "(materialName = \'"+ materialName +"\' or " +
                "ID = \'"+ materialName +"\') and " +
                "kuid = "+ kuid +" and isDelete = 0";
        Cursor cursor = sqLiteDatabase.query(
                DATATABLE_NAME, // 表名
                null,  //返回的列名（null表示返回所有列
                where,  // where子句
                null,// ,  //占位符数组，用来取代where子句中的占位符“？”
                null,  // GROUP BY子句
                null,  // HAVING子句
                null,  // ORDER BY子句
                "1"
        );

        if(cursor.moveToFirst()){
            PanKuTotal panKuTotal = new PanKuTotal(
                    cursor.getLong(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getLong(3),
                    cursor.getString(4),
                    cursor.getInt(5)
            );
            cursor.close();
            sqLiteDatabase.close();
            return panKuTotal;
        }else{
            PanKuTotal panKuTotal = new PanKuTotal(materialName,kuid,"null");
            cursor.close();
            sqLiteDatabase.close();
            return panKuTotal;
        }
    }

    // 修改盈亏情况
    public void setYKByAuto(long autonum) {
        ContentValues cv = new ContentValues();
        cv.put("yingkui", "已盘点");
        String[] wheres = {String.valueOf(autonum)};

        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
        int number = sqLiteDatabase.update(
                DATATABLE_NAME, // 表名
                cv,  //操作
                "autonum = ?",  // where子句
                wheres  //占位符数组，用来取代where子句中的占位符“？
        );
    }

    public long addone(PanKuTotal panKuTotal) {
        ContentValues cv = new ContentValues();
        cv.put("materialName", panKuTotal.getMaterialName());
        cv.put("kuid", panKuTotal.getKuid());
        cv.put("yingkui", panKuTotal.getYingKui());
        cv.put("isDelete", panKuTotal.getIsDelete());

        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
        long number = sqLiteDatabase.insert(DATATABLE_NAME,null, cv);
        sqLiteDatabase.close();
        return number;
    }

    //删除盘盈状态的条目
    public void deleteYing(long kuid) {
        ContentValues cv = new ContentValues();
        cv.put("isDelete", 1);
        String[] wheres = {String.valueOf(kuid)};

        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
        int number = sqLiteDatabase.update(
                DATATABLE_NAME, // 表名
                cv,  //操作
                "yingkui = '盘盈' and kuid = ?",  // where子句
                wheres  //占位符数组，用来取代where子句中的占位符“？
        );
    }

    // 重置盈亏情况
    public void setYKBykuid(long kuid) {
        ContentValues cv = new ContentValues();
        cv.put("yingkui", "未盘点");
        String[] wheres = {String.valueOf(kuid)};

        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
        int number = sqLiteDatabase.update(
                DATATABLE_NAME, // 表名
                cv,  //操作
                "yingkui = '已盘点' and kuid = ?",  // where子句
                wheres  //占位符数组，用来取代where子句中的占位符“？
        );
    }
}
