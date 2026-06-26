package l;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: l.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC0424s0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractViewOnTouchListenerC0426t0 f3332b;

    public /* synthetic */ RunnableC0424s0(AbstractViewOnTouchListenerC0426t0 abstractViewOnTouchListenerC0426t0, int i) {
        this.f3331a = i;
        this.f3332b = abstractViewOnTouchListenerC0426t0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3331a) {
            case 0:
                ViewParent parent = this.f3332b.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                AbstractViewOnTouchListenerC0426t0 abstractViewOnTouchListenerC0426t0 = this.f3332b;
                abstractViewOnTouchListenerC0426t0.a();
                View view = abstractViewOnTouchListenerC0426t0.d;
                if (view.isEnabled() && !view.isLongClickable() && abstractViewOnTouchListenerC0426t0.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    abstractViewOnTouchListenerC0426t0.f3343g = true;
                    break;
                }
                break;
        }
    }
}
