package androidx.coordinatorlayout.widget;

import B.a;
import E.b;
import K.c;
import L.C0187q;
import L.E;
import L.G;
import L.InterfaceC0185o;
import L.InterfaceC0186p;
import L.S;
import L.u0;
import M0.n;
import U.v;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.os.SystemClock;
import android.support.v4.view.GravityCompat;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.camera.com.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import o.j;
import x.AbstractC0540a;
import y.AbstractC0542a;
import y.AbstractC0548g;
import y.C0545d;
import y.C0547f;
import y.InterfaceC0543b;
import y.ViewGroupOnHierarchyChangeListenerC0544c;
import y.ViewTreeObserverOnPreDrawListenerC0546e;

/* JADX INFO: loaded from: classes2.dex */
public class CoordinatorLayout extends ViewGroup implements InterfaceC0185o, InterfaceC0186p {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f1665t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Class[] f1666u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final ThreadLocal f1667v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final n f1668w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final c f1669x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f1671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1672c;
    public final ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f1673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f1674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1675g;
    public boolean h;
    public final int[] i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f1676j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f1677k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ViewTreeObserverOnPreDrawListenerC0546e f1678l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1679m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public u0 f1680n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1681o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f1682p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ViewGroup.OnHierarchyChangeListener f1683q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public A0.c f1684r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0187q f1685s;

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        f1665t = r0 != null ? r0.getName() : null;
        f1668w = new n(3);
        f1666u = new Class[]{Context.class, AttributeSet.class};
        f1667v = new ThreadLocal();
        f1669x = new c(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.coordinatorLayoutStyle);
        this.f1670a = new ArrayList();
        this.f1671b = new v(5);
        this.f1672c = new ArrayList();
        this.d = new ArrayList();
        this.f1673e = new int[2];
        this.f1674f = new int[2];
        this.f1685s = new C0187q();
        int[] iArr = AbstractC0540a.f4377a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.coordinatorLayoutStyle, 0);
        saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, R.attr.coordinatorLayoutStyle, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            this.i = intArray;
            float f2 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i = 0; i < length; i++) {
                this.i[i] = (int) (r11[i] * f2);
            }
        }
        this.f1682p = typedArrayObtainStyledAttributes.getDrawable(1);
        typedArrayObtainStyledAttributes.recycle();
        w();
        super.setOnHierarchyChangeListener(new ViewGroupOnHierarchyChangeListenerC0544c(this));
        WeakHashMap weakHashMap = S.f493a;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static Rect g() {
        Rect rect = (Rect) f1669x.a();
        return rect == null ? new Rect() : rect;
    }

    public static void l(int i, Rect rect, Rect rect2, C0545d c0545d, int i2, int i3) {
        int i4 = c0545d.f4396c;
        if (i4 == 0) {
            i4 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i4, i);
        int i5 = c0545d.d;
        if ((i5 & 7) == 0) {
            i5 |= GravityCompat.START;
        }
        if ((i5 & android.support.design.R.styleable.AppCompatTheme_windowActionBarOverlay) == 0) {
            i5 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i5, i);
        int i6 = absoluteGravity & 7;
        int i7 = absoluteGravity & android.support.design.R.styleable.AppCompatTheme_windowActionBarOverlay;
        int i8 = absoluteGravity2 & 7;
        int i9 = absoluteGravity2 & android.support.design.R.styleable.AppCompatTheme_windowActionBarOverlay;
        int iWidth = i8 != 1 ? i8 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int iHeight = i9 != 16 ? i9 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i6 == 1) {
            iWidth -= i2 / 2;
        } else if (i6 != 5) {
            iWidth -= i2;
        }
        if (i7 == 16) {
            iHeight -= i3 / 2;
        } else if (i7 != 80) {
            iHeight -= i3;
        }
        rect2.set(iWidth, iHeight, i2 + iWidth, i3 + iHeight);
    }

    public static C0545d n(View view) {
        C0545d c0545d = (C0545d) view.getLayoutParams();
        if (!c0545d.f4395b) {
            InterfaceC0543b interfaceC0543b = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                interfaceC0543b = (InterfaceC0543b) superclass.getAnnotation(InterfaceC0543b.class);
                if (interfaceC0543b != null) {
                    break;
                }
            }
            if (interfaceC0543b != null) {
                try {
                    AbstractC0542a abstractC0542a = (AbstractC0542a) interfaceC0543b.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    AbstractC0542a abstractC0542a2 = c0545d.f4394a;
                    if (abstractC0542a2 != abstractC0542a) {
                        if (abstractC0542a2 != null) {
                            abstractC0542a2.e();
                        }
                        c0545d.f4394a = abstractC0542a;
                        c0545d.f4395b = true;
                        if (abstractC0542a != null) {
                            abstractC0542a.c(c0545d);
                        }
                    }
                } catch (Exception e2) {
                    Log.e("CoordinatorLayout", "Default behavior class " + interfaceC0543b.value().getName() + " could not be instantiated. Did you forget a default constructor?", e2);
                }
            }
            c0545d.f4395b = true;
        }
        return c0545d;
    }

    public static void u(View view, int i) {
        C0545d c0545d = (C0545d) view.getLayoutParams();
        int i2 = c0545d.i;
        if (i2 != i) {
            WeakHashMap weakHashMap = S.f493a;
            view.offsetLeftAndRight(i - i2);
            c0545d.i = i;
        }
    }

    public static void v(View view, int i) {
        C0545d c0545d = (C0545d) view.getLayoutParams();
        int i2 = c0545d.f4400j;
        if (i2 != i) {
            WeakHashMap weakHashMap = S.f493a;
            view.offsetTopAndBottom(i - i2);
            c0545d.f4400j = i;
        }
    }

    @Override // L.InterfaceC0185o
    public final void a(View view, View view2, int i, int i2) {
        C0187q c0187q = this.f1685s;
        if (i2 == 1) {
            c0187q.f560b = i;
        } else {
            c0187q.f559a = i;
        }
        this.f1677k = view2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            ((C0545d) getChildAt(i3).getLayoutParams()).getClass();
        }
    }

    @Override // L.InterfaceC0186p
    public final void b(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        AbstractC0542a abstractC0542a;
        int childCount = getChildCount();
        int iMax = 0;
        int iMax2 = 0;
        boolean z2 = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                C0545d c0545d = (C0545d) childAt.getLayoutParams();
                if (c0545d.a(i5) && (abstractC0542a = c0545d.f4394a) != null) {
                    int[] iArr2 = this.f1673e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC0542a.k(this, childAt, i2, i3, i4, iArr2);
                    iMax = i3 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i4 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z2 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z2) {
            p(1);
        }
    }

    @Override // L.InterfaceC0185o
    public final void c(View view, int i, int i2, int i3, int i4, int i5) {
        b(view, i, i2, i3, i4, 0, this.f1674f);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0545d) && super.checkLayoutParams(layoutParams);
    }

    @Override // L.InterfaceC0185o
    public final void d(View view, int i) {
        C0187q c0187q = this.f1685s;
        if (i == 1) {
            c0187q.f560b = 0;
        } else {
            c0187q.f559a = 0;
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            C0545d c0545d = (C0545d) childAt.getLayoutParams();
            if (c0545d.a(i)) {
                AbstractC0542a abstractC0542a = c0545d.f4394a;
                if (abstractC0542a != null) {
                    abstractC0542a.p(childAt, view, i);
                }
                if (i == 0) {
                    c0545d.f4403m = false;
                } else if (i == 1) {
                    c0545d.f4404n = false;
                }
            }
        }
        this.f1677k = null;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j2) {
        AbstractC0542a abstractC0542a = ((C0545d) view.getLayoutParams()).f4394a;
        if (abstractC0542a != null) {
            abstractC0542a.getClass();
        }
        return super.drawChild(canvas, view, j2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1682p;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    @Override // L.InterfaceC0185o
    public final void e(View view, int i, int i2, int[] iArr, int i3) {
        AbstractC0542a abstractC0542a;
        int childCount = getChildCount();
        boolean z2 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                C0545d c0545d = (C0545d) childAt.getLayoutParams();
                if (c0545d.a(i3) && (abstractC0542a = c0545d.f4394a) != null) {
                    int[] iArr2 = this.f1673e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC0542a.j(this, childAt, view, i, i2, iArr2, i3);
                    iMax = i > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i2 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z2 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z2) {
            p(1);
        }
    }

    @Override // L.InterfaceC0185o
    public final boolean f(View view, View view2, int i, int i2) {
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                C0545d c0545d = (C0545d) childAt.getLayoutParams();
                AbstractC0542a abstractC0542a = c0545d.f4394a;
                if (abstractC0542a != null) {
                    boolean zO = abstractC0542a.o(childAt, i, i2);
                    z2 |= zO;
                    if (i2 == 0) {
                        c0545d.f4403m = zO;
                    } else if (i2 == 1) {
                        c0545d.f4404n = zO;
                    }
                } else if (i2 == 0) {
                    c0545d.f4403m = false;
                } else if (i2 == 1) {
                    c0545d.f4404n = false;
                }
            }
        }
        return z2;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0545d();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0545d(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        s();
        return Collections.unmodifiableList(this.f1670a);
    }

    public final u0 getLastWindowInsets() {
        return this.f1680n;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0187q c0187q = this.f1685s;
        return c0187q.f560b | c0187q.f559a;
    }

    public Drawable getStatusBarBackground() {
        return this.f1682p;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public final void h(C0545d c0545d, Rect rect, int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0545d).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i) - ((ViewGroup.MarginLayoutParams) c0545d).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0545d).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i2) - ((ViewGroup.MarginLayoutParams) c0545d).bottomMargin));
        rect.set(iMax, iMax2, i + iMax, i2 + iMax2);
    }

    public final void i(View view, Rect rect, boolean z2) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z2) {
            k(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public final ArrayList j(View view) {
        j jVar = (j) this.f1671b.f973b;
        int i = jVar.f3688c;
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < i; i2++) {
            ArrayList arrayList2 = (ArrayList) jVar.i(i2);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(jVar.f(i2));
            }
        }
        ArrayList arrayList3 = this.d;
        arrayList3.clear();
        if (arrayList != null) {
            arrayList3.addAll(arrayList);
        }
        return arrayList3;
    }

    public final void k(View view, Rect rect) {
        ThreadLocal threadLocal = AbstractC0548g.f4408a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = AbstractC0548g.f4408a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        AbstractC0548g.a(this, view, matrix);
        ThreadLocal threadLocal3 = AbstractC0548g.f4409b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    public final int m(int i) {
        int[] iArr = this.i;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i);
            return 0;
        }
        if (i >= 0 && i < iArr.length) {
            return iArr[i];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i + " out of range for " + this);
        return 0;
    }

    public final boolean o(View view, int i, int i2) {
        c cVar = f1669x;
        Rect rectG = g();
        k(view, rectG);
        try {
            return rectG.contains(i, i2);
        } finally {
            rectG.setEmpty();
            cVar.c(rectG);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t(false);
        if (this.f1679m) {
            if (this.f1678l == null) {
                this.f1678l = new ViewTreeObserverOnPreDrawListenerC0546e(this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.f1678l);
        }
        if (this.f1680n == null) {
            WeakHashMap weakHashMap = S.f493a;
            if (getFitsSystemWindows()) {
                E.c(this);
            }
        }
        this.h = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t(false);
        if (this.f1679m && this.f1678l != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f1678l);
        }
        View view = this.f1677k;
        if (view != null) {
            d(view, 0);
        }
        this.h = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f1681o || this.f1682p == null) {
            return;
        }
        u0 u0Var = this.f1680n;
        int iD = u0Var != null ? u0Var.d() : 0;
        if (iD > 0) {
            this.f1682p.setBounds(0, 0, getWidth(), iD);
            this.f1682p.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            t(true);
        }
        boolean zR = r(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zR;
        }
        t(true);
        return zR;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        AbstractC0542a abstractC0542a;
        WeakHashMap weakHashMap = S.f493a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList = this.f1670a;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view = (View) arrayList.get(i5);
            if (view.getVisibility() != 8 && ((abstractC0542a = ((C0545d) view.getLayoutParams()).f4394a) == null || !abstractC0542a.g(this, view, layoutDirection))) {
                q(view, layoutDirection);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r28, int r29) {
        /*
            Method dump skipped, instruction units count: 502
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f2, float f3, boolean z2) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C0545d c0545d = (C0545d) childAt.getLayoutParams();
                if (c0545d.a(0)) {
                    AbstractC0542a abstractC0542a = c0545d.f4394a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f2, float f3) {
        AbstractC0542a abstractC0542a;
        int childCount = getChildCount();
        boolean zI = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C0545d c0545d = (C0545d) childAt.getLayoutParams();
                if (c0545d.a(0) && (abstractC0542a = c0545d.f4394a) != null) {
                    zI |= abstractC0542a.i(view);
                }
            }
        }
        return zI;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        e(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        c(view, i, i2, i3, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        a(view, view2, i, 0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof C0547f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0547f c0547f = (C0547f) parcelable;
        super.onRestoreInstanceState(c0547f.f810a);
        SparseArray sparseArray = c0547f.f4407c;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            AbstractC0542a abstractC0542a = n(childAt).f4394a;
            if (id != -1 && abstractC0542a != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                abstractC0542a.m(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableN;
        C0547f c0547f = new C0547f(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            AbstractC0542a abstractC0542a = ((C0545d) childAt.getLayoutParams()).f4394a;
            if (id != -1 && abstractC0542a != null && (parcelableN = abstractC0542a.n(childAt)) != null) {
                sparseArray.append(id, parcelableN);
            }
        }
        c0547f.f4407c = sparseArray;
        return c0547f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return f(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        d(view, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015 A[PHI: r3
  0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0022, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r1.getActionMasked()
            android.view.View r3 = r0.f1676j
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L17
            boolean r3 = r0.r(r1, r4)
            if (r3 == 0) goto L15
            goto L18
        L15:
            r6 = r5
            goto L2a
        L17:
            r3 = r5
        L18:
            android.view.View r6 = r0.f1676j
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            y.d r6 = (y.C0545d) r6
            y.a r6 = r6.f4394a
            if (r6 == 0) goto L15
            android.view.View r7 = r0.f1676j
            boolean r6 = r6.q(r7, r1)
        L2a:
            android.view.View r7 = r0.f1676j
            r8 = 0
            if (r7 != 0) goto L35
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L48
        L35:
            if (r3 == 0) goto L48
            long r9 = android.os.SystemClock.uptimeMillis()
            r13 = 3
            r14 = 0
            r15 = 0
            r16 = 0
            r11 = r9
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L48:
            if (r8 == 0) goto L4d
            r8.recycle()
        L4d:
            if (r2 == r4) goto L54
            r1 = 3
            if (r2 != r1) goto L53
            goto L54
        L53:
            return r6
        L54:
            r0.t(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0047 A[EDGE_INSN: B:133:0x0047->B:10:0x0047 BREAK  A[LOOP:2: B:119:0x02ad->B:124:0x02c4], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p(int r25) {
        /*
            Method dump skipped, instruction units count: 744
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.p(int):void");
    }

    public final void q(View view, int i) {
        Rect rectG;
        Rect rectG2;
        C0545d c0545d = (C0545d) view.getLayoutParams();
        View view2 = c0545d.f4401k;
        if (view2 == null && c0545d.f4398f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        c cVar = f1669x;
        if (view2 != null) {
            rectG = g();
            rectG2 = g();
            try {
                k(view2, rectG);
                C0545d c0545d2 = (C0545d) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                l(i, rectG, rectG2, c0545d2, measuredWidth, measuredHeight);
                h(c0545d2, rectG2, measuredWidth, measuredHeight);
                view.layout(rectG2.left, rectG2.top, rectG2.right, rectG2.bottom);
                return;
            } finally {
                rectG.setEmpty();
                cVar.c(rectG);
                rectG2.setEmpty();
                cVar.c(rectG2);
            }
        }
        int i2 = c0545d.f4397e;
        if (i2 < 0) {
            C0545d c0545d3 = (C0545d) view.getLayoutParams();
            rectG = g();
            rectG.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0545d3).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0545d3).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c0545d3).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c0545d3).bottomMargin);
            if (this.f1680n != null) {
                WeakHashMap weakHashMap = S.f493a;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    rectG.left = this.f1680n.b() + rectG.left;
                    rectG.top = this.f1680n.d() + rectG.top;
                    rectG.right -= this.f1680n.c();
                    rectG.bottom -= this.f1680n.a();
                }
            }
            rectG2 = g();
            int i3 = c0545d3.f4396c;
            if ((i3 & 7) == 0) {
                i3 |= GravityCompat.START;
            }
            if ((i3 & android.support.design.R.styleable.AppCompatTheme_windowActionBarOverlay) == 0) {
                i3 |= 48;
            }
            Gravity.apply(i3, view.getMeasuredWidth(), view.getMeasuredHeight(), rectG, rectG2, i);
            view.layout(rectG2.left, rectG2.top, rectG2.right, rectG2.bottom);
            return;
        }
        C0545d c0545d4 = (C0545d) view.getLayoutParams();
        int i4 = c0545d4.f4396c;
        if (i4 == 0) {
            i4 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i4, i);
        int i5 = absoluteGravity & 7;
        int i6 = absoluteGravity & android.support.design.R.styleable.AppCompatTheme_windowActionBarOverlay;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i == 1) {
            i2 = width - i2;
        }
        int iM = m(i2) - measuredWidth2;
        if (i5 == 1) {
            iM += measuredWidth2 / 2;
        } else if (i5 == 5) {
            iM += measuredWidth2;
        }
        int i7 = i6 != 16 ? i6 != 80 ? 0 : measuredHeight2 : measuredHeight2 / 2;
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0545d4).leftMargin, Math.min(iM, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) c0545d4).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0545d4).topMargin, Math.min(i7, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) c0545d4).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth2 + iMax, measuredHeight2 + iMax2);
    }

    public final boolean r(MotionEvent motionEvent, int i) {
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.f1672c;
        arrayList.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i2 = childCount - 1; i2 >= 0; i2--) {
            arrayList.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i2) : i2));
        }
        n nVar = f1668w;
        if (nVar != null) {
            Collections.sort(arrayList, nVar);
        }
        int size = arrayList.size();
        MotionEvent motionEventObtain = null;
        boolean zF = false;
        for (int i3 = 0; i3 < size; i3++) {
            View view = (View) arrayList.get(i3);
            AbstractC0542a abstractC0542a = ((C0545d) view.getLayoutParams()).f4394a;
            if (zF && actionMasked != 0) {
                if (abstractC0542a != null) {
                    if (motionEventObtain == null) {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    }
                    if (i == 0) {
                        abstractC0542a.f(this, view, motionEventObtain);
                    } else if (i == 1) {
                        abstractC0542a.q(view, motionEventObtain);
                    }
                }
            } else if (!zF && abstractC0542a != null) {
                if (i == 0) {
                    zF = abstractC0542a.f(this, view, motionEvent);
                } else if (i == 1) {
                    zF = abstractC0542a.q(view, motionEvent);
                }
                if (zF) {
                    this.f1676j = view;
                }
            }
        }
        arrayList.clear();
        return zF;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        AbstractC0542a abstractC0542a = ((C0545d) view.getLayoutParams()).f4394a;
        if (abstractC0542a != null) {
            abstractC0542a.l(this, view);
        }
        return super.requestChildRectangleOnScreen(view, rect, z2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z2) {
        super.requestDisallowInterceptTouchEvent(z2);
        if (!z2 || this.f1675g) {
            return;
        }
        t(false);
        this.f1675g = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s() {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.s():void");
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z2) {
        super.setFitsSystemWindows(z2);
        w();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f1683q = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f1682p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f1682p = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f1682p.setState(getDrawableState());
                }
                Drawable drawable3 = this.f1682p;
                WeakHashMap weakHashMap = S.f493a;
                b.b(drawable3, getLayoutDirection());
                this.f1682p.setVisible(getVisibility() == 0, false);
                this.f1682p.setCallback(this);
            }
            WeakHashMap weakHashMap2 = S.f493a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i) {
        setStatusBarBackground(new ColorDrawable(i));
    }

    public void setStatusBarBackgroundResource(int i) {
        setStatusBarBackground(i != 0 ? a.b(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z2 = i == 0;
        Drawable drawable = this.f1682p;
        if (drawable == null || drawable.isVisible() == z2) {
            return;
        }
        this.f1682p.setVisible(z2, false);
    }

    public final void t(boolean z2) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            AbstractC0542a abstractC0542a = ((C0545d) childAt.getLayoutParams()).f4394a;
            if (abstractC0542a != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z2) {
                    abstractC0542a.f(this, childAt, motionEventObtain);
                } else {
                    abstractC0542a.q(childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            ((C0545d) getChildAt(i2).getLayoutParams()).getClass();
        }
        this.f1676j = null;
        this.f1675g = false;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1682p;
    }

    public final void w() {
        WeakHashMap weakHashMap = S.f493a;
        if (!getFitsSystemWindows()) {
            G.u(this, null);
            return;
        }
        if (this.f1684r == null) {
            this.f1684r = new A0.c(27, this);
        }
        G.u(this, this.f1684r);
        setSystemUiVisibility(1280);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0545d ? new C0545d((C0545d) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0545d((ViewGroup.MarginLayoutParams) layoutParams) : new C0545d(layoutParams);
    }
}
