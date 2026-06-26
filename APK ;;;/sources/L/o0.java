package L;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o0 extends n0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public D.c f558m;

    public o0(u0 u0Var, WindowInsets windowInsets) {
        super(u0Var, windowInsets);
        this.f558m = null;
    }

    @Override // L.s0
    public u0 b() {
        return u0.f(null, this.f554c.consumeStableInsets());
    }

    @Override // L.s0
    public u0 c() {
        return u0.f(null, this.f554c.consumeSystemWindowInsets());
    }

    @Override // L.s0
    public final D.c h() {
        if (this.f558m == null) {
            WindowInsets windowInsets = this.f554c;
            this.f558m = D.c.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f558m;
    }

    @Override // L.s0
    public boolean m() {
        return this.f554c.isConsumed();
    }
}
