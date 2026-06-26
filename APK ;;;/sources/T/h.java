package t;

import java.util.ArrayList;
import r.AbstractC0485e;
import r.C0482b;
import r.C0483c;
import r.C0486f;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends C0492d {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public float f4008q0 = -1.0f;
    public int r0 = -1;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f4009s0 = -1;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public C0491c f4010t0 = this.f3887J;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f4011u0 = 0;
    public boolean v0;

    public h() {
        this.f3895R.clear();
        this.f3895R.add(this.f4010t0);
        int length = this.f3894Q.length;
        for (int i = 0; i < length; i++) {
            this.f3894Q[i] = this.f4010t0;
        }
    }

    @Override // t.C0492d
    public final boolean A() {
        return this.v0;
    }

    @Override // t.C0492d
    public final boolean B() {
        return this.v0;
    }

    @Override // t.C0492d
    public final void Q(C0483c c0483c, boolean z2) {
        if (this.f3897T == null) {
            return;
        }
        C0491c c0491c = this.f4010t0;
        c0483c.getClass();
        int iN = C0483c.n(c0491c);
        if (this.f4011u0 == 1) {
            this.f3902Y = iN;
            this.f3903Z = 0;
            L(this.f3897T.k());
            O(0);
            return;
        }
        this.f3902Y = 0;
        this.f3903Z = iN;
        O(this.f3897T.q());
        L(0);
    }

    public final void R(int i) {
        this.f4010t0.l(i);
        this.v0 = true;
    }

    public final void S(int i) {
        if (this.f4011u0 == i) {
            return;
        }
        this.f4011u0 = i;
        ArrayList arrayList = this.f3895R;
        arrayList.clear();
        if (this.f4011u0 == 1) {
            this.f4010t0 = this.f3886I;
        } else {
            this.f4010t0 = this.f3887J;
        }
        arrayList.add(this.f4010t0);
        C0491c[] c0491cArr = this.f3894Q;
        int length = c0491cArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            c0491cArr[i2] = this.f4010t0;
        }
    }

    @Override // t.C0492d
    public final void b(C0483c c0483c, boolean z2) {
        C0493e c0493e = (C0493e) this.f3897T;
        if (c0493e == null) {
            return;
        }
        Object objI = c0493e.i(2);
        Object objI2 = c0493e.i(4);
        C0492d c0492d = this.f3897T;
        boolean z3 = c0492d != null && c0492d.f3931p0[0] == 2;
        if (this.f4011u0 == 0) {
            objI = c0493e.i(3);
            objI2 = c0493e.i(5);
            C0492d c0492d2 = this.f3897T;
            z3 = c0492d2 != null && c0492d2.f3931p0[1] == 2;
        }
        if (this.v0) {
            C0491c c0491c = this.f4010t0;
            if (c0491c.f3875c) {
                C0486f c0486fK = c0483c.k(c0491c);
                c0483c.d(c0486fK, this.f4010t0.d());
                if (this.r0 != -1) {
                    if (z3) {
                        c0483c.f(c0483c.k(objI2), c0486fK, 0, 5);
                    }
                } else if (this.f4009s0 != -1 && z3) {
                    C0486f c0486fK2 = c0483c.k(objI2);
                    c0483c.f(c0486fK, c0483c.k(objI), 0, 5);
                    c0483c.f(c0486fK2, c0486fK, 0, 5);
                }
                this.v0 = false;
                return;
            }
        }
        if (this.r0 != -1) {
            C0486f c0486fK3 = c0483c.k(this.f4010t0);
            c0483c.e(c0486fK3, c0483c.k(objI), this.r0, 8);
            if (z3) {
                c0483c.f(c0483c.k(objI2), c0486fK3, 0, 5);
                return;
            }
            return;
        }
        if (this.f4009s0 != -1) {
            C0486f c0486fK4 = c0483c.k(this.f4010t0);
            C0486f c0486fK5 = c0483c.k(objI2);
            c0483c.e(c0486fK4, c0486fK5, -this.f4009s0, 8);
            if (z3) {
                c0483c.f(c0486fK4, c0483c.k(objI), 0, 5);
                c0483c.f(c0486fK5, c0486fK4, 0, 5);
                return;
            }
            return;
        }
        if (this.f4008q0 != -1.0f) {
            C0486f c0486fK6 = c0483c.k(this.f4010t0);
            C0486f c0486fK7 = c0483c.k(objI2);
            float f2 = this.f4008q0;
            C0482b c0482bL = c0483c.l();
            c0482bL.d.g(c0486fK6, -1.0f);
            c0482bL.d.g(c0486fK7, f2);
            c0483c.c(c0482bL);
        }
    }

    @Override // t.C0492d
    public final boolean c() {
        return true;
    }

    @Override // t.C0492d
    public final C0491c i(int i) {
        int iA = AbstractC0485e.a(i);
        if (iA != 1) {
            if (iA != 2) {
                if (iA != 3) {
                    if (iA != 4) {
                        return null;
                    }
                }
            }
            if (this.f4011u0 == 0) {
                return this.f4010t0;
            }
            return null;
        }
        if (this.f4011u0 == 1) {
            return this.f4010t0;
        }
        return null;
    }
}
