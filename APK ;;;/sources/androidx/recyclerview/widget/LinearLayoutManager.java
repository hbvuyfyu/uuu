package androidx.recyclerview.widget;

import U.f;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.support.v4.app.FragmentTransaction;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import l.AbstractC0437z;
import n0.C0456m;
import n0.C0461s;
import n0.C0462t;
import n0.C0463u;
import n0.C0464v;
import n0.G;
import n0.H;
import n0.I;
import n0.N;
import n0.S;
import n0.T;
import n0.r;

/* JADX INFO: loaded from: classes2.dex */
public class LinearLayoutManager extends H implements S {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final r f1812A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final C0461s f1813B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f1814C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final int[] f1815D;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1816p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C0462t f1817q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public f f1818r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1819s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f1820t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1821u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1822v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f1823w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1824x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1825y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public C0463u f1826z;

    public LinearLayoutManager(int i) {
        this.f1816p = 1;
        this.f1820t = false;
        this.f1821u = false;
        this.f1822v = false;
        this.f1823w = true;
        this.f1824x = -1;
        this.f1825y = Integer.MIN_VALUE;
        this.f1826z = null;
        this.f1812A = new r();
        this.f1813B = new C0461s();
        this.f1814C = 2;
        this.f1815D = new int[2];
        Z0(i);
        c(null);
        if (this.f1820t) {
            this.f1820t = false;
            l0();
        }
    }

    public void A0(T t2, int[] iArr) {
        int i;
        int iL = t2.f3469a != -1 ? this.f1818r.l() : 0;
        if (this.f1817q.f3638f == -1) {
            i = 0;
        } else {
            i = iL;
            iL = 0;
        }
        iArr[0] = iL;
        iArr[1] = i;
    }

    public void B0(T t2, C0462t c0462t, C0456m c0456m) {
        int i = c0462t.d;
        if (i < 0 || i >= t2.b()) {
            return;
        }
        c0456m.a(i, Math.max(0, c0462t.f3639g));
    }

    public final int C0(T t2) {
        if (v() == 0) {
            return 0;
        }
        G0();
        f fVar = this.f1818r;
        boolean z2 = !this.f1823w;
        return AbstractC0437z.d(t2, fVar, J0(z2), I0(z2), this, this.f1823w);
    }

    public final int D0(T t2) {
        if (v() == 0) {
            return 0;
        }
        G0();
        f fVar = this.f1818r;
        boolean z2 = !this.f1823w;
        return AbstractC0437z.e(t2, fVar, J0(z2), I0(z2), this, this.f1823w, this.f1821u);
    }

    public final int E0(T t2) {
        if (v() == 0) {
            return 0;
        }
        G0();
        f fVar = this.f1818r;
        boolean z2 = !this.f1823w;
        return AbstractC0437z.f(t2, fVar, J0(z2), I0(z2), this, this.f1823w);
    }

    public final int F0(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.f1816p == 1) ? 1 : Integer.MIN_VALUE : this.f1816p == 0 ? 1 : Integer.MIN_VALUE : this.f1816p == 1 ? -1 : Integer.MIN_VALUE : this.f1816p == 0 ? -1 : Integer.MIN_VALUE : (this.f1816p != 1 && S0()) ? -1 : 1 : (this.f1816p != 1 && S0()) ? 1 : -1;
    }

    public final void G0() {
        if (this.f1817q == null) {
            C0462t c0462t = new C0462t();
            c0462t.f3634a = true;
            c0462t.h = 0;
            c0462t.i = 0;
            c0462t.f3641k = null;
            this.f1817q = c0462t;
        }
    }

    public final int H0(N n2, C0462t c0462t, T t2, boolean z2) {
        int i;
        int i2 = c0462t.f3636c;
        int i3 = c0462t.f3639g;
        if (i3 != Integer.MIN_VALUE) {
            if (i2 < 0) {
                c0462t.f3639g = i3 + i2;
            }
            V0(n2, c0462t);
        }
        int i4 = c0462t.f3636c + c0462t.h;
        while (true) {
            if ((!c0462t.f3642l && i4 <= 0) || (i = c0462t.d) < 0 || i >= t2.b()) {
                break;
            }
            C0461s c0461s = this.f1813B;
            c0461s.f3631a = 0;
            c0461s.f3632b = false;
            c0461s.f3633c = false;
            c0461s.d = false;
            T0(n2, t2, c0462t, c0461s);
            if (!c0461s.f3632b) {
                int i5 = c0462t.f3635b;
                int i6 = c0461s.f3631a;
                c0462t.f3635b = (c0462t.f3638f * i6) + i5;
                if (!c0461s.f3633c || c0462t.f3641k != null || !t2.f3474g) {
                    c0462t.f3636c -= i6;
                    i4 -= i6;
                }
                int i7 = c0462t.f3639g;
                if (i7 != Integer.MIN_VALUE) {
                    int i8 = i7 + i6;
                    c0462t.f3639g = i8;
                    int i9 = c0462t.f3636c;
                    if (i9 < 0) {
                        c0462t.f3639g = i8 + i9;
                    }
                    V0(n2, c0462t);
                }
                if (z2 && c0461s.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i2 - c0462t.f3636c;
    }

    public final View I0(boolean z2) {
        return this.f1821u ? M0(0, v(), z2) : M0(v() - 1, -1, z2);
    }

    public final View J0(boolean z2) {
        return this.f1821u ? M0(v() - 1, -1, z2) : M0(0, v(), z2);
    }

    public final int K0() {
        View viewM0 = M0(v() - 1, -1, false);
        if (viewM0 == null) {
            return -1;
        }
        return H.H(viewM0);
    }

    @Override // n0.H
    public final boolean L() {
        return true;
    }

    public final View L0(int i, int i2) {
        int i3;
        int i4;
        G0();
        if (i2 <= i && i2 >= i) {
            return u(i);
        }
        if (this.f1818r.e(u(i)) < this.f1818r.k()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = FragmentTransaction.TRANSIT_FRAGMENT_OPEN;
        }
        return this.f1816p == 0 ? this.f3438c.t(i, i2, i3, i4) : this.d.t(i, i2, i3, i4);
    }

    public final View M0(int i, int i2, boolean z2) {
        G0();
        int i3 = z2 ? 24579 : 320;
        return this.f1816p == 0 ? this.f3438c.t(i, i2, i3, 320) : this.d.t(i, i2, i3, 320);
    }

    public View N0(N n2, T t2, int i, int i2, int i3) {
        G0();
        int iK = this.f1818r.k();
        int iG = this.f1818r.g();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View viewU = u(i);
            int iH = H.H(viewU);
            if (iH >= 0 && iH < i3) {
                if (((I) viewU.getLayoutParams()).f3448a.h()) {
                    if (view2 == null) {
                        view2 = viewU;
                    }
                } else {
                    if (this.f1818r.e(viewU) < iG && this.f1818r.b(viewU) >= iK) {
                        return viewU;
                    }
                    if (view == null) {
                        view = viewU;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    public final int O0(int i, N n2, T t2, boolean z2) {
        int iG;
        int iG2 = this.f1818r.g() - i;
        if (iG2 <= 0) {
            return 0;
        }
        int i2 = -Y0(-iG2, n2, t2);
        int i3 = i + i2;
        if (!z2 || (iG = this.f1818r.g() - i3) <= 0) {
            return i2;
        }
        this.f1818r.o(iG);
        return iG + i2;
    }

    public final int P0(int i, N n2, T t2, boolean z2) {
        int iK;
        int iK2 = i - this.f1818r.k();
        if (iK2 <= 0) {
            return 0;
        }
        int i2 = -Y0(iK2, n2, t2);
        int i3 = i + i2;
        if (!z2 || (iK = i3 - this.f1818r.k()) <= 0) {
            return i2;
        }
        this.f1818r.o(-iK);
        return i2 - iK;
    }

    public final View Q0() {
        return u(this.f1821u ? 0 : v() - 1);
    }

    @Override // n0.H
    public final void R(RecyclerView recyclerView) {
    }

    public final View R0() {
        return u(this.f1821u ? v() - 1 : 0);
    }

    @Override // n0.H
    public View S(View view, int i, N n2, T t2) {
        int iF0;
        X0();
        if (v() != 0 && (iF0 = F0(i)) != Integer.MIN_VALUE) {
            G0();
            b1(iF0, (int) (this.f1818r.l() * 0.33333334f), false, t2);
            C0462t c0462t = this.f1817q;
            c0462t.f3639g = Integer.MIN_VALUE;
            c0462t.f3634a = false;
            H0(n2, c0462t, t2, true);
            View viewL0 = iF0 == -1 ? this.f1821u ? L0(v() - 1, -1) : L0(0, v()) : this.f1821u ? L0(0, v()) : L0(v() - 1, -1);
            View viewR0 = iF0 == -1 ? R0() : Q0();
            if (!viewR0.hasFocusable()) {
                return viewL0;
            }
            if (viewL0 != null) {
                return viewR0;
            }
        }
        return null;
    }

    public final boolean S0() {
        return C() == 1;
    }

    @Override // n0.H
    public final void T(AccessibilityEvent accessibilityEvent) {
        super.T(accessibilityEvent);
        if (v() > 0) {
            View viewM0 = M0(0, v(), false);
            accessibilityEvent.setFromIndex(viewM0 == null ? -1 : H.H(viewM0));
            accessibilityEvent.setToIndex(K0());
        }
    }

    public void T0(N n2, T t2, C0462t c0462t, C0461s c0461s) {
        int iG;
        int i;
        int iD;
        int i2;
        int iD2;
        View viewB = c0462t.b(n2);
        if (viewB == null) {
            c0461s.f3632b = true;
            return;
        }
        I i3 = (I) viewB.getLayoutParams();
        if (c0462t.f3641k == null) {
            if (this.f1821u == (c0462t.f3638f == -1)) {
                b(viewB, -1, false);
            } else {
                b(viewB, 0, false);
            }
        } else {
            if (this.f1821u == (c0462t.f3638f == -1)) {
                b(viewB, -1, true);
            } else {
                b(viewB, 0, true);
            }
        }
        I i4 = (I) viewB.getLayoutParams();
        Rect rectJ = this.f3437b.J(viewB);
        int i5 = rectJ.left + rectJ.right;
        int i6 = rectJ.top + rectJ.bottom;
        int iW = H.w(d(), this.f3446n, this.f3444l, F() + E() + ((ViewGroup.MarginLayoutParams) i4).leftMargin + ((ViewGroup.MarginLayoutParams) i4).rightMargin + i5, ((ViewGroup.MarginLayoutParams) i4).width);
        int iW2 = H.w(e(), this.f3447o, this.f3445m, D() + G() + ((ViewGroup.MarginLayoutParams) i4).topMargin + ((ViewGroup.MarginLayoutParams) i4).bottomMargin + i6, ((ViewGroup.MarginLayoutParams) i4).height);
        if (u0(viewB, iW, iW2, i4)) {
            viewB.measure(iW, iW2);
        }
        c0461s.f3631a = this.f1818r.c(viewB);
        if (this.f1816p == 1) {
            if (S0()) {
                iD = this.f3446n - F();
                iD2 = iD - this.f1818r.d(viewB);
            } else {
                int iE = E();
                iD = this.f1818r.d(viewB) + iE;
                iD2 = iE;
            }
            if (c0462t.f3638f == -1) {
                i2 = c0462t.f3635b;
                iG = i2 - c0461s.f3631a;
            } else {
                iG = c0462t.f3635b;
                i2 = c0461s.f3631a + iG;
            }
        } else {
            iG = G();
            int iD3 = this.f1818r.d(viewB) + iG;
            if (c0462t.f3638f == -1) {
                iD = c0462t.f3635b;
                i = iD - c0461s.f3631a;
            } else {
                i = c0462t.f3635b;
                iD = c0461s.f3631a + i;
            }
            int i7 = i;
            i2 = iD3;
            iD2 = i7;
        }
        H.N(viewB, iD2, iG, iD, i2);
        if (i3.f3448a.h() || i3.f3448a.k()) {
            c0461s.f3633c = true;
        }
        c0461s.d = viewB.hasFocusable();
    }

    public void U0(N n2, T t2, r rVar, int i) {
    }

    public final void V0(N n2, C0462t c0462t) {
        if (!c0462t.f3634a || c0462t.f3642l) {
            return;
        }
        int i = c0462t.f3639g;
        int i2 = c0462t.i;
        if (c0462t.f3638f == -1) {
            int iV = v();
            if (i < 0) {
                return;
            }
            int iF = (this.f1818r.f() - i) + i2;
            if (this.f1821u) {
                for (int i3 = 0; i3 < iV; i3++) {
                    View viewU = u(i3);
                    if (this.f1818r.e(viewU) < iF || this.f1818r.n(viewU) < iF) {
                        W0(n2, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = iV - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View viewU2 = u(i5);
                if (this.f1818r.e(viewU2) < iF || this.f1818r.n(viewU2) < iF) {
                    W0(n2, i4, i5);
                    return;
                }
            }
            return;
        }
        if (i < 0) {
            return;
        }
        int i6 = i - i2;
        int iV2 = v();
        if (!this.f1821u) {
            for (int i7 = 0; i7 < iV2; i7++) {
                View viewU3 = u(i7);
                if (this.f1818r.b(viewU3) > i6 || this.f1818r.m(viewU3) > i6) {
                    W0(n2, 0, i7);
                    return;
                }
            }
            return;
        }
        int i8 = iV2 - 1;
        for (int i9 = i8; i9 >= 0; i9--) {
            View viewU4 = u(i9);
            if (this.f1818r.b(viewU4) > i6 || this.f1818r.m(viewU4) > i6) {
                W0(n2, i8, i9);
                return;
            }
        }
    }

    public final void W0(N n2, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                View viewU = u(i);
                j0(i);
                n2.f(viewU);
                i--;
            }
            return;
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            View viewU2 = u(i3);
            j0(i3);
            n2.f(viewU2);
        }
    }

    public final void X0() {
        if (this.f1816p == 1 || !S0()) {
            this.f1821u = this.f1820t;
        } else {
            this.f1821u = !this.f1820t;
        }
    }

    public final int Y0(int i, N n2, T t2) {
        if (v() != 0 && i != 0) {
            G0();
            this.f1817q.f3634a = true;
            int i2 = i > 0 ? 1 : -1;
            int iAbs = Math.abs(i);
            b1(i2, iAbs, true, t2);
            C0462t c0462t = this.f1817q;
            int iH0 = H0(n2, c0462t, t2, false) + c0462t.f3639g;
            if (iH0 >= 0) {
                if (iAbs > iH0) {
                    i = i2 * iH0;
                }
                this.f1818r.o(-i);
                this.f1817q.f3640j = i;
                return i;
            }
        }
        return 0;
    }

    public final void Z0(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException(D.f.b("invalid orientation:", i));
        }
        c(null);
        if (i != this.f1816p || this.f1818r == null) {
            f fVarA = f.a(this, i);
            this.f1818r = fVarA;
            this.f1812A.f3627a = fVarA;
            this.f1816p = i;
            l0();
        }
    }

    @Override // n0.S
    public final PointF a(int i) {
        if (v() == 0) {
            return null;
        }
        int i2 = (i < H.H(u(0))) != this.f1821u ? -1 : 1;
        return this.f1816p == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    public void a1(boolean z2) {
        c(null);
        if (this.f1822v == z2) {
            return;
        }
        this.f1822v = z2;
        l0();
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0196  */
    @Override // n0.H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b0(n0.N r18, n0.T r19) {
        /*
            Method dump skipped, instruction units count: 1173
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.LinearLayoutManager.b0(n0.N, n0.T):void");
    }

    public final void b1(int i, int i2, boolean z2, T t2) {
        int iK;
        this.f1817q.f3642l = this.f1818r.i() == 0 && this.f1818r.f() == 0;
        this.f1817q.f3638f = i;
        int[] iArr = this.f1815D;
        iArr[0] = 0;
        iArr[1] = 0;
        A0(t2, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z3 = i == 1;
        C0462t c0462t = this.f1817q;
        int i3 = z3 ? iMax2 : iMax;
        c0462t.h = i3;
        if (!z3) {
            iMax = iMax2;
        }
        c0462t.i = iMax;
        if (z3) {
            c0462t.h = this.f1818r.h() + i3;
            View viewQ0 = Q0();
            C0462t c0462t2 = this.f1817q;
            c0462t2.f3637e = this.f1821u ? -1 : 1;
            int iH = H.H(viewQ0);
            C0462t c0462t3 = this.f1817q;
            c0462t2.d = iH + c0462t3.f3637e;
            c0462t3.f3635b = this.f1818r.b(viewQ0);
            iK = this.f1818r.b(viewQ0) - this.f1818r.g();
        } else {
            View viewR0 = R0();
            C0462t c0462t4 = this.f1817q;
            c0462t4.h = this.f1818r.k() + c0462t4.h;
            C0462t c0462t5 = this.f1817q;
            c0462t5.f3637e = this.f1821u ? 1 : -1;
            int iH2 = H.H(viewR0);
            C0462t c0462t6 = this.f1817q;
            c0462t5.d = iH2 + c0462t6.f3637e;
            c0462t6.f3635b = this.f1818r.e(viewR0);
            iK = (-this.f1818r.e(viewR0)) + this.f1818r.k();
        }
        C0462t c0462t7 = this.f1817q;
        c0462t7.f3636c = i2;
        if (z2) {
            c0462t7.f3636c = i2 - iK;
        }
        c0462t7.f3639g = iK;
    }

    @Override // n0.H
    public final void c(String str) {
        if (this.f1826z == null) {
            super.c(str);
        }
    }

    @Override // n0.H
    public void c0(T t2) {
        this.f1826z = null;
        this.f1824x = -1;
        this.f1825y = Integer.MIN_VALUE;
        this.f1812A.d();
    }

    public final void c1(int i, int i2) {
        this.f1817q.f3636c = this.f1818r.g() - i2;
        C0462t c0462t = this.f1817q;
        c0462t.f3637e = this.f1821u ? -1 : 1;
        c0462t.d = i;
        c0462t.f3638f = 1;
        c0462t.f3635b = i2;
        c0462t.f3639g = Integer.MIN_VALUE;
    }

    @Override // n0.H
    public final boolean d() {
        return this.f1816p == 0;
    }

    @Override // n0.H
    public final void d0(Parcelable parcelable) {
        if (parcelable instanceof C0463u) {
            this.f1826z = (C0463u) parcelable;
            l0();
        }
    }

    public final void d1(int i, int i2) {
        this.f1817q.f3636c = i2 - this.f1818r.k();
        C0462t c0462t = this.f1817q;
        c0462t.d = i;
        c0462t.f3637e = this.f1821u ? 1 : -1;
        c0462t.f3638f = -1;
        c0462t.f3635b = i2;
        c0462t.f3639g = Integer.MIN_VALUE;
    }

    @Override // n0.H
    public final boolean e() {
        return this.f1816p == 1;
    }

    @Override // n0.H
    public final Parcelable e0() {
        C0463u c0463u = this.f1826z;
        if (c0463u != null) {
            C0463u c0463u2 = new C0463u();
            c0463u2.f3643a = c0463u.f3643a;
            c0463u2.f3644b = c0463u.f3644b;
            c0463u2.f3645c = c0463u.f3645c;
            return c0463u2;
        }
        C0463u c0463u3 = new C0463u();
        if (v() <= 0) {
            c0463u3.f3643a = -1;
            return c0463u3;
        }
        G0();
        boolean z2 = this.f1819s ^ this.f1821u;
        c0463u3.f3645c = z2;
        if (z2) {
            View viewQ0 = Q0();
            c0463u3.f3644b = this.f1818r.g() - this.f1818r.b(viewQ0);
            c0463u3.f3643a = H.H(viewQ0);
            return c0463u3;
        }
        View viewR0 = R0();
        c0463u3.f3643a = H.H(viewR0);
        c0463u3.f3644b = this.f1818r.e(viewR0) - this.f1818r.k();
        return c0463u3;
    }

    @Override // n0.H
    public final void h(int i, int i2, T t2, C0456m c0456m) {
        if (this.f1816p != 0) {
            i = i2;
        }
        if (v() == 0 || i == 0) {
            return;
        }
        G0();
        b1(i > 0 ? 1 : -1, Math.abs(i), true, t2);
        B0(t2, this.f1817q, c0456m);
    }

    @Override // n0.H
    public final void i(int i, C0456m c0456m) {
        boolean z2;
        int i2;
        C0463u c0463u = this.f1826z;
        if (c0463u == null || (i2 = c0463u.f3643a) < 0) {
            X0();
            z2 = this.f1821u;
            i2 = this.f1824x;
            if (i2 == -1) {
                i2 = z2 ? i - 1 : 0;
            }
        } else {
            z2 = c0463u.f3645c;
        }
        int i3 = z2 ? -1 : 1;
        for (int i4 = 0; i4 < this.f1814C && i2 >= 0 && i2 < i; i4++) {
            c0456m.a(i2, 0);
            i2 += i3;
        }
    }

    @Override // n0.H
    public final int j(T t2) {
        return C0(t2);
    }

    @Override // n0.H
    public int k(T t2) {
        return D0(t2);
    }

    @Override // n0.H
    public int l(T t2) {
        return E0(t2);
    }

    @Override // n0.H
    public final int m(T t2) {
        return C0(t2);
    }

    @Override // n0.H
    public int m0(int i, N n2, T t2) {
        if (this.f1816p == 1) {
            return 0;
        }
        return Y0(i, n2, t2);
    }

    @Override // n0.H
    public int n(T t2) {
        return D0(t2);
    }

    @Override // n0.H
    public final void n0(int i) {
        this.f1824x = i;
        this.f1825y = Integer.MIN_VALUE;
        C0463u c0463u = this.f1826z;
        if (c0463u != null) {
            c0463u.f3643a = -1;
        }
        l0();
    }

    @Override // n0.H
    public int o(T t2) {
        return E0(t2);
    }

    @Override // n0.H
    public int o0(int i, N n2, T t2) {
        if (this.f1816p == 0) {
            return 0;
        }
        return Y0(i, n2, t2);
    }

    @Override // n0.H
    public final View q(int i) {
        int iV = v();
        if (iV == 0) {
            return null;
        }
        int iH = i - H.H(u(0));
        if (iH >= 0 && iH < iV) {
            View viewU = u(iH);
            if (H.H(viewU) == i) {
                return viewU;
            }
        }
        return super.q(i);
    }

    @Override // n0.H
    public I r() {
        return new I(-2, -2);
    }

    @Override // n0.H
    public final boolean v0() {
        if (this.f3445m != 1073741824 && this.f3444l != 1073741824) {
            int iV = v();
            for (int i = 0; i < iV; i++) {
                ViewGroup.LayoutParams layoutParams = u(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // n0.H
    public void x0(RecyclerView recyclerView, int i) {
        C0464v c0464v = new C0464v(recyclerView.getContext());
        c0464v.f3646a = i;
        y0(c0464v);
    }

    @Override // n0.H
    public boolean z0() {
        return this.f1826z == null && this.f1819s == this.f1822v;
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f1816p = 1;
        this.f1820t = false;
        this.f1821u = false;
        this.f1822v = false;
        this.f1823w = true;
        this.f1824x = -1;
        this.f1825y = Integer.MIN_VALUE;
        this.f1826z = null;
        this.f1812A = new r();
        this.f1813B = new C0461s();
        this.f1814C = 2;
        this.f1815D = new int[2];
        G gI = H.I(context, attributeSet, i, i2);
        Z0(gI.f3433a);
        boolean z2 = gI.f3435c;
        c(null);
        if (z2 != this.f1820t) {
            this.f1820t = z2;
            l0();
        }
        a1(gI.d);
    }
}
