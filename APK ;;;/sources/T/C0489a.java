package t;

import r.C0482b;
import r.C0483c;
import r.C0486f;

/* JADX INFO: renamed from: t.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0489a extends i {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f3856s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f3857t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f3858u0;
    public boolean v0;

    @Override // t.C0492d
    public final boolean A() {
        return this.v0;
    }

    @Override // t.C0492d
    public final boolean B() {
        return this.v0;
    }

    public final boolean T() {
        int i;
        int i2;
        int i3;
        boolean z2 = true;
        int i4 = 0;
        while (true) {
            i = this.r0;
            if (i4 >= i) {
                break;
            }
            C0492d c0492d = this.f4012q0[i4];
            if ((this.f3857t0 || c0492d.c()) && ((((i2 = this.f3856s0) == 0 || i2 == 1) && !c0492d.A()) || (((i3 = this.f3856s0) == 2 || i3 == 3) && !c0492d.B()))) {
                z2 = false;
            }
            i4++;
        }
        if (!z2 || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z3 = false;
        for (int i5 = 0; i5 < this.r0; i5++) {
            C0492d c0492d2 = this.f4012q0[i5];
            if (this.f3857t0 || c0492d2.c()) {
                if (!z3) {
                    int i6 = this.f3856s0;
                    if (i6 == 0) {
                        iMax = c0492d2.i(2).d();
                    } else if (i6 == 1) {
                        iMax = c0492d2.i(4).d();
                    } else if (i6 == 2) {
                        iMax = c0492d2.i(3).d();
                    } else if (i6 == 3) {
                        iMax = c0492d2.i(5).d();
                    }
                    z3 = true;
                }
                int i7 = this.f3856s0;
                if (i7 == 0) {
                    iMax = Math.min(iMax, c0492d2.i(2).d());
                } else if (i7 == 1) {
                    iMax = Math.max(iMax, c0492d2.i(4).d());
                } else if (i7 == 2) {
                    iMax = Math.min(iMax, c0492d2.i(3).d());
                } else if (i7 == 3) {
                    iMax = Math.max(iMax, c0492d2.i(5).d());
                }
            }
        }
        int i8 = iMax + this.f3858u0;
        int i9 = this.f3856s0;
        if (i9 == 0 || i9 == 1) {
            J(i8, i8);
        } else {
            K(i8, i8);
        }
        this.v0 = true;
        return true;
    }

    public final int U() {
        int i = this.f3856s0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    @Override // t.C0492d
    public final void b(C0483c c0483c, boolean z2) {
        boolean z3;
        int i;
        int i2;
        C0491c[] c0491cArr = this.f3894Q;
        C0491c c0491c = this.f3886I;
        c0491cArr[0] = c0491c;
        C0491c c0491c2 = this.f3887J;
        int i3 = 2;
        c0491cArr[2] = c0491c2;
        C0491c c0491c3 = this.f3888K;
        c0491cArr[1] = c0491c3;
        C0491c c0491c4 = this.f3889L;
        c0491cArr[3] = c0491c4;
        for (C0491c c0491c5 : c0491cArr) {
            c0491c5.i = c0483c.k(c0491c5);
        }
        int i4 = this.f3856s0;
        if (i4 < 0 || i4 >= 4) {
            return;
        }
        C0491c c0491c6 = c0491cArr[i4];
        if (!this.v0) {
            T();
        }
        if (this.v0) {
            this.v0 = false;
            int i5 = this.f3856s0;
            if (i5 == 0 || i5 == 1) {
                c0483c.d(c0491c.i, this.f3902Y);
                c0483c.d(c0491c3.i, this.f3902Y);
                return;
            } else {
                if (i5 == 2 || i5 == 3) {
                    c0483c.d(c0491c2.i, this.f3903Z);
                    c0483c.d(c0491c4.i, this.f3903Z);
                    return;
                }
                return;
            }
        }
        for (int i6 = 0; i6 < this.r0; i6++) {
            C0492d c0492d = this.f4012q0[i6];
            if ((this.f3857t0 || c0492d.c()) && ((((i2 = this.f3856s0) == 0 || i2 == 1) && c0492d.f3931p0[0] == 3 && c0492d.f3886I.f3877f != null && c0492d.f3888K.f3877f != null) || ((i2 == 2 || i2 == 3) && c0492d.f3931p0[1] == 3 && c0492d.f3887J.f3877f != null && c0492d.f3889L.f3877f != null))) {
                z3 = true;
                break;
            }
        }
        z3 = false;
        boolean z4 = c0491c.g() || c0491c3.g();
        boolean z5 = c0491c2.g() || c0491c4.g();
        int i7 = (z3 || !(((i = this.f3856s0) == 0 && z4) || ((i == 2 && z5) || ((i == 1 && z4) || (i == 3 && z5))))) ? 4 : 5;
        int i8 = 0;
        while (i8 < this.r0) {
            C0492d c0492d2 = this.f4012q0[i8];
            if (this.f3857t0 || c0492d2.c()) {
                C0486f c0486fK = c0483c.k(c0492d2.f3894Q[this.f3856s0]);
                int i9 = this.f3856s0;
                C0491c c0491c7 = c0492d2.f3894Q[i9];
                c0491c7.i = c0486fK;
                C0491c c0491c8 = c0491c7.f3877f;
                int i10 = (c0491c8 == null || c0491c8.d != this) ? 0 : c0491c7.f3878g;
                if (i9 == 0 || i9 == i3) {
                    C0486f c0486f = c0491c6.i;
                    int i11 = this.f3858u0 - i10;
                    C0482b c0482bL = c0483c.l();
                    C0486f c0486fM = c0483c.m();
                    c0486fM.d = 0;
                    c0482bL.c(c0486f, c0486fK, c0486fM, i11);
                    c0483c.c(c0482bL);
                } else {
                    C0486f c0486f2 = c0491c6.i;
                    int i12 = this.f3858u0 + i10;
                    C0482b c0482bL2 = c0483c.l();
                    C0486f c0486fM2 = c0483c.m();
                    c0486fM2.d = 0;
                    c0482bL2.b(c0486f2, c0486fK, c0486fM2, i12);
                    c0483c.c(c0482bL2);
                }
                c0483c.e(c0491c6.i, c0486fK, this.f3858u0 + i10, i7);
            }
            i8++;
            i3 = 2;
        }
        int i13 = this.f3856s0;
        if (i13 == 0) {
            c0483c.e(c0491c3.i, c0491c.i, 0, 8);
            c0483c.e(c0491c.i, this.f3897T.f3888K.i, 0, 4);
            c0483c.e(c0491c.i, this.f3897T.f3886I.i, 0, 0);
            return;
        }
        if (i13 == 1) {
            c0483c.e(c0491c.i, c0491c3.i, 0, 8);
            c0483c.e(c0491c.i, this.f3897T.f3886I.i, 0, 4);
            c0483c.e(c0491c.i, this.f3897T.f3888K.i, 0, 0);
        } else if (i13 == 2) {
            c0483c.e(c0491c4.i, c0491c2.i, 0, 8);
            c0483c.e(c0491c2.i, this.f3897T.f3889L.i, 0, 4);
            c0483c.e(c0491c2.i, this.f3897T.f3887J.i, 0, 0);
        } else if (i13 == 3) {
            c0483c.e(c0491c2.i, c0491c4.i, 0, 8);
            c0483c.e(c0491c2.i, this.f3897T.f3887J.i, 0, 4);
            c0483c.e(c0491c2.i, this.f3897T.f3889L.i, 0, 0);
        }
    }

    @Override // t.C0492d
    public final boolean c() {
        return true;
    }

    @Override // t.C0492d
    public final String toString() {
        String strC = "[Barrier] " + this.f3916h0 + " {";
        for (int i = 0; i < this.r0; i++) {
            C0492d c0492d = this.f4012q0[i];
            if (i > 0) {
                strC = D.f.c(strC, ", ");
            }
            strC = strC + c0492d.f3916h0;
        }
        return D.f.c(strC, "}");
    }
}
