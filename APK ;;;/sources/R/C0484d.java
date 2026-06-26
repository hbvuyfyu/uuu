package r;

import C.j;
import M0.n;
import java.util.Arrays;

/* JADX INFO: renamed from: r.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0484d extends C0482b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0486f[] f3759f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0486f[] f3760g;
    public int h;
    public j i;

    @Override // r.C0482b
    public final C0486f d(boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.h; i2++) {
            C0486f[] c0486fArr = this.f3759f;
            C0486f c0486f = c0486fArr[i2];
            if (!zArr[c0486f.f3763b]) {
                j jVar = this.i;
                jVar.f241b = c0486f;
                int i3 = 8;
                if (i == -1) {
                    while (i3 >= 0) {
                        float f2 = ((C0486f) jVar.f241b).h[i3];
                        if (f2 <= 0.0f) {
                            if (f2 < 0.0f) {
                                i = i2;
                                break;
                            }
                            i3--;
                        }
                    }
                } else {
                    C0486f c0486f2 = c0486fArr[i];
                    while (true) {
                        if (i3 >= 0) {
                            float f3 = c0486f2.h[i3];
                            float f4 = ((C0486f) jVar.f241b).h[i3];
                            if (f4 == f3) {
                                i3--;
                            } else if (f4 < f3) {
                            }
                        }
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f3759f[i];
    }

    @Override // r.C0482b
    public final boolean e() {
        return this.h == 0;
    }

    @Override // r.C0482b
    public final void i(C0483c c0483c, C0482b c0482b, boolean z2) {
        C0486f c0486f = c0482b.f3741a;
        if (c0486f == null) {
            return;
        }
        C0481a c0481a = c0482b.d;
        int iD = c0481a.d();
        for (int i = 0; i < iD; i++) {
            C0486f c0486fE = c0481a.e(i);
            float f2 = c0481a.f(i);
            j jVar = this.i;
            jVar.f241b = c0486fE;
            boolean z3 = c0486fE.f3762a;
            float[] fArr = c0486f.h;
            if (z3) {
                boolean z4 = true;
                for (int i2 = 0; i2 < 9; i2++) {
                    float[] fArr2 = ((C0486f) jVar.f241b).h;
                    float f3 = (fArr[i2] * f2) + fArr2[i2];
                    fArr2[i2] = f3;
                    if (Math.abs(f3) < 1.0E-4f) {
                        ((C0486f) jVar.f241b).h[i2] = 0.0f;
                    } else {
                        z4 = false;
                    }
                }
                if (z4) {
                    ((C0484d) jVar.f242c).k((C0486f) jVar.f241b);
                }
            } else {
                for (int i3 = 0; i3 < 9; i3++) {
                    float f4 = fArr[i3];
                    if (f4 != 0.0f) {
                        float f5 = f4 * f2;
                        if (Math.abs(f5) < 1.0E-4f) {
                            f5 = 0.0f;
                        }
                        ((C0486f) jVar.f241b).h[i3] = f5;
                    } else {
                        ((C0486f) jVar.f241b).h[i3] = 0.0f;
                    }
                }
                j(c0486fE);
            }
            this.f3742b = (c0482b.f3742b * f2) + this.f3742b;
        }
        k(c0486f);
    }

    public final void j(C0486f c0486f) {
        int i;
        int i2 = this.h + 1;
        C0486f[] c0486fArr = this.f3759f;
        if (i2 > c0486fArr.length) {
            C0486f[] c0486fArr2 = (C0486f[]) Arrays.copyOf(c0486fArr, c0486fArr.length * 2);
            this.f3759f = c0486fArr2;
            this.f3760g = (C0486f[]) Arrays.copyOf(c0486fArr2, c0486fArr2.length * 2);
        }
        C0486f[] c0486fArr3 = this.f3759f;
        int i3 = this.h;
        c0486fArr3[i3] = c0486f;
        int i4 = i3 + 1;
        this.h = i4;
        if (i4 > 1 && c0486fArr3[i3].f3763b > c0486f.f3763b) {
            int i5 = 0;
            while (true) {
                i = this.h;
                if (i5 >= i) {
                    break;
                }
                this.f3760g[i5] = this.f3759f[i5];
                i5++;
            }
            Arrays.sort(this.f3760g, 0, i, new n(2));
            for (int i6 = 0; i6 < this.h; i6++) {
                this.f3759f[i6] = this.f3760g[i6];
            }
        }
        c0486f.f3762a = true;
        c0486f.a(this);
    }

    public final void k(C0486f c0486f) {
        int i = 0;
        while (i < this.h) {
            if (this.f3759f[i] == c0486f) {
                while (true) {
                    int i2 = this.h;
                    if (i >= i2 - 1) {
                        this.h = i2 - 1;
                        c0486f.f3762a = false;
                        return;
                    } else {
                        C0486f[] c0486fArr = this.f3759f;
                        int i3 = i + 1;
                        c0486fArr[i] = c0486fArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // r.C0482b
    public final String toString() {
        String str = " goal -> (" + this.f3742b + ") : ";
        for (int i = 0; i < this.h; i++) {
            C0486f c0486f = this.f3759f[i];
            j jVar = this.i;
            jVar.f241b = c0486f;
            str = str + jVar + " ";
        }
        return str;
    }
}
