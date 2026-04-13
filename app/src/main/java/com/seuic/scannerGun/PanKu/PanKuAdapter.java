package com.seuic.scannerGun.PanKu;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.seuic.model.PanKuTotal;
import com.seuic.scannerGun.R;
import java.util.List;

public class PanKuAdapter extends ArrayAdapter<PanKuTotal> {

    private final Context context;
    private final List<PanKuTotal> panKuTotals;
    private boolean flag = false;
    private int highlightPosition = -1; // 默认没有高亮位置;通知适配器更新界面

    public PanKuAdapter(Context context, List<PanKuTotal> panKuTotals) {
        super(context, 0,panKuTotals);
        this.context = context;
        this.panKuTotals = panKuTotals;
    }

    // 设置需要高亮的position
    public void addHighlightPosition(int position) {
        highlightPosition = position;
        notifyDataSetChanged(); // 通知ListView更新视图
    }

    // 重写getView方法
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.list_item, parent, false);
        }
        TextView mID = convertView.findViewById(R.id.text_view_1);
        TextView materialName = convertView.findViewById(R.id.text_view_2);
        TextView myingkui = convertView.findViewById(R.id.text_view_3);


        PanKuTotal pankuTotal = getItem(position);
        switch (pankuTotal.getYingKui()){
            case "未盘点":
                mID.setTextColor(Color.BLUE);
                materialName.setTextColor(Color.BLUE);
                myingkui.setTextColor(Color.BLUE);
                break;
            case "已盘点":
                mID.setTextColor(Color.BLACK);
                materialName.setTextColor(Color.BLACK);
                myingkui.setTextColor(Color.BLACK);
                break;
            case "盘盈":
                mID.setTextColor(Color.RED);
                materialName.setTextColor(Color.RED);
                myingkui.setTextColor(Color.RED);
                break;
        }
        mID.setText(pankuTotal.getID());
        materialName.setText(pankuTotal.getMaterialName());
        myingkui.setText(pankuTotal.getYingKui());

        return convertView;
    }
}

