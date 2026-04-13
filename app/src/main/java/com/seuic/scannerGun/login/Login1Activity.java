package com.seuic.scannerGun.login;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.EditText;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.seuic.DAL.PersonDAL;
import com.seuic.scanner.DecodeInfo;
import com.seuic.scannerGun.R;
import com.seuic.tools.TotalScanActivity;
import com.seuic.tools.Audio;
import com.seuic.tools.PopWindows;


public class Login1Activity extends TotalScanActivity {

    private String personName = "";
    private EditText operationalSupport;
    //扫码提示音
    Audio audio;

    //页面创建
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login1);//加载页面布局
        operationalSupport = findViewById(R.id.operationalSupport);//找到输入框
        setTitle("登录");//设置页面标题
    }

    protected void onStart() {
        super.onStart();
    }

    @Override
    protected void onResume() {
        super.onResume();
        audio = new Audio(this);
    }
    @Override
    protected void onPause() {
        // 卸载接收器
        super.onPause();
        audio.release();
    }

    @Override
    protected void onStop() {
        super.onStop();
    }

    // 无响应
    @Override
    public void onDecodeComplete(DecodeInfo decodeInfo) {
        this.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                // 1. 先检查是否有存储权限
                if (checkStoragePermission()) {
                    // 权限已获取，直接执行数据库操作
                    write(decodeInfo.barcode);
                } else {
                    // 权限未获取，申请权限
                    requestStoragePermission();
                }
            }
        });


    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
    }

    // 解读二维码信息
    private void write(String barcode){
        audio.yesAudio();
        String[] fenduan = barcode.split(",");
        if(fenduan.length == 3){
            personName = fenduan[1];
            operationalSupport.setText(personName);
            String title = fenduan[2]+":"+personName;
            PersonDAL personDAL = PersonDAL.getInstance(this);
            if(personDAL.queryPerson(personName)){
                PopWindows.singleEventWindows(this,"loginButtonOnClick",this, title, "请确认登录人身份");
            }
            else{
                PopWindows.zeroEventWindows(this,"错误","当前人员不在数据库中，请联系管理员更新");
            }
        }
        else{
            PopWindows.zeroEventWindows(this,"错误","二维码无效，请联系管理员更新二维码");
        }
    }
    // 登录按钮功能
    public void loginButtonOnClick() {
        // 在当前页面
        Intent intent = new Intent();
        intent.putExtra("personName1", personName);
        setResult(Activity.RESULT_OK, intent);
        finish();
    }

    // 检查存储权限是否已授予
    private boolean checkStoragePermission() {
        int permission = ContextCompat.checkSelfPermission(this,
                Manifest.permission.WRITE_EXTERNAL_STORAGE);
        return permission == PackageManager.PERMISSION_GRANTED;
    }

    // 申请存储权限
    private void requestStoragePermission() {
        ActivityCompat.requestPermissions(this,
                new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},
                100);
    }



}



