package r;

import java.util.Arrays;

/* JADX INFO: renamed from: r.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0486f implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3762a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3765e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3770l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3763b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3764c = -1;
    public int d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3766f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f3767g = new float[9];
    public final float[] h = new float[9];
    public C0482b[] i = new C0482b[16];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3768j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3769k = 0;

    public C0486f(int i) {
        this.f3770l = i;
    }

    public final void a(C0482b c0482b) {
        int i = 0;
        while (true) {
            int i2 = this.f3768j;
            if (i >= i2) {
                C0482b[] c0482bArr = this.i;
                if (i2 >= c0482bArr.length) {
                    this.i = (C0482b[]) Arrays.copyOf(c0482bArr, c0482bArr.length * 2);
                }
                C0482b[] c0482bArr2 = this.i;
                int i3 = this.f3768j;
                c0482bArr2[i3] = c0482b;
                this.f3768j = i3 + 1;
                return;
            }
            if (this.i[i] == c0482b) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void b(C0482b c0482b) {
        int i = this.f3768j;
        int i2 = 0;
        while (i2 < i) {
            if (this.i[i2] == c0482b) {
                while (i2 < i - 1) {
                    C0482b[] c0482bArr = this.i;
                    int i3 = i2 + 1;
                    c0482bArr[i2] = c0482bArr[i3];
                    i2 = i3;
                }
                this.f3768j--;
                return;
            }
            i2++;
        }
    }

    public final void c() {
        this.f3770l = 5;
        this.d = 0;
        this.f3763b = -1;
        this.f3764c = -1;
        this.f3765e = 0.0f;
        this.f3766f = false;
        int i = this.f3768j;
        for (int i2 = 0; i2 < i; i2++) {
            this.i[i2] = null;
        }
        this.f3768j = 0;
        this.f3769k = 0;
        this.f3762a = false;
        Arrays.fill(this.h, 0.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f3763b - ((C0486f) obj).f3763b;
    }

    public final void d(C0483c c0483c, float f2) {
        this.f3765e = f2;
        this.f3766f = true;
        int i = this.f3768j;
        this.f3764c = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.i[i2].h(c0483c, this, false);
        }
        this.f3768j = 0;
    }

    public final void e(C0483c c0483c, C0482b c0482b) {
        int i = this.f3768j;
        for (int i2 = 0; i2 < i; i2++) {
            this.i[i2].i(c0483c, c0482b, false);
        }
        this.f3768j = 0;
    }

    public final String toString() {
        return "" + this.f3763b;
    }
}
