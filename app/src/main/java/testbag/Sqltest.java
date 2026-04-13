
package testbag;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Sqltest {
    private static final String TAG = "SqlAssist"; // 用于日志输出

    // --- 数据库连接配置 ---
    private final String server = "192.168.1.58:1433";
    private final String database = "ZCFW-SC";
    //private final String url = String.format("jdbc:sqlserver://%s;databaseName=%s;encrypt=true;trustServerCertificate=true", server, database);
    private final String username = "sa";
    private final String password = "12345678";
    private final String url  = "jdbc:sqlserver://"+ server +";databaseName="+ database +";user="+ username +";password="+ password +";encrypt=false;trustServerCertificate=true;";
    // --- 线程管理 ---
    // 使用单线程执行器，确保数据库操作串行执行，避免并发问题
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();
    // 用于将结果传回主线程
    private final Handler mainThreadHandler = new Handler(Looper.getMainLooper());

    // --- 回调接口 ---
    // 定义一个通用的回调接口，用于通知调用者操作结果
    public interface SqlCallback<T> {
        void onSuccess(T result);
        void onFailure(String error);
    }

    /**
     * 在后台线程中执行一个查询操作 (SELECT)
     * @param sql 要执行的SQL查询语句
     * @param callback 回调接口，用于在主线程接收结果或错误
     */
    public void queryAsync(String sql, SqlCallback<List<Map<String, String>>> callback) {
        executorService.execute(() -> {
            Connection conn = null;
            Statement stmt = null;
            ResultSet rs = null;
            List<Map<String, String>> resultList = new ArrayList<>();
            try {
                // 1. 在后台线程获取连接
                conn = getInternalConnection();
                if (conn == null) {
                    notifyFailure(callback, "无法建立数据库连接");
                    return;
                }

                // 2. 执行查询
                stmt = conn.createStatement();
                rs = stmt.executeQuery(sql);
                ResultSetMetaData metaData = rs.getMetaData();
                int columnCount = metaData.getColumnCount();

                // 3. 处理结果集，将其转换为List<Map>格式
                while (rs.next()) {
                    Map<String, String> row = new HashMap<>();
                    for (int i = 1; i <= columnCount; i++) {
                        String columnName = metaData.getColumnName(i);
                        String value = rs.getString(i);
                        row.put(columnName, value);
                    }
                    resultList.add(row);
                }

                // 4. 成功，将结果传回主线程
                List<Map<String, String>> finalResultList = resultList;
                notifySuccess(callback, finalResultList);

            } catch (SQLException e) {
                Log.e(TAG, "查询失败: " + e.getMessage(), e);
                notifyFailure(callback, "查询失败: " + e.getMessage());
            } finally {
                // 5. 确保关闭所有资源
                closeResources(rs, stmt, conn);
            }
        });
    }

    /**
     * 在后台线程中执行一个更新操作 (INSERT, UPDATE, DELETE)
     * @param sql 要执行的SQL更新语句
     * @param callback 回调接口，用于在主线程接收影响行数或错误
     */
    public void updateAsync(String sql, SqlCallback<Integer> callback) {
        executorService.execute(() -> {
            Connection conn = null;
            Statement stmt = null;
            try {
                // 1. 在后台线程获取连接
                conn = getInternalConnection();
                if (conn == null) {
                    notifyFailure(callback, "无法建立数据库连接");
                    return;
                }

                // 2. 执行更新
                stmt = conn.createStatement();
                int rowsAffected = stmt.executeUpdate(sql);

                // 3. 成功，将影响行数传回主线程
                notifySuccess(callback, rowsAffected);

            } catch (SQLException e) {
                Log.e(TAG, "更新失败: " + e.getMessage(), e);
                notifyFailure(callback, "更新失败: " + e.getMessage());
            } finally {
                // 4. 确保关闭所有资源
                closeResources(null, stmt, conn);
            }
        });
    }

    // --- 私有辅助方法 ---

    /**
     * 获取数据库连接（内部使用）
     * @return Connection对象，失败返回null
     */
    private Connection getInternalConnection() throws SQLException {
        // 这里每次都创建新连接，对于简单应用足够。
        // 对于高并发应用，应考虑使用连接池（如HikariCP）。
        return DriverManager.getConnection(url);
    }

    /**
     * 统一的成功通知方法，确保在主线程执行
     */
    private <T> void notifySuccess(SqlCallback<T> callback, T result) {
        mainThreadHandler.post(() -> callback.onSuccess(result));
    }

    /**
     * 统一的失败通知方法，确保在主线程执行
     */
    private <T> void notifyFailure(SqlCallback<T> callback, String error) {
        mainThreadHandler.post(() -> callback.onFailure(error));
    }

    /**
     * 统一的资源关闭方法
     */
    private void closeResources(ResultSet rs, Statement stmt, Connection conn) {
        try { if (rs != null && !rs.isClosed()) rs.close(); } catch (SQLException e) { Log.e(TAG, "关闭ResultSet失败", e); }
        try { if (stmt != null && !stmt.isClosed()) stmt.close(); } catch (SQLException e) { Log.e(TAG, "关闭Statement失败", e); }
        try { if (conn != null && !conn.isClosed()) conn.close(); } catch (SQLException e) { Log.e(TAG, "关闭Connection失败", e); }
    }

    /**
     * 关闭线程池，在应用退出时调用（例如在Application类的onTerminate中，或在最后一个Activity的onDestroy中）
     */
    public void shutdown() {
        executorService.shutdown();
    }
}