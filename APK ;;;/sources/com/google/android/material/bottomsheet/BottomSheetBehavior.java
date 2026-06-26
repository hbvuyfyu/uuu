package com.google.android.material.bottomsheet;

import D0.b;
import D0.c;
import D0.d;
import D0.f;
import D0.h;
import D0.j;
import L.C0171a;
import L.C0172b;
import L.C0174d;
import L.G;
import L.M;
import L.S;
import L.d0;
import L.e0;
import L.f0;
import M0.m;
import N.a;
import T.e;
import T0.g;
import T0.k;
import Z0.i;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.PathInterpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.camera.com.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import w0.AbstractC0539a;
import y.AbstractC0542a;
import y.C0545d;

/* JADX INFO: loaded from: classes2.dex */
public class BottomSheetBehavior<V extends View> extends AbstractC0542a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final j f1970A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final ValueAnimator f1971B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f1972C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f1973D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f1974E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final float f1975F;
    public int G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final float f1976H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f1977I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f1978J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final boolean f1979K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f1980L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public e f1981M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f1982N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f1983O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f1984P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final float f1985Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f1986R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f1987S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f1988T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public WeakReference f1989U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public WeakReference f1990V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final ArrayList f1991W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public VelocityTracker f1992X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f1993Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f1994Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1995a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f1996a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1997b;
    public HashMap b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1998c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final SparseIntArray f1999c0;
    public final int d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final D0.e f2000d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2003g;
    public final int h;
    public final g i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ColorStateList f2004j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2005k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f2006l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2007m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f2008n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f2009o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f2010p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f2011q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f2012r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f2013s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f2014t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f2015u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2016v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2017w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f2018x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final k f2019y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f2020z;

    public BottomSheetBehavior() {
        this.f1995a = 0;
        this.f1997b = true;
        this.f2005k = -1;
        this.f2006l = -1;
        this.f1970A = new j(this);
        this.f1975F = 0.5f;
        this.f1976H = -1.0f;
        this.f1979K = true;
        this.f1980L = 4;
        this.f1985Q = 0.1f;
        this.f1991W = new ArrayList();
        this.f1994Z = -1;
        this.f1999c0 = new SparseIntArray();
        this.f2000d0 = new D0.e(this, 0);
    }

    public static View v(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        WeakHashMap weakHashMap = S.f493a;
        if (G.p(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewV = v(viewGroup.getChildAt(i));
            if (viewV != null) {
                return viewV;
            }
        }
        return null;
    }

    public static int w(int i, int i2, int i3, int i4) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, i2, i4);
        if (i3 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i3), 1073741824);
        }
        if (size != 0) {
            i3 = Math.min(size, i3);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
    }

    public final void A(int i) {
        if (i == -1) {
            if (this.f2002f) {
                return;
            } else {
                this.f2002f = true;
            }
        } else {
            if (!this.f2002f && this.f2001e == i) {
                return;
            }
            this.f2002f = false;
            this.f2001e = Math.max(0, i);
        }
        I();
    }

    public final void B(int i) {
        if (i == 1 || i == 2) {
            StringBuilder sb = new StringBuilder("STATE_");
            sb.append(i == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        if (!this.f1977I && i == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i);
            return;
        }
        int i2 = (i == 6 && this.f1997b && y(i) <= this.f1973D) ? 3 : i;
        WeakReference weakReference = this.f1989U;
        if (weakReference == null || weakReference.get() == null) {
            C(i);
            return;
        }
        View view = (View) this.f1989U.get();
        b bVar = new b(this, view, i2);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = S.f493a;
            if (view.isAttachedToWindow()) {
                view.post(bVar);
                return;
            }
        }
        bVar.run();
    }

    public final void C(int i) {
        if (this.f1980L == i) {
            return;
        }
        this.f1980L = i;
        if (i != 4 && i != 3 && i != 6) {
            boolean z2 = this.f1977I;
        }
        WeakReference weakReference = this.f1989U;
        if (weakReference == null || ((View) weakReference.get()) == null) {
            return;
        }
        if (i == 3) {
            H(true);
        } else if (i == 6 || i == 5 || i == 4) {
            H(false);
        }
        G(i, true);
        ArrayList arrayList = this.f1991W;
        if (arrayList.size() <= 0) {
            F();
        } else {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    public final boolean D(View view, float f2) {
        if (this.f1978J) {
            return true;
        }
        if (view.getTop() < this.G) {
            return false;
        }
        return Math.abs(((f2 * this.f1985Q) + ((float) view.getTop())) - ((float) this.G)) / ((float) t()) > 0.5f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        if (r3 != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        C(2);
        G(r4, true);
        r2.f1970A.a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
    
        if (r1.o(r3.getLeft(), r0) != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E(android.view.View r3, int r4, boolean r5) {
        /*
            r2 = this;
            int r0 = r2.y(r4)
            T.e r1 = r2.f1981M
            if (r1 == 0) goto L40
            if (r5 == 0) goto L15
            int r3 = r3.getLeft()
            boolean r3 = r1.o(r3, r0)
            if (r3 == 0) goto L40
            goto L32
        L15:
            int r5 = r3.getLeft()
            r1.f841r = r3
            r3 = -1
            r1.f829c = r3
            r3 = 0
            boolean r3 = r1.h(r5, r0, r3, r3)
            if (r3 != 0) goto L30
            int r5 = r1.f827a
            if (r5 != 0) goto L30
            android.view.View r5 = r1.f841r
            if (r5 == 0) goto L30
            r5 = 0
            r1.f841r = r5
        L30:
            if (r3 == 0) goto L40
        L32:
            r3 = 2
            r2.C(r3)
            r3 = 1
            r2.G(r4, r3)
            D0.j r2 = r2.f1970A
            r2.a(r4)
            return
        L40:
            r2.C(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.E(android.view.View, int, boolean):void");
    }

    public final void F() {
        View view;
        int iA;
        WeakReference weakReference = this.f1989U;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        S.f(view, 524288);
        S.d(view, 0);
        S.f(view, 262144);
        S.d(view, 0);
        S.f(view, 1048576);
        S.d(view, 0);
        SparseIntArray sparseIntArray = this.f1999c0;
        int i = sparseIntArray.get(0, -1);
        if (i != -1) {
            S.f(view, i);
            S.d(view, 0);
            sparseIntArray.delete(0);
        }
        if (!this.f1997b && this.f1980L != 6) {
            String string = view.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            f fVar = new f(this, 6);
            ArrayList arrayListB = S.b(view);
            int i2 = 0;
            while (true) {
                if (i2 >= arrayListB.size()) {
                    int i3 = -1;
                    for (int i4 = 0; i4 < 32 && i3 == -1; i4++) {
                        int i5 = S.f494b[i4];
                        boolean z2 = true;
                        for (int i6 = 0; i6 < arrayListB.size(); i6++) {
                            z2 &= ((M.f) arrayListB.get(i6)).a() != i5;
                        }
                        if (z2) {
                            i3 = i5;
                        }
                    }
                    iA = i3;
                } else {
                    if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((M.f) arrayListB.get(i2)).f595a).getLabel())) {
                        iA = ((M.f) arrayListB.get(i2)).a();
                        break;
                    }
                    i2++;
                }
            }
            if (iA != -1) {
                M.f fVar2 = new M.f(null, iA, string, fVar, null);
                View.AccessibilityDelegate accessibilityDelegateA = M.a(view);
                C0172b c0172b = accessibilityDelegateA == null ? null : accessibilityDelegateA instanceof C0171a ? ((C0171a) accessibilityDelegateA).f499a : new C0172b(accessibilityDelegateA);
                if (c0172b == null) {
                    c0172b = new C0172b();
                }
                S.h(view, c0172b);
                S.f(view, fVar2.a());
                S.b(view).add(fVar2);
                S.d(view, 0);
            }
            sparseIntArray.put(0, iA);
        }
        if (this.f1977I && this.f1980L != 5) {
            S.g(view, M.f.f592j, new f(this, 5));
        }
        int i7 = this.f1980L;
        if (i7 == 3) {
            S.g(view, M.f.i, new f(this, this.f1997b ? 4 : 6));
            return;
        }
        if (i7 == 4) {
            S.g(view, M.f.h, new f(this, this.f1997b ? 3 : 6));
        } else {
            if (i7 != 6) {
                return;
            }
            S.g(view, M.f.i, new f(this, 4));
            S.g(view, M.f.h, new f(this, 3));
        }
    }

    public final void G(int i, boolean z2) {
        g gVar = this.i;
        ValueAnimator valueAnimator = this.f1971B;
        if (i == 2) {
            return;
        }
        boolean z3 = this.f1980L == 3 && (this.f2018x || z());
        if (this.f2020z == z3 || gVar == null) {
            return;
        }
        this.f2020z = z3;
        if (z2 && valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                valueAnimator.reverse();
                return;
            } else {
                valueAnimator.setFloatValues(gVar.f865a.i, z3 ? s() : 1.0f);
                valueAnimator.start();
                return;
            }
        }
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        float fS = this.f2020z ? s() : 1.0f;
        T0.f fVar = gVar.f865a;
        if (fVar.i != fS) {
            fVar.i = fS;
            gVar.f868e = true;
            gVar.invalidateSelf();
        }
    }

    public final void H(boolean z2) {
        WeakReference weakReference = this.f1989U;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z2) {
                if (this.b0 != null) {
                    return;
                } else {
                    this.b0 = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.f1989U.get() && z2) {
                    this.b0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z2) {
                return;
            }
            this.b0 = null;
        }
    }

    public final void I() {
        View view;
        if (this.f1989U != null) {
            r();
            if (this.f1980L != 4 || (view = (View) this.f1989U.get()) == null) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // y.AbstractC0542a
    public final void c(C0545d c0545d) {
        this.f1989U = null;
        this.f1981M = null;
    }

    @Override // y.AbstractC0542a
    public final void e() {
        this.f1989U = null;
        this.f1981M = null;
    }

    @Override // y.AbstractC0542a
    public final boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i;
        e eVar;
        if (!view.isShown() || !this.f1979K) {
            this.f1982N = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1993Y = -1;
            this.f1994Z = -1;
            VelocityTracker velocityTracker = this.f1992X;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f1992X = null;
            }
        }
        if (this.f1992X == null) {
            this.f1992X = VelocityTracker.obtain();
        }
        this.f1992X.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x2 = (int) motionEvent.getX();
            this.f1994Z = (int) motionEvent.getY();
            if (this.f1980L != 2) {
                WeakReference weakReference = this.f1990V;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.o(view2, x2, this.f1994Z)) {
                    this.f1993Y = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f1996a0 = true;
                }
            }
            this.f1982N = this.f1993Y == -1 && !coordinatorLayout.o(view, x2, this.f1994Z);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f1996a0 = false;
            this.f1993Y = -1;
            if (this.f1982N) {
                this.f1982N = false;
                return false;
            }
        }
        if (this.f1982N || (eVar = this.f1981M) == null || !eVar.p(motionEvent)) {
            WeakReference weakReference2 = this.f1990V;
            View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
            if (actionMasked != 2 || view3 == null || this.f1982N || this.f1980L == 1 || coordinatorLayout.o(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f1981M == null || (i = this.f1994Z) == -1 || Math.abs(i - motionEvent.getY()) <= this.f1981M.f828b) {
                return false;
            }
        }
        return true;
    }

    @Override // y.AbstractC0542a
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, int i) {
        int i2 = this.f2006l;
        g gVar = this.i;
        WeakHashMap weakHashMap = S.f493a;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.f1989U == null) {
            this.f2003g = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            boolean z2 = (this.f2008n || this.f2002f) ? false : true;
            if (this.f2009o || this.f2010p || this.f2011q || this.f2013s || this.f2014t || this.f2015u || z2) {
                m.d(view, new d(this, z2));
            }
            C0174d c0174d = new C0174d(view);
            if (Build.VERSION.SDK_INT >= 30) {
                view.setWindowInsetsAnimationCallback(new f0(c0174d));
            } else {
                PathInterpolator pathInterpolator = e0.f517e;
                Object tag = view.getTag(R.id.tag_on_apply_window_listener);
                View.OnApplyWindowInsetsListener d0Var = new d0(view, c0174d);
                view.setTag(R.id.tag_window_insets_animation_callback, d0Var);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener(d0Var);
                }
            }
            this.f1989U = new WeakReference(view);
            Context context = view.getContext();
            i.c0(context, R.attr.motionEasingStandardDecelerateInterpolator, a.b(0.0f, 0.0f, 0.0f, 1.0f));
            i.b0(context, R.attr.motionDurationMedium2, 300);
            i.b0(context, R.attr.motionDurationShort3, 150);
            i.b0(context, R.attr.motionDurationShort2, 100);
            Resources resources = view.getResources();
            resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_x_distance);
            resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_y_distance);
            if (gVar != null) {
                view.setBackground(gVar);
                float fI = this.f1976H;
                if (fI == -1.0f) {
                    fI = G.i(view);
                }
                gVar.i(fI);
            } else {
                ColorStateList colorStateList = this.f2004j;
                if (colorStateList != null) {
                    G.q(view, colorStateList);
                }
            }
            F();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.f1981M == null) {
            this.f1981M = new e(coordinatorLayout.getContext(), coordinatorLayout, this.f2000d0);
        }
        int top = view.getTop();
        coordinatorLayout.q(view, i);
        this.f1987S = coordinatorLayout.getWidth();
        this.f1988T = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.f1986R = height;
        int iMin = this.f1988T;
        int i3 = iMin - height;
        int i4 = this.f2017w;
        if (i3 < i4) {
            if (this.f2012r) {
                if (i2 != -1) {
                    iMin = Math.min(iMin, i2);
                }
                this.f1986R = iMin;
            } else {
                int iMin2 = iMin - i4;
                if (i2 != -1) {
                    iMin2 = Math.min(iMin2, i2);
                }
                this.f1986R = iMin2;
            }
        }
        this.f1973D = Math.max(0, this.f1988T - this.f1986R);
        this.f1974E = (int) ((1.0f - this.f1975F) * this.f1988T);
        r();
        int i5 = this.f1980L;
        if (i5 == 3) {
            view.offsetTopAndBottom(x());
        } else if (i5 == 6) {
            view.offsetTopAndBottom(this.f1974E);
        } else if (this.f1977I && i5 == 5) {
            view.offsetTopAndBottom(this.f1988T);
        } else if (i5 == 4) {
            view.offsetTopAndBottom(this.G);
        } else if (i5 == 1 || i5 == 2) {
            view.offsetTopAndBottom(top - view.getTop());
        }
        G(this.f1980L, false);
        this.f1990V = new WeakReference(v(view));
        ArrayList arrayList = this.f1991W;
        if (arrayList.size() <= 0) {
            return true;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // y.AbstractC0542a
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(w(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, this.f2005k, marginLayoutParams.width), w(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.f2006l, marginLayoutParams.height));
        return true;
    }

    @Override // y.AbstractC0542a
    public final boolean i(View view) {
        WeakReference weakReference = this.f1990V;
        return (weakReference == null || view != weakReference.get() || this.f1980L == 3) ? false : true;
    }

    @Override // y.AbstractC0542a
    public final void j(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        boolean z2 = this.f1979K;
        if (i3 == 1) {
            return;
        }
        WeakReference weakReference = this.f1990V;
        if (view2 != (weakReference != null ? (View) weakReference.get() : null)) {
            return;
        }
        int top = view.getTop();
        int i4 = top - i2;
        if (i2 > 0) {
            if (i4 < x()) {
                int iX = top - x();
                iArr[1] = iX;
                WeakHashMap weakHashMap = S.f493a;
                view.offsetTopAndBottom(-iX);
                C(3);
            } else {
                if (!z2) {
                    return;
                }
                iArr[1] = i2;
                WeakHashMap weakHashMap2 = S.f493a;
                view.offsetTopAndBottom(-i2);
                C(1);
            }
        } else if (i2 < 0 && !view2.canScrollVertically(-1)) {
            int i5 = this.G;
            if (i4 > i5 && !this.f1977I) {
                int i6 = top - i5;
                iArr[1] = i6;
                WeakHashMap weakHashMap3 = S.f493a;
                view.offsetTopAndBottom(-i6);
                C(4);
            } else {
                if (!z2) {
                    return;
                }
                iArr[1] = i2;
                WeakHashMap weakHashMap4 = S.f493a;
                view.offsetTopAndBottom(-i2);
                C(1);
            }
        }
        u(view.getTop());
        this.f1983O = i2;
        this.f1984P = true;
    }

    @Override // y.AbstractC0542a
    public final void k(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
    }

    @Override // y.AbstractC0542a
    public final void m(View view, Parcelable parcelable) {
        h hVar = (h) parcelable;
        int i = this.f1995a;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.f2001e = hVar.d;
            }
            if (i == -1 || (i & 2) == 2) {
                this.f1997b = hVar.f295e;
            }
            if (i == -1 || (i & 4) == 4) {
                this.f1977I = hVar.f296f;
            }
            if (i == -1 || (i & 8) == 8) {
                this.f1978J = hVar.f297g;
            }
        }
        int i2 = hVar.f294c;
        if (i2 == 1 || i2 == 2) {
            this.f1980L = 4;
        } else {
            this.f1980L = i2;
        }
    }

    @Override // y.AbstractC0542a
    public final Parcelable n(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new h(this);
    }

    @Override // y.AbstractC0542a
    public final boolean o(View view, int i, int i2) {
        this.f1983O = 0;
        this.f1984P = false;
        return (i & 2) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    @Override // y.AbstractC0542a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p(android.view.View r4, android.view.View r5, int r6) {
        /*
            r3 = this;
            int r6 = r4.getTop()
            int r0 = r3.x()
            r1 = 3
            if (r6 != r0) goto Lf
            r3.C(r1)
            return
        Lf:
            java.lang.ref.WeakReference r6 = r3.f1990V
            if (r6 == 0) goto Lb5
            java.lang.Object r6 = r6.get()
            if (r5 != r6) goto Lb5
            boolean r5 = r3.f1984P
            if (r5 != 0) goto L1f
            goto Lb5
        L1f:
            int r5 = r3.f1983O
            r6 = 6
            if (r5 <= 0) goto L34
            boolean r5 = r3.f1997b
            if (r5 == 0) goto L2a
            goto Laf
        L2a:
            int r5 = r4.getTop()
            int r0 = r3.f1974E
            if (r5 <= r0) goto Laf
            goto Lae
        L34:
            boolean r5 = r3.f1977I
            if (r5 == 0) goto L55
            android.view.VelocityTracker r5 = r3.f1992X
            if (r5 != 0) goto L3e
            r5 = 0
            goto L4d
        L3e:
            r0 = 1000(0x3e8, float:1.401E-42)
            float r2 = r3.f1998c
            r5.computeCurrentVelocity(r0, r2)
            android.view.VelocityTracker r5 = r3.f1992X
            int r0 = r3.f1993Y
            float r5 = r5.getYVelocity(r0)
        L4d:
            boolean r5 = r3.D(r4, r5)
            if (r5 == 0) goto L55
            r1 = 5
            goto Laf
        L55:
            int r5 = r3.f1983O
            r0 = 4
            if (r5 != 0) goto L93
            int r5 = r4.getTop()
            boolean r2 = r3.f1997b
            if (r2 == 0) goto L74
            int r6 = r3.f1973D
            int r6 = r5 - r6
            int r6 = java.lang.Math.abs(r6)
            int r2 = r3.G
            int r5 = r5 - r2
            int r5 = java.lang.Math.abs(r5)
            if (r6 >= r5) goto L97
            goto Laf
        L74:
            int r2 = r3.f1974E
            if (r5 >= r2) goto L83
            int r0 = r3.G
            int r0 = r5 - r0
            int r0 = java.lang.Math.abs(r0)
            if (r5 >= r0) goto Lae
            goto Laf
        L83:
            int r1 = r5 - r2
            int r1 = java.lang.Math.abs(r1)
            int r2 = r3.G
            int r5 = r5 - r2
            int r5 = java.lang.Math.abs(r5)
            if (r1 >= r5) goto L97
            goto Lae
        L93:
            boolean r5 = r3.f1997b
            if (r5 == 0) goto L99
        L97:
            r1 = r0
            goto Laf
        L99:
            int r5 = r4.getTop()
            int r1 = r3.f1974E
            int r1 = r5 - r1
            int r1 = java.lang.Math.abs(r1)
            int r2 = r3.G
            int r5 = r5 - r2
            int r5 = java.lang.Math.abs(r5)
            if (r1 >= r5) goto L97
        Lae:
            r1 = r6
        Laf:
            r5 = 0
            r3.E(r4, r1, r5)
            r3.f1984P = r5
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.p(android.view.View, android.view.View, int):void");
    }

    @Override // y.AbstractC0542a
    public final boolean q(View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i = this.f1980L;
        if (i == 1 && actionMasked == 0) {
            return true;
        }
        e eVar = this.f1981M;
        if (eVar != null && (this.f1979K || i == 1)) {
            eVar.j(motionEvent);
        }
        if (actionMasked == 0) {
            this.f1993Y = -1;
            this.f1994Z = -1;
            VelocityTracker velocityTracker = this.f1992X;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f1992X = null;
            }
        }
        if (this.f1992X == null) {
            this.f1992X = VelocityTracker.obtain();
        }
        this.f1992X.addMovement(motionEvent);
        if (this.f1981M != null && ((this.f1979K || this.f1980L == 1) && actionMasked == 2 && !this.f1982N)) {
            float fAbs = Math.abs(this.f1994Z - motionEvent.getY());
            e eVar2 = this.f1981M;
            if (fAbs > eVar2.f828b) {
                eVar2.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f1982N;
    }

    public final void r() {
        int iT = t();
        if (this.f1997b) {
            this.G = Math.max(this.f1988T - iT, this.f1973D);
        } else {
            this.G = this.f1988T - iT;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float s() {
        /*
            r5 = this;
            T0.g r0 = r5.i
            r1 = 0
            if (r0 == 0) goto L79
            java.lang.ref.WeakReference r0 = r5.f1989U
            if (r0 == 0) goto L79
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto L79
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r0 < r2) goto L79
            java.lang.ref.WeakReference r0 = r5.f1989U
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            boolean r2 = r5.z()
            if (r2 == 0) goto L79
            android.view.WindowInsets r0 = r0.getRootWindowInsets()
            if (r0 == 0) goto L79
            T0.g r2 = r5.i
            T0.f r3 = r2.f865a
            T0.k r3 = r3.f851a
            T0.c r3 = r3.f895e
            android.graphics.RectF r2 = r2.f()
            float r2 = r3.a(r2)
            android.view.RoundedCorner r3 = D0.a.h(r0)
            if (r3 == 0) goto L4e
            int r3 = D0.a.c(r3)
            float r3 = (float) r3
            int r4 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r4 <= 0) goto L4e
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 <= 0) goto L4e
            float r3 = r3 / r2
            goto L4f
        L4e:
            r3 = r1
        L4f:
            T0.g r5 = r5.i
            T0.f r2 = r5.f865a
            T0.k r2 = r2.f851a
            T0.c r2 = r2.f896f
            android.graphics.RectF r5 = r5.f()
            float r5 = r2.a(r5)
            android.view.RoundedCorner r0 = D0.a.m(r0)
            if (r0 == 0) goto L74
            int r0 = D0.a.c(r0)
            float r0 = (float) r0
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 <= 0) goto L74
            int r2 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r2 <= 0) goto L74
            float r1 = r0 / r5
        L74:
            float r5 = java.lang.Math.max(r3, r1)
            return r5
        L79:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.s():float");
    }

    public final int t() {
        int iMin;
        int i;
        int i2;
        if (this.f2002f) {
            iMin = Math.min(Math.max(this.f2003g, this.f1988T - ((this.f1987S * 9) / 16)), this.f1986R);
            i = this.f2016v;
        } else {
            if (!this.f2008n && !this.f2009o && (i2 = this.f2007m) > 0) {
                return Math.max(this.f2001e, i2 + this.h);
            }
            iMin = this.f2001e;
            i = this.f2016v;
        }
        return iMin + i;
    }

    public final void u(int i) {
        if (((View) this.f1989U.get()) != null) {
            ArrayList arrayList = this.f1991W;
            if (arrayList.isEmpty()) {
                return;
            }
            int i2 = this.G;
            if (i <= i2 && i2 != x()) {
                x();
            }
            if (arrayList.size() <= 0) {
                return;
            }
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    public final int x() {
        if (this.f1997b) {
            return this.f1973D;
        }
        return Math.max(this.f1972C, this.f2012r ? 0 : this.f2017w);
    }

    public final int y(int i) {
        if (i == 3) {
            return x();
        }
        if (i == 4) {
            return this.G;
        }
        if (i == 5) {
            return this.f1988T;
        }
        if (i == 6) {
            return this.f1974E;
        }
        throw new IllegalArgumentException(D.f.b("Invalid state to get top offset: ", i));
    }

    public final boolean z() {
        WeakReference weakReference = this.f1989U;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.f1989U.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        int i2 = 0;
        this.f1995a = 0;
        this.f1997b = true;
        this.f2005k = -1;
        this.f2006l = -1;
        this.f1970A = new j(this);
        this.f1975F = 0.5f;
        this.f1976H = -1.0f;
        this.f1979K = true;
        this.f1980L = 4;
        this.f1985Q = 0.1f;
        this.f1991W = new ArrayList();
        this.f1994Z = -1;
        this.f1999c0 = new SparseIntArray();
        this.f2000d0 = new D0.e(this, i2);
        this.h = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0539a.f4342c);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f2004j = i.x(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            this.f2019y = k.b(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).a();
        }
        k kVar = this.f2019y;
        if (kVar != null) {
            g gVar = new g(kVar);
            this.i = gVar;
            gVar.h(context);
            ColorStateList colorStateList = this.f2004j;
            if (colorStateList != null) {
                this.i.j(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.i.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(s(), 1.0f);
        this.f1971B = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f1971B.addUpdateListener(new c(i2, this));
        this.f1976H = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.f2005k = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.f2006l = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(9);
        if (typedValuePeekValue != null && (i = typedValuePeekValue.data) == -1) {
            A(i);
        } else {
            A(typedArrayObtainStyledAttributes.getDimensionPixelSize(9, -1));
        }
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(8, false);
        if (this.f1977I != z2) {
            this.f1977I = z2;
            if (!z2 && this.f1980L == 5) {
                B(4);
            }
            F();
        }
        this.f2008n = typedArrayObtainStyledAttributes.getBoolean(13, false);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        if (this.f1997b != z3) {
            this.f1997b = z3;
            if (this.f1989U != null) {
                r();
            }
            C((this.f1997b && this.f1980L == 6) ? 3 : this.f1980L);
            G(this.f1980L, true);
            F();
        }
        this.f1978J = typedArrayObtainStyledAttributes.getBoolean(12, false);
        this.f1979K = typedArrayObtainStyledAttributes.getBoolean(4, true);
        this.f1995a = typedArrayObtainStyledAttributes.getInt(10, 0);
        float f2 = typedArrayObtainStyledAttributes.getFloat(7, 0.5f);
        if (f2 > 0.0f && f2 < 1.0f) {
            this.f1975F = f2;
            if (this.f1989U != null) {
                this.f1974E = (int) ((1.0f - f2) * this.f1988T);
            }
            TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(5);
            if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
                int i3 = typedValuePeekValue2.data;
                if (i3 >= 0) {
                    this.f1972C = i3;
                    G(this.f1980L, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            } else {
                int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0);
                if (dimensionPixelOffset >= 0) {
                    this.f1972C = dimensionPixelOffset;
                    G(this.f1980L, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            }
            this.d = typedArrayObtainStyledAttributes.getInt(11, 500);
            this.f2009o = typedArrayObtainStyledAttributes.getBoolean(17, false);
            this.f2010p = typedArrayObtainStyledAttributes.getBoolean(18, false);
            this.f2011q = typedArrayObtainStyledAttributes.getBoolean(19, false);
            this.f2012r = typedArrayObtainStyledAttributes.getBoolean(20, true);
            this.f2013s = typedArrayObtainStyledAttributes.getBoolean(14, false);
            this.f2014t = typedArrayObtainStyledAttributes.getBoolean(15, false);
            this.f2015u = typedArrayObtainStyledAttributes.getBoolean(16, false);
            this.f2018x = typedArrayObtainStyledAttributes.getBoolean(23, true);
            typedArrayObtainStyledAttributes.recycle();
            this.f1998c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }
}
