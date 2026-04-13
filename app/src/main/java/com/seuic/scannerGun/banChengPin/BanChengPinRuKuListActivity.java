package com.seuic.scannerGun.banChengPin;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import com.seuic.DAL.BanChengPinListDAL;
import com.seuic.DAL.MudidiDAL;
import com.seuic.model.BanChengPinList;
import com.seuic.model.BatchList;
import com.seuic.model.Mudidi;
import com.seuic.scanner.DecodeInfo;
import com.seuic.scanner.DecodeInfoCallBack;
import com.seuic.scannerGun.R;
import com.seuic.tools.PopWindows;

import org.json.JSONArray;

import java.util.ArrayList;
import java.util.List;


public class BanChengPinRuKuListActivity extends AppCompatActivity implements DecodeInfoCallBack {
    List<String> jiaoJieTypes;
    List<String> mudidis;
    MudidiDAL mudidiDAL = MudidiDAL.getInstance(this);

    // 组件的实体类
    Spinner JiaoJieType;
    Spinner MuDiDi;

    Button Confirm;
    Button toReturn;
    Button add;
    Intent intent;
    BanChengPinList banChengPinList = new BanChengPinList();

    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_churukulist);

        JiaoJieType = findViewById(R.id.JiaoJieType);
        MuDiDi = findViewById(R.id.MuDiDi);
        Confirm = findViewById(R.id.Confirm);
        toReturn = findViewById(R.id.button_return);
        add = findViewById(R.id.button_add);
        banChengPinList = getIntent().getParcelableExtra("banChengPinList");
        // 初始化目的地列表和交接类型列表

        setTitle(banChengPinList.getChuRuKu() + "交接人");
        initJiaoJieType();

        // 确认
        Confirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                confirmOnclick();
            }
        });
        toReturn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        JiaoJieType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                // 更新第二个 Spinner 的选项
                initMudidi();

            }
            //不需要
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addOnClick();
            }
        });

    }
    @Override
    protected void onStart() {
        super.onStart();
    }
    @Override
    protected void onResume() {
        super.onResume();
    }
    @Override
    protected void onPause() {
        super.onPause();
    }
    @Override
    protected void onStop() {
        super.onStop();
    }
    @Override
    public void onDecodeComplete(DecodeInfo decodeInfo) {
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
    }

    //  写json文件的表头
    protected void confirmOnclick(){
        if (JiaoJieType.getSelectedItem().toString().length() == 0){
            PopWindows.zeroEventWindows(this,"错误","未选择交接模式");
        }
        else
        {
            banChengPinList.setMuDiDi(MuDiDi.getSelectedItem().toString());
            banChengPinList.setHuoWuType(JiaoJieType.getSelectedItem().toString());
            intent = new Intent(BanChengPinRuKuListActivity.this, BanChengPinRuKuActivity.class);
            intent.putExtra("banChengPinList", banChengPinList);
            startActivity(intent);
        }
    }

    // 加载交接类型
    private void initJiaoJieType(){
        jiaoJieTypes = mudidiDAL.getTypeByMenutype("半成品交接");
        mudidis = new ArrayList<>();
        mudidis.add("");
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, jiaoJieTypes);
        // 设置下拉列表的布局样式
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        JiaoJieType.setAdapter(adapter);
    }

    // 初始化目的地
    private void initMudidi(){
        String type = JiaoJieType.getSelectedItem().toString();
        mudidis = mudidiDAL.getMudidiByType(type);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, mudidis);
        // 设置下拉列表的布局样式
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        MuDiDi.setAdapter(adapter);
    }

    //新增货物类型和目的地的窗口
    private void addOnClick() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.form_dialog, null);

        EditText editType = dialogView.findViewById(R.id.editType);
        EditText editmudidi = dialogView.findViewById(R.id.editmudidi);
        Button buttonSubmit = dialogView.findViewById(R.id.buttonSubmit);

        builder.setView(dialogView);
        AlertDialog alertDialog = builder.create();
        alertDialog.show();

        buttonSubmit.setOnClickListener(view -> {
            String a = editType.getText().toString().trim();
            String b = editmudidi.getText().toString().trim();
            if(a.length()!=0&&b.length()!=0){
                Mudidi mudidi = new Mudidi(0l,"半成品交接",a,b,0);
                mudidiDAL.setOne(mudidi);
                initJiaoJieType();
                alertDialog.dismiss();
            }else{
                PopWindows.zeroEventWindows(this,"提示","交接类型或目的地不能为空");
            }
        });
    }

}
