package com.seuic.scannerGun;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.Image;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

import com.seuic.scannerGun.ChuRuKu.RecordListActivity;
import com.seuic.scannerGun.PanKu.PanRecordListActivity;
import com.seuic.scannerGun.banChengPin.BanRecordActivity;
import com.seuic.scannerGun.banChengPin.BanRecordListActivity;
import com.seuic.scannerGun.feipinDestroy.DestroyRecordListActivity;
import com.seuic.scannerGun.login.Login1Activity;
import com.seuic.scannerGun.login.Login2Activity;

import communication.communica.Model.Feigen821Model;
import communication.communica.controller.Feigen821Client;


import com.seuic.tools.PopWindows;


import java.io.File;

import java.util.ArrayList;
import java.util.List;


public class MenuActivoty extends AppCompatActivity {
    public final int REQUEST_CODE_LOGINI = 1;

    String personName = "";
    ImageButton ruKu;
    ImageButton chuKu;
    ImageButton banChengPinChuKu;
    ImageButton panKu;

    ImageButton feipinDestroy;
    ImageButton record;
    ImageButton banrecord;
    ImageButton panrecord;
    ImageButton destroyrecord;
    ImageButton logOut;
    ImageButton login;
    ImageButton test;//测试按钮
    Intent intent;
    Context mContext;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);
        mContext = this;
        setTitle("未登录");
        //NotificationSetUtil类的应用，不知道有什么用，留下这个作为样板,不要删
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
//            NotificationSetUtil.OpenNotificationSetting(mContext, new NotificationSetUtil.OnNextLitener() {
//                @Override
//                public void onNext() {
//                }
//            });
//        }
        ruKu = findViewById(R.id.button_ruKu);
        chuKu = findViewById(R.id.button_chuKu);
        banChengPinChuKu = findViewById(R.id.button_banChengPinChuKu);
        panKu = findViewById(R.id.button_panKu);
        feipinDestroy = findViewById(R.id.button_destroy);
        record = findViewById(R.id.button_record);
        banrecord = findViewById(R.id.button_banrecord);
        panrecord = findViewById(R.id.button_panrecord);
        destroyrecord = findViewById(R.id.button_destroyrecord);
        logOut = findViewById(R.id.button_logOut);
        login = findViewById(R.id.button_login);
        test = findViewById(R.id.button_test);


        ruKu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ruKuOnClick("入库");
            }
        });
        chuKu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ruKuOnClick("出库");
            }
        });
        banChengPinChuKu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ruKuOnClick("半成品入库");
            }
        });
        panKu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ruKuOnClick("盘库");
            }
        });
        feipinDestroy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ruKuOnClick("废品销毁");
            }
        });

        record.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                recordOnClick("出入库记录");
            }
        });
        banrecord.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                recordOnClick("半成品记录");
            }
        });
        panrecord.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                recordOnClick("盘库记录");
            }
        });
        destroyrecord.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                recordOnClick("销毁记录");
            }
        });
        logOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logOutOnClick();
            }
        });
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loginOnClick();
            }
        });
        test.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                testOnClick();
            }
        });
    }

    protected void onResume(){
        super.onResume();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode == REQUEST_CODE_LOGINI){
            if (resultCode == Activity.RESULT_OK) {
                personName = data.getStringExtra("personName1");
                setTitle(personName);
                // 处理传递的值
            }
        }
    }

    private void ruKuOnClick(String operateType){
        if(personName.equals("")){
            PopWindows.zeroEventWindows(this,"提示","运保人员未登录，请登录");
        }
        else{
            intent = new Intent(MenuActivoty.this, Login2Activity.class);
            intent.putExtra("Name",personName);
            intent.putExtra("operateType",operateType);
            startActivity(intent);
        }
    }

    private void recordOnClick(String type){
        switch (type){
            case "出入库记录":
                intent = new Intent(MenuActivoty.this, RecordListActivity.class);
                break;
            case "盘库记录":
                intent = new Intent(MenuActivoty.this, PanRecordListActivity.class);
                break;
            case "半成品记录":
                intent = new Intent(MenuActivoty.this, BanRecordListActivity.class);
                break;
            case "销毁记录":
                intent = new Intent(MenuActivoty.this, DestroyRecordListActivity.class);
                break;
        }
        startActivity(intent);
    }

    private void logOutOnClick(){
        if(getTitle().equals("未登录")){
            PopWindows.zeroEventWindows(this,"错误","当前没有人员登录");
        }
        else{
            PopWindows.singleEventWindows(this,"cancel",this,"提示","是否退出登录");
        }
    }

    public void cancel(){
        personName = "";
        setTitle("未登录");
    }

    private void loginOnClick(){
        if(getTitle().equals("未登录")){
            intent = new Intent(MenuActivoty.this, Login1Activity.class);
            startActivityForResult(intent,REQUEST_CODE_LOGINI);
        }
        else{
            PopWindows.zeroEventWindows(this,"错误","请勿重复登录");
        }
    }

    private void testOnClick() {
        new Thread(() -> {
            Feigen821Client client = null;
            try {
                // 初始化客户端
                client = new Feigen821Client();

                // 1. 单条插入
                Feigen821Model model = new Feigen821Model();
                model.setId(1);
                model.setFh(100);
                model.setXuhao("TEST001");
                String insertResult = client.insert(model);
                System.out.println("1. 插入结果：" + insertResult);

                // 2. 批量插入
                List<Feigen821Model> batchList = new ArrayList<>();
                Feigen821Model model2 = new Feigen821Model();
                model2.setId(2);
                model2.setFh(200);
                model2.setXuhao("TEST002"); // 补充必要字段，避免插入失败
                batchList.add(model2);
                String batchResult = client.inserts(batchList);
                System.out.println("2. 批量插入结果：" + batchResult);

                // 3. 根据autonum查询（增加空值判断）
                System.out.print("3. 查询结果：");
                Feigen821Model queryResult = client.findByAutonum(1);
                if (queryResult != null) {
                    System.out.println("查询成功，xuhao=" + queryResult.getXuhao());
                } else {
                    System.out.println("未找到autonum=1的记录");
                }

                // 4. 更新数据（仅在查询到结果时执行）
                if (queryResult != null) {
                    queryResult.setMiaoshu("更新后的描述");
                    String updateResult = client.update(queryResult);
                    System.out.println("4. 更新结果：" + updateResult);
                } else {
                    System.out.println("4. 跳过更新：未找到需更新的记录");
                }

                // 5. 删除数据
                String deleteResult = client.deleteByAutonum(1);
                System.out.println("5. 删除结果：" + deleteResult);

                // 6. 查询所有数据（增加空值判断）
                List<Feigen821Model> allList = client.findAll(0);
                if (allList != null) {
                    System.out.println("6. 所有数据条数：" + allList.size());
                } else {
                    System.out.println("6. 查询所有数据失败：返回结果为空");
                }

            } catch (Exception e) {
                // 捕获所有异常并打印详细信息，避免线程崩溃
                System.err.println("操作失败：" + e.getMessage());
                e.printStackTrace(); // 开发环境使用，生产环境可替换为日志输出
            } finally {
                // 可在此处释放资源（如关闭客户端连接，若有需要）
                // if (client != null) { client.close(); }
            }
        }).start();
    }

    //新建文档方法。
    private void newFiles() {
        String path = "/storage/emulated/0/scanner/panku";
        File directory = new File(path);
        if (!directory.exists()) {
            directory.mkdirs(); // 返回true如果目录创建成功
        }
    }


}
