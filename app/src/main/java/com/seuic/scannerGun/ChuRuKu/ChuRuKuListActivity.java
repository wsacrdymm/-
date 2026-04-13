package com.seuic.scannerGun.ChuRuKu;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import com.seuic.DAL.MudidiDAL;
import com.seuic.model.BatchList;
import com.seuic.model.Mudidi;
import com.seuic.scanner.DecodeInfo;
import com.seuic.scanner.DecodeInfoCallBack;
import com.seuic.scannerGun.R;
import com.seuic.tools.PopWindows;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class ChuRuKuListActivity extends AppCompatActivity implements DecodeInfoCallBack {
    List<String> jiaoJieTypes;
    List<String> mudidis;
    MudidiDAL mudidiDAL = MudidiDAL.getInstance(this);
    JSONArray muDiDiArray = new JSONArray();
    JSONArray jiaoJieTypeArray = new JSONArray();
    // 组件的实体类
    Spinner JiaoJieType;
    Spinner MuDiDi;

    Button Confirm;
    Button toReturn;
    Button add;
    Intent intent;
    BatchList batchList = new BatchList();

    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_churukulist);

        JiaoJieType = findViewById(R.id.JiaoJieType);
        MuDiDi = findViewById(R.id.MuDiDi);
        Confirm = findViewById(R.id.Confirm);
        toReturn = findViewById(R.id.button_return);
        add = findViewById(R.id.button_add);
        // 初始化目的地列表和交接类型列表
        batchList = getIntent().getParcelableExtra("batchList");
        setTitle(batchList.getChuRuKu() + "交接人");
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
            batchList.setMuDiDi(MuDiDi.getSelectedItem().toString());
            batchList.setHuoWuType(JiaoJieType.getSelectedItem().toString());
            intent = new Intent(ChuRuKuListActivity.this, ChuRuKuActivity.class);
            intent.putExtra("batchList", batchList);
            startActivity(intent);
        }
    }

    // 加载交接类型
    private void initJiaoJieType(){
        jiaoJieTypes = mudidiDAL.getTypeByMenutype("普通出入库");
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
                Mudidi mudidi = new Mudidi(0l,"普通出入库",a,b,0);
                mudidiDAL.setOne(mudidi);
                initJiaoJieType();
                alertDialog.dismiss();
            }else{
                PopWindows.zeroEventWindows(this,"提示","交接类型或目的地不能为空");
            }
        });
    }

}


//{
//    "jiaojietype": ["","原膜交接","胶液交接","版辊交接"],
//    "mudidi": [
//        {
//            "type":"原膜交接",
//            "mudidi":["库房","原膜车间"]
//        },
//        {
//            "type":"版辊交接",
//            "mudidi":["库房","运保版辊库"]
//        },
//        {
//            "type":"胶液交接",
//            "mudidi":["库房","胶液车间"]
//        }
//    ]
//}