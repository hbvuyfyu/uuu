package com.xiaomi.vlive.ui.mine;

import Y.AbstractComponentCallbacksC0222x;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ah7x5m9u.n61wd523.urlhttp.WebControl;
import g.AbstractActivityC0312i;

/* JADX INFO: loaded from: classes2.dex */
public class MineFragment extends AbstractComponentCallbacksC0222x {
    @Override // Y.AbstractComponentCallbacksC0222x
    public final View u(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        View viewFindViewById4;
        AbstractActivityC0312i abstractActivityC0312iG = G();
        Resources resources = abstractActivityC0312iG.getResources();
        String packageName = abstractActivityC0312iG.getPackageName();
        View viewInflate = layoutInflater.inflate(resources.getIdentifier("fragment_mine", "layout", packageName), viewGroup, false);
        try {
            String str = "id";
            int identifier = resources.getIdentifier("mine_card_key", "id", packageName);
            if (identifier != 0 && (viewFindViewById4 = viewInflate.findViewById(identifier)) != null) {
                TextView textView = (TextView) viewFindViewById4;
                String config = WebControl.getConfig(G(), "cardMi", "");
                str = "id";
                if (config == null || config.length() <= 0) {
                    config = "未绑定";
                }
                textView.setText(config);
            }
            int identifier2 = resources.getIdentifier("mine_device_id", str, packageName);
            if (identifier2 != 0 && (viewFindViewById3 = viewInflate.findViewById(identifier2)) != null) {
                TextView textView2 = (TextView) viewFindViewById3;
                String uniqueId = WebControl.getUniqueId(G());
                if (uniqueId == null || uniqueId.length() <= 0) {
                    uniqueId = "加载中...";
                }
                textView2.setText(uniqueId);
            }
            int identifier3 = resources.getIdentifier("mine_expire_time", str, packageName);
            if (identifier3 != 0 && (viewFindViewById2 = viewInflate.findViewById(identifier3)) != null) {
                TextView textView3 = (TextView) viewFindViewById2;
                String config2 = WebControl.getConfig(G(), "token", "");
                str = "id";
                textView3.setText((config2 == null || config2.length() <= 0) ? "未授权" : "已授权");
            }
            int identifier4 = resources.getIdentifier("mine_status", str, packageName);
            if (identifier4 != 0 && (viewFindViewById = viewInflate.findViewById(identifier4)) != null) {
                TextView textView4 = (TextView) viewFindViewById;
                String config3 = WebControl.getConfig(G(), "token", "");
                textView4.setText((config3 == null || config3.length() <= 0) ? "未授权" : "授权正常");
            }
        } catch (Exception unused) {
        }
        return viewInflate;
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public final void v() {
        this.f1347D = true;
    }
}
