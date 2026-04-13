package com.seuic.scannerGun.feipinDestroy;

import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.seuic.DAL.BatchListDAL;
import com.seuic.DAL.FeiPinDestroyDAL;
import com.seuic.DAL.FeiPinDestroyListDAL;
import com.seuic.DAL.MoveGoodsDAL;
import com.seuic.model.BatchList;
import com.seuic.model.FeiPinDestroyList;
import com.seuic.scannerGun.R;
import com.seuic.tools.PopWindows;

import java.util.ArrayList;
import java.util.List;

public class DestroyRecordActivity extends AppCompatActivity {

    private static final int REQUEST_WRITE_STORAGE = 112;
    FeiPinDestroyList feiPinDestroyList;
    private List<String> recordStrings;
    TextView name;
    TextView operateType;
    TextView tvCode;
    TextView text_number;
    Button delete;
    Button button_return;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_destroyrecord);

        name = findViewById(R.id.name);
        operateType = findViewById(R.id.operateType);
        tvCode = findViewById(R.id.tvCode);
        text_number = findViewById(R.id.total_number);
        delete = findViewById(R.id.delete);
        button_return = findViewById(R.id.button_return);

        feiPinDestroyList = getIntent().getParcelableExtra("feiPinDestroyList");
        setTitle(feiPinDestroyList.getBatchName());
        name.setText(feiPinDestroyList.getPersonName1()+","+ feiPinDestroyList.getPersonName2());
        operateType.setText(feiPinDestroyList.getOperateType());
        text_number.setText(String.valueOf(feiPinDestroyList.getBatchCount()));
        openFeiPinDestroy();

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

    private void openFeiPinDestroy() {
        FeiPinDestroyDAL feiPinDestroyDAL = FeiPinDestroyDAL.getInstance(this);
        recordStrings = new ArrayList<>();
        recordStrings = feiPinDestroyDAL.getByName(feiPinDestroyList.getBatchName());
        tvCode.setText(
                recordStrings.toString().replaceAll("[\\[\\]\\\"]", "").replace(",", "\n")
        );
    }

    private void deleteOnClick() {
        PopWindows.singleEventWindows(this,"deleteRecord",this,"提示","是否删除");
    }

    public void deleteRecord(){
        FeiPinDestroyListDAL feiPinDestroyListDAL = FeiPinDestroyListDAL.getInstance(this);
        feiPinDestroyListDAL.deleteByName(feiPinDestroyList.getAutonum());
        FeiPinDestroyDAL feiPinDestroyDAL = FeiPinDestroyDAL.getInstance(this);
        feiPinDestroyDAL.deleteByName(feiPinDestroyList.getBatchName());
        finish();
    }

    private void returnOnClick() {
        finish();
    }
}
