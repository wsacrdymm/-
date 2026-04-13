package com.seuic.tools;

import android.util.Log;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class SqlAssist {
    private static final String TAG = "DBConnectionUtil";

    // 数据库连接参数，请根据实际情况修改
    private static String DB_URL = "jdbc:sqlserver://192.168.1.58:1433;" +
            "database=ZCFW-SC;"+
            "user=sa;" +
            "password=12345678;" +
            "encrypt=false;"; // 禁用 SSL 加密;
    private static String USER = "sa";
    private static String PASSWORD = "12345678";

    /**
     * 获取数据库连接
     * @return 数据库连接对象，连接失败返回null
     */
    public static Connection getConnection() {
        Connection connection = null;
        try {
            // 加载SQL Server JDBC驱动
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            // 建立数据库连接
            connection = DriverManager.getConnection(DB_URL, USER, PASSWORD);

            if (connection != null && !connection.isClosed()) {
                Log.d(TAG, "数据库连接成功");
            }
        } catch (ClassNotFoundException e) {
            Log.e(TAG, "JDBC驱动加载失败: " + e.getMessage());
            e.printStackTrace();
        } catch (SQLException e) {
            Log.e(TAG, "数据库连接失败: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            Log.e(TAG, "连接过程发生异常: " + e.getMessage());
            e.printStackTrace();
        }
        return connection;
    }

    /**
     * 关闭数据库连接
     * @param connection 需要关闭的连接对象
     */
    public static void closeConnection(Connection connection) {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                Log.d(TAG, "数据库连接已关闭");
            }
        } catch (SQLException e) {
            Log.e(TAG, "关闭连接失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // 可选：提供方法动态修改连接参数
    public static void setDBUrl(String dbUrl) {
        DB_URL = dbUrl;
    }
    // 实际项目中建议对用户名进行加密处理
    public static void setUser(String user) {
        USER = user;
    }
    // 实际项目中建议对密码进行加密处理
    public static void setPassword(String password) {
        PASSWORD = password;
    }
}