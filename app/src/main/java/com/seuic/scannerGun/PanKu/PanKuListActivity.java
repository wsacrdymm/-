package com.seuic.scannerGun.PanKu;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;

import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.seuic.DAL.PanListDAL;
import com.seuic.model.PanList;

import com.seuic.scannerGun.R;
import com.seuic.tools.PopWindows;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class PanKuListActivity extends AppCompatActivity {
    //字段与各种常量
    private static final int REQUEST_WRITE_STORAGE = 112;
    private PanList panList = new PanList();


    private ListView listView;
    private Button button_return;
    private Button button_emptyPan;
    private List<String> recordStrings;
    private List<PanList> panLists;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pankulist);

        listView = findViewById(R.id.listView);
        button_return = findViewById(R.id.button_return);
        button_emptyPan = findViewById(R.id.button_emptyPan);
        recordStrings = new ArrayList<>();
        panLists = new ArrayList<>();
        setTitle("盘库列表");

        // listView点击事件
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                listViewOnClick(position);
            }
        });

        button_emptyPan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { emptyPanonClick();}
        });

        button_return.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                returnOnClick();
            }
        });

    }

    @Override
    protected void onResume() {
        super.onResume();
        recordStrings.clear();
        getPanList();
        // 设置适配器
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, recordStrings);
        listView.setAdapter(adapter);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_WRITE_STORAGE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                //txtFormation();
                Toast.makeText(this, "存储权限申请通过", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "存储权限被拒绝", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void listViewOnClick(int position) {
        panList = panLists.get(position);
        if(panList.getIsFinal()){
            PopWindows.singleEventWindows(this,"skip1",this,"提示","当前库已被盘点，是否覆盖？");
        }else{
            skip1();
        }
    }

    //被反射调用
    public void skip1(){
        panList.setPanKuPerson1(getIntent().getStringExtra("personName1"));
        panList.setPanKuPerson2(getIntent().getStringExtra("personName2"));
        Intent intent = new Intent(PanKuListActivity.this, PanKuActivity.class);
        intent.putExtra("panList",panList);
        startActivity(intent);
    }

    private void emptyPanonClick() {
        PanListDAL panListDAL = PanListDAL.getInstance(this);
        Calendar calendar = Calendar.getInstance();
        java.text.SimpleDateFormat dateFormat = new java.text.SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault());
        String currentTime = dateFormat.format(calendar.getTime());   //获取时间
        panList.setCreateTime(currentTime);
        panList.setCreateBy(getIntent().getStringExtra("personName1"));
        panList.setKuName("空盘");
        panList.setAutonum(panListDAL.setOne(panList));
        skip1();
    }

    private void returnOnClick() {
        finish();
    }

    public void getPanList(){
        PanListDAL panListDAL = PanListDAL.getInstance(this);
        panLists = panListDAL.getAll(true);
        if(panLists == null){
            PopWindows.singleEventWindows(this,"returnOnClick",this,"警告","当前没有扫描记录");
        }else{
            for(PanList panList : panLists){
                String recordString;
                if(!panList.getIsFinal()){
                    recordString = panList.getKuName() + "："
                            + panList.getPanCount() + "个\n"
                            + "创建时间：" + panList.getCreateTime() + "\n"
                            + "没有盘库记录";
                }else{
                    recordString = panList.getKuName() + "："
                            + panList.getPanCount() + "个\n"
                            + "创建时间：" + panList.getCreateTime() + "\n"
                            + "盘盈：" + panList.getYing() + "、"
                            + "盘亏：" + panList.getKui();
                }
                recordStrings.add(recordString);
            }
        }
    }
}
