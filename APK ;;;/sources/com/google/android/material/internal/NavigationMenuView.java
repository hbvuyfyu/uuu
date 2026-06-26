package com.google.android.material.internal;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import k.InterfaceC0330A;
import k.m;

/* JADX INFO: loaded from: classes2.dex */
public class NavigationMenuView extends RecyclerView implements InterfaceC0330A {
    public NavigationMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setLayoutManager(new LinearLayoutManager(1));
    }

    @Override // k.InterfaceC0330A
    public final void c(m mVar) {
    }

    public int getWindowAnimations() {
        return 0;
    }
}
