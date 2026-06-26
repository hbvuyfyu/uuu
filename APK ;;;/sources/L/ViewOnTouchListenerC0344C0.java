package l;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: l.C0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnTouchListenerC0344C0 implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0346D0 f3127a;

    public ViewOnTouchListenerC0344C0(C0346D0 c0346d0) {
        this.f3127a = c0346d0;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C0345D c0345d;
        int action = motionEvent.getAction();
        int x2 = (int) motionEvent.getX();
        int y2 = (int) motionEvent.getY();
        C0346D0 c0346d0 = this.f3127a;
        if (action == 0 && (c0345d = c0346d0.f3150z) != null && c0345d.isShowing() && x2 >= 0 && x2 < c0346d0.f3150z.getWidth() && y2 >= 0 && y2 < c0346d0.f3150z.getHeight()) {
            c0346d0.f3146v.postDelayed(c0346d0.f3142r, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        c0346d0.f3146v.removeCallbacks(c0346d0.f3142r);
        return false;
    }
}
