package com.seuic.scannerGun.PanKu;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.seuic.DAL.PanKuTotalDAL;
import com.seuic.DAL.PanListDAL;
import com.seuic.model.PanKuTotal;
import com.seuic.model.PanList;
import com.seuic.scannerGun.R;
import com.seuic.tools.PopWindows;

import java.util.ArrayList;
import java.util.List;

public class PanRecordActivity extends AppCompatActivity {
    //字段与各种常量
    private static final int REQUEST_WRITE_STORAGE = 112;
    private static final String[] yingKuiTypes = {"全部","已盘点","未盘点","盘盈"};
    private PanList panList;
    private List<PanKuTotal> panKuTotals;
    private PanKuAdapter adaptertvCode;

    private Button button_return;
    private Button button_empty;
    private TextView yingkui;
    private ListView listView;
    private Spinner pandianType;


    Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_panrecord);

        button_return = findViewById(R.id.button_return);
        button_empty = findViewById(R.id.button_empty);
        yingkui = findViewById(R.id.yingkui);
        listView = findViewById(R.id.listView);
        pandianType = findViewById(R.id.pandianType);

        panList = getIntent().getParcelableExtra("panList");
        setTitle(panList.getKuName() + "  盘点人: "+panList.getPanKuPerson1()+"、"+panList.getPanKuPerson2());
        int count = panList.getPanCount()+panList.getYing()- panList.getKui();
        if(panList.getKuName().equals("空盘")){
            yingkui.setText("该记录为空盘记录，实盘："+panList.getYing());
        }else{
            yingkui.setText("应盘："+panList.getPanCount()+"、实盘："+count+"\n其中，盘盈："+panList.getYing()+"、盘亏："+panList.getKui());
        }
        pandianOnClick("全部");

        //盘点类型下拉选择框
        ArrayAdapter<String> adapterPandian = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, yingKuiTypes);
        pandianType.setAdapter(adapterPandian);

        pandianType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                pandianOnClick(yingKuiTypes[position]);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        button_return.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                returnOnClick();
            }
        });

        button_empty.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                emptyOnClick();
            }
        });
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


    private void returnOnClick() {
        finish();
    }

    private void pandianOnClick(@NonNull String yingkui) {
        PanKuTotalDAL panKuTotalDAL = PanKuTotalDAL.getInstance(this);
        panKuTotals = panKuTotalDAL.getBykuid(panList.getAutonum(),yingkui);
        //列表显示器
        if(panKuTotals == null){
            panKuTotals = new ArrayList<>();
        }
        adaptertvCode = new PanKuAdapter(this, panKuTotals);
        listView.setAdapter(adaptertvCode);
    }

    private void emptyOnClick(){
        String massage;
        if(panList.getKuName().equals("空盘")){
            massage = "当前记录为空盘记录，该记录将彻底消失";
        }else{
            massage = "是否清空当前库的盘点记录";
        }
        PopWindows.singleEventWindows(this,"emptyKu",this,"提示",massage);
    }

    //该函数通过反射调用方式被调用
    public void emptyKu(){
        //删除盘盈，清空已盘点
        PanKuTotalDAL panKuTotalDAL = PanKuTotalDAL.getInstance(this);
        PanListDAL panListDAL = PanListDAL.getInstance(this);
        panKuTotalDAL.deleteYing(panList.getAutonum());  //删除所有盈余
        if(panList.getKuName().equals("空盘")){
            panListDAL.deleterecord(panList.getAutonum());
        }else{
            panListDAL.noFinalPanKu(panList);
            panKuTotalDAL.setYKBykuid(panList.getAutonum()); //重置所有已盘点
        }
        finish();
    }
}
