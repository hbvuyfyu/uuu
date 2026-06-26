package t;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3961a;
    public C0491c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0491c f3964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0491c f3965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0491c f3966g;
    public int h;
    public int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3967j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3968k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3974q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ g f3975r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0492d f3962b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3963c = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3969l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3970m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3971n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3972o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3973p = 0;

    public f(g gVar, int i, C0491c c0491c, C0491c c0491c2, C0491c c0491c3, C0491c c0491c4, int i2) {
        this.f3975r = gVar;
        this.f3961a = i;
        this.d = c0491c;
        this.f3964e = c0491c2;
        this.f3965f = c0491c3;
        this.f3966g = c0491c4;
        this.h = gVar.f4004w0;
        this.i = gVar.f4001s0;
        this.f3967j = gVar.f4005x0;
        this.f3968k = gVar.f4002t0;
        this.f3974q = i2;
    }

    public final void a(C0492d c0492d) {
        int i = this.f3961a;
        g gVar = this.f3975r;
        if (i == 0) {
            int iU = gVar.U(c0492d, this.f3974q);
            if (c0492d.f3931p0[0] == 3) {
                this.f3973p++;
                iU = 0;
            }
            this.f3969l = iU + (c0492d.f3915g0 != 8 ? gVar.f3989P0 : 0) + this.f3969l;
            int iT = gVar.T(c0492d, this.f3974q);
            if (this.f3962b == null || this.f3963c < iT) {
                this.f3962b = c0492d;
                this.f3963c = iT;
                this.f3970m = iT;
            }
        } else {
            int iU2 = gVar.U(c0492d, this.f3974q);
            int iT2 = gVar.T(c0492d, this.f3974q);
            if (c0492d.f3931p0[1] == 3) {
                this.f3973p++;
                iT2 = 0;
            }
            this.f3970m = iT2 + (c0492d.f3915g0 != 8 ? gVar.f3990Q0 : 0) + this.f3970m;
            if (this.f3962b == null || this.f3963c < iU2) {
                this.f3962b = c0492d;
                this.f3963c = iU2;
                this.f3969l = iU2;
            }
        }
        this.f3972o++;
    }

    public final void b(int i, boolean z2, boolean z3) {
        g gVar;
        int i2;
        C0492d c0492d;
        boolean z4;
        char c2;
        float f2;
        float f3;
        int i3;
        float f4;
        float f5;
        int i4;
        int i5 = this.f3972o;
        int i6 = 0;
        while (true) {
            gVar = this.f3975r;
            if (i6 >= i5 || (i4 = this.f3971n + i6) >= gVar.b1) {
                break;
            }
            C0492d c0492d2 = gVar.f4000a1[i4];
            if (c0492d2 != null) {
                c0492d2.D();
            }
            i6++;
        }
        if (i5 == 0 || this.f3962b == null) {
            return;
        }
        boolean z5 = z3 && i == 0;
        int i7 = -1;
        int i8 = -1;
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = this.f3971n + (z2 ? (i5 - 1) - i9 : i9);
            if (i10 >= gVar.b1) {
                break;
            }
            C0492d c0492d3 = gVar.f4000a1[i10];
            if (c0492d3 != null && c0492d3.f3915g0 == 0) {
                if (i7 == -1) {
                    i7 = i9;
                }
                i8 = i9;
            }
        }
        if (this.f3961a != 0) {
            boolean z6 = z5;
            C0492d c0492d4 = this.f3962b;
            c0492d4.f3917i0 = gVar.f3979D0;
            int i11 = this.h;
            if (i > 0) {
                i11 += gVar.f3989P0;
            }
            C0491c c0491c = c0492d4.f3886I;
            C0491c c0491c2 = c0492d4.f3888K;
            if (z2) {
                c0491c2.a(this.f3965f, i11);
                if (z3) {
                    c0491c.a(this.d, this.f3967j);
                }
                if (i > 0) {
                    this.f3965f.d.f3886I.a(c0491c2, 0);
                }
            } else {
                c0491c.a(this.d, i11);
                if (z3) {
                    c0491c2.a(this.f3965f, this.f3967j);
                }
                if (i > 0) {
                    this.d.d.f3888K.a(c0491c, 0);
                }
            }
            C0492d c0492d5 = null;
            for (int i12 = 0; i12 < i5; i12++) {
                int i13 = this.f3971n + i12;
                if (i13 >= gVar.b1) {
                    return;
                }
                C0492d c0492d6 = gVar.f4000a1[i13];
                if (c0492d6 != null) {
                    C0491c c0491c3 = c0492d6.f3887J;
                    if (i12 == 0) {
                        c0492d6.f(c0491c3, this.f3964e, this.i);
                        int i14 = gVar.f3980E0;
                        float f6 = gVar.f3985K0;
                        if (this.f3971n == 0) {
                            int i15 = gVar.f3982G0;
                            i2 = -1;
                            if (i15 != -1) {
                                f6 = gVar.f3987M0;
                            }
                            i14 = i15;
                            c0492d6.f3919j0 = i14;
                            c0492d6.f3911e0 = f6;
                        } else {
                            i2 = -1;
                        }
                        if (z3 && (i15 = gVar.I0) != i2) {
                            f6 = gVar.f3988O0;
                            i14 = i15;
                        }
                        c0492d6.f3919j0 = i14;
                        c0492d6.f3911e0 = f6;
                    }
                    if (i12 == i5 - 1) {
                        c0492d6.f(c0492d6.f3889L, this.f3966g, this.f3968k);
                    }
                    if (c0492d5 != null) {
                        int i16 = gVar.f3990Q0;
                        C0491c c0491c4 = c0492d5.f3889L;
                        c0491c3.a(c0491c4, i16);
                        if (i12 == i7) {
                            int i17 = this.i;
                            if (c0491c3.h()) {
                                c0491c3.h = i17;
                            }
                        }
                        c0491c4.a(c0491c3, 0);
                        if (i12 == i8 + 1) {
                            int i18 = this.f3968k;
                            if (c0491c4.h()) {
                                c0491c4.h = i18;
                            }
                        }
                    }
                    if (c0492d6 != c0492d4) {
                        C0491c c0491c5 = c0492d6.f3888K;
                        C0491c c0491c6 = c0492d6.f3886I;
                        if (z2) {
                            int i19 = gVar.f3991R0;
                            if (i19 == 0) {
                                c0491c5.a(c0491c2, 0);
                            } else if (i19 == 1) {
                                c0491c6.a(c0491c, 0);
                            } else if (i19 == 2) {
                                c0491c6.a(c0491c, 0);
                                c0491c5.a(c0491c2, 0);
                            }
                            c0492d5 = c0492d6;
                        } else {
                            int i20 = gVar.f3991R0;
                            if (i20 == 0) {
                                c0491c6.a(c0491c, 0);
                            } else if (i20 == 1) {
                                c0491c5.a(c0491c2, 0);
                            } else if (i20 == 2) {
                                if (z6) {
                                    c0491c6.a(this.d, this.h);
                                    c0491c5.a(this.f3965f, this.f3967j);
                                } else {
                                    c0491c6.a(c0491c, 0);
                                    c0491c5.a(c0491c2, 0);
                                }
                            }
                            c0492d5 = c0492d6;
                        }
                    } else {
                        c0492d5 = c0492d6;
                    }
                }
            }
            return;
        }
        C0492d c0492d7 = this.f3962b;
        c0492d7.f3919j0 = gVar.f3980E0;
        int i21 = this.i;
        if (i > 0) {
            i21 += gVar.f3990Q0;
        }
        C0491c c0491c7 = this.f3964e;
        C0491c c0491c8 = c0492d7.f3887J;
        c0491c8.a(c0491c7, i21);
        C0491c c0491c9 = c0492d7.f3889L;
        if (z3) {
            c0491c9.a(this.f3966g, this.f3968k);
        }
        if (i > 0) {
            this.f3964e.d.f3889L.a(c0491c8, 0);
        }
        if (gVar.f3992S0 != 3 || c0492d7.f3883E) {
            c0492d = c0492d7;
        } else {
            for (int i22 = 0; i22 < i5; i22++) {
                int i23 = this.f3971n + (z2 ? (i5 - 1) - i22 : i22);
                if (i23 >= gVar.b1) {
                    break;
                }
                c0492d = gVar.f4000a1[i23];
                if (c0492d.f3883E) {
                    break;
                }
            }
            c0492d = c0492d7;
        }
        int i24 = 0;
        C0492d c0492d8 = null;
        while (i24 < i5) {
            int i25 = z2 ? (i5 - 1) - i24 : i24;
            int i26 = this.f3971n + i25;
            if (i26 >= gVar.b1) {
                return;
            }
            C0492d c0492d9 = gVar.f4000a1[i26];
            if (c0492d9 == null) {
                z4 = z5;
                c2 = 3;
            } else {
                C0491c c0491c10 = c0492d9.f3886I;
                if (i24 == 0) {
                    c0492d9.f(c0491c10, this.d, this.h);
                }
                if (i25 == 0) {
                    int i27 = gVar.f3979D0;
                    if (z2) {
                        f2 = 1.0f;
                        f3 = 1.0f - gVar.f3984J0;
                    } else {
                        f2 = 1.0f;
                        f3 = gVar.f3984J0;
                    }
                    if (this.f3971n == 0) {
                        i3 = gVar.f3981F0;
                        z4 = z5;
                        if (i3 != -1) {
                            if (z2) {
                                f5 = gVar.f3986L0;
                                f3 = f2 - f5;
                            } else {
                                f4 = gVar.f3986L0;
                                f3 = f4;
                            }
                        }
                        c0492d9.f3917i0 = i3;
                        c0492d9.f3909d0 = f3;
                    } else {
                        z4 = z5;
                    }
                    if (!z3 || (i3 = gVar.f3983H0) == -1) {
                        i3 = i27;
                        c0492d9.f3917i0 = i3;
                        c0492d9.f3909d0 = f3;
                    } else if (z2) {
                        f5 = gVar.N0;
                        f3 = f2 - f5;
                        c0492d9.f3917i0 = i3;
                        c0492d9.f3909d0 = f3;
                    } else {
                        f4 = gVar.N0;
                        f3 = f4;
                        c0492d9.f3917i0 = i3;
                        c0492d9.f3909d0 = f3;
                    }
                } else {
                    z4 = z5;
                }
                if (i24 == i5 - 1) {
                    c0492d9.f(c0492d9.f3888K, this.f3965f, this.f3967j);
                }
                if (c0492d8 != null) {
                    int i28 = gVar.f3989P0;
                    C0491c c0491c11 = c0492d8.f3888K;
                    c0491c10.a(c0491c11, i28);
                    if (i24 == i7) {
                        int i29 = this.h;
                        if (c0491c10.h()) {
                            c0491c10.h = i29;
                        }
                    }
                    c0491c11.a(c0491c10, 0);
                    if (i24 == i8 + 1) {
                        int i30 = this.f3967j;
                        if (c0491c11.h()) {
                            c0491c11.h = i30;
                        }
                    }
                }
                if (c0492d9 != c0492d7) {
                    int i31 = gVar.f3992S0;
                    c2 = 3;
                    if (i31 == 3 && c0492d.f3883E && c0492d9 != c0492d && c0492d9.f3883E) {
                        c0492d9.f3890M.a(c0492d.f3890M, 0);
                    } else {
                        C0491c c0491c12 = c0492d9.f3887J;
                        if (i31 != 0) {
                            C0491c c0491c13 = c0492d9.f3889L;
                            if (i31 == 1) {
                                c0491c13.a(c0491c9, 0);
                            } else if (z4) {
                                c0491c12.a(this.f3964e, this.i);
                                c0491c13.a(this.f3966g, this.f3968k);
                            } else {
                                c0491c12.a(c0491c8, 0);
                                c0491c13.a(c0491c9, 0);
                            }
                        } else {
                            c0491c12.a(c0491c8, 0);
                        }
                    }
                } else {
                    c2 = 3;
                }
                c0492d8 = c0492d9;
            }
            i24++;
            z5 = z4;
        }
    }

    public final int c() {
        return this.f3961a == 1 ? this.f3970m - this.f3975r.f3990Q0 : this.f3970m;
    }

    public final int d() {
        return this.f3961a == 0 ? this.f3969l - this.f3975r.f3989P0 : this.f3969l;
    }

    public final void e(int i) {
        g gVar;
        int i2;
        int i3 = this.f3973p;
        if (i3 == 0) {
            return;
        }
        int i4 = this.f3972o;
        int i5 = i / i3;
        int i6 = 0;
        while (true) {
            gVar = this.f3975r;
            if (i6 >= i4 || (i2 = this.f3971n + i6) >= gVar.b1) {
                break;
            }
            C0492d c0492d = gVar.f4000a1[i2];
            if (this.f3961a == 0) {
                if (c0492d != null) {
                    int[] iArr = c0492d.f3931p0;
                    if (iArr[0] == 3 && c0492d.f3933r == 0) {
                        gVar.V(1, i5, iArr[1], c0492d.k(), c0492d);
                    }
                }
            } else if (c0492d != null) {
                int[] iArr2 = c0492d.f3931p0;
                if (iArr2[1] == 3 && c0492d.f3934s == 0) {
                    int i7 = iArr2[0];
                    int i8 = i5;
                    gVar.V(i7, c0492d.q(), 1, i8, c0492d);
                    i5 = i8;
                }
            }
            i6++;
        }
        this.f3969l = 0;
        this.f3970m = 0;
        this.f3962b = null;
        this.f3963c = 0;
        int i9 = this.f3972o;
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = this.f3971n + i10;
            if (i11 >= gVar.b1) {
                return;
            }
            C0492d c0492d2 = gVar.f4000a1[i11];
            if (this.f3961a == 0) {
                int iQ = c0492d2.q();
                int i12 = gVar.f3989P0;
                if (c0492d2.f3915g0 == 8) {
                    i12 = 0;
                }
                this.f3969l = iQ + i12 + this.f3969l;
                int iT = gVar.T(c0492d2, this.f3974q);
                if (this.f3962b == null || this.f3963c < iT) {
                    this.f3962b = c0492d2;
                    this.f3963c = iT;
                    this.f3970m = iT;
                }
            } else {
                int iU = gVar.U(c0492d2, this.f3974q);
                int iT2 = gVar.T(c0492d2, this.f3974q);
                int i13 = gVar.f3990Q0;
                if (c0492d2.f3915g0 == 8) {
                    i13 = 0;
                }
                this.f3970m = iT2 + i13 + this.f3970m;
                if (this.f3962b == null || this.f3963c < iU) {
                    this.f3962b = c0492d2;
                    this.f3963c = iU;
                    this.f3969l = iU;
                }
            }
        }
    }

    public final void f(int i, C0491c c0491c, C0491c c0491c2, C0491c c0491c3, C0491c c0491c4, int i2, int i3, int i4, int i5, int i6) {
        this.f3961a = i;
        this.d = c0491c;
        this.f3964e = c0491c2;
        this.f3965f = c0491c3;
        this.f3966g = c0491c4;
        this.h = i2;
        this.i = i3;
        this.f3967j = i4;
        this.f3968k = i5;
        this.f3974q = i6;
    }
}
