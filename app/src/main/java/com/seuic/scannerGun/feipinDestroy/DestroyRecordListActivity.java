package com.seuic.scannerGun.feipinDestroy;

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

import com.seuic.DAL.BanChengPinListDAL;
import com.seuic.DAL.FeiPinDestroyListDAL;
import com.seuic.model.BanChengPinList;
import com.seuic.model.FeiPinDestroyList;
import com.seuic.scannerGun.R;
import com.seuic.scannerGun.banChengPin.BanRecordActivity;
import com.seuic.tools.PopWindows;

import java.util.ArrayList;
import java.util.List;

public class DestroyRecordListActivity extends AppCompatActivity {

    //字段与各种常量
    private static final int REQUEST_WRITE_STORAGE = 112;

    private ListView listView;
    private Button button_return;
    private List<String> recordStrings;
    private List<FeiPinDestroyList> feiPinDestroyLists;

    Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_destroyrecordlist);

        listView = findViewById(R.id.listView);
        button_return = findViewById(R.id.button_return);
        recordStrings = new ArrayList<>();
        feiPinDestroyLists = new ArrayList<>();
        setTitle("废品销毁记录列表");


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
        FeiPinDestroyList feiPinDestroyList;
        feiPinDestroyList = feiPinDestroyLists.get(position);
        intent = new Intent(com.seuic.scannerGun.feipinDestroy.DestroyRecordListActivity.this, DestroyRecordActivity.class);
        intent.putExtra("feiPinDestroyList",feiPinDestroyList);
        startActivity(intent);
    }

    private void returnOnClick() {
        finish();
    }

    public void getBatchList(){
        FeiPinDestroyListDAL feiPinDestroyListDAL = FeiPinDestroyListDAL.getInstance(this);
        feiPinDestroyLists = feiPinDestroyListDAL.getAll();
        if(feiPinDestroyLists == null){
            PopWindows.singleEventWindows(this,"returnOnClick",this,"警告","当前没有扫描记录");
        }else{
            for(FeiPinDestroyList feiPinDestroyList: feiPinDestroyLists){
                String recordString = feiPinDestroyList.getOperateType()+"\n"
                        +"数量:"+ feiPinDestroyList.getBatchCount() +"  "
                        +feiPinDestroyList.getPersonName1() + "、"
                        +feiPinDestroyList.getPersonName2() + "\n"
                        +feiPinDestroyList.getBatchName();
                recordStrings.add(recordString);
            }
        }
    }
}
