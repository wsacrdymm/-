package com.seuic.scannerGun.PanKu;

import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

import com.seuic.DAL.PanKuTotalDAL;
import com.seuic.DAL.PanListDAL;
import com.seuic.model.PanKuTotal;
import com.seuic.model.PanList;
import com.seuic.scanner.DecodeInfo;
import com.seuic.scannerGun.R;
import com.seuic.tools.Audio;
import com.seuic.tools.TotalScanActivity;
import com.seuic.tools.PopWindows;

import java.util.ArrayList;
import java.util.List;

public class PanKuActivity extends TotalScanActivity {

    PanList panList;  // 表头
    private List<PanKuTotal> panKuTotals;    // listview的适配器
    private static final String[] yingKuiTypes = {"全部","已盘点","未盘点","盘盈"};
    PanKuAdapter adaptertvCode;
    String yingkuiType ="";
    int totalNumber = 0;
    int yingNumber = 0;
    int kuiNumber = 0;

    PanKuTotalDAL panKuTotalDAL = PanKuTotalDAL.getInstance(this);

    Spinner pandianType;
    ListView tvCode;
    TextView total_number;
    TextView ying_number;
    TextView kui_number;
    Button button_return;
    Button button_renovate;

    Audio audio;

    //初始化activity
    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_panku);

        pandianType = findViewById(R.id.pandianType);
        tvCode = findViewById(R.id.tvCode);
        total_number = findViewById(R.id.total_number);
        ying_number = findViewById(R.id.ying_number);
        kui_number = findViewById(R.id.kui_number);
        button_return = findViewById(R.id.button_return);
        button_renovate = findViewById(R.id.button_renovate);

        panList = getIntent().getParcelableExtra("panList");
        setTitle(panList.getKuName() + "  盘点人: "+panList.getPanKuPerson1()+"、"+panList.getPanKuPerson2());

        //盘点类型下拉选择框
        ArrayAdapter<String> adapterPandian = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, yingKuiTypes);
        pandianType.setAdapter(adapterPandian);

        emptyPanKuTotals();

        pandianType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                pandianOnClick(yingKuiTypes[position]);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        button_renovate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                renovateOnClick();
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
        audio = new Audio(this);
    }
    // 卸载接收器
    @Override
    protected void onPause() {
        super.onPause();
        audio.release();
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK) {
            toReturnOnClick();
            return true;
        }
        return super.onKeyDown(keyCode, event); // 对于其他按键，调用基类的处理方式
    }

    @Override
    public void onDecodeComplete(DecodeInfo decodeInfo) {
        this.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                scannerCope(decodeInfo.barcode);
            }
        });
    }

    //获取盘库列表
    private void emptyPanKuTotals() {
        //删除盘盈，清空已盘点
        panKuTotalDAL.deleteYing(panList.getAutonum());
        panKuTotalDAL.setYKBykuid(panList.getAutonum());
        pandianOnClick("全部");
        kuiNumber = panList.getPanCount();
        kui_number.setText("未盘点：" + kuiNumber);
    }

    private void pandianOnClick(@NonNull String yingkui) {
        yingkuiType = yingkui;
        panKuTotals = panKuTotalDAL.getBykuid(panList.getAutonum(),yingkui);
        //列表显示器
        if(panKuTotals == null){
            panKuTotals = new ArrayList<>();
        }
        adaptertvCode = new PanKuAdapter(this, panKuTotals);
        tvCode.setAdapter(adaptertvCode);
    }

    // 扫描事件,获取扫描结果
    private void scannerCope(String scanResult) {

        PanKuTotal panKuTotal = panKuTotalDAL.getoneByName(scanResult,panList.getAutonum());
        switch (panKuTotal.getYingKui()){
            case "未盘点":
                audio.yesAudio();
                if(yingkuiType.equals("全部")||yingkuiType.equals("未盘点")){
                    int i = 0;
                    for(PanKuTotal panKuTotal1:panKuTotals){
                        if(panKuTotal1.getMaterialName().equals(scanResult)){
                            panKuTotal1.setYingKui("已盘点");
                            panKuTotals.set(i,panKuTotal1);//更新pankutotals
                            adaptertvCode.notifyDataSetChanged();
                            tvCode.setSelection(i);
                            panKuTotalDAL.setYKByAuto(panKuTotal1.getAutonum());
                            break;
                        }
                        i++;
                    }
                }else{
                    panKuTotal.setYingKui("已盘点");
                    panKuTotals.add(panKuTotal);
                    adaptertvCode.notifyDataSetChanged();
                    panKuTotalDAL.setYKByAuto(panKuTotal.getAutonum());
                }
                totalNumber++;   //更新计数器
                total_number.setText("总数：" + totalNumber);
                kuiNumber--;
                kui_number.setText("未盘点：" + kuiNumber);
                break;
            case "已盘点":
                audio.errerAudio();
                PopWindows.zeroEventWindows(this,"警告","当前条目已被盘点");
                //PopWindows.singleEventWindows();
                break;
            case "盘盈":
                audio.errerAudio();
                PopWindows.zeroEventWindows(this,"警告","当前条目已为盘盈状态");
                //PopWindows.singleEventWindows();
                break;
            case "null":
                if(panList.getKuName().equals("空盘")){
                    audio.yesAudio();
                }else{
                    audio.panyingAudio();
                }
                panKuTotal.setYingKui("盘盈");
                panKuTotal.setAutonum(panKuTotalDAL.addone(panKuTotal));//更新pankutotals，顺便返回新条目的autonum值
                panKuTotals.add(panKuTotal);   //更新pankutotals
                adaptertvCode.notifyDataSetChanged();
                tvCode.setSelection(panKuTotals.size());
                yingNumber++;   //更新计数器
                ying_number.setText("盘盈：" + yingNumber);
                break;
        }
    }

    private void renovateOnClick(){
        pandianOnClick(yingkuiType);
    }

    // 返回按钮事件
    private void toReturnOnClick(){
        if(true){
            String title = "提示";
            String message = "是否确认保存并退出";
            PopWindows.singleEventWindows(this, "returnOnClick", this, title,message);
        }
        else{
            finish();
        }
    }

    //返回时确认保存事件
    public void returnOnClick() {
        panList.setKui(kuiNumber);
        panList.setYing(yingNumber);
        PanListDAL panListDAL = PanListDAL.getInstance(this);
        panListDAL.finalPanKu(panList);
        finish();
    }
}
