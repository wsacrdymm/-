package com.seuic.DAL;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.seuic.model.Mudidi;
import com.seuic.tools.DBAssist;

import java.util.ArrayList;
import java.util.List;

public class MudidiDAL {
    //数据库名称
    private static final String DATATABLE_NAME = "mudidi";
    private final Context mContext;
    private static DBAssist dbAssist;

    public MudidiDAL(Context context){
        this.mContext = context;
        dbAssist = DBAssist.getInstance(mContext);

        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
        Cursor cursor = sqLiteDatabase.rawQuery("SELECT count(*) FROM sqlite_master WHERE type='table' AND name=?", new String[]{DATATABLE_NAME});
        if (cursor.moveToFirst()) {
            int count = cursor.getInt(0);
            if (count == 0) {
                String createTableSql = "CREATE TABLE "+ DATATABLE_NAME +" (" +
                        "autonum INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "menutype TEXT," +
                        "type TEXT," +
                        "muDiDi TEXT," +
                        "isDelete INTEGER DEFAULT 0)";
                sqLiteDatabase.execSQL(createTableSql);
            }
        }
        cursor.close();
    }

//    private void initialization() {
//        Mudidi[] mudidis = new Mudidi[12];
//        mudidis[0] = new Mudidi(0l,"","",0);
//        mudidis[1] = new Mudidi(0l,"原膜交接","库房",0);
//        mudidis[2] = new Mudidi(0l,"原膜交接","原膜车间",0);
//        mudidis[3] = new Mudidi(0l,"原膜交接","涂布34#",0);
//        mudidis[4] = new Mudidi(0l,"版辊交接","库房",0);
//        mudidis[5] = new Mudidi(0l,"版辊交接","运保版辊库",0);
//        mudidis[6] = new Mudidi(0l,"版辊交接","涂布版辊库",0);
//        mudidis[7] = new Mudidi(0l,"版辊交接","版辊到货",0);
//        mudidis[8] = new Mudidi(0l,"胶液交接","库房",0);
//        mudidis[9] = new Mudidi(0l,"胶液交接","胶液车间",0);
//        mudidis[10] = new Mudidi(0l,"工厂","库房",0);
//        mudidis[11] = new Mudidi(0l,"工厂","房间",0);
//
//        for(int i = 0;i<=10;i++){
//            setOne(mudidis[i]);
//        }
//    }

    private static MudidiDAL instance;
    public synchronized static MudidiDAL getInstance(Context context){
        if (instance == null){
            instance = new MudidiDAL(context);
        }
        return instance;
    }

    public long setOne(Mudidi mudidi) {
        ContentValues cv = new ContentValues();
        cv.put("menutype", mudidi.getType());
        cv.put("type", mudidi.getType());
        cv.put("muDiDi", mudidi.getMudidi());
        cv.put("isDelete", mudidi.getIsDelete());

        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
        long number = sqLiteDatabase.insert(DATATABLE_NAME,null, cv);
        sqLiteDatabase.close();
        return number;
    }

    public List<String> getAllType(){
        List<String> types = new ArrayList<>();
        SQLiteDatabase sqLiteDatabase = dbAssist.getReadableDatabase(); // dbHelper是SQLiteOpenHelper的实例

        String[] projection = {"DISTINCT type"};
        Cursor cursor = sqLiteDatabase.query(
                DATATABLE_NAME, // 表名
                projection,  //返回的列名（null表示返回所有列
                "isDelete = 0",  // where子句
                null,  //占位符数组，用来取代where子句中的占位符“？”
                null,  // GROUP BY子句
                null,  // HAVING子句
                null  // ORDER BY子句
        );

        while(cursor.moveToNext()) {
            types.add(cursor.getString(0));
        }
        cursor.close();
        return types;
    }

    public List<String> getTypeByMenutype(String menutype){
        List<String> types = new ArrayList<>();
        SQLiteDatabase sqLiteDatabase = dbAssist.getReadableDatabase(); // dbHelper是SQLiteOpenHelper的实例
        String wheres[] = {menutype};
        String[] projection = {"DISTINCT type"};
        Cursor cursor = sqLiteDatabase.query(
                DATATABLE_NAME, // 表名
                projection,  //返回的列名（null表示返回所有列
                "isDelete = 0 and menutype = ?",  // where子句
                wheres,  //占位符数组，用来取代where子句中的占位符“？”
                null,  // GROUP BY子句
                null,  // HAVING子句
                null  // ORDER BY子句
        );

        while(cursor.moveToNext()) {
            types.add(cursor.getString(0));
        }
        cursor.close();
        return types;
    }


    public List<String> getMudidiByType(String type){
        List<String> mudidis = new ArrayList<>();
        SQLiteDatabase sqLiteDatabase = dbAssist.getReadableDatabase(); // dbHelper是SQLiteOpenHelper的实例

        String[] projection = {"DISTINCT mudidi"};
        StringBuilder wheres = new StringBuilder();
        wheres.append("isDelete = 0 ");
        wheres.append("and type = \'"+type+"\' ");
        Cursor cursor = sqLiteDatabase.query(
                DATATABLE_NAME, // 表名
                projection,  //返回的列名（null表示返回所有列
                wheres.toString(),  // where子句
                null,  //占位符数组，用来取代where子句中的占位符“？”
                null,  // GROUP BY子句
                null,  // HAVING子句
                null  // ORDER BY子句
        );

        while(cursor.moveToNext()) {
            mudidis.add(cursor.getString(0));
        }
        cursor.close();
        return mudidis;
    }

}
