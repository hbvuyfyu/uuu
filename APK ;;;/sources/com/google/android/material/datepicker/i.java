package com.google.android.material.datepicker;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import n0.H;
import n0.K;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f2085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f2086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f2087c;

    public i(j jVar, r rVar, MaterialButton materialButton) {
        this.f2087c = jVar;
        this.f2085a = rVar;
        this.f2086b = materialButton;
    }

    @Override // n0.K
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            recyclerView.announceForAccessibility(this.f2086b.getText());
        }
    }

    @Override // n0.K
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int iK0;
        j jVar = this.f2087c;
        if (i < 0) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) jVar.f2093d0.getLayoutManager();
            View viewM0 = linearLayoutManager.M0(0, linearLayoutManager.v(), false);
            iK0 = viewM0 == null ? -1 : H.H(viewM0);
        } else {
            iK0 = ((LinearLayoutManager) jVar.f2093d0.getLayoutManager()).K0();
        }
        b bVar = this.f2085a.f2138c;
        Calendar calendarA = v.a(bVar.f2067a.f2124a);
        calendarA.add(2, iK0);
        jVar.f2090Z = new n(calendarA);
        Calendar calendarA2 = v.a(bVar.f2067a.f2124a);
        calendarA2.add(2, iK0);
        calendarA2.set(5, 1);
        Calendar calendarA3 = v.a(calendarA2);
        calendarA3.get(2);
        calendarA3.get(1);
        calendarA3.getMaximum(7);
        calendarA3.getActualMaximum(5);
        calendarA3.getTimeInMillis();
        long timeInMillis = calendarA3.getTimeInMillis();
        Locale locale = Locale.getDefault();
        AtomicReference atomicReference = v.f2141a;
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMM", locale);
        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        this.f2086b.setText(instanceForSkeleton.format(new Date(timeInMillis)));
    }
}
