package com.seuic.scannerGun.login;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import com.seuic.DAL.PersonDAL;
import com.seuic.model.BanChengPinList;
import com.seuic.model.BatchList;
import com.seuic.model.FeiPinDestroyList;
import com.seuic.scanner.DecodeInfo;
import com.seuic.scannerGun.PanKu.PanKuListActivity;
import com.seuic.scannerGun.R;
import com.seuic.scannerGun.ChuRuKu.ChuRuKuListActivity;
import com.seuic.scannerGun.banChengPin.BanChengPinRuKuListActivity;
import com.seuic.scannerGun.feipinDestroy.FeiPinDestroyActivity2;
import com.seuic.string2025;
import com.seuic.tools.TotalScanActivity;
import com.seuic.tools.Audio;
import com.seuic.tools.PopWindows;

public class Login2Activity extends TotalScanActivity {

    int flag = 0;  // 若flag == 2则说明为已登录模式
    String[] personName = new String[2];
    String operateType;

    private EditText user1;
    private EditText user2;
    private Button loginButton;
    private Button button_return;

    Audio audio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login2);
        user1 = findViewById(R.id.user1);
        user2 = findViewById(R.id.user2);
        loginButton = findViewById(R.id.login_button);
        button_return = findViewById(R.id.button_return);

        if(getIntent().hasExtra("Name")){
            personName[0] = getIntent().getStringExtra("Name");
            operateType = getIntent().getStringExtra("operateType");
            setTitle(operateType +"人："+ personName[0]);
            user1.setText(personName[0]);
        }

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loginButtonOnClick();
            }
        });

        button_return.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                returnButtonOnClick();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // 注册接收器
        audio = new Audio(this);
        personName[1] = "";
        user2.setText("");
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
    @Override
    public void onDecodeComplete(DecodeInfo decodeInfo) {
        Login2Activity.this.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                write(decodeInfo.barcode);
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
            PersonDAL personDAL = PersonDAL.getInstance(this);
            if(fenduan[1].equals(personName[0])){
                PopWindows.zeroEventWindows(this,"错误","交接人不能与运保为同一人");
            } else {
                personName[1] = fenduan[1];
                 if (personDAL.queryPerson(personName[1])) {
                    user2.setText(personName[1]);
                }
                else{
                    PopWindows.zeroEventWindows(this,"错误","当前人员不在数据库中，请联系管理员更新");
                }
            }
        }
        else{
            PopWindows.zeroEventWindows(this,"错误","二维码无效，请联系管理员更新二维码");
        }
    }

    // 登录按钮功能
    private void loginButtonOnClick() {
        String username1 = user1.getText().toString();
        String username2 = user2.getText().toString();
        if(username1.equals("") || username2.equals("")){
            PopWindows.zeroEventWindows(this,"错误","必须两个人才能进行交接");
        }
        else{
            if(operateType.equals("出库")||operateType.equals("入库")){
                Intent intent = new Intent(Login2Activity.this, ChuRuKuListActivity.class);
                BatchList batchList = new BatchList(personName[0],personName[1], operateType);
                intent.putExtra("batchList",batchList);
                startActivity(intent);
            } else if (operateType.equals("盘库")) {
                Intent intent = new Intent(Login2Activity.this, PanKuListActivity.class);
                intent.putExtra("personName1",personName[0]);
                intent.putExtra("personName2",personName[1]);
                startActivity(intent);
            } else if (operateType.equals("半成品入库")){
                Intent intent = new Intent(Login2Activity.this, BanChengPinRuKuListActivity.class);
                BanChengPinList banChengPinList = new BanChengPinList(personName[0],personName[1], operateType);
                intent.putExtra("banChengPinList",banChengPinList);
                startActivity(intent);
            }
            else if (operateType.equals("废品销毁")){
                Intent intent = new Intent(Login2Activity.this, FeiPinDestroyActivity2.class);
                FeiPinDestroyList feiPinDestroy = new FeiPinDestroyList(personName[0],personName[1], operateType);
                intent.putExtra("feiPinDestroyList",feiPinDestroy);
                string2025.setDeliverer(personName[1]);  //交接人
                string2025.setDestroyer(personName[0]);  // 运保人
                startActivity(intent);

            }
        }
            //登录成功
            //Toast.makeText(Login2Activity.this, batchList.getPersonName1(), Toast.LENGTH_SHORT).show();
    }

    private void returnButtonOnClick() {
        finish();
    }

}

//            if(flag == 0) {
//                user1.setText(person[flag].getName());
//                person[0].setId(fenduan[0]);
//                person[0].setName(fenduan[1]);
//                person[0].setSection(fenduan[2]);
//                flag = 1;
//            }
//            else if(flag == 1){
//                user2.setText(person[flag].getName());
//                person[1].setId(fenduan[0]);
//                person[1].setName(fenduan[1]);
//                person[1].setSection(fenduan[2]);
//                flag = 0;
//            }
//            else{
//                user2.setText(person[flag].getName());
//                person[1].setId(fenduan[0]);
//                person[1].setName(fenduan[1]);
//                person[1].setSection(fenduan[2]);
//            }
