package x0;

import android.animation.TimeInterpolator;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f4384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TimeInterpolator f4386c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4387e;

    public final TimeInterpolator a() {
        TimeInterpolator timeInterpolator = this.f4386c;
        return timeInterpolator != null ? timeInterpolator : AbstractC0541a.f4380b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f4384a == cVar.f4384a && this.f4385b == cVar.f4385b && this.d == cVar.d && this.f4387e == cVar.f4387e) {
            return a().getClass().equals(cVar.a().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j2 = this.f4384a;
        long j3 = this.f4385b;
        return ((((a().getClass().hashCode() + (((((int) (j2 ^ (j2 >>> 32))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31)) * 31) + this.d) * 31) + this.f4387e;
    }

    public final String toString() {
        return "\n" + c.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + this.f4384a + " duration: " + this.f4385b + " interpolator: " + a().getClass() + " repeatCount: " + this.d + " repeatMode: " + this.f4387e + "}\n";
    }
}
