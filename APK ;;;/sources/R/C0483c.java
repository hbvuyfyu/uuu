package r;

import C.j;
import L.C0182l;
import java.util.Arrays;
import t.C0491c;

/* JADX INFO: renamed from: r.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0483c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static boolean f3745q;
    public final C0484d d;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0182l f3755m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C0482b f3758p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3746a = 1000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3747b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3748c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3749e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3750f = 32;
    public boolean h = false;
    public boolean[] i = new boolean[32];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3752j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3753k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3754l = 32;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C0486f[] f3756n = new C0486f[1000];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3757o = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0482b[] f3751g = new C0482b[32];

    public C0483c() {
        s();
        C0182l c0182l = new C0182l();
        c0182l.f543b = new K.b();
        c0182l.f544c = new K.b();
        c0182l.d = new C0486f[32];
        this.f3755m = c0182l;
        C0484d c0484d = new C0484d(c0182l);
        c0484d.f3759f = new C0486f[128];
        c0484d.f3760g = new C0486f[128];
        c0484d.h = 0;
        c0484d.i = new j(c0484d);
        this.d = c0484d;
        this.f3758p = new C0482b(c0182l);
    }

    public static int n(Object obj) {
        C0486f c0486f = ((C0491c) obj).i;
        if (c0486f != null) {
            return (int) (c0486f.f3765e + 0.5f);
        }
        return 0;
    }

    public final C0486f a(int i) {
        K.b bVar = (K.b) this.f3755m.f544c;
        int i2 = bVar.f482b;
        Object obj = null;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = bVar.f481a;
            Object obj2 = objArr[i3];
            objArr[i3] = null;
            bVar.f482b = i3;
            obj = obj2;
        }
        C0486f c0486f = (C0486f) obj;
        if (c0486f == null) {
            c0486f = new C0486f(i);
            c0486f.f3770l = i;
        } else {
            c0486f.c();
            c0486f.f3770l = i;
        }
        int i4 = this.f3757o;
        int i5 = this.f3746a;
        if (i4 >= i5) {
            int i6 = i5 * 2;
            this.f3746a = i6;
            this.f3756n = (C0486f[]) Arrays.copyOf(this.f3756n, i6);
        }
        C0486f[] c0486fArr = this.f3756n;
        int i7 = this.f3757o;
        this.f3757o = i7 + 1;
        c0486fArr[i7] = c0486f;
        return c0486f;
    }

    public final void b(C0486f c0486f, C0486f c0486f2, int i, float f2, C0486f c0486f3, C0486f c0486f4, int i2, int i3) {
        C0482b c0482bL = l();
        if (c0486f2 == c0486f3) {
            c0482bL.d.g(c0486f, 1.0f);
            c0482bL.d.g(c0486f4, 1.0f);
            c0482bL.d.g(c0486f2, -2.0f);
        } else if (f2 == 0.5f) {
            c0482bL.d.g(c0486f, 1.0f);
            c0482bL.d.g(c0486f2, -1.0f);
            c0482bL.d.g(c0486f3, -1.0f);
            c0482bL.d.g(c0486f4, 1.0f);
            if (i > 0 || i2 > 0) {
                c0482bL.f3742b = (-i) + i2;
            }
        } else if (f2 <= 0.0f) {
            c0482bL.d.g(c0486f, -1.0f);
            c0482bL.d.g(c0486f2, 1.0f);
            c0482bL.f3742b = i;
        } else if (f2 >= 1.0f) {
            c0482bL.d.g(c0486f4, -1.0f);
            c0482bL.d.g(c0486f3, 1.0f);
            c0482bL.f3742b = -i2;
        } else {
            float f3 = 1.0f - f2;
            c0482bL.d.g(c0486f, f3 * 1.0f);
            c0482bL.d.g(c0486f2, f3 * (-1.0f));
            c0482bL.d.g(c0486f3, (-1.0f) * f2);
            c0482bL.d.g(c0486f4, 1.0f * f2);
            if (i > 0 || i2 > 0) {
                c0482bL.f3742b = (i2 * f2) + ((-i) * f3);
            }
        }
        if (i3 != 8) {
            c0482bL.a(this, i3);
        }
        c(c0482bL);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(r.C0482b r18) {
        /*
            Method dump skipped, instruction units count: 453
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r.C0483c.c(r.b):void");
    }

    public final void d(C0486f c0486f, int i) {
        int i2 = c0486f.f3764c;
        if (i2 == -1) {
            c0486f.d(this, i);
            for (int i3 = 0; i3 < this.f3748c + 1; i3++) {
                C0486f c0486f2 = ((C0486f[]) this.f3755m.d)[i3];
            }
            return;
        }
        if (i2 == -1) {
            C0482b c0482bL = l();
            c0482bL.f3741a = c0486f;
            float f2 = i;
            c0486f.f3765e = f2;
            c0482bL.f3742b = f2;
            c0482bL.f3744e = true;
            c(c0482bL);
            return;
        }
        C0482b c0482b = this.f3751g[i2];
        if (c0482b.f3744e) {
            c0482b.f3742b = i;
            return;
        }
        if (c0482b.d.d() == 0) {
            c0482b.f3744e = true;
            c0482b.f3742b = i;
            return;
        }
        C0482b c0482bL2 = l();
        if (i < 0) {
            c0482bL2.f3742b = i * (-1);
            c0482bL2.d.g(c0486f, 1.0f);
        } else {
            c0482bL2.f3742b = i;
            c0482bL2.d.g(c0486f, -1.0f);
        }
        c(c0482bL2);
    }

    public final void e(C0486f c0486f, C0486f c0486f2, int i, int i2) {
        if (i2 == 8 && c0486f2.f3766f && c0486f.f3764c == -1) {
            c0486f.d(this, c0486f2.f3765e + i);
            return;
        }
        C0482b c0482bL = l();
        boolean z2 = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z2 = true;
            }
            c0482bL.f3742b = i;
        }
        if (z2) {
            c0482bL.d.g(c0486f, 1.0f);
            c0482bL.d.g(c0486f2, -1.0f);
        } else {
            c0482bL.d.g(c0486f, -1.0f);
            c0482bL.d.g(c0486f2, 1.0f);
        }
        if (i2 != 8) {
            c0482bL.a(this, i2);
        }
        c(c0482bL);
    }

    public final void f(C0486f c0486f, C0486f c0486f2, int i, int i2) {
        C0482b c0482bL = l();
        C0486f c0486fM = m();
        c0486fM.d = 0;
        c0482bL.b(c0486f, c0486f2, c0486fM, i);
        if (i2 != 8) {
            c0482bL.d.g(j(i2), (int) (c0482bL.d.c(c0486fM) * (-1.0f)));
        }
        c(c0482bL);
    }

    public final void g(C0486f c0486f, C0486f c0486f2, int i, int i2) {
        C0482b c0482bL = l();
        C0486f c0486fM = m();
        c0486fM.d = 0;
        c0482bL.c(c0486f, c0486f2, c0486fM, i);
        if (i2 != 8) {
            c0482bL.d.g(j(i2), (int) (c0482bL.d.c(c0486fM) * (-1.0f)));
        }
        c(c0482bL);
    }

    public final void h(C0482b c0482b) {
        int i;
        if (c0482b.f3744e) {
            c0482b.f3741a.d(this, c0482b.f3742b);
        } else {
            C0482b[] c0482bArr = this.f3751g;
            int i2 = this.f3753k;
            c0482bArr[i2] = c0482b;
            C0486f c0486f = c0482b.f3741a;
            c0486f.f3764c = i2;
            this.f3753k = i2 + 1;
            c0486f.e(this, c0482b);
        }
        if (this.f3747b) {
            int i3 = 0;
            while (i3 < this.f3753k) {
                if (this.f3751g[i3] == null) {
                    System.out.println("WTF");
                }
                C0482b c0482b2 = this.f3751g[i3];
                if (c0482b2 != null && c0482b2.f3744e) {
                    c0482b2.f3741a.d(this, c0482b2.f3742b);
                    ((K.b) this.f3755m.f543b).b(c0482b2);
                    this.f3751g[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.f3753k;
                        if (i4 >= i) {
                            break;
                        }
                        C0482b[] c0482bArr2 = this.f3751g;
                        int i6 = i4 - 1;
                        C0482b c0482b3 = c0482bArr2[i4];
                        c0482bArr2[i6] = c0482b3;
                        C0486f c0486f2 = c0482b3.f3741a;
                        if (c0486f2.f3764c == i4) {
                            c0486f2.f3764c = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.f3751g[i5] = null;
                    }
                    this.f3753k = i - 1;
                    i3--;
                }
                i3++;
            }
            this.f3747b = false;
        }
    }

    public final void i() {
        for (int i = 0; i < this.f3753k; i++) {
            C0482b c0482b = this.f3751g[i];
            c0482b.f3741a.f3765e = c0482b.f3742b;
        }
    }

    public final C0486f j(int i) {
        if (this.f3752j + 1 >= this.f3750f) {
            o();
        }
        C0486f c0486fA = a(4);
        int i2 = this.f3748c + 1;
        this.f3748c = i2;
        this.f3752j++;
        c0486fA.f3763b = i2;
        c0486fA.d = i;
        ((C0486f[]) this.f3755m.d)[i2] = c0486fA;
        C0484d c0484d = this.d;
        c0484d.i.f241b = c0486fA;
        float[] fArr = c0486fA.h;
        Arrays.fill(fArr, 0.0f);
        fArr[c0486fA.d] = 1.0f;
        c0484d.j(c0486fA);
        return c0486fA;
    }

    public final C0486f k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.f3752j + 1 >= this.f3750f) {
            o();
        }
        if (!(obj instanceof C0491c)) {
            return null;
        }
        C0491c c0491c = (C0491c) obj;
        C0486f c0486f = c0491c.i;
        if (c0486f == null) {
            c0491c.k();
            c0486f = c0491c.i;
        }
        int i = c0486f.f3763b;
        C0182l c0182l = this.f3755m;
        if (i != -1 && i <= this.f3748c && ((C0486f[]) c0182l.d)[i] != null) {
            return c0486f;
        }
        if (i != -1) {
            c0486f.c();
        }
        int i2 = this.f3748c + 1;
        this.f3748c = i2;
        this.f3752j++;
        c0486f.f3763b = i2;
        c0486f.f3770l = 1;
        ((C0486f[]) c0182l.d)[i2] = c0486f;
        return c0486f;
    }

    public final C0482b l() {
        Object obj;
        C0182l c0182l = this.f3755m;
        K.b bVar = (K.b) c0182l.f543b;
        int i = bVar.f482b;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = bVar.f481a;
            obj = objArr[i2];
            objArr[i2] = null;
            bVar.f482b = i2;
        } else {
            obj = null;
        }
        C0482b c0482b = (C0482b) obj;
        if (c0482b == null) {
            return new C0482b(c0182l);
        }
        c0482b.f3741a = null;
        c0482b.d.b();
        c0482b.f3742b = 0.0f;
        c0482b.f3744e = false;
        return c0482b;
    }

    public final C0486f m() {
        if (this.f3752j + 1 >= this.f3750f) {
            o();
        }
        C0486f c0486fA = a(3);
        int i = this.f3748c + 1;
        this.f3748c = i;
        this.f3752j++;
        c0486fA.f3763b = i;
        ((C0486f[]) this.f3755m.d)[i] = c0486fA;
        return c0486fA;
    }

    public final void o() {
        int i = this.f3749e * 2;
        this.f3749e = i;
        this.f3751g = (C0482b[]) Arrays.copyOf(this.f3751g, i);
        C0182l c0182l = this.f3755m;
        c0182l.d = (C0486f[]) Arrays.copyOf((C0486f[]) c0182l.d, this.f3749e);
        int i2 = this.f3749e;
        this.i = new boolean[i2];
        this.f3750f = i2;
        this.f3754l = i2;
    }

    public final void p() {
        C0484d c0484d = this.d;
        if (c0484d.e()) {
            i();
            return;
        }
        if (!this.h) {
            q(c0484d);
            return;
        }
        for (int i = 0; i < this.f3753k; i++) {
            if (!this.f3751g[i].f3744e) {
                q(c0484d);
                return;
            }
        }
        i();
    }

    public final void q(C0484d c0484d) {
        int i = 0;
        while (true) {
            if (i >= this.f3753k) {
                break;
            }
            C0482b c0482b = this.f3751g[i];
            int i2 = 1;
            if (c0482b.f3741a.f3770l != 1) {
                float f2 = 0.0f;
                if (c0482b.f3742b < 0.0f) {
                    boolean z2 = false;
                    int i3 = 0;
                    while (!z2) {
                        i3 += i2;
                        float f3 = Float.MAX_VALUE;
                        int i4 = -1;
                        int i5 = -1;
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < this.f3753k) {
                            C0482b c0482b2 = this.f3751g[i6];
                            if (c0482b2.f3741a.f3770l != i2 && !c0482b2.f3744e && c0482b2.f3742b < f2) {
                                int iD = c0482b2.d.d();
                                int i8 = 0;
                                while (i8 < iD) {
                                    C0486f c0486fE = c0482b2.d.e(i8);
                                    float fC = c0482b2.d.c(c0486fE);
                                    if (fC > f2) {
                                        for (int i9 = 0; i9 < 9; i9++) {
                                            float f4 = c0486fE.f3767g[i9] / fC;
                                            if ((f4 < f3 && i9 == i7) || i9 > i7) {
                                                i7 = i9;
                                                i5 = c0486fE.f3763b;
                                                i4 = i6;
                                                f3 = f4;
                                            }
                                        }
                                    }
                                    i8++;
                                    f2 = 0.0f;
                                }
                            }
                            i6++;
                            f2 = 0.0f;
                            i2 = 1;
                        }
                        if (i4 != -1) {
                            C0482b c0482b3 = this.f3751g[i4];
                            c0482b3.f3741a.f3764c = -1;
                            c0482b3.g(((C0486f[]) this.f3755m.d)[i5]);
                            C0486f c0486f = c0482b3.f3741a;
                            c0486f.f3764c = i4;
                            c0486f.e(this, c0482b3);
                        } else {
                            z2 = true;
                        }
                        if (i3 > this.f3752j / 2) {
                            z2 = true;
                        }
                        f2 = 0.0f;
                        i2 = 1;
                    }
                }
            }
            i++;
        }
        r(c0484d);
        i();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0092 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r(r.C0482b r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = 0
            r3 = r2
        L6:
            int r4 = r0.f3752j
            if (r3 >= r4) goto L11
            boolean[] r4 = r0.i
            r4[r3] = r2
            int r3 = r3 + 1
            goto L6
        L11:
            r3 = r2
            r4 = r3
        L13:
            if (r3 != 0) goto Lb0
            r5 = 1
            int r4 = r4 + r5
            int r6 = r0.f3752j
            int r6 = r6 * 2
            if (r4 < r6) goto L1f
            goto Lb0
        L1f:
            r.f r6 = r1.f3741a
            if (r6 == 0) goto L29
            boolean[] r7 = r0.i
            int r6 = r6.f3763b
            r7[r6] = r5
        L29:
            boolean[] r6 = r0.i
            r.f r6 = r1.d(r6)
            if (r6 == 0) goto L3d
            boolean[] r7 = r0.i
            int r8 = r6.f3763b
            boolean r9 = r7[r8]
            if (r9 == 0) goto L3b
            goto Lb0
        L3b:
            r7[r8] = r5
        L3d:
            if (r6 == 0) goto Lac
            r7 = -1
            r8 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r9 = r2
            r10 = r7
        L45:
            int r11 = r0.f3753k
            if (r9 >= r11) goto L97
            r.b[] r11 = r0.f3751g
            r11 = r11[r9]
            r.f r12 = r11.f3741a
            int r12 = r12.f3770l
            if (r12 != r5) goto L54
            goto L92
        L54:
            boolean r12 = r11.f3744e
            if (r12 == 0) goto L59
            goto L92
        L59:
            r.a r12 = r11.d
            int r13 = r12.h
            r15 = -1
            if (r13 != r15) goto L61
            goto L7a
        L61:
            r2 = 0
        L62:
            if (r13 == r15) goto L7a
            int r5 = r12.f3734a
            if (r2 >= r5) goto L7a
            int[] r5 = r12.f3737e
            r5 = r5[r13]
            int r14 = r6.f3763b
            if (r5 != r14) goto L72
            r14 = 1
            goto L7b
        L72:
            int[] r5 = r12.f3738f
            r13 = r5[r13]
            int r2 = r2 + 1
            r5 = 1
            goto L62
        L7a:
            r14 = 0
        L7b:
            if (r14 == 0) goto L92
            r.a r2 = r11.d
            float r2 = r2.c(r6)
            r5 = 0
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 >= 0) goto L92
            float r5 = r11.f3742b
            float r5 = -r5
            float r5 = r5 / r2
            int r2 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r2 >= 0) goto L92
            r8 = r5
            r10 = r9
        L92:
            int r9 = r9 + 1
            r2 = 0
            r5 = 1
            goto L45
        L97:
            if (r10 <= r7) goto Lad
            r.b[] r2 = r0.f3751g
            r2 = r2[r10]
            r.f r5 = r2.f3741a
            r5.f3764c = r7
            r2.g(r6)
            r.f r5 = r2.f3741a
            r5.f3764c = r10
            r5.e(r0, r2)
            goto Lad
        Lac:
            r3 = 1
        Lad:
            r2 = 0
            goto L13
        Lb0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r.C0483c.r(r.b):void");
    }

    public final void s() {
        for (int i = 0; i < this.f3753k; i++) {
            C0482b c0482b = this.f3751g[i];
            if (c0482b != null) {
                ((K.b) this.f3755m.f543b).b(c0482b);
            }
            this.f3751g[i] = null;
        }
    }

    public final void t() {
        C0182l c0182l;
        int i = 0;
        while (true) {
            c0182l = this.f3755m;
            C0486f[] c0486fArr = (C0486f[]) c0182l.d;
            if (i >= c0486fArr.length) {
                break;
            }
            C0486f c0486f = c0486fArr[i];
            if (c0486f != null) {
                c0486f.c();
            }
            i++;
        }
        K.b bVar = (K.b) c0182l.f544c;
        C0486f[] c0486fArr2 = this.f3756n;
        int length = this.f3757o;
        bVar.getClass();
        if (length > c0486fArr2.length) {
            length = c0486fArr2.length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            C0486f c0486f2 = c0486fArr2[i2];
            int i3 = bVar.f482b;
            Object[] objArr = bVar.f481a;
            if (i3 < objArr.length) {
                objArr[i3] = c0486f2;
                bVar.f482b = i3 + 1;
            }
        }
        this.f3757o = 0;
        Arrays.fill((C0486f[]) c0182l.d, (Object) null);
        this.f3748c = 0;
        C0484d c0484d = this.d;
        c0484d.h = 0;
        c0484d.f3742b = 0.0f;
        this.f3752j = 1;
        for (int i4 = 0; i4 < this.f3753k; i4++) {
            C0482b c0482b = this.f3751g[i4];
        }
        s();
        this.f3753k = 0;
        this.f3758p = new C0482b(c0182l);
    }
}
