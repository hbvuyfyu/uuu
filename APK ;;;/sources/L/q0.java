package L;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes2.dex */
public class q0 extends p0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public D.c f561n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public D.c f562o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public D.c f563p;

    public q0(u0 u0Var, WindowInsets windowInsets) {
        super(u0Var, windowInsets);
        this.f561n = null;
        this.f562o = null;
        this.f563p = null;
    }

    @Override // L.s0
    public D.c g() {
        if (this.f562o == null) {
            this.f562o = D.c.c(this.f554c.getMandatorySystemGestureInsets());
        }
        return this.f562o;
    }

    @Override // L.s0
    public D.c i() {
        if (this.f561n == null) {
            this.f561n = D.c.c(this.f554c.getSystemGestureInsets());
        }
        return this.f561n;
    }

    @Override // L.s0
    public D.c k() {
        if (this.f563p == null) {
            this.f563p = D.c.c(this.f554c.getTappableElementInsets());
        }
        return this.f563p;
    }

    @Override // L.s0
    public u0 l(int i, int i2, int i3, int i4) {
        return u0.f(null, this.f554c.inset(i, i2, i3, i4));
    }
}
