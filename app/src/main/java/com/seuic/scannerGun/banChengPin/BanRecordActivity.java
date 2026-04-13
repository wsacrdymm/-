package com.seuic.scannerGun.banChengPin;

import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.seuic.DAL.BanChengPinDAL;
import com.seuic.DAL.BanChengPinListDAL;
import com.seuic.model.BanChengPinList;
import com.seuic.scannerGun.R;
import com.seuic.tools.PopWindows;

import java.util.ArrayList;
import java.util.List;

public class BanRecordActivity extends AppCompatActivity {
    private static final int REQUEST_WRITE_STORAGE = 112;
    BanChengPinList banChengPinList;
    private List<String> recordStrings;

    TextView name;
    TextView huoWuType;
    TextView mudidi;
    TextView tvCode;
    TextView text_number;
    Button delete;
    Button button_return;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_record);

        name = findViewById(R.id.name);
        huoWuType = findViewById(R.id.huoWuType);
        mudidi = findViewById(R.id.mudidi);
        tvCode = findViewById(R.id.tvCode);
        text_number = findViewById(R.id.total_number);
        delete = findViewById(R.id.delete);
        button_return = findViewById(R.id.button_return);

        banChengPinList = getIntent().getParcelableExtra("banChengPinList");
        setTitle(banChengPinList.getBatchName());
        name.setText(banChengPinList.getPersonName1()+","+ banChengPinList.getPersonName2());
        huoWuType.setText(banChengPinList.getHuoWuType());
        mudidi.setText(banChengPinList.getMuDiDi());
        text_number.setText(String.valueOf(banChengPinList.getBatchCount()));
        openMoveGoods();

        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteOnClick();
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

    private void openMoveGoods() {
        BanChengPinDAL moveGoodsDAL = BanChengPinDAL.getInstance(this);
        recordStrings = new ArrayList<>();
        recordStrings = moveGoodsDAL.getByBName(banChengPinList.getBatchName());
        tvCode.setText(
                recordStrings.toString().replaceAll("[\\[\\]\\\"]", "").replace(",", "\n")
        );
    }

    private void deleteOnClick() {
        PopWindows.singleEventWindows(this,"deleteRecord",this,"提示","是否删除");
    }

    public void deleteRecord(){
        BanChengPinListDAL batchListDAL = BanChengPinListDAL.getInstance(this);
        batchListDAL.deleteByName(banChengPinList.getAutonum());
        BanChengPinDAL moveGoodsDAL = BanChengPinDAL.getInstance(this);
        moveGoodsDAL.deleteByName(banChengPinList.getBatchName());
        finish();
    }

    private void returnOnClick() {
        finish();
    }

}
