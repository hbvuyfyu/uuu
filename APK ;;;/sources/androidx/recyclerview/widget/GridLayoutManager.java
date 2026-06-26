package androidx.recyclerview.widget;

import C.j;
import D.f;
import L.S;
import M.k;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;
import java.util.WeakHashMap;
import n0.C0456m;
import n0.C0459p;
import n0.C0461s;
import n0.C0462t;
import n0.H;
import n0.I;
import n0.N;
import n0.T;
import n0.r;

/* JADX INFO: loaded from: classes2.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f1805E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f1806F;
    public int[] G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public View[] f1807H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final SparseIntArray f1808I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final SparseIntArray f1809J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final j f1810K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final Rect f1811L;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f1805E = false;
        this.f1806F = -1;
        this.f1808I = new SparseIntArray();
        this.f1809J = new SparseIntArray();
        this.f1810K = new j(10);
        this.f1811L = new Rect();
        l1(H.I(context, attributeSet, i, i2).f3434b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void B0(T t2, C0462t c0462t, C0456m c0456m) {
        int i;
        int i2 = this.f1806F;
        for (int i3 = 0; i3 < this.f1806F && (i = c0462t.d) >= 0 && i < t2.b() && i2 > 0; i3++) {
            c0456m.a(c0462t.d, Math.max(0, c0462t.f3639g));
            this.f1810K.getClass();
            i2--;
            c0462t.d += c0462t.f3637e;
        }
    }

    @Override // n0.H
    public final int J(N n2, T t2) {
        if (this.f1816p == 0) {
            return this.f1806F;
        }
        if (t2.b() < 1) {
            return 0;
        }
        return h1(t2.b() - 1, n2, t2) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View N0(N n2, T t2, int i, int i2, int i3) {
        G0();
        int iK = this.f1818r.k();
        int iG = this.f1818r.g();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View viewU = u(i);
            int iH = H.H(viewU);
            if (iH >= 0 && iH < i3 && i1(iH, n2, t2) == 0) {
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

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e2, code lost:
    
        if (r13 == (r2 > r15)) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0142, code lost:
    
        if (r16 == null) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0144, code lost:
    
        return r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0145, code lost:
    
        return r17;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, n0.H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View S(android.view.View r23, int r24, n0.N r25, n0.T r26) {
        /*
            Method dump skipped, instruction units count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.S(android.view.View, int, n0.N, n0.T):android.view.View");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v39 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void T0(N n2, T t2, C0462t c0462t, C0461s c0461s) {
        int i;
        int i2;
        int i3;
        int iD;
        int iE;
        int iD2;
        int i4;
        int iW;
        int iW2;
        ?? r8;
        int i5;
        View viewB;
        int iJ = this.f1818r.j();
        boolean z2 = iJ != 1073741824;
        int i6 = v() > 0 ? this.G[this.f1806F] : 0;
        if (z2) {
            m1();
        }
        boolean z3 = c0462t.f3637e == 1;
        int iI1 = this.f1806F;
        if (!z3) {
            iI1 = i1(c0462t.d, n2, t2) + j1(c0462t.d, n2, t2);
        }
        int i7 = 0;
        while (i7 < this.f1806F && (i5 = c0462t.d) >= 0 && i5 < t2.b() && iI1 > 0) {
            int i8 = c0462t.d;
            int iJ1 = j1(i8, n2, t2);
            if (iJ1 > this.f1806F) {
                throw new IllegalArgumentException("Item at position " + i8 + " requires " + iJ1 + " spans but GridLayoutManager has only " + this.f1806F + " spans.");
            }
            iI1 -= iJ1;
            if (iI1 < 0 || (viewB = c0462t.b(n2)) == null) {
                break;
            }
            this.f1807H[i7] = viewB;
            i7++;
        }
        if (i7 == 0) {
            c0461s.f3632b = true;
            return;
        }
        if (z3) {
            i3 = 1;
            i2 = i7;
            i = 0;
        } else {
            i = i7 - 1;
            i2 = -1;
            i3 = -1;
        }
        int i9 = 0;
        while (i != i2) {
            View view = this.f1807H[i];
            C0459p c0459p = (C0459p) view.getLayoutParams();
            int iJ12 = j1(H.H(view), n2, t2);
            c0459p.f3620f = iJ12;
            c0459p.f3619e = i9;
            i9 += iJ12;
            i += i3;
        }
        float f2 = 0.0f;
        int i10 = 0;
        for (int i11 = 0; i11 < i7; i11++) {
            View view2 = this.f1807H[i11];
            if (c0462t.f3641k != null) {
                r8 = 0;
                r8 = 0;
                if (z3) {
                    b(view2, -1, true);
                } else {
                    b(view2, 0, true);
                }
            } else if (z3) {
                r8 = 0;
                b(view2, -1, false);
            } else {
                r8 = 0;
                b(view2, 0, false);
            }
            RecyclerView recyclerView = this.f3437b;
            Rect rect = this.f1811L;
            if (recyclerView == null) {
                rect.set(r8, r8, r8, r8);
            } else {
                rect.set(recyclerView.J(view2));
            }
            k1(view2, iJ, r8);
            int iC = this.f1818r.c(view2);
            if (iC > i10) {
                i10 = iC;
            }
            float fD = (this.f1818r.d(view2) * 1.0f) / ((C0459p) view2.getLayoutParams()).f3620f;
            if (fD > f2) {
                f2 = fD;
            }
        }
        if (z2) {
            e1(Math.max(Math.round(f2 * this.f1806F), i6));
            i10 = 0;
            for (int i12 = 0; i12 < i7; i12++) {
                View view3 = this.f1807H[i12];
                k1(view3, 1073741824, true);
                int iC2 = this.f1818r.c(view3);
                if (iC2 > i10) {
                    i10 = iC2;
                }
            }
        }
        for (int i13 = 0; i13 < i7; i13++) {
            View view4 = this.f1807H[i13];
            if (this.f1818r.c(view4) != i10) {
                C0459p c0459p2 = (C0459p) view4.getLayoutParams();
                Rect rect2 = c0459p2.f3449b;
                int i14 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) c0459p2).topMargin + ((ViewGroup.MarginLayoutParams) c0459p2).bottomMargin;
                int i15 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) c0459p2).leftMargin + ((ViewGroup.MarginLayoutParams) c0459p2).rightMargin;
                int iG1 = g1(c0459p2.f3619e, c0459p2.f3620f);
                if (this.f1816p == 1) {
                    iW2 = H.w(false, iG1, 1073741824, i15, ((ViewGroup.MarginLayoutParams) c0459p2).width);
                    iW = View.MeasureSpec.makeMeasureSpec(i10 - i14, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i10 - i15, 1073741824);
                    iW = H.w(false, iG1, 1073741824, i14, ((ViewGroup.MarginLayoutParams) c0459p2).height);
                    iW2 = iMakeMeasureSpec;
                }
                if (w0(view4, iW2, iW, (I) view4.getLayoutParams())) {
                    view4.measure(iW2, iW);
                }
            }
        }
        c0461s.f3631a = i10;
        if (this.f1816p == 1) {
            if (c0462t.f3638f == -1) {
                int i16 = c0462t.f3635b;
                i4 = i16 - i10;
                iD2 = i16;
            } else {
                i4 = c0462t.f3635b;
                iD2 = i4 + i10;
            }
            iE = 0;
            iD = 0;
        } else {
            if (c0462t.f3638f == -1) {
                int i17 = c0462t.f3635b;
                iE = i17 - i10;
                iD = i17;
            } else {
                int i18 = c0462t.f3635b;
                iD = i18 + i10;
                iE = i18;
            }
            iD2 = 0;
            i4 = 0;
        }
        for (int i19 = 0; i19 < i7; i19++) {
            View view5 = this.f1807H[i19];
            C0459p c0459p3 = (C0459p) view5.getLayoutParams();
            if (this.f1816p != 1) {
                int iG = G() + this.G[c0459p3.f3619e];
                i4 = iG;
                iD2 = this.f1818r.d(view5) + iG;
            } else if (S0()) {
                int iE2 = E() + this.G[this.f1806F - c0459p3.f3619e];
                iD = iE2;
                iE = iE2 - this.f1818r.d(view5);
            } else {
                iE = E() + this.G[c0459p3.f3619e];
                iD = this.f1818r.d(view5) + iE;
            }
            H.N(view5, iE, i4, iD, iD2);
            if (c0459p3.f3448a.h() || c0459p3.f3448a.k()) {
                c0461s.f3633c = true;
            }
            c0461s.d = view5.hasFocusable() | c0461s.d;
        }
        Arrays.fill(this.f1807H, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void U0(N n2, T t2, r rVar, int i) {
        m1();
        if (t2.b() > 0 && !t2.f3474g) {
            boolean z2 = i == 1;
            int iI1 = i1(rVar.f3628b, n2, t2);
            if (z2) {
                while (iI1 > 0) {
                    int i2 = rVar.f3628b;
                    if (i2 <= 0) {
                        break;
                    }
                    int i3 = i2 - 1;
                    rVar.f3628b = i3;
                    iI1 = i1(i3, n2, t2);
                }
            } else {
                int iB = t2.b() - 1;
                int i4 = rVar.f3628b;
                while (i4 < iB) {
                    int i5 = i4 + 1;
                    int iI12 = i1(i5, n2, t2);
                    if (iI12 <= iI1) {
                        break;
                    }
                    i4 = i5;
                    iI1 = iI12;
                }
                rVar.f3628b = i4;
            }
        }
        f1();
    }

    @Override // n0.H
    public final void V(N n2, T t2, View view, k kVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C0459p)) {
            U(view, kVar);
            return;
        }
        C0459p c0459p = (C0459p) layoutParams;
        int iH1 = h1(c0459p.f3448a.b(), n2, t2);
        if (this.f1816p == 0) {
            kVar.h(M.j.a(false, c0459p.f3619e, c0459p.f3620f, iH1, 1));
        } else {
            kVar.h(M.j.a(false, iH1, 1, c0459p.f3619e, c0459p.f3620f));
        }
    }

    @Override // n0.H
    public final void W(int i, int i2) {
        j jVar = this.f1810K;
        jVar.x();
        ((SparseIntArray) jVar.f242c).clear();
    }

    @Override // n0.H
    public final void X() {
        j jVar = this.f1810K;
        jVar.x();
        ((SparseIntArray) jVar.f242c).clear();
    }

    @Override // n0.H
    public final void Y(int i, int i2) {
        j jVar = this.f1810K;
        jVar.x();
        ((SparseIntArray) jVar.f242c).clear();
    }

    @Override // n0.H
    public final void Z(int i, int i2) {
        j jVar = this.f1810K;
        jVar.x();
        ((SparseIntArray) jVar.f242c).clear();
    }

    @Override // n0.H
    public final void a0(int i, int i2) {
        j jVar = this.f1810K;
        jVar.x();
        ((SparseIntArray) jVar.f242c).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void a1(boolean z2) {
        if (z2) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.a1(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, n0.H
    public final void b0(N n2, T t2) {
        boolean z2 = t2.f3474g;
        SparseIntArray sparseIntArray = this.f1809J;
        SparseIntArray sparseIntArray2 = this.f1808I;
        if (z2) {
            int iV = v();
            for (int i = 0; i < iV; i++) {
                C0459p c0459p = (C0459p) u(i).getLayoutParams();
                int iB = c0459p.f3448a.b();
                sparseIntArray2.put(iB, c0459p.f3620f);
                sparseIntArray.put(iB, c0459p.f3619e);
            }
        }
        super.b0(n2, t2);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, n0.H
    public final void c0(T t2) {
        super.c0(t2);
        this.f1805E = false;
    }

    public final void e1(int i) {
        int i2;
        int[] iArr = this.G;
        int i3 = this.f1806F;
        if (iArr == null || iArr.length != i3 + 1 || iArr[iArr.length - 1] != i) {
            iArr = new int[i3 + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i / i3;
        int i6 = i % i3;
        int i7 = 0;
        for (int i8 = 1; i8 <= i3; i8++) {
            i4 += i6;
            if (i4 <= 0 || i3 - i4 >= i6) {
                i2 = i5;
            } else {
                i2 = i5 + 1;
                i4 -= i3;
            }
            i7 += i2;
            iArr[i8] = i7;
        }
        this.G = iArr;
    }

    @Override // n0.H
    public final boolean f(I i) {
        return i instanceof C0459p;
    }

    public final void f1() {
        View[] viewArr = this.f1807H;
        if (viewArr == null || viewArr.length != this.f1806F) {
            this.f1807H = new View[this.f1806F];
        }
    }

    public final int g1(int i, int i2) {
        if (this.f1816p != 1 || !S0()) {
            int[] iArr = this.G;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.G;
        int i3 = this.f1806F;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    public final int h1(int i, N n2, T t2) {
        boolean z2 = t2.f3474g;
        j jVar = this.f1810K;
        if (!z2) {
            int i2 = this.f1806F;
            jVar.getClass();
            return j.w(i, i2);
        }
        int iB = n2.b(i);
        if (iB != -1) {
            int i3 = this.f1806F;
            jVar.getClass();
            return j.w(iB, i3);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    public final int i1(int i, N n2, T t2) {
        boolean z2 = t2.f3474g;
        j jVar = this.f1810K;
        if (!z2) {
            int i2 = this.f1806F;
            jVar.getClass();
            return i % i2;
        }
        int i3 = this.f1809J.get(i, -1);
        if (i3 != -1) {
            return i3;
        }
        int iB = n2.b(i);
        if (iB != -1) {
            int i4 = this.f1806F;
            jVar.getClass();
            return iB % i4;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    public final int j1(int i, N n2, T t2) {
        boolean z2 = t2.f3474g;
        j jVar = this.f1810K;
        if (!z2) {
            jVar.getClass();
            return 1;
        }
        int i2 = this.f1808I.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        if (n2.b(i) != -1) {
            jVar.getClass();
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, n0.H
    public final int k(T t2) {
        return D0(t2);
    }

    public final void k1(View view, int i, boolean z2) {
        int iW;
        int iW2;
        C0459p c0459p = (C0459p) view.getLayoutParams();
        Rect rect = c0459p.f3449b;
        int i2 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c0459p).topMargin + ((ViewGroup.MarginLayoutParams) c0459p).bottomMargin;
        int i3 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c0459p).leftMargin + ((ViewGroup.MarginLayoutParams) c0459p).rightMargin;
        int iG1 = g1(c0459p.f3619e, c0459p.f3620f);
        if (this.f1816p == 1) {
            iW2 = H.w(false, iG1, i, i3, ((ViewGroup.MarginLayoutParams) c0459p).width);
            iW = H.w(true, this.f1818r.l(), this.f3445m, i2, ((ViewGroup.MarginLayoutParams) c0459p).height);
        } else {
            int iW3 = H.w(false, iG1, i, i2, ((ViewGroup.MarginLayoutParams) c0459p).height);
            int iW4 = H.w(true, this.f1818r.l(), this.f3444l, i3, ((ViewGroup.MarginLayoutParams) c0459p).width);
            iW = iW3;
            iW2 = iW4;
        }
        I i4 = (I) view.getLayoutParams();
        if (z2 ? w0(view, iW2, iW, i4) : u0(view, iW2, iW, i4)) {
            view.measure(iW2, iW);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, n0.H
    public final int l(T t2) {
        return E0(t2);
    }

    public final void l1(int i) {
        if (i == this.f1806F) {
            return;
        }
        this.f1805E = true;
        if (i < 1) {
            throw new IllegalArgumentException(f.b("Span count should be at least 1. Provided ", i));
        }
        this.f1806F = i;
        this.f1810K.x();
        l0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, n0.H
    public final int m0(int i, N n2, T t2) {
        m1();
        f1();
        return super.m0(i, n2, t2);
    }

    public final void m1() {
        int iD;
        int iG;
        if (this.f1816p == 1) {
            iD = this.f3446n - F();
            iG = E();
        } else {
            iD = this.f3447o - D();
            iG = G();
        }
        e1(iD - iG);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, n0.H
    public final int n(T t2) {
        return D0(t2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, n0.H
    public final int o(T t2) {
        return E0(t2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, n0.H
    public final int o0(int i, N n2, T t2) {
        m1();
        f1();
        return super.o0(i, n2, t2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, n0.H
    public final I r() {
        return this.f1816p == 0 ? new C0459p(-2, -1) : new C0459p(-1, -2);
    }

    @Override // n0.H
    public final void r0(Rect rect, int i, int i2) {
        int iG;
        int iG2;
        if (this.G == null) {
            super.r0(rect, i, i2);
        }
        int iF = F() + E();
        int iD = D() + G();
        if (this.f1816p == 1) {
            int iHeight = rect.height() + iD;
            RecyclerView recyclerView = this.f3437b;
            WeakHashMap weakHashMap = S.f493a;
            iG2 = H.g(i2, iHeight, recyclerView.getMinimumHeight());
            int[] iArr = this.G;
            iG = H.g(i, iArr[iArr.length - 1] + iF, this.f3437b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iF;
            RecyclerView recyclerView2 = this.f3437b;
            WeakHashMap weakHashMap2 = S.f493a;
            iG = H.g(i, iWidth, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.G;
            iG2 = H.g(i2, iArr2[iArr2.length - 1] + iD, this.f3437b.getMinimumHeight());
        }
        this.f3437b.setMeasuredDimension(iG, iG2);
    }

    @Override // n0.H
    public final I s(Context context, AttributeSet attributeSet) {
        C0459p c0459p = new C0459p(context, attributeSet);
        c0459p.f3619e = -1;
        c0459p.f3620f = 0;
        return c0459p;
    }

    @Override // n0.H
    public final I t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            C0459p c0459p = new C0459p((ViewGroup.MarginLayoutParams) layoutParams);
            c0459p.f3619e = -1;
            c0459p.f3620f = 0;
            return c0459p;
        }
        C0459p c0459p2 = new C0459p(layoutParams);
        c0459p2.f3619e = -1;
        c0459p2.f3620f = 0;
        return c0459p2;
    }

    @Override // n0.H
    public final int x(N n2, T t2) {
        if (this.f1816p == 1) {
            return this.f1806F;
        }
        if (t2.b() < 1) {
            return 0;
        }
        return h1(t2.b() - 1, n2, t2) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, n0.H
    public final boolean z0() {
        return this.f1826z == null && !this.f1805E;
    }

    public GridLayoutManager(int i) {
        super(1);
        this.f1805E = false;
        this.f1806F = -1;
        this.f1808I = new SparseIntArray();
        this.f1809J = new SparseIntArray();
        this.f1810K = new j(10);
        this.f1811L = new Rect();
        l1(i);
    }
}
