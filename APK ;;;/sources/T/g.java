package t;

import java.util.ArrayList;
import r.C0483c;
import u.C0511b;
import w.C0534f;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends i {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public int f3976A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public C0511b f3977B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public C0534f f3978C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public int f3979D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public int f3980E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public int f3981F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public int f3982G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public int f3983H0;
    public int I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public float f3984J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public float f3985K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public float f3986L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public float f3987M0;
    public float N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public float f3988O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public int f3989P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public int f3990Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public int f3991R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public int f3992S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public int f3993T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public int f3994U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public int f3995V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public ArrayList f3996W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public C0492d[] f3997X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public C0492d[] f3998Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public int[] f3999Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public C0492d[] f4000a1;
    public int b1;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f4001s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f4002t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f4003u0;
    public int v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f4004w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f4005x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f4006y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f4007z0;

    @Override // t.i
    public final void S() {
        for (int i = 0; i < this.r0; i++) {
            C0492d c0492d = this.f4012q0[i];
            if (c0492d != null) {
                c0492d.f3884F = true;
            }
        }
    }

    public final int T(C0492d c0492d, int i) {
        C0492d c0492d2;
        if (c0492d != null) {
            int[] iArr = c0492d.f3931p0;
            if (iArr[1] == 3) {
                int i2 = c0492d.f3934s;
                if (i2 != 0) {
                    if (i2 == 2) {
                        int i3 = (int) (c0492d.f3941z * i);
                        if (i3 != c0492d.k()) {
                            c0492d.f3914g = true;
                            V(iArr[0], c0492d.q(), 1, i3, c0492d);
                        }
                        return i3;
                    }
                    c0492d2 = c0492d;
                    if (i2 == 1) {
                        return c0492d2.k();
                    }
                    if (i2 == 3) {
                        return (int) ((c0492d2.q() * c0492d2.f3900W) + 0.5f);
                    }
                }
            } else {
                c0492d2 = c0492d;
            }
            return c0492d2.k();
        }
        return 0;
    }

    public final int U(C0492d c0492d, int i) {
        C0492d c0492d2;
        if (c0492d != null) {
            int[] iArr = c0492d.f3931p0;
            if (iArr[0] == 3) {
                int i2 = c0492d.f3933r;
                if (i2 != 0) {
                    if (i2 == 2) {
                        int i3 = (int) (c0492d.f3938w * i);
                        if (i3 != c0492d.q()) {
                            c0492d.f3914g = true;
                            V(1, i3, iArr[1], c0492d.k(), c0492d);
                        }
                        return i3;
                    }
                    c0492d2 = c0492d;
                    if (i2 == 1) {
                        return c0492d2.q();
                    }
                    if (i2 == 3) {
                        return (int) ((c0492d2.k() * c0492d2.f3900W) + 0.5f);
                    }
                }
            } else {
                c0492d2 = c0492d;
            }
            return c0492d2.q();
        }
        return 0;
    }

    public final void V(int i, int i2, int i3, int i4, C0492d c0492d) {
        C0534f c0534f;
        C0492d c0492d2;
        while (true) {
            c0534f = this.f3978C0;
            if (c0534f != null || (c0492d2 = this.f3897T) == null) {
                break;
            } else {
                this.f3978C0 = ((C0493e) c0492d2).f3956u0;
            }
        }
        C0511b c0511b = this.f3977B0;
        c0511b.f4078a = i;
        c0511b.f4079b = i3;
        c0511b.f4080c = i2;
        c0511b.d = i4;
        c0534f.b(c0492d, c0511b);
        c0492d.O(c0511b.f4081e);
        c0492d.L(c0511b.f4082f);
        c0492d.f3883E = c0511b.h;
        c0492d.I(c0511b.f4083g);
    }

    @Override // t.C0492d
    public final void b(C0483c c0483c, boolean z2) {
        C0492d c0492d;
        float f2;
        int i;
        super.b(c0483c, z2);
        C0492d c0492d2 = this.f3897T;
        boolean z3 = c0492d2 != null && ((C0493e) c0492d2).v0;
        int i2 = this.f3993T0;
        ArrayList arrayList = this.f3996W0;
        if (i2 != 0) {
            if (i2 == 1) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    ((f) arrayList.get(i3)).b(i3, z3, i3 == size + (-1));
                    i3++;
                }
            } else if (i2 != 2) {
                if (i2 == 3) {
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        ((f) arrayList.get(i4)).b(i4, z3, i4 == size2 + (-1));
                        i4++;
                    }
                }
            } else if (this.f3999Z0 != null && this.f3998Y0 != null && this.f3997X0 != null) {
                for (int i5 = 0; i5 < this.b1; i5++) {
                    this.f4000a1[i5].D();
                }
                int[] iArr = this.f3999Z0;
                int i6 = iArr[0];
                int i7 = iArr[1];
                float f3 = this.f3984J0;
                C0492d c0492d3 = null;
                int i8 = 0;
                while (i8 < i6) {
                    if (z3) {
                        i = (i6 - i8) - 1;
                        f2 = 1.0f - this.f3984J0;
                    } else {
                        f2 = f3;
                        i = i8;
                    }
                    C0492d c0492d4 = this.f3998Y0[i];
                    if (c0492d4 != null && c0492d4.f3915g0 != 8) {
                        C0491c c0491c = c0492d4.f3886I;
                        if (i8 == 0) {
                            c0492d4.f(c0491c, this.f3886I, this.f4004w0);
                            c0492d4.f3917i0 = this.f3979D0;
                            c0492d4.f3909d0 = f2;
                        }
                        if (i8 == i6 - 1) {
                            c0492d4.f(c0492d4.f3888K, this.f3888K, this.f4005x0);
                        }
                        if (i8 > 0 && c0492d3 != null) {
                            int i9 = this.f3989P0;
                            C0491c c0491c2 = c0492d3.f3888K;
                            c0492d4.f(c0491c, c0491c2, i9);
                            c0492d3.f(c0491c2, c0491c, 0);
                        }
                        c0492d3 = c0492d4;
                    }
                    i8++;
                    f3 = f2;
                }
                for (int i10 = 0; i10 < i7; i10++) {
                    C0492d c0492d5 = this.f3997X0[i10];
                    if (c0492d5 != null && c0492d5.f3915g0 != 8) {
                        C0491c c0491c3 = c0492d5.f3887J;
                        if (i10 == 0) {
                            c0492d5.f(c0491c3, this.f3887J, this.f4001s0);
                            c0492d5.f3919j0 = this.f3980E0;
                            c0492d5.f3911e0 = this.f3985K0;
                        }
                        if (i10 == i7 - 1) {
                            c0492d5.f(c0492d5.f3889L, this.f3889L, this.f4002t0);
                        }
                        if (i10 > 0 && c0492d3 != null) {
                            int i11 = this.f3990Q0;
                            C0491c c0491c4 = c0492d3.f3889L;
                            c0492d5.f(c0491c3, c0491c4, i11);
                            c0492d3.f(c0491c4, c0491c3, 0);
                        }
                        c0492d3 = c0492d5;
                    }
                }
                for (int i12 = 0; i12 < i6; i12++) {
                    for (int i13 = 0; i13 < i7; i13++) {
                        int i14 = (i13 * i6) + i12;
                        if (this.f3995V0 == 1) {
                            i14 = (i12 * i7) + i13;
                        }
                        C0492d[] c0492dArr = this.f4000a1;
                        if (i14 < c0492dArr.length && (c0492d = c0492dArr[i14]) != null && c0492d.f3915g0 != 8) {
                            C0492d c0492d6 = this.f3998Y0[i12];
                            C0492d c0492d7 = this.f3997X0[i13];
                            if (c0492d != c0492d6) {
                                c0492d.f(c0492d.f3886I, c0492d6.f3886I, 0);
                                c0492d.f(c0492d.f3888K, c0492d6.f3888K, 0);
                            }
                            if (c0492d != c0492d7) {
                                c0492d.f(c0492d.f3887J, c0492d7.f3887J, 0);
                                c0492d.f(c0492d.f3889L, c0492d7.f3889L, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((f) arrayList.get(0)).b(0, z3, true);
        }
        this.f4006y0 = false;
    }
}
