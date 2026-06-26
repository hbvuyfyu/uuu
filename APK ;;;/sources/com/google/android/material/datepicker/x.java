package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.camera.com.R;
import java.util.Locale;
import n0.AbstractC0468z;
import n0.W;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends AbstractC0468z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f2143c;

    public x(j jVar) {
        this.f2143c = jVar;
    }

    @Override // n0.AbstractC0468z
    public final int a() {
        return this.f2143c.f2089Y.f2071f;
    }

    @Override // n0.AbstractC0468z
    public final void c(W w2, int i) {
        j jVar = this.f2143c;
        int i2 = jVar.f2089Y.f2067a.f2126c + i;
        String str = String.format(Locale.getDefault(), "%d", Integer.valueOf(i2));
        TextView textView = ((w) w2).f2142t;
        textView.setText(str);
        Context context = textView.getContext();
        textView.setContentDescription(v.b().get(1) == i2 ? String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i2)) : String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i2)));
        c cVar = jVar.b0;
        if (v.b().get(1) == i2) {
            Z0.f fVar = cVar.f2074b;
        } else {
            Z0.f fVar2 = cVar.f2073a;
        }
        throw null;
    }

    @Override // n0.AbstractC0468z
    public final W d(ViewGroup viewGroup) {
        return new w((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
