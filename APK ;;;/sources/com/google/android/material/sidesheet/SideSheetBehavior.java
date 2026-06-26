package com.google.android.material.sidesheet;

import C.p;
import D0.j;
import L.G;
import L.L;
import L.S;
import M.f;
import N.a;
import T.e;
import T0.g;
import T0.k;
import U.t;
import U0.c;
import Z0.i;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.camera.com.R;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import w0.AbstractC0539a;
import y.AbstractC0542a;
import y.C0545d;

/* JADX INFO: loaded from: classes2.dex */
public class SideSheetBehavior<V extends View> extends AbstractC0542a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t f2160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f2161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f2162c;
    public final k d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f2163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f2164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f2165g;
    public int h;
    public e i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2166j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f2167k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2168l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2169m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2170n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2171o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public WeakReference f2172p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public WeakReference f2173q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f2174r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public VelocityTracker f2175s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f2176t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final LinkedHashSet f2177u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final D0.e f2178v;

    public SideSheetBehavior() {
        this.f2163e = new j(this);
        this.f2165g = true;
        this.h = 5;
        this.f2167k = 0.1f;
        this.f2174r = -1;
        this.f2177u = new LinkedHashSet();
        this.f2178v = new D0.e(this, 1);
    }

    @Override // y.AbstractC0542a
    public final void c(C0545d c0545d) {
        this.f2172p = null;
        this.i = null;
    }

    @Override // y.AbstractC0542a
    public final void e() {
        this.f2172p = null;
        this.i = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    @Override // y.AbstractC0542a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean f(androidx.coordinatorlayout.widget.CoordinatorLayout r3, android.view.View r4, android.view.MotionEvent r5) {
        /*
            r2 = this;
            boolean r3 = r4.isShown()
            r0 = 1
            r1 = 0
            if (r3 != 0) goto L10
            java.util.WeakHashMap r3 = L.S.f493a
            java.lang.CharSequence r3 = L.L.b(r4)
            if (r3 == 0) goto L59
        L10:
            boolean r3 = r2.f2165g
            if (r3 == 0) goto L59
            int r3 = r5.getActionMasked()
            if (r3 != 0) goto L24
            android.view.VelocityTracker r4 = r2.f2175s
            if (r4 == 0) goto L24
            r4.recycle()
            r4 = 0
            r2.f2175s = r4
        L24:
            android.view.VelocityTracker r4 = r2.f2175s
            if (r4 != 0) goto L2e
            android.view.VelocityTracker r4 = android.view.VelocityTracker.obtain()
            r2.f2175s = r4
        L2e:
            android.view.VelocityTracker r4 = r2.f2175s
            r4.addMovement(r5)
            if (r3 == 0) goto L42
            if (r3 == r0) goto L3b
            r4 = 3
            if (r3 == r4) goto L3b
            goto L49
        L3b:
            boolean r3 = r2.f2166j
            if (r3 == 0) goto L49
            r2.f2166j = r1
            return r1
        L42:
            float r3 = r5.getX()
            int r3 = (int) r3
            r2.f2176t = r3
        L49:
            boolean r3 = r2.f2166j
            if (r3 != 0) goto L58
            T.e r2 = r2.i
            if (r2 == 0) goto L58
            boolean r2 = r2.p(r5)
            if (r2 == 0) goto L58
            return r0
        L58:
            return r1
        L59:
            r2.f2166j = r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.sidesheet.SideSheetBehavior.f(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // y.AbstractC0542a
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, int i) {
        View view2;
        View view3;
        int i2;
        View viewFindViewById;
        int iC = 0;
        int i3 = 1;
        g gVar = this.f2161b;
        WeakHashMap weakHashMap = S.f493a;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.f2172p == null) {
            this.f2172p = new WeakReference(view);
            Context context = view.getContext();
            i.c0(context, R.attr.motionEasingStandardDecelerateInterpolator, a.b(0.0f, 0.0f, 0.0f, 1.0f));
            i.b0(context, R.attr.motionDurationMedium2, 300);
            i.b0(context, R.attr.motionDurationShort3, 150);
            i.b0(context, R.attr.motionDurationShort2, 100);
            Resources resources = view.getResources();
            resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
            resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
            resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_y_distance);
            if (gVar != null) {
                view.setBackground(gVar);
                float fI = this.f2164f;
                if (fI == -1.0f) {
                    fI = G.i(view);
                }
                gVar.i(fI);
            } else {
                ColorStateList colorStateList = this.f2162c;
                if (colorStateList != null) {
                    G.q(view, colorStateList);
                }
            }
            int i4 = this.h == 5 ? 4 : 0;
            if (view.getVisibility() != i4) {
                view.setVisibility(i4);
            }
            u();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            if (L.b(view) == null) {
                S.i(view, view.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        int i5 = Gravity.getAbsoluteGravity(((C0545d) view.getLayoutParams()).f4396c, i) == 3 ? 1 : 0;
        t tVar = this.f2160a;
        if (tVar == null || tVar.F() != i5) {
            k kVar = this.d;
            C0545d c0545d = null;
            if (i5 == 0) {
                this.f2160a = new U0.a(this, i3);
                if (kVar != null) {
                    WeakReference weakReference = this.f2172p;
                    if (weakReference != null && (view3 = (View) weakReference.get()) != null && (view3.getLayoutParams() instanceof C0545d)) {
                        c0545d = (C0545d) view3.getLayoutParams();
                    }
                    if (c0545d == null || ((ViewGroup.MarginLayoutParams) c0545d).rightMargin <= 0) {
                        T0.j jVarE = kVar.e();
                        jVarE.f887f = new T0.a(0.0f);
                        jVarE.f888g = new T0.a(0.0f);
                        k kVarA = jVarE.a();
                        if (gVar != null) {
                            gVar.setShapeAppearanceModel(kVarA);
                        }
                    }
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalArgumentException("Invalid sheet edge position value: " + i5 + ". Must be 0 or 1.");
                }
                this.f2160a = new U0.a(this, iC);
                if (kVar != null) {
                    WeakReference weakReference2 = this.f2172p;
                    if (weakReference2 != null && (view2 = (View) weakReference2.get()) != null && (view2.getLayoutParams() instanceof C0545d)) {
                        c0545d = (C0545d) view2.getLayoutParams();
                    }
                    if (c0545d == null || ((ViewGroup.MarginLayoutParams) c0545d).leftMargin <= 0) {
                        T0.j jVarE2 = kVar.e();
                        jVarE2.f886e = new T0.a(0.0f);
                        jVarE2.h = new T0.a(0.0f);
                        k kVarA2 = jVarE2.a();
                        if (gVar != null) {
                            gVar.setShapeAppearanceModel(kVarA2);
                        }
                    }
                }
            }
        }
        if (this.i == null) {
            this.i = new e(coordinatorLayout.getContext(), coordinatorLayout, this.f2178v);
        }
        int iC2 = this.f2160a.C(view);
        coordinatorLayout.q(view, i);
        this.f2169m = coordinatorLayout.getWidth();
        this.f2170n = this.f2160a.D(coordinatorLayout);
        this.f2168l = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f2171o = marginLayoutParams != null ? this.f2160a.j(marginLayoutParams) : 0;
        int i6 = this.h;
        if (i6 == 1 || i6 == 2) {
            iC = iC2 - this.f2160a.C(view);
        } else if (i6 != 3) {
            if (i6 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.h);
            }
            iC = this.f2160a.x();
        }
        view.offsetLeftAndRight(iC);
        if (this.f2173q == null && (i2 = this.f2174r) != -1 && (viewFindViewById = coordinatorLayout.findViewById(i2)) != null) {
            this.f2173q = new WeakReference(viewFindViewById);
        }
        Iterator it = this.f2177u.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
        }
        return true;
    }

    @Override // y.AbstractC0542a
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // y.AbstractC0542a
    public final void m(View view, Parcelable parcelable) {
        int i = ((c) parcelable).f990c;
        if (i == 1 || i == 2) {
            i = 5;
        }
        this.h = i;
    }

    @Override // y.AbstractC0542a
    public final Parcelable n(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new c(this);
    }

    @Override // y.AbstractC0542a
    public final boolean q(View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.h == 1 && actionMasked == 0) {
            return true;
        }
        if (s()) {
            this.i.j(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.f2175s) != null) {
            velocityTracker.recycle();
            this.f2175s = null;
        }
        if (this.f2175s == null) {
            this.f2175s = VelocityTracker.obtain();
        }
        this.f2175s.addMovement(motionEvent);
        if (s() && actionMasked == 2 && !this.f2166j && s()) {
            float fAbs = Math.abs(this.f2176t - motionEvent.getX());
            e eVar = this.i;
            if (fAbs > eVar.f828b) {
                eVar.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f2166j;
    }

    public final void r(int i) {
        View view;
        if (this.h == i) {
            return;
        }
        this.h = i;
        WeakReference weakReference = this.f2172p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i2 = this.h == 5 ? 4 : 0;
        if (view.getVisibility() != i2) {
            view.setVisibility(i2);
        }
        Iterator it = this.f2177u.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        u();
    }

    public final boolean s() {
        if (this.i != null) {
            return this.f2165g || this.h == 1;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        if (r1.o(r0, r3.getTop()) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        if (r3 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        r(2);
        r2.f2163e.a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t(android.view.View r3, int r4, boolean r5) {
        /*
            r2 = this;
            r0 = 3
            if (r4 == r0) goto L19
            r0 = 5
            if (r4 != r0) goto Ld
            U.t r0 = r2.f2160a
            int r0 = r0.x()
            goto L1f
        Ld:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Invalid state to get outer edge offset: "
            java.lang.String r3 = D.f.b(r3, r4)
            r2.<init>(r3)
            throw r2
        L19:
            U.t r0 = r2.f2160a
            int r0 = r0.v()
        L1f:
            T.e r1 = r2.i
            if (r1 == 0) goto L57
            if (r5 == 0) goto L30
            int r3 = r3.getTop()
            boolean r3 = r1.o(r0, r3)
            if (r3 == 0) goto L57
            goto L4d
        L30:
            int r5 = r3.getTop()
            r1.f841r = r3
            r3 = -1
            r1.f829c = r3
            r3 = 0
            boolean r3 = r1.h(r0, r5, r3, r3)
            if (r3 != 0) goto L4b
            int r5 = r1.f827a
            if (r5 != 0) goto L4b
            android.view.View r5 = r1.f841r
            if (r5 == 0) goto L4b
            r5 = 0
            r1.f841r = r5
        L4b:
            if (r3 == 0) goto L57
        L4d:
            r3 = 2
            r2.r(r3)
            D0.j r2 = r2.f2163e
            r2.a(r4)
            return
        L57:
            r2.r(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.sidesheet.SideSheetBehavior.t(android.view.View, int, boolean):void");
    }

    public final void u() {
        View view;
        WeakReference weakReference = this.f2172p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        S.f(view, 262144);
        S.d(view, 0);
        S.f(view, 1048576);
        S.d(view, 0);
        final int i = 5;
        if (this.h != 5) {
            S.g(view, f.f592j, new M.t() { // from class: U0.b
                @Override // M.t
                public final boolean j(View view2) {
                    SideSheetBehavior sideSheetBehavior = this.f988a;
                    sideSheetBehavior.getClass();
                    int i2 = i;
                    if (i2 == 1 || i2 == 2) {
                        StringBuilder sb = new StringBuilder("STATE_");
                        sb.append(i2 == 1 ? "DRAGGING" : "SETTLING");
                        sb.append(" should not be set externally.");
                        throw new IllegalArgumentException(sb.toString());
                    }
                    WeakReference weakReference2 = sideSheetBehavior.f2172p;
                    if (weakReference2 == null || weakReference2.get() == null) {
                        sideSheetBehavior.r(i2);
                        return true;
                    }
                    View view3 = (View) sideSheetBehavior.f2172p.get();
                    p pVar = new p(sideSheetBehavior, i2, 1);
                    ViewParent parent = view3.getParent();
                    if (parent != null && parent.isLayoutRequested()) {
                        WeakHashMap weakHashMap = S.f493a;
                        if (view3.isAttachedToWindow()) {
                            view3.post(pVar);
                            return true;
                        }
                    }
                    pVar.run();
                    return true;
                }
            });
        }
        final int i2 = 3;
        if (this.h != 3) {
            S.g(view, f.h, new M.t() { // from class: U0.b
                @Override // M.t
                public final boolean j(View view2) {
                    SideSheetBehavior sideSheetBehavior = this.f988a;
                    sideSheetBehavior.getClass();
                    int i22 = i2;
                    if (i22 == 1 || i22 == 2) {
                        StringBuilder sb = new StringBuilder("STATE_");
                        sb.append(i22 == 1 ? "DRAGGING" : "SETTLING");
                        sb.append(" should not be set externally.");
                        throw new IllegalArgumentException(sb.toString());
                    }
                    WeakReference weakReference2 = sideSheetBehavior.f2172p;
                    if (weakReference2 == null || weakReference2.get() == null) {
                        sideSheetBehavior.r(i22);
                        return true;
                    }
                    View view3 = (View) sideSheetBehavior.f2172p.get();
                    p pVar = new p(sideSheetBehavior, i22, 1);
                    ViewParent parent = view3.getParent();
                    if (parent != null && parent.isLayoutRequested()) {
                        WeakHashMap weakHashMap = S.f493a;
                        if (view3.isAttachedToWindow()) {
                            view3.post(pVar);
                            return true;
                        }
                    }
                    pVar.run();
                    return true;
                }
            });
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        this.f2163e = new j(this);
        this.f2165g = true;
        this.h = 5;
        this.f2167k = 0.1f;
        this.f2174r = -1;
        this.f2177u = new LinkedHashSet();
        this.f2178v = new D0.e(this, 1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0539a.f4334A);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f2162c = i.x(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.d = k.b(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).a();
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, -1);
            this.f2174r = resourceId;
            WeakReference weakReference = this.f2173q;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f2173q = null;
            WeakReference weakReference2 = this.f2172p;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1) {
                    WeakHashMap weakHashMap = S.f493a;
                    if (view.isLaidOut()) {
                        view.requestLayout();
                    }
                }
            }
        }
        k kVar = this.d;
        if (kVar != null) {
            g gVar = new g(kVar);
            this.f2161b = gVar;
            gVar.h(context);
            ColorStateList colorStateList = this.f2162c;
            if (colorStateList != null) {
                this.f2161b.j(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f2161b.setTint(typedValue.data);
            }
        }
        this.f2164f = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        this.f2165g = typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
