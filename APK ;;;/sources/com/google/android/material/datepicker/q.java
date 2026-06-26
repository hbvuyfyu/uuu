package com.google.android.material.datepicker;

import L.B;
import L.S;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.camera.com.R;
import java.util.WeakHashMap;
import n0.W;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends W {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f2136t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final MaterialCalendarGridView f2137u;

    public q(LinearLayout linearLayout, boolean z2) {
        super(linearLayout);
        TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
        this.f2136t = textView;
        WeakHashMap weakHashMap = S.f493a;
        new B(R.id.tag_accessibility_heading, Boolean.class, 0, 28, 1).f(textView, Boolean.TRUE);
        this.f2137u = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
        if (z2) {
            return;
        }
        textView.setVisibility(8);
    }
}
