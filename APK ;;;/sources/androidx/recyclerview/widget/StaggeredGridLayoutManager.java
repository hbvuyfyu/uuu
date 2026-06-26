package androidx.recyclerview.widget;

import C.j;
import D0.i;
import M.k;
import U.f;
import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.support.v7.widget.ActivityChooserView;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;
import l.AbstractC0437z;
import n0.C0456m;
import n0.C0460q;
import n0.C0464v;
import n0.G;
import n0.H;
import n0.I;
import n0.N;
import n0.S;
import n0.T;
import n0.a0;
import n0.b0;
import n0.d0;
import n0.e0;

/* JADX INFO: loaded from: classes2.dex */
public class StaggeredGridLayoutManager extends H implements S {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final j f1892B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f1893C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f1894D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f1895E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public d0 f1896F;
    public final Rect G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final a0 f1897H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final boolean f1898I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int[] f1899J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final i f1900K;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f1901p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final e0[] f1902q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final f f1903r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final f f1904s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f1905t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1906u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C0460q f1907v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1908w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final BitSet f1910y;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1909x = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f1911z = -1;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f1891A = Integer.MIN_VALUE;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f1901p = -1;
        this.f1908w = false;
        j jVar = new j(11, false);
        this.f1892B = jVar;
        this.f1893C = 2;
        this.G = new Rect();
        this.f1897H = new a0(this);
        this.f1898I = true;
        this.f1900K = new i(16, this);
        G gI = H.I(context, attributeSet, i, i2);
        int i3 = gI.f3433a;
        if (i3 != 0 && i3 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        c(null);
        if (i3 != this.f1905t) {
            this.f1905t = i3;
            f fVar = this.f1903r;
            this.f1903r = this.f1904s;
            this.f1904s = fVar;
            l0();
        }
        int i4 = gI.f3434b;
        c(null);
        if (i4 != this.f1901p) {
            int[] iArr = (int[]) jVar.f241b;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            jVar.f242c = null;
            l0();
            this.f1901p = i4;
            this.f1910y = new BitSet(this.f1901p);
            this.f1902q = new e0[this.f1901p];
            for (int i5 = 0; i5 < this.f1901p; i5++) {
                this.f1902q[i5] = new e0(this, i5);
            }
            l0();
        }
        boolean z2 = gI.f3435c;
        c(null);
        d0 d0Var = this.f1896F;
        if (d0Var != null && d0Var.h != z2) {
            d0Var.h = z2;
        }
        this.f1908w = z2;
        l0();
        C0460q c0460q = new C0460q();
        c0460q.f3621a = true;
        c0460q.f3625f = 0;
        c0460q.f3626g = 0;
        this.f1907v = c0460q;
        this.f1903r = f.a(this, this.f1905t);
        this.f1904s = f.a(this, 1 - this.f1905t);
    }

    public static int c1(int i, int i2, int i3) {
        int mode;
        return (!(i2 == 0 && i3 == 0) && ((mode = View.MeasureSpec.getMode(i)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    public final boolean A0() {
        int iJ0;
        if (v() != 0 && this.f1893C != 0 && this.f3441g) {
            if (this.f1909x) {
                iJ0 = K0();
                J0();
            } else {
                iJ0 = J0();
                K0();
            }
            j jVar = this.f1892B;
            if (iJ0 == 0 && O0() != null) {
                int[] iArr = (int[]) jVar.f241b;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                jVar.f242c = null;
                this.f3440f = true;
                l0();
                return true;
            }
        }
        return false;
    }

    public final int B0(T t2) {
        if (v() == 0) {
            return 0;
        }
        f fVar = this.f1903r;
        boolean z2 = !this.f1898I;
        return AbstractC0437z.d(t2, fVar, G0(z2), F0(z2), this, this.f1898I);
    }

    public final int C0(T t2) {
        if (v() == 0) {
            return 0;
        }
        f fVar = this.f1903r;
        boolean z2 = !this.f1898I;
        return AbstractC0437z.e(t2, fVar, G0(z2), F0(z2), this, this.f1898I, this.f1909x);
    }

    public final int D0(T t2) {
        if (v() == 0) {
            return 0;
        }
        f fVar = this.f1903r;
        boolean z2 = !this.f1898I;
        return AbstractC0437z.f(t2, fVar, G0(z2), F0(z2), this, this.f1898I);
    }

    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    public final int E0(N n2, C0460q c0460q, T t2) {
        e0 e0Var;
        ?? r6;
        int i;
        int i2;
        int iC;
        int iK;
        int iC2;
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        int i7 = 1;
        this.f1910y.set(0, this.f1901p, true);
        C0460q c0460q2 = this.f1907v;
        int i8 = c0460q2.i ? c0460q.f3624e == 1 ? ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED : Integer.MIN_VALUE : c0460q.f3624e == 1 ? c0460q.f3626g + c0460q.f3622b : c0460q.f3625f - c0460q.f3622b;
        int i9 = c0460q.f3624e;
        for (int i10 = 0; i10 < this.f1901p; i10++) {
            if (!((ArrayList) this.f1902q[i10].f3544f).isEmpty()) {
                b1(this.f1902q[i10], i9, i8);
            }
        }
        int iG = this.f1909x ? this.f1903r.g() : this.f1903r.k();
        boolean z2 = false;
        while (true) {
            int i11 = c0460q.f3623c;
            if (((i11 < 0 || i11 >= t2.b()) ? i6 : i7) == 0 || (!c0460q2.i && this.f1910y.isEmpty())) {
                break;
            }
            View view = n2.i(c0460q.f3623c, Long.MAX_VALUE).f3487a;
            c0460q.f3623c += c0460q.d;
            b0 b0Var = (b0) view.getLayoutParams();
            int iB = b0Var.f3448a.b();
            j jVar = this.f1892B;
            int[] iArr = (int[]) jVar.f241b;
            int i12 = (iArr == null || iB >= iArr.length) ? -1 : iArr[iB];
            if (i12 == -1) {
                if (S0(c0460q.f3624e)) {
                    i5 = this.f1901p - i7;
                    i4 = -1;
                    i3 = -1;
                } else {
                    i3 = i7;
                    i4 = this.f1901p;
                    i5 = i6;
                }
                e0 e0Var2 = null;
                if (c0460q.f3624e == i7) {
                    int iK2 = this.f1903r.k();
                    int i13 = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
                    while (i5 != i4) {
                        e0 e0Var3 = this.f1902q[i5];
                        int iG2 = e0Var3.g(iK2);
                        if (iG2 < i13) {
                            i13 = iG2;
                            e0Var2 = e0Var3;
                        }
                        i5 += i3;
                    }
                } else {
                    int iG3 = this.f1903r.g();
                    int i14 = Integer.MIN_VALUE;
                    while (i5 != i4) {
                        e0 e0Var4 = this.f1902q[i5];
                        int i15 = e0Var4.i(iG3);
                        if (i15 > i14) {
                            e0Var2 = e0Var4;
                            i14 = i15;
                        }
                        i5 += i3;
                    }
                }
                e0Var = e0Var2;
                jVar.r(iB);
                ((int[]) jVar.f241b)[iB] = e0Var.f3543e;
            } else {
                e0Var = this.f1902q[i12];
            }
            b0Var.f3517e = e0Var;
            if (c0460q.f3624e == 1) {
                r6 = 0;
                b(view, -1, false);
            } else {
                r6 = 0;
                b(view, 0, false);
            }
            if (this.f1905t == 1) {
                i = 1;
                Q0(view, H.w(r6, this.f1906u, this.f3444l, r6, ((ViewGroup.MarginLayoutParams) b0Var).width), H.w(true, this.f3447o, this.f3445m, D() + G(), ((ViewGroup.MarginLayoutParams) b0Var).height));
            } else {
                i = 1;
                Q0(view, H.w(true, this.f3446n, this.f3444l, F() + E(), ((ViewGroup.MarginLayoutParams) b0Var).width), H.w(false, this.f1906u, this.f3445m, 0, ((ViewGroup.MarginLayoutParams) b0Var).height));
            }
            if (c0460q.f3624e == i) {
                iC = e0Var.g(iG);
                i2 = this.f1903r.c(view) + iC;
            } else {
                i2 = e0Var.i(iG);
                iC = i2 - this.f1903r.c(view);
            }
            if (c0460q.f3624e == 1) {
                e0 e0Var5 = b0Var.f3517e;
                e0Var5.getClass();
                b0 b0Var2 = (b0) view.getLayoutParams();
                b0Var2.f3517e = e0Var5;
                ArrayList arrayList = (ArrayList) e0Var5.f3544f;
                arrayList.add(view);
                e0Var5.f3542c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    e0Var5.f3541b = Integer.MIN_VALUE;
                }
                if (b0Var2.f3448a.h() || b0Var2.f3448a.k()) {
                    e0Var5.d = ((StaggeredGridLayoutManager) e0Var5.f3545g).f1903r.c(view) + e0Var5.d;
                }
            } else {
                e0 e0Var6 = b0Var.f3517e;
                e0Var6.getClass();
                b0 b0Var3 = (b0) view.getLayoutParams();
                b0Var3.f3517e = e0Var6;
                ArrayList arrayList2 = (ArrayList) e0Var6.f3544f;
                arrayList2.add(0, view);
                e0Var6.f3541b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    e0Var6.f3542c = Integer.MIN_VALUE;
                }
                if (b0Var3.f3448a.h() || b0Var3.f3448a.k()) {
                    e0Var6.d = ((StaggeredGridLayoutManager) e0Var6.f3545g).f1903r.c(view) + e0Var6.d;
                }
            }
            if (P0() && this.f1905t == 1) {
                iC2 = this.f1904s.g() - (((this.f1901p - 1) - e0Var.f3543e) * this.f1906u);
                iK = iC2 - this.f1904s.c(view);
            } else {
                iK = this.f1904s.k() + (e0Var.f3543e * this.f1906u);
                iC2 = this.f1904s.c(view) + iK;
            }
            if (this.f1905t == 1) {
                H.N(view, iK, iC, iC2, i2);
            } else {
                H.N(view, iC, iK, i2, iC2);
            }
            b1(e0Var, c0460q2.f3624e, i8);
            U0(n2, c0460q2);
            if (c0460q2.h && view.hasFocusable()) {
                this.f1910y.set(e0Var.f3543e, false);
            }
            i7 = 1;
            z2 = true;
            i6 = 0;
        }
        if (!z2) {
            U0(n2, c0460q2);
        }
        int iK3 = c0460q2.f3624e == -1 ? this.f1903r.k() - M0(this.f1903r.k()) : L0(this.f1903r.g()) - this.f1903r.g();
        if (iK3 > 0) {
            return Math.min(c0460q.f3622b, iK3);
        }
        return 0;
    }

    public final View F0(boolean z2) {
        int iK = this.f1903r.k();
        int iG = this.f1903r.g();
        View view = null;
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            int iE = this.f1903r.e(viewU);
            int iB = this.f1903r.b(viewU);
            if (iB > iK && iE < iG) {
                if (iB <= iG || !z2) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final View G0(boolean z2) {
        int iK = this.f1903r.k();
        int iG = this.f1903r.g();
        int iV = v();
        View view = null;
        for (int i = 0; i < iV; i++) {
            View viewU = u(i);
            int iE = this.f1903r.e(viewU);
            if (this.f1903r.b(viewU) > iK && iE < iG) {
                if (iE >= iK || !z2) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final void H0(N n2, T t2, boolean z2) {
        int iG;
        int iL0 = L0(Integer.MIN_VALUE);
        if (iL0 != Integer.MIN_VALUE && (iG = this.f1903r.g() - iL0) > 0) {
            int i = iG - (-Y0(-iG, n2, t2));
            if (!z2 || i <= 0) {
                return;
            }
            this.f1903r.o(i);
        }
    }

    public final void I0(N n2, T t2, boolean z2) {
        int iK;
        int iM0 = M0(ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
        if (iM0 != Integer.MAX_VALUE && (iK = iM0 - this.f1903r.k()) > 0) {
            int iY0 = iK - Y0(iK, n2, t2);
            if (!z2 || iY0 <= 0) {
                return;
            }
            this.f1903r.o(-iY0);
        }
    }

    @Override // n0.H
    public final int J(N n2, T t2) {
        return this.f1905t == 0 ? this.f1901p : super.J(n2, t2);
    }

    public final int J0() {
        if (v() == 0) {
            return 0;
        }
        return H.H(u(0));
    }

    public final int K0() {
        int iV = v();
        if (iV == 0) {
            return 0;
        }
        return H.H(u(iV - 1));
    }

    @Override // n0.H
    public final boolean L() {
        return this.f1893C != 0;
    }

    public final int L0(int i) {
        int iG = this.f1902q[0].g(i);
        for (int i2 = 1; i2 < this.f1901p; i2++) {
            int iG2 = this.f1902q[i2].g(i);
            if (iG2 > iG) {
                iG = iG2;
            }
        }
        return iG;
    }

    public final int M0(int i) {
        int i2 = this.f1902q[0].i(i);
        for (int i3 = 1; i3 < this.f1901p; i3++) {
            int i4 = this.f1902q[i3].i(i);
            if (i4 < i2) {
                i2 = i4;
            }
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x007a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N0(int r10, int r11, int r12) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.N0(int, int, int):void");
    }

    @Override // n0.H
    public final void O(int i) {
        super.O(i);
        for (int i2 = 0; i2 < this.f1901p; i2++) {
            e0 e0Var = this.f1902q[i2];
            int i3 = e0Var.f3541b;
            if (i3 != Integer.MIN_VALUE) {
                e0Var.f3541b = i3 + i;
            }
            int i4 = e0Var.f3542c;
            if (i4 != Integer.MIN_VALUE) {
                e0Var.f3542c = i4 + i;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x002c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View O0() {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.O0():android.view.View");
    }

    @Override // n0.H
    public final void P(int i) {
        super.P(i);
        for (int i2 = 0; i2 < this.f1901p; i2++) {
            e0 e0Var = this.f1902q[i2];
            int i3 = e0Var.f3541b;
            if (i3 != Integer.MIN_VALUE) {
                e0Var.f3541b = i3 + i;
            }
            int i4 = e0Var.f3542c;
            if (i4 != Integer.MIN_VALUE) {
                e0Var.f3542c = i4 + i;
            }
        }
    }

    public final boolean P0() {
        return C() == 1;
    }

    public final void Q0(View view, int i, int i2) {
        RecyclerView recyclerView = this.f3437b;
        Rect rect = this.G;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.J(view));
        }
        b0 b0Var = (b0) view.getLayoutParams();
        int iC1 = c1(i, ((ViewGroup.MarginLayoutParams) b0Var).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) b0Var).rightMargin + rect.right);
        int iC12 = c1(i2, ((ViewGroup.MarginLayoutParams) b0Var).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) b0Var).bottomMargin + rect.bottom);
        if (u0(view, iC1, iC12, b0Var)) {
            view.measure(iC1, iC12);
        }
    }

    @Override // n0.H
    public final void R(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f3437b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.f1900K);
        }
        for (int i = 0; i < this.f1901p; i++) {
            this.f1902q[i].b();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0421  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void R0(n0.N r17, n0.T r18, boolean r19) {
        /*
            Method dump skipped, instruction units count: 1084
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.R0(n0.N, n0.T, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0053  */
    @Override // n0.H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View S(android.view.View r9, int r10, n0.N r11, n0.T r12) {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.S(android.view.View, int, n0.N, n0.T):android.view.View");
    }

    public final boolean S0(int i) {
        if (this.f1905t == 0) {
            return (i == -1) != this.f1909x;
        }
        return ((i == -1) == this.f1909x) == P0();
    }

    @Override // n0.H
    public final void T(AccessibilityEvent accessibilityEvent) {
        super.T(accessibilityEvent);
        if (v() > 0) {
            View viewG0 = G0(false);
            View viewF0 = F0(false);
            if (viewG0 == null || viewF0 == null) {
                return;
            }
            int iH = H.H(viewG0);
            int iH2 = H.H(viewF0);
            if (iH < iH2) {
                accessibilityEvent.setFromIndex(iH);
                accessibilityEvent.setToIndex(iH2);
            } else {
                accessibilityEvent.setFromIndex(iH2);
                accessibilityEvent.setToIndex(iH);
            }
        }
    }

    public final void T0(int i, T t2) {
        int iJ0;
        int i2;
        if (i > 0) {
            iJ0 = K0();
            i2 = 1;
        } else {
            iJ0 = J0();
            i2 = -1;
        }
        C0460q c0460q = this.f1907v;
        c0460q.f3621a = true;
        a1(iJ0, t2);
        Z0(i2);
        c0460q.f3623c = iJ0 + c0460q.d;
        c0460q.f3622b = Math.abs(i);
    }

    public final void U0(N n2, C0460q c0460q) {
        if (!c0460q.f3621a || c0460q.i) {
            return;
        }
        if (c0460q.f3622b == 0) {
            if (c0460q.f3624e == -1) {
                V0(n2, c0460q.f3626g);
                return;
            } else {
                W0(n2, c0460q.f3625f);
                return;
            }
        }
        int i = 1;
        if (c0460q.f3624e == -1) {
            int i2 = c0460q.f3625f;
            int i3 = this.f1902q[0].i(i2);
            while (i < this.f1901p) {
                int i4 = this.f1902q[i].i(i2);
                if (i4 > i3) {
                    i3 = i4;
                }
                i++;
            }
            int i5 = i2 - i3;
            V0(n2, i5 < 0 ? c0460q.f3626g : c0460q.f3626g - Math.min(i5, c0460q.f3622b));
            return;
        }
        int i6 = c0460q.f3626g;
        int iG = this.f1902q[0].g(i6);
        while (i < this.f1901p) {
            int iG2 = this.f1902q[i].g(i6);
            if (iG2 < iG) {
                iG = iG2;
            }
            i++;
        }
        int i7 = iG - c0460q.f3626g;
        W0(n2, i7 < 0 ? c0460q.f3625f : Math.min(i7, c0460q.f3622b) + c0460q.f3625f);
    }

    @Override // n0.H
    public final void V(N n2, T t2, View view, k kVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b0)) {
            U(view, kVar);
            return;
        }
        b0 b0Var = (b0) layoutParams;
        if (this.f1905t == 0) {
            e0 e0Var = b0Var.f3517e;
            kVar.h(M.j.a(false, e0Var == null ? -1 : e0Var.f3543e, 1, -1, -1));
        } else {
            e0 e0Var2 = b0Var.f3517e;
            kVar.h(M.j.a(false, -1, -1, e0Var2 == null ? -1 : e0Var2.f3543e, 1));
        }
    }

    public final void V0(N n2, int i) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            if (this.f1903r.e(viewU) < i || this.f1903r.n(viewU) < i) {
                return;
            }
            b0 b0Var = (b0) viewU.getLayoutParams();
            b0Var.getClass();
            if (((ArrayList) b0Var.f3517e.f3544f).size() == 1) {
                return;
            }
            e0 e0Var = b0Var.f3517e;
            ArrayList arrayList = (ArrayList) e0Var.f3544f;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            b0 b0Var2 = (b0) view.getLayoutParams();
            b0Var2.f3517e = null;
            if (b0Var2.f3448a.h() || b0Var2.f3448a.k()) {
                e0Var.d -= ((StaggeredGridLayoutManager) e0Var.f3545g).f1903r.c(view);
            }
            if (size == 1) {
                e0Var.f3541b = Integer.MIN_VALUE;
            }
            e0Var.f3542c = Integer.MIN_VALUE;
            i0(viewU, n2);
        }
    }

    @Override // n0.H
    public final void W(int i, int i2) {
        N0(i, i2, 1);
    }

    public final void W0(N n2, int i) {
        while (v() > 0) {
            View viewU = u(0);
            if (this.f1903r.b(viewU) > i || this.f1903r.m(viewU) > i) {
                return;
            }
            b0 b0Var = (b0) viewU.getLayoutParams();
            b0Var.getClass();
            if (((ArrayList) b0Var.f3517e.f3544f).size() == 1) {
                return;
            }
            e0 e0Var = b0Var.f3517e;
            ArrayList arrayList = (ArrayList) e0Var.f3544f;
            View view = (View) arrayList.remove(0);
            b0 b0Var2 = (b0) view.getLayoutParams();
            b0Var2.f3517e = null;
            if (arrayList.size() == 0) {
                e0Var.f3542c = Integer.MIN_VALUE;
            }
            if (b0Var2.f3448a.h() || b0Var2.f3448a.k()) {
                e0Var.d -= ((StaggeredGridLayoutManager) e0Var.f3545g).f1903r.c(view);
            }
            e0Var.f3541b = Integer.MIN_VALUE;
            i0(viewU, n2);
        }
    }

    @Override // n0.H
    public final void X() {
        j jVar = this.f1892B;
        int[] iArr = (int[]) jVar.f241b;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        jVar.f242c = null;
        l0();
    }

    public final void X0() {
        if (this.f1905t == 1 || !P0()) {
            this.f1909x = this.f1908w;
        } else {
            this.f1909x = !this.f1908w;
        }
    }

    @Override // n0.H
    public final void Y(int i, int i2) {
        N0(i, i2, 8);
    }

    public final int Y0(int i, N n2, T t2) {
        if (v() == 0 || i == 0) {
            return 0;
        }
        T0(i, t2);
        C0460q c0460q = this.f1907v;
        int iE0 = E0(n2, c0460q, t2);
        if (c0460q.f3622b >= iE0) {
            i = i < 0 ? -iE0 : iE0;
        }
        this.f1903r.o(-i);
        this.f1894D = this.f1909x;
        c0460q.f3622b = 0;
        U0(n2, c0460q);
        return i;
    }

    @Override // n0.H
    public final void Z(int i, int i2) {
        N0(i, i2, 2);
    }

    public final void Z0(int i) {
        C0460q c0460q = this.f1907v;
        c0460q.f3624e = i;
        c0460q.d = this.f1909x != (i == -1) ? -1 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    @Override // n0.S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.PointF a(int r4) {
        /*
            r3 = this;
            int r0 = r3.v()
            r1 = -1
            r2 = 1
            if (r0 != 0) goto Le
            boolean r4 = r3.f1909x
            if (r4 == 0) goto L1b
        Lc:
            r1 = r2
            goto L1b
        Le:
            int r0 = r3.J0()
            if (r4 >= r0) goto L16
            r4 = r2
            goto L17
        L16:
            r4 = 0
        L17:
            boolean r0 = r3.f1909x
            if (r4 == r0) goto Lc
        L1b:
            android.graphics.PointF r4 = new android.graphics.PointF
            r4.<init>()
            if (r1 != 0) goto L24
            r3 = 0
            return r3
        L24:
            int r3 = r3.f1905t
            r0 = 0
            if (r3 != 0) goto L2f
            float r3 = (float) r1
            r4.x = r3
            r4.y = r0
            return r4
        L2f:
            r4.x = r0
            float r3 = (float) r1
            r4.y = r3
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.a(int):android.graphics.PointF");
    }

    @Override // n0.H
    public final void a0(int i, int i2) {
        N0(i, i2, 4);
    }

    public final void a1(int i, T t2) {
        int iL;
        int iL2;
        int i2;
        C0460q c0460q = this.f1907v;
        boolean z2 = false;
        c0460q.f3622b = 0;
        c0460q.f3623c = i;
        C0464v c0464v = this.f3439e;
        if (!(c0464v != null && c0464v.f3649e) || (i2 = t2.f3469a) == -1) {
            iL = 0;
            iL2 = 0;
        } else {
            if (this.f1909x == (i2 < i)) {
                iL = this.f1903r.l();
                iL2 = 0;
            } else {
                iL2 = this.f1903r.l();
                iL = 0;
            }
        }
        RecyclerView recyclerView = this.f3437b;
        if (recyclerView == null || !recyclerView.f1862g) {
            c0460q.f3626g = this.f1903r.f() + iL;
            c0460q.f3625f = -iL2;
        } else {
            c0460q.f3625f = this.f1903r.k() - iL2;
            c0460q.f3626g = this.f1903r.g() + iL;
        }
        c0460q.h = false;
        c0460q.f3621a = true;
        if (this.f1903r.i() == 0 && this.f1903r.f() == 0) {
            z2 = true;
        }
        c0460q.i = z2;
    }

    @Override // n0.H
    public final void b0(N n2, T t2) {
        R0(n2, t2, true);
    }

    public final void b1(e0 e0Var, int i, int i2) {
        int i3 = e0Var.d;
        int i4 = e0Var.f3543e;
        if (i != -1) {
            int i5 = e0Var.f3542c;
            if (i5 == Integer.MIN_VALUE) {
                e0Var.a();
                i5 = e0Var.f3542c;
            }
            if (i5 - i3 >= i2) {
                this.f1910y.set(i4, false);
                return;
            }
            return;
        }
        int i6 = e0Var.f3541b;
        if (i6 == Integer.MIN_VALUE) {
            View view = (View) ((ArrayList) e0Var.f3544f).get(0);
            b0 b0Var = (b0) view.getLayoutParams();
            e0Var.f3541b = ((StaggeredGridLayoutManager) e0Var.f3545g).f1903r.e(view);
            b0Var.getClass();
            i6 = e0Var.f3541b;
        }
        if (i6 + i3 <= i2) {
            this.f1910y.set(i4, false);
        }
    }

    @Override // n0.H
    public final void c(String str) {
        if (this.f1896F == null) {
            super.c(str);
        }
    }

    @Override // n0.H
    public final void c0(T t2) {
        this.f1911z = -1;
        this.f1891A = Integer.MIN_VALUE;
        this.f1896F = null;
        this.f1897H.a();
    }

    @Override // n0.H
    public final boolean d() {
        return this.f1905t == 0;
    }

    @Override // n0.H
    public final void d0(Parcelable parcelable) {
        if (parcelable instanceof d0) {
            this.f1896F = (d0) parcelable;
            l0();
        }
    }

    @Override // n0.H
    public final boolean e() {
        return this.f1905t == 1;
    }

    @Override // n0.H
    public final Parcelable e0() {
        int i;
        int iK;
        int[] iArr;
        d0 d0Var = this.f1896F;
        if (d0Var != null) {
            d0 d0Var2 = new d0();
            d0Var2.f3530c = d0Var.f3530c;
            d0Var2.f3528a = d0Var.f3528a;
            d0Var2.f3529b = d0Var.f3529b;
            d0Var2.d = d0Var.d;
            d0Var2.f3531e = d0Var.f3531e;
            d0Var2.f3532f = d0Var.f3532f;
            d0Var2.h = d0Var.h;
            d0Var2.i = d0Var.i;
            d0Var2.f3534j = d0Var.f3534j;
            d0Var2.f3533g = d0Var.f3533g;
            return d0Var2;
        }
        d0 d0Var3 = new d0();
        d0Var3.h = this.f1908w;
        d0Var3.i = this.f1894D;
        d0Var3.f3534j = this.f1895E;
        j jVar = this.f1892B;
        if (jVar == null || (iArr = (int[]) jVar.f241b) == null) {
            d0Var3.f3531e = 0;
        } else {
            d0Var3.f3532f = iArr;
            d0Var3.f3531e = iArr.length;
            d0Var3.f3533g = (ArrayList) jVar.f242c;
        }
        if (v() <= 0) {
            d0Var3.f3528a = -1;
            d0Var3.f3529b = -1;
            d0Var3.f3530c = 0;
            return d0Var3;
        }
        d0Var3.f3528a = this.f1894D ? K0() : J0();
        View viewF0 = this.f1909x ? F0(true) : G0(true);
        d0Var3.f3529b = viewF0 != null ? H.H(viewF0) : -1;
        int i2 = this.f1901p;
        d0Var3.f3530c = i2;
        d0Var3.d = new int[i2];
        for (int i3 = 0; i3 < this.f1901p; i3++) {
            if (this.f1894D) {
                i = this.f1902q[i3].g(Integer.MIN_VALUE);
                if (i != Integer.MIN_VALUE) {
                    iK = this.f1903r.g();
                    i -= iK;
                }
            } else {
                i = this.f1902q[i3].i(Integer.MIN_VALUE);
                if (i != Integer.MIN_VALUE) {
                    iK = this.f1903r.k();
                    i -= iK;
                }
            }
            d0Var3.d[i3] = i;
        }
        return d0Var3;
    }

    @Override // n0.H
    public final boolean f(I i) {
        return i instanceof b0;
    }

    @Override // n0.H
    public final void f0(int i) {
        if (i == 0) {
            A0();
        }
    }

    @Override // n0.H
    public final void h(int i, int i2, T t2, C0456m c0456m) {
        C0460q c0460q;
        int iG;
        int i3;
        if (this.f1905t != 0) {
            i = i2;
        }
        if (v() == 0 || i == 0) {
            return;
        }
        T0(i, t2);
        int[] iArr = this.f1899J;
        if (iArr == null || iArr.length < this.f1901p) {
            this.f1899J = new int[this.f1901p];
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = this.f1901p;
            c0460q = this.f1907v;
            if (i4 >= i6) {
                break;
            }
            if (c0460q.d == -1) {
                iG = c0460q.f3625f;
                i3 = this.f1902q[i4].i(iG);
            } else {
                iG = this.f1902q[i4].g(c0460q.f3626g);
                i3 = c0460q.f3626g;
            }
            int i7 = iG - i3;
            if (i7 >= 0) {
                this.f1899J[i5] = i7;
                i5++;
            }
            i4++;
        }
        Arrays.sort(this.f1899J, 0, i5);
        for (int i8 = 0; i8 < i5; i8++) {
            int i9 = c0460q.f3623c;
            if (i9 < 0 || i9 >= t2.b()) {
                return;
            }
            c0456m.a(c0460q.f3623c, this.f1899J[i8]);
            c0460q.f3623c += c0460q.d;
        }
    }

    @Override // n0.H
    public final int j(T t2) {
        return B0(t2);
    }

    @Override // n0.H
    public final int k(T t2) {
        return C0(t2);
    }

    @Override // n0.H
    public final int l(T t2) {
        return D0(t2);
    }

    @Override // n0.H
    public final int m(T t2) {
        return B0(t2);
    }

    @Override // n0.H
    public final int m0(int i, N n2, T t2) {
        return Y0(i, n2, t2);
    }

    @Override // n0.H
    public final int n(T t2) {
        return C0(t2);
    }

    @Override // n0.H
    public final void n0(int i) {
        d0 d0Var = this.f1896F;
        if (d0Var != null && d0Var.f3528a != i) {
            d0Var.d = null;
            d0Var.f3530c = 0;
            d0Var.f3528a = -1;
            d0Var.f3529b = -1;
        }
        this.f1911z = i;
        this.f1891A = Integer.MIN_VALUE;
        l0();
    }

    @Override // n0.H
    public final int o(T t2) {
        return D0(t2);
    }

    @Override // n0.H
    public final int o0(int i, N n2, T t2) {
        return Y0(i, n2, t2);
    }

    @Override // n0.H
    public final I r() {
        return this.f1905t == 0 ? new b0(-2, -1) : new b0(-1, -2);
    }

    @Override // n0.H
    public final void r0(Rect rect, int i, int i2) {
        int iG;
        int iG2;
        int i3 = this.f1901p;
        int iF = F() + E();
        int iD = D() + G();
        if (this.f1905t == 1) {
            int iHeight = rect.height() + iD;
            RecyclerView recyclerView = this.f3437b;
            WeakHashMap weakHashMap = L.S.f493a;
            iG2 = H.g(i2, iHeight, recyclerView.getMinimumHeight());
            iG = H.g(i, (this.f1906u * i3) + iF, this.f3437b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iF;
            RecyclerView recyclerView2 = this.f3437b;
            WeakHashMap weakHashMap2 = L.S.f493a;
            iG = H.g(i, iWidth, recyclerView2.getMinimumWidth());
            iG2 = H.g(i2, (this.f1906u * i3) + iD, this.f3437b.getMinimumHeight());
        }
        this.f3437b.setMeasuredDimension(iG, iG2);
    }

    @Override // n0.H
    public final I s(Context context, AttributeSet attributeSet) {
        return new b0(context, attributeSet);
    }

    @Override // n0.H
    public final I t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b0((ViewGroup.MarginLayoutParams) layoutParams) : new b0(layoutParams);
    }

    @Override // n0.H
    public final int x(N n2, T t2) {
        return this.f1905t == 1 ? this.f1901p : super.x(n2, t2);
    }

    @Override // n0.H
    public final void x0(RecyclerView recyclerView, int i) {
        C0464v c0464v = new C0464v(recyclerView.getContext());
        c0464v.f3646a = i;
        y0(c0464v);
    }

    @Override // n0.H
    public final boolean z0() {
        return this.f1896F == null;
    }
}
