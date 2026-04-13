package com.seuic.tools;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DBAssist extends SQLiteOpenHelper {
    Context mContext;
    // 构造函数
    private static String DATABASE_NAME = "data2.db";
    private static final int DATABASE_VERSION = 1;
    private static final String DATABASE_PATH =
            "/storage/emulated/0/scanner/DATA/data2.db";

    private DBAssist(@Nullable Context context) {
        super(context, DATABASE_PATH, null, DATABASE_VERSION);
        mContext = context;
    }
    //单例模式
    private static DBAssist instance;
    /**
     * @param context 传入上下文
     * @return 返回DbHelper对象
     */
    public synchronized static DBAssist getInstance(Context context){
        if (instance == null){
            instance = new DBAssist(context);
        }
        return instance;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}
