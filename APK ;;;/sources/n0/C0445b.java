package n0;

/* JADX INFO: renamed from: n0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0445b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f3515a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0445b f3516b;

    public final void a(int i) {
        if (i < 64) {
            this.f3515a &= ~(1 << i);
            return;
        }
        C0445b c0445b = this.f3516b;
        if (c0445b != null) {
            c0445b.a(i - 64);
        }
    }

    public final int b(int i) {
        C0445b c0445b = this.f3516b;
        if (c0445b == null) {
            if (i >= 64) {
                return Long.bitCount(this.f3515a);
            }
            return Long.bitCount(((1 << i) - 1) & this.f3515a);
        }
        if (i < 64) {
            return Long.bitCount(((1 << i) - 1) & this.f3515a);
        }
        return Long.bitCount(this.f3515a) + c0445b.b(i - 64);
    }

    public final void c() {
        if (this.f3516b == null) {
            this.f3516b = new C0445b();
        }
    }

    public final boolean d(int i) {
        if (i < 64) {
            return ((1 << i) & this.f3515a) != 0;
        }
        c();
        return this.f3516b.d(i - 64);
    }

    public final void e(int i, boolean z2) {
        if (i >= 64) {
            c();
            this.f3516b.e(i - 64, z2);
            return;
        }
        long j2 = this.f3515a;
        boolean z3 = (Long.MIN_VALUE & j2) != 0;
        long j3 = (1 << i) - 1;
        this.f3515a = ((j2 & (~j3)) << 1) | (j2 & j3);
        if (z2) {
            h(i);
        } else {
            a(i);
        }
        if (z3 || this.f3516b != null) {
            c();
            this.f3516b.e(0, z3);
        }
    }

    public final boolean f(int i) {
        if (i >= 64) {
            c();
            return this.f3516b.f(i - 64);
        }
        long j2 = 1 << i;
        long j3 = this.f3515a;
        boolean z2 = (j3 & j2) != 0;
        long j4 = j3 & (~j2);
        this.f3515a = j4;
        long j5 = j2 - 1;
        this.f3515a = (j4 & j5) | Long.rotateRight((~j5) & j4, 1);
        C0445b c0445b = this.f3516b;
        if (c0445b != null) {
            if (c0445b.d(0)) {
                h(63);
            }
            this.f3516b.f(0);
        }
        return z2;
    }

    public final void g() {
        this.f3515a = 0L;
        C0445b c0445b = this.f3516b;
        if (c0445b != null) {
            c0445b.g();
        }
    }

    public final void h(int i) {
        if (i < 64) {
            this.f3515a |= 1 << i;
        } else {
            c();
            this.f3516b.h(i - 64);
        }
    }

    public final String toString() {
        if (this.f3516b == null) {
            return Long.toBinaryString(this.f3515a);
        }
        return this.f3516b.toString() + "xx" + Long.toBinaryString(this.f3515a);
    }
}
