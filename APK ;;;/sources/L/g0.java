package L;

import android.view.WindowInsetsAnimation;

/* JADX INFO: loaded from: classes2.dex */
public final class g0 extends h0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WindowInsetsAnimation f525e;

    public g0(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.f525e = windowInsetsAnimation;
    }

    @Override // L.h0
    public final long a() {
        return this.f525e.getDurationMillis();
    }

    @Override // L.h0
    public final float b() {
        return this.f525e.getInterpolatedFraction();
    }

    @Override // L.h0
    public final int c() {
        return this.f525e.getTypeMask();
    }

    @Override // L.h0
    public final void d(float f2) {
        this.f525e.setFraction(f2);
    }
}
