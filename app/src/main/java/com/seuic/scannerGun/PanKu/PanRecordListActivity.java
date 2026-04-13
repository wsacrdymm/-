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
import java.util.List;

public class PanRecordListActivity extends AppCompatActivity {
    //字段与各种常量
    private static final int REQUEST_WRITE_STORAGE = 112;
    private List<PanList> panLists;
    private List<String> recordStrings;

    private ListView listView;
    private Button button_return;


    Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_panrecordlist);

        listView = findViewById(R.id.listView);
        button_return = findViewById(R.id.button_return);
        recordStrings = new ArrayList<>();
        panLists = new ArrayList<>();
        setTitle("扫描记录");


        // listView点击事件
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                listViewOnClick(position);
            }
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
        PanList panList;
        panList = panLists.get(position);
        intent = new Intent(PanRecordListActivity.this, PanRecordActivity.class);
        intent.putExtra("panList",panList);
        startActivity(intent);
    }

    private void returnOnClick() {
        finish();
    }

    //获取库列表并设置适配器
    public void getPanList(){
        PanListDAL panListDAL = PanListDAL.getInstance(this);
        panLists = panListDAL.getAll(false);
        if(panLists == null){
            PopWindows.singleEventWindows(this,"returnOnClick",this,"警告","当前没有扫描记录");
        }else{
            for(PanList panList : panLists){
                String recordString;
                if(panList.getIsFinal()){
                    recordString = panList.getKuName() + "："
                            + panList.getPanCount() + "个\n"
                            + "创建时间：" + panList.getCreateTime() + "\n"
                            + "盘盈：" + panList.getYing() + "、"
                            + "盘亏：" + panList.getKui();
                    recordStrings.add(recordString);
                }
            }
        }
    }
}

