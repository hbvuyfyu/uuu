package L;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Interpolator f534c;
    public final long d;

    public h0(int i, Interpolator interpolator, long j2) {
        this.f532a = i;
        this.f534c = interpolator;
        this.d = j2;
    }

    public long a() {
        return this.d;
    }

    public float b() {
        Interpolator interpolator = this.f534c;
        return interpolator != null ? interpolator.getInterpolation(this.f533b) : this.f533b;
    }

    public int c() {
        return this.f532a;
    }

    public void d(float f2) {
        this.f533b = f2;
    }
}
