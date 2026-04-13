package testbag;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

import com.seuic.tools.DBAssist;

public class TestDAL {

    //数据库名称
    private String DATATABLE_NAME = "test";
    private final Context mContext;
    private static DBAssist dbAssist;

    // 构造函数
    public TestDAL(Context context){
        this.mContext = context;
        dbAssist = DBAssist.getInstance(mContext);
        SQLiteDatabase sqLiteDatabase = dbAssist.getReadableDatabase();
        String createTableSql = "CREATE TABLE IF NOT EXISTS "+ DATATABLE_NAME +" (" +
                "autoNumber INTEGER PRIMARY KEY," +
                "personName TEXT)";
        sqLiteDatabase.execSQL(createTableSql);
    }

    private static TestDAL instance;
    public synchronized static TestDAL getInstance(Context context){
        if (instance == null){
            instance = new TestDAL(context);
        }
        return instance;
    }

//    public String addone(Test test){
//        ContentValues cv = new ContentValues();
//        cv.put("personName", test.getPersonName());
//
//        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
//        long number = sqLiteDatabase.insert(DATATABLE_NAME,null, cv);
//        sqLiteDatabase.close();
//        if(number == -1){
//            return "fail";
//        }
//        else {
//            return "success";
//        }
//    }
//
//    public String deleteoneByAutonum(int autoNumber){
//        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
//        int number = sqLiteDatabase.delete(DATATABLE_NAME, "autoNumber=?", new String[autoNumber]);
//        sqLiteDatabase.close();
//        if(number == 0){
//            return "fail";
//        }
//        else {
//            return "success";
//        }
//    }
//
//    public String updataByAutonum(Test test){
//        ContentValues cv = new ContentValues();
//        cv.put("personName", test.getPersonName());
//
//        SQLiteDatabase sqLiteDatabase = dbAssist.getWritableDatabase();
//        int number = sqLiteDatabase.update(DATATABLE_NAME,cv,"autoNumber=?", new String[test.getAutoNumber()]);
//        sqLiteDatabase.close();
//        if(number == 0){
//            return "fail";
//        }
//        else {
//            return "success";
//        }
//    }

//    public void getAll(){
//        Connection conn = DatabaseHelper.getConnectionAsync(this);
//        if(conn != null){
//            try {
//                // 创建Statement对象
//                Statement stmt = conn.createStatement();
//                // 执行SQL查询
//                ResultSet rs = stmt.executeQuery("SELECT * FROM person");
//
//                // 处理查询结果
//                while (rs.next()) {
//                    // 假设YourTable有一个名为"column1"的列
//                    String column1Value = rs.getString("num");
//                    Log.i("111",column1Value);
//                }
//
//                rs.close();                // 关闭ResultSet
//                stmt.close();                // 关闭Statement
//                conn.close();                // 关闭连接
//            } catch (SQLException e) {
//                e.printStackTrace();
//            }
//        }
//
//    }
}

