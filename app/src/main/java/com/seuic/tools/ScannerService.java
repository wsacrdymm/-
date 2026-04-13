package com.seuic.tools;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;

import androidx.core.app.NotificationCompat;

import com.seuic.scanner.DecodeInfo;
import com.seuic.scanner.DecodeInfoCallBack;
import com.seuic.scanner.Scanner;
import com.seuic.scanner.ScannerFactory;
import com.seuic.scanner.ScannerKey;
import com.seuic.scannerGun.R;

public class ScannerService extends Service implements DecodeInfoCallBack {
	static final String TAG = "ScannerApiTest";
	Scanner scanner;

	@Override
	public void onCreate() {
		super.onCreate();
		addIconToStatusbar(R.drawable.ic_launcher_background);
		scanner = ScannerFactory.getScanner(this);
		scanner.open();
		scanner.setDecodeInfoCallBack(this);

		new Thread(runnable).start();
	}

	;

	Runnable runnable = new Runnable() {
		@Override
		public void run() {
			int ret1 = ScannerKey.open();
			if (ret1 > -1) {
				while (true) {
					int ret = ScannerKey.getKeyEvent();
					if (ret > -1) {
						switch (ret) {
							case ScannerKey.KEY_DOWN:
								scanner.startScan();
								break;
							case ScannerKey.KEY_UP:
								scanner.stopScan();
								break;
						}
					}
				}
			}
		}
	};

	//	@Override
	//	public int onStartCommand(Intent intent, int flags, int startId) {
	//		return super.onStartCommand(intent, flags, startId);
	//	};
	@Override
	public int onStartCommand(Intent intent, int flags, int startId) {
				return super.onStartCommand(intent, flags, startId);
	}
	@Override
	public IBinder onBind(Intent intent) {
		return null;
	}

	@Override
	public void onDestroy() {
		scanner.setDecodeInfoCallBack(null);
		scanner.close();
		deleteIconToStatusbar();
		super.onDestroy();
	}

	public static final String BAR_CODE = "barcode";
	public static final String CODE_TYPE = "codetype";
	public static final String LENGTH = "length";
	public static final String ACTION = "seuic.android.scanner.scannertestreciever";

	@Override
	public void onDecodeComplete(DecodeInfo info) {
		Intent intent = new Intent(ACTION);
		Bundle bundle = new Bundle();
		bundle.putString(BAR_CODE, info.barcode);
		bundle.putString(CODE_TYPE, info.codetype);
		bundle.putInt(LENGTH, info.length);
		intent.putExtras(bundle);
		sendBroadcast(intent);
	}

	private final int NOTIFICATION_ID_ICON = 1008611;

	private void addIconToStatusbar(int resId)
	{
		NotificationManager manager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
		Notification notification;
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
			//当sdk版本大于26
			String id = "MyService";
			String description = "my-service";
			int importance = NotificationManager.IMPORTANCE_LOW;
			NotificationChannel channel = new NotificationChannel(id, description, importance);
			manager.createNotificationChannel(channel);
			notification = new Notification.Builder(this, id)
					.setCategory(Notification.CATEGORY_MESSAGE)
					// 这个icon不管用不用必须加！！！！！
					.setSmallIcon(R.drawable.ic_launcher_background)
					.setAutoCancel(true)
					.build();
			manager.notify(1, notification);
		} else {
			//当sdk版本小于26
			notification = new NotificationCompat.Builder(this)
					// 这个icon不管用不用必须加！！！！！
					.setSmallIcon(R.drawable.ic_launcher_background)
					.build();
			manager.notify(1, notification);
		}
		startForeground(888, notification);
	}

	private void deleteIconToStatusbar()
	{
		NotificationManager nm = (NotificationManager) getSystemService(getApplication().NOTIFICATION_SERVICE);
		nm.cancel("direct_tag", NOTIFICATION_ID_ICON);
	}


}
