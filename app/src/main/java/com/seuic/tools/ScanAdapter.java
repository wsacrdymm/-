package com.seuic.tools;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class ScanAdapter extends BaseAdapter {

    private List<ScanItem> list = new ArrayList<>();
    private Context context;   // ← 新增

    public ScanAdapter(Context context) {   // ← 新增构造
        this.context = context;
    }

    /* 查重 + 插入 */
    public void addNoRepeat(String code) {
        for (ScanItem i : list) {
            if (i.getCode().equals(code)) {
                Toast.makeText(context, "重复条码：" + code, Toast.LENGTH_SHORT).show();
                return;          // 重复，不插入
            }
        }
        list.add(new ScanItem(code));
        notifyDataSetChanged();
    }

    @Override
    public int getCount() {
        return list.size();
    }
    @Override
    public ScanItem getItem(int position) {
        return list.get(position);
    }
    /* 返回全部条码字符串（用于保存） */
    public List<String> getAllCodes() {
        List<String> codes = new ArrayList<>();
        for (ScanItem item : list) {
            codes.add(item.getCode());
        }
        return codes;
    }
    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        TextView tv = (TextView) convertView;
        if (tv == null) {
            tv = new TextView(parent.getContext());
            tv.setPadding(16, 16, 16, 16);
            tv.setTextSize(18);
        }
        tv.setText(getItem(position).getShowText(position));
        return tv;
    }
    public void remove(int pos) {
        list.remove(pos);
        notifyDataSetChanged();
    }
    public void clear() {
        list.clear();          // 清空数据源
        notifyDataSetChanged(); // 通知刷新
    }
}
