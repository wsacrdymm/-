package com.seuic.scannerGun.feipinDestroy;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.seuic.DAL.FeiPinDestroyDAL;
import com.seuic.DAL.FeiPinDestroyListDAL;
import com.seuic.model.FeiPinDestroy;
import com.seuic.model.FeiPinDestroyList;
import com.seuic.scanner.DecodeInfo;
import com.seuic.scannerGun.R;
import com.seuic.string2025;
import com.seuic.tools.Audio;
import com.seuic.tools.PopWindows;
import com.seuic.tools.ScanAdapter;
import com.seuic.tools.TotalScanActivity;
import com.seuic.tools.Utils;

import org.json.JSONArray;
import org.json.JSONException;

import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;


public class FeiPinDestroyActivity2 extends TotalScanActivity  {

    int saveNumber = 0;  // 已保存的数量
    FeiPinDestroyList feiPinDestroyList;
    FeiPinDestroy feiPinDestroy;
    private ScanAdapter adapter;
    private ListView lv;
    private Button btnReturn , btnClear,  btnOk;

    private String lastCode = "" ; //最近一次的扫描结果
    private Audio audio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feipindestroy);

        lv          = findViewById(R.id.lv_codes);
        btnReturn   = findViewById(R.id.button_return);
        btnClear      = findViewById(R.id.button_clear);
        btnOk   = findViewById(R.id.button_ok);

        /* ListView 初始化 */
        adapter     = new ScanAdapter(this);
        lv.setAdapter(adapter);
        lv.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

        btnReturn.setOnClickListener(v -> finish());
        btnClear.setOnClickListener(v -> deleteSelected());
        btnOk.setOnClickListener(v -> uploadBatch());   //直接修改SQL Server 数据库

        // 获取扫描对象的类型，合成路径path
        if (getIntent().hasExtra("feiPinDestroyList")) {

            Calendar calendar = Calendar.getInstance();
            java.text.SimpleDateFormat dateFormat = new java.text.SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault());
            String currentTime = dateFormat.format(calendar.getTime());   //获取时间
            feiPinDestroyList = getIntent().getParcelableExtra("feiPinDestroyList");
            feiPinDestroyList.setBatchName(currentTime);
            feiPinDestroy = new FeiPinDestroy(feiPinDestroyList);

            setTitle( feiPinDestroyList.getOperateType());
        }

        /* 模拟一次扫码 */
        simulateScan("2");    //点位
        simulateScan("27");    //货架
        simulateScan("27692");    //膜卷
    }

    @Override
    protected void onResume() {
        super.onResume();
        audio = new Audio(this);
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (audio != null) audio.release();
    }

    /* ---------- 扫码枪回调 ---------- */
    @Override
    public void onDecodeComplete(DecodeInfo decodeInfo) {
        runOnUiThread(() -> {
            lastCode = decodeInfo.barcode;
            adapter.addNoRepeat(lastCode);   // 自带查重+Toast
            //updateScanCount();
            audio.yesAudio();                // 成功提示音
        });
    }


    // 上传功能
    private void uploadBatch() {
        List<String> codes = adapter.getAllCodes();
        if (codes.isEmpty()) {
            Toast.makeText(this, "没有可上传的数据", Toast.LENGTH_SHORT).show();
            return;
        }

        String autonumList = String.join(",",codes);  // 拼接autonum列表
        String deliverer = string2025.getDeliverer();    // 交接人
        String destroyer = string2025.getDestroyer();    // 销毁人
        JsonArray array = new JsonArray();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        Calendar calendar = Calendar.getInstance();
        String now = sdf.format(calendar.getTime());    // 销毁时间


        String sql = "UPDATE ScrapManage SET IsDestroy = 1 , Deliverer = '" + deliverer + "',Destroyer = '" + destroyer + "', DestructionDate = '" + now
                    + "' WHERE ID IN (" + autonumList + ")";

        String mac = Utils.getWifiMac(this); // 获取扫码枪的mac地址
        JsonObject root = new JsonObject();
        //root.addProperty("batchName",feiPinDestroyList.getBatchName());
        root.addProperty("DeviceId", Utils.getMeid(this));
        //root.addProperty("mac",mac);
        root.addProperty("sql",sql);
        String json = new Gson().toJson(root);



        /* 2. 发送 HTTP POST */
        RequestBody body = RequestBody.create(
                json,
                MediaType.parse("application/json; charset=utf-8"));
        Request request = new Request.Builder()
                .url("http://192.168.1.104:8080/datatransfer")   // 改成实际地址
                .post(body)
                .build();

        new Thread(() -> {
            try (Response response = new OkHttpClient().newCall(request).execute()) {
                /* ****** 关键：取出 Python 返回的 JSON ****** */
                String respStr = response.body().string();           // ① 读字符串
                JsonObject json1 = JsonParser.parseString(respStr).getAsJsonObject(); // ② 解析
                 String msg = json1.get("status").getAsString();          // ③ 拿字段 成功失败提示信息
                //final String information1 = "";

                if("success".equals(msg) ){ //所有记录都被正确执行
                    int count = json1.get("success_rows").getAsInt();  //销毁记录数量
                    saveNumber = count;
                    final String information1 = "成功销毁"+count+"条记录!";
                    runOnUiThread( () -> PopWindows.zeroEventWindows(this,"成功", information1));
                    //updateSaveCount();

                }
                else if("fail".equals(msg)){  //包含失败的记录
                    int successCount = json1.get("success_rows").getAsInt();
                    int failCount = json1.get("fail_rows").getAsInt();
                    String idListString = json1.get("fail_id").toString();
                    //String idListString2 = json1.get("fail_id").getAsString();
                    JSONArray idList = null;
//                    try {
//                        idList = new JSONArray(idListString);
//                    }catch (JSONException e){
//                        e.printStackTrace();
//                    }
                    saveNumber = successCount;
                    final String information2 = "成功销毁"+successCount+"条记录,失败销毁"+failCount+"条记录,销毁失败的id号为"+idListString;
                    runOnUiThread( () -> PopWindows.zeroEventWindows(this,"成功", information2));
                    //updateSaveCount();
                }
                //String finalInformation1 = information;

            } catch (Exception e) {
                e.printStackTrace();
                runOnUiThread(() -> Toast.makeText(FeiPinDestroyActivity2.this,
                        "网络错误", Toast.LENGTH_SHORT).show());
            }
        }).start();
    }

    private void deleteSelected() {
    /* ---------- 删除选中项 ---------- */
        int pos = lv.getCheckedItemPosition();
        if (pos == ListView.INVALID_POSITION) {
            //Toast.makeText(this, "请先选中一条记录", Toast.LENGTH_SHORT).show();
            runOnUiThread( () -> PopWindows.zeroEventWindows(this,"提示", "请先选中一条记录"));
            return;
        }
        adapter.remove(pos);
        lv.clearChoices();
        //updateScanCount();
    }

    private void simulateScan(String code) {
    adapter.addNoRepeat(code);
        //updateScanCount();
    }

//    private void updateScanCount() {
//        tvScanCount.setText("已扫描：" + adapter.getCount());
//    }
//
//    private void updateSaveCount() {
//        tvSaveCount.setText("已保存：" + saveNumber);
//    }

    /* ---------- 返回键二次确认 ---------- */
    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK) {
            if (adapter.getCount() > 0) {
                Toast.makeText(this, "还有未保存的扫描记录", Toast.LENGTH_SHORT).show();
            } else {
                finish();
            }
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }
}
