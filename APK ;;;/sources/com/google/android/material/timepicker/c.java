package com.google.android.material.timepicker;

import L.C0172b;
import M.j;
import M.k;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.camera.com.R;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends C0172b {
    public final /* synthetic */ ClockFaceView d;

    public c(ClockFaceView clockFaceView) {
        this.d = clockFaceView;
    }

    @Override // L.C0172b
    public final void d(View view, k kVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f501a;
        AccessibilityNodeInfo accessibilityNodeInfo = kVar.f599a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        int iIntValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
        if (iIntValue > 0) {
            accessibilityNodeInfo.setTraversalAfter((View) this.d.f2268x.get(iIntValue - 1));
        }
        kVar.h(j.a(view.isSelected(), 0, 1, iIntValue, 1));
        accessibilityNodeInfo.setClickable(true);
        kVar.b(M.f.f589e);
    }

    @Override // L.C0172b
    public final boolean g(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.g(view, i, bundle);
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        ClockFaceView clockFaceView = this.d;
        view.getHitRect(clockFaceView.f2265u);
        float fCenterX = clockFaceView.f2265u.centerX();
        float fCenterY = clockFaceView.f2265u.centerY();
        clockFaceView.f2264t.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
        clockFaceView.f2264t.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
        return true;
    }
}
