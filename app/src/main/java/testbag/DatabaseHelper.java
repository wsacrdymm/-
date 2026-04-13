package testbag;

import android.os.AsyncTask;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.seuic.tools.PopWindows;

public class DatabaseHelper {

    private static String IP = "192.168.1.51";

    private static String DBName = "test1";

    private static String USER = "xiaoyu";

    private static String PWD = "Rr2577588052";

    /** 创建数据库对象 */

    private static Connection getSQLConnection() {

        Connection con = null;

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");


            con = DriverManager.getConnection("jdbc:jtds:sqlserver://" + IP + ":3306/" + DBName + ";useunicode=true;characterEncoding=UTF-8", USER, PWD);

        } catch (ClassNotFoundException e) {

            e.printStackTrace();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return con;

    }

    /** 查询数据库 */

    public static String Query() {

        String result = "";

        try {

            Connection conn = getSQLConnection();

            if(conn == null){
                return null;
            }
            String sql = "select * from table1";

            Statement stmt = conn.createStatement();//

            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {

                String s1 = rs.getString("ID");

                result += s1 + "\n";

            }

            rs.close();

            stmt.close();

            conn.close();

        } catch (SQLException e) {

            e.printStackTrace();

            result += "查询数据异常!" + e.getMessage();

        }

        return result;

    }

}
