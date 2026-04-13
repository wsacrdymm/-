package com.seuic.scannerGun.banChengPin;

import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.RequiresApi;

import com.seuic.DAL.BanChengPinListDAL;
import com.seuic.DAL.BanChengPinDAL;
import com.seuic.model.BanChengPin;
import com.seuic.model.BanChengPinList;
import com.seuic.scanner.DecodeInfo;
import com.seuic.scannerGun.ChuRuKu.ChuRuKuActivity;
import com.seuic.scannerGun.R;
import com.seuic.tools.Audio;
import com.seuic.tools.PopWindows;
import com.seuic.tools.TotalScanActivity;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

// 扫描辅助类
public class BanChengPinRuKuActivity extends TotalScanActivity {
    //字段与各种常量
    private static final int REQUEST_WRITE_STORAGE = 112;
    int saveNumber = 0;   //已存储的数量
    String character = ""; //单词扫描结果
    BanChengPinList banChengPinList;
    BanChengPin banChengPin;
    //组件的实体类
    ArrayList<String> body = new ArrayList<>();
    TextView tvCode;  //主文本框对象
    TextView number;
    TextView number2;
    Button toReturn;
    Button save;

    Audio audio;

    //初始化activity
    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_churuku);  //布局
        //  不知道什么用，但是不能删！！！   好像可以删了
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
//            NotificationSetUtil.OpenNotificationSetting(mContext, new NotificationSetUtil.OnNextLitener() {
//                @Override
//                public void onNext() {
//                }
//            });
//        }

        tvCode= findViewById(R.id.tvCode);
        number = findViewById(R.id.total_number);
        number2 = findViewById(R.id.text_number2);
        toReturn = findViewById(R.id.button_return);
        save = findViewById(R.id.save);

        // 获取扫描对象的类型，合成路径path
        if (getIntent().hasExtra("banChengPinList")) {

            Calendar calendar = Calendar.getInstance();
            java.text.SimpleDateFormat dateFormat = new java.text.SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault());
            String currentTime = dateFormat.format(calendar.getTime());   //获取时间
            banChengPinList = getIntent().getParcelableExtra("banChengPinList");
            banChengPinList.setBatchName(currentTime);
            banChengPin = new BanChengPin(banChengPinList);

            setTitle( banChengPinList.getHuoWuType()+
                    "(" +banChengPinList.getPersonName1()+"、"+banChengPinList.getPersonName2()+"):" +
                    banChengPinList.getChuRuKu());
        }

        toReturn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toReturnOnClick();// 返回上一个页面
            }
        });
        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveOnClick();
            }
        });
    }

    // 注册接收器
    @Override
    protected void onResume() {
        super.onResume();
        audio = new Audio(this);
    }
    // 卸载接收器
    @Override
    protected void onPause() {
        super.onPause();
        audio.release();
    }
    @Override
    protected void onStop() {
        super.onStop();
    }
    // 扫描的回调函数
    @Override
    public void onDecodeComplete(DecodeInfo decodeInfo) {
        com.seuic.scannerGun.banChengPin.BanChengPinRuKuActivity.this.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                character = decodeInfo.barcode;
                addString();
            }
        });
    }
    // 权限申请的回调函数
    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_WRITE_STORAGE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "存储权限申请通过", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "存储权限被拒绝", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK) {
            toReturnOnClick();
            return true;
        }
        return super.onKeyDown(keyCode, event); // 对于其他按键，调用基类的处理方式
    }


    // 注销活动
    @Override
    protected void onDestroy() {
        super.onDestroy();
    }

    // 返回按钮事件
    private void toReturnOnClick(){
        if(body.size() != saveNumber){
            String title = "提示";
            String message = "还有未保存的扫描记录，是否要退出？";
            PopWindows.singleEventWindows(this, "tofinish", this, title,message);
        }
        else{
            finish();
        }
    }

    // 执行返回命令
    public void tofinish(){
        this.finish();
    }

    // 保存按钮事件
    private void saveOnClick(){
        if(saveNumber == body.size()){
            String message = "没有未保存的扫描结果";
            PopWindows.zeroEventWindows(this, "提示", message);
        }else{
            saveToJson();
        }
    }

    // 保存4.0，保存在sqlite数据库中
    public void saveToJson() {
        if(saveNumber == 0){
            // 创建当前批次的记录
            BanChengPinListDAL banChengPinListDAL = BanChengPinListDAL.getInstance(this);
            banChengPinList.setAutonum(banChengPinListDAL.addOne(banChengPinList));
            if(banChengPinList.getAutonum() == -1){
                PopWindows.zeroEventWindows(this,"错误","保存失败");
                return;
            }
        }
        BanChengPinDAL banChengPinDAL = BanChengPinDAL.getInstance(this);
        int i = 0;
        for(String string:body){
            if(i<saveNumber){
                i++;
            }else{
                banChengPin.setMaterialName(string);
                if(!banChengPinDAL.addOne(banChengPin)){
                    PopWindows.zeroEventWindows(this,"错误","保存失败");
                    return;
                }
                i++;
                saveNumber++;
            }
        }
        banChengPinList.setBatchCount(saveNumber);
        BanChengPinListDAL banChengPinListDAL = BanChengPinListDAL.getInstance(this);
        if(banChengPinListDAL.updatabatchCount(banChengPinList.getAutonum(),banChengPinList.getBatchCount()) == 0){
            PopWindows.zeroEventWindows(this,"错误","保存失败");
            return;
        }

        number2.setText("已保存:"+ saveNumber);
        PopWindows.zeroEventWindows(this,"完成","保存成功");
    }


    // 检测是否重复扫描，并根据结果进行跳转
    private void addString(){
        int i = 0;
        for (String string : body) {
            if(string.equals(character)){
                if(i >= saveNumber){
                    audio.errerAudio();
                    String title = "重复扫描";
                    String message = "检测到当前标签已被扫描，点击确认将删除该条目，是否继续？";
                    PopWindows.singleEventWindows(this,"deleteItem",this,title,message);
                    return ;
                }
                else{
                    audio.errerAudio();
                    String title = "重复扫描";
                    String message = "当前标签已被保存，请确认是否需要删除该条目？";
                    PopWindows.singleEventWindows(this,"deleteItem2",this,title,message);
                    return ;
                }
            }
            i++;
        }
        // 通过查重，喜加一
        audio.yesAudio();
        body.add(character);
        tvCode.setText(body.size()+ ": " + character + "\n" + tvCode.getText());
        number.setText("已扫描："+ body.size());
    }

    // 重复扫描的删除功能1，删除已扫描记录
    @RequiresApi(api = Build.VERSION_CODES.N)
    public void deleteItem(){
        body.removeIf(item -> item.contains(character));
        String string1 = "";
        number.setText("已扫描："+ body.size());
        int i = 1;
        for (String string : body) {
            string1 = i + ": " + string + "\n" + string1;
            i++;
        }
        tvCode.setText(string1);
        Toast.makeText(this, "成功删除该条目", Toast.LENGTH_SHORT).show();
    }

    // 重复扫描的删除功能2，删除已保存记录
    @RequiresApi(api = Build.VERSION_CODES.N)
    public void deleteItem2(){
        body.removeIf(item -> item.contains(character));
        String string1 = "";
        number.setText("已扫描："+ body.size());
        int i = 1;
        for (String string : body) {
            string1 = i + ": " + string + "\n" + string1;
            i++;
        }
        tvCode.setText(string1);
        //删除记录
        BanChengPinDAL banChengPinDAL = BanChengPinDAL.getInstance(this);
        if(banChengPinDAL.deleteOne(character, banChengPinList.getBatchName())==0){
            PopWindows.zeroEventWindows(this,"错误","删除失败");
            return;
        }

        BanChengPinListDAL banChengPinListDAL = BanChengPinListDAL.getInstance(this);
        if(banChengPinListDAL.updatabatchCount(banChengPinList.getAutonum(),banChengPinList.getBatchCount()) == 0){
            PopWindows.zeroEventWindows(this,"错误","删除失败");
            return;
        }
        saveNumber = body.size();
        number2.setText("已保存:"+ saveNumber);

        Toast.makeText(this, "成功删除该条目", Toast.LENGTH_SHORT).show();
    }

}