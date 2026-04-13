package feian;

import android.content.IntentFilter;
import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import com.seuic.scankey.IKeyEventCallback;
import com.seuic.scankey.ScanKeyService;
import com.seuic.scanner.DecodeInfo;
import com.seuic.scanner.DecodeInfoCallBack;
import com.seuic.scanner.Scanner;
import com.seuic.scanner.ScannerFactory;

public class TestActivity extends AppCompatActivity implements DecodeInfoCallBack {


    Scanner scanner;
    ScanKeyService mScanKeyService = ScanKeyService.getInstance();
    String result = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    protected void onResume() {
        super.onResume();
        // 注册接收器

        if(scanner==null){
            scanner = ScannerFactory.getScanner(this);
        }
        scanner.open();
        scanner.setDecodeInfoCallBack(this);
        mScanKeyService.registerCallback(mCallback, "248,249,250");
    }
    @Override
    protected void onPause() {
        // 卸载接收器
        super.onPause();
        scanner.stopScan();
        if (scanner != null) {
            scanner.close();
            scanner.setDecodeInfoCallBack(null);
            scanner.setStatusCallBack(null);
            scanner = null;
        }
        mScanKeyService.unregisterCallback(mCallback);
    }

    // 无响应
    @Override
    public void onDecodeComplete(DecodeInfo decodeInfo) {
        this.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                result = decodeInfo.barcode;
            }
        });
    }

    private IKeyEventCallback mCallback = new IKeyEventCallback.Stub() {
        @Override
        public void onKeyDown(int keyCode) {
            scanner.startScan();
        }

        @Override
        public void onKeyUp(int keyCode) {
            scanner.stopScan();
        }
    };
}
