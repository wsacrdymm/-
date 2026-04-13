package com.seuic.scannerGun.ChuRuKu;

import androidx.appcompat.app.AppCompatActivity;

import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import com.seuic.DAL.BatchListDAL;
import com.seuic.model.BatchList;
import com.seuic.scannerGun.R;
import com.seuic.tools.PopWindows;

import java.util.ArrayList;
import java.util.List;

import android.content.Intent;
import android.view.View;


public class RecordListActivity extends AppCompatActivity {
    //字段与各种常量
    private static final int REQUEST_WRITE_STORAGE = 112;

    private ListView listView;
    private Button button_return;
    private List<String> recordStrings;
    private List<BatchList> batchLists ;

    Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recordlist);

        listView = findViewById(R.id.listView);
        button_return = findViewById(R.id.button_return);
        recordStrings = new ArrayList<>();
        batchLists = new ArrayList<>();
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

        getBatchList();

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
        BatchList batchList;
        batchList = batchLists.get(position);
        intent = new Intent(RecordListActivity.this, RecordActivity.class);
        intent.putExtra("batchHead",batchList);
        startActivity(intent);
    }

    private void returnOnClick() {
        finish();
    }

    public void getBatchList(){
        BatchListDAL batchListDAL = BatchListDAL.getInstance(this);
        batchLists = batchListDAL.getAll();
        if(batchLists == null){
            PopWindows.singleEventWindows(this,"returnOnClick",this,"警告","当前没有扫描记录");
        }else{
            for(BatchList batchList:batchLists){
                String recordString = batchList.getHuoWuType() + "："
                        +batchList.getMuDiDi()
                        +batchList.getChuRuKu() +"\n"
                        +"数量:"+ batchList.getBatchCount() +" "
                        +batchList.getPersonName1() + "、"
                        +batchList.getPersonName2() + "\n"
                        +batchList.getBatchName();
                recordStrings.add(recordString);
            }
        }
    }
}
