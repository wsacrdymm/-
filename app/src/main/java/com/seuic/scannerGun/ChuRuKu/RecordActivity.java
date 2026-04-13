package com.seuic.scannerGun.ChuRuKu;

import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.seuic.DAL.BatchListDAL;
import com.seuic.DAL.MoveGoodsDAL;
import com.seuic.model.BatchList;
import com.seuic.scannerGun.R;
import com.seuic.tools.PopWindows;

import java.util.ArrayList;
import java.util.List;

public class RecordActivity extends AppCompatActivity {
    private static final int REQUEST_WRITE_STORAGE = 112;
    BatchList batchList;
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

        batchList = getIntent().getParcelableExtra("batchHead");
        setTitle(batchList.getBatchName());
        name.setText(batchList.getPersonName1()+","+ batchList.getPersonName2());
        huoWuType.setText(batchList.getHuoWuType());
        mudidi.setText(batchList.getMuDiDi());
        text_number.setText(String.valueOf(batchList.getBatchCount()));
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
        MoveGoodsDAL moveGoodsDAL = MoveGoodsDAL.getInstance(this);
        recordStrings = new ArrayList<>();
        recordStrings = moveGoodsDAL.getByBName(batchList.getBatchName());
        tvCode.setText(
                recordStrings.toString().replaceAll("[\\[\\]\\\"]", "").replace(",", "\n")
        );
    }

    private void deleteOnClick() {
        PopWindows.singleEventWindows(this,"deleteRecord",this,"提示","是否删除");
    }

    public void deleteRecord(){
        BatchListDAL batchListDAL = BatchListDAL.getInstance(this);
        batchListDAL.deleteByName(batchList.getAutonum());
        MoveGoodsDAL moveGoodsDAL = MoveGoodsDAL.getInstance(this);
        moveGoodsDAL.deleteByName(batchList.getBatchName());
        finish();
    }

    private void returnOnClick() {
        finish();
    }

}
