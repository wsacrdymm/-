package com.seuic.tools;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;

import com.seuic.scannerGun.R;

import java.lang.reflect.Method;

public class PopWindows {

    //���¼�����
    //����ʱ��PopWindows.singleEventWindows(this, "������", this, �¼����⣬�¼���Ϣ);

    public static void singleEventWindows(Context context, final String methodName, final Object classInstance, String title,String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(title);
        builder.setMessage(message);
        builder.setPositiveButton(R.string.dialog_positive, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                try {
                    Method method = classInstance.getClass().getMethod(methodName);
                    method.invoke(classInstance);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        builder.setNegativeButton(R.string.dialog_negative, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        builder.create();
        builder.show();
    }

    // ���¼�����
    //����ʱ��PopWindows.zeroEventWindows(this,�¼�����,�¼���Ϣ);
    public static void zeroEventWindows(Context context,String title,String message){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(title);
        builder.setMessage(message);
        builder.setPositiveButton(R.string.dialog_positive, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                // ȷ�ϰ�ť����¼�
                dialog.dismiss(); // �رյ���
            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    public static void thisaWindows(Context context,int i){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("title");
        builder.setMessage("����һ������" + i);
        builder.setPositiveButton("ȷ��", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                // 确认按钮是否显示
                dialog.dismiss(); // 正常提示文字
            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();
    }
    public static void thisaWindows(Context context,String i){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("title");
        builder.setMessage("���"+i);
        builder.setPositiveButton("ȷ��", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                // 确认按钮是否显示
                dialog.dismiss(); // 正常提示文字
            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();
    }
}
