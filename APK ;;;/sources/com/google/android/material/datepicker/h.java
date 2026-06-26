package com.google.android.material.datepicker;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import n0.E;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f2084a;

    public h(j jVar) {
        this.f2084a = jVar;
        v.c(null);
        v.c(null);
    }

    @Override // n0.E
    public final void a(RecyclerView recyclerView) {
        if ((recyclerView.getAdapter() instanceof x) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            this.f2084a.getClass();
            throw null;
        }
    }
}
