package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f2284a;

    public b(ClockFaceView clockFaceView) {
        this.f2284a = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.f2284a;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = ((clockFaceView.getHeight() / 2) - clockFaceView.f2264t.d) - clockFaceView.f2258B;
        if (height != clockFaceView.f2286r) {
            clockFaceView.f2286r = height;
            clockFaceView.m();
            int i = clockFaceView.f2286r;
            ClockHandView clockHandView = clockFaceView.f2264t;
            clockHandView.f2279l = i;
            clockHandView.invalidate();
        }
        return true;
    }
}
