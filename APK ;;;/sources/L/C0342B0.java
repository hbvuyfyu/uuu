package l;

import android.os.Handler;
import android.widget.AbsListView;

/* JADX INFO: renamed from: l.B0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0342B0 implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0346D0 f3123a;

    public C0342B0(C0346D0 c0346d0) {
        this.f3123a = c0346d0;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        if (i == 1) {
            C0346D0 c0346d0 = this.f3123a;
            if (c0346d0.f3150z.getInputMethodMode() == 2 || c0346d0.f3150z.getContentView() == null) {
                return;
            }
            Handler handler = c0346d0.f3146v;
            RunnableC0438z0 runnableC0438z0 = c0346d0.f3142r;
            handler.removeCallbacks(runnableC0438z0);
            runnableC0438z0.run();
        }
    }
}
