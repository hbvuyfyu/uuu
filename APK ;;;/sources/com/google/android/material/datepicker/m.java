package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public final class m<S> extends s {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f2122X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public b f2123Y;

    @Override // Y.AbstractComponentCallbacksC0222x
    public final void t(Bundle bundle) {
        super.t(bundle);
        if (bundle == null) {
            bundle = this.f1368f;
        }
        this.f2122X = bundle.getInt("THEME_RES_ID_KEY");
        if (bundle.getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f2123Y = (b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public final View u(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.cloneInContext(new ContextThemeWrapper(h(), this.f2122X));
        throw null;
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public final void z(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.f2122X);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f2123Y);
    }
}
