package f0;

/* JADX INFO: renamed from: f0.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0284A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2450c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2453g;
    public final int h;
    public final int i;

    public C0284A(boolean z2, boolean z3, int i, boolean z4, boolean z5, int i2, int i3, int i4, int i5) {
        this.f2448a = z2;
        this.f2449b = z3;
        this.f2450c = i;
        this.d = z4;
        this.f2451e = z5;
        this.f2452f = i2;
        this.f2453g = i3;
        this.h = i4;
        this.i = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0284A)) {
            return false;
        }
        C0284A c0284a = (C0284A) obj;
        return this.f2448a == c0284a.f2448a && this.f2449b == c0284a.f2449b && this.f2450c == c0284a.f2450c && this.d == c0284a.d && this.f2451e == c0284a.f2451e && this.f2452f == c0284a.f2452f && this.f2453g == c0284a.f2453g && this.h == c0284a.h && this.i == c0284a.i;
    }

    public final int hashCode() {
        return ((((((((((((((((this.f2448a ? 1 : 0) * 31) + (this.f2449b ? 1 : 0)) * 31) + this.f2450c) * 923521) + (this.d ? 1 : 0)) * 31) + (this.f2451e ? 1 : 0)) * 31) + this.f2452f) * 31) + this.f2453g) * 31) + this.h) * 31) + this.i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C0284A.class.getSimpleName());
        sb.append("(");
        if (this.f2448a) {
            sb.append("launchSingleTop ");
        }
        if (this.f2449b) {
            sb.append("restoreState ");
        }
        int i = this.i;
        int i2 = this.h;
        int i3 = this.f2453g;
        int i4 = this.f2452f;
        if (i4 != -1 || i3 != -1 || i2 != -1 || i != -1) {
            sb.append("anim(enterAnim=0x");
            sb.append(Integer.toHexString(i4));
            sb.append(" exitAnim=0x");
            sb.append(Integer.toHexString(i3));
            sb.append(" popEnterAnim=0x");
            sb.append(Integer.toHexString(i2));
            sb.append(" popExitAnim=0x");
            sb.append(Integer.toHexString(i));
            sb.append(")");
        }
        String string = sb.toString();
        q1.d.d(string, "toString(...)");
        return string;
    }
}
