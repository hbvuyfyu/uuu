package androidx.recyclerview.widget;

import C.j;
import D0.i;
import L.C0182l;
import L.C0184n;
import L.C0187q;
import L.G;
import L.S;
import T.d;
import T0.e;
import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.support.v7.widget.ActivityChooserView;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.WeakHashMap;
import m0.AbstractC0442a;
import n0.AbstractC0468z;
import n0.B;
import n0.C;
import n0.C0444a;
import n0.C0445b;
import n0.C0452i;
import n0.C0455l;
import n0.C0456m;
import n0.C0464v;
import n0.C0467y;
import n0.D;
import n0.E;
import n0.H;
import n0.I;
import n0.J;
import n0.K;
import n0.L;
import n0.M;
import n0.N;
import n0.O;
import n0.P;
import n0.RunnableC0458o;
import n0.T;
import n0.U;
import n0.V;
import n0.W;
import n0.Y;
import n0.g0;
import o.h;

/* JADX INFO: loaded from: classes2.dex */
public class RecyclerView extends ViewGroup {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final int[] f1827s0 = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final Class[] f1828t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final d f1829u0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f1830A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f1831B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public C f1832C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public EdgeEffect f1833D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public EdgeEffect f1834E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public EdgeEffect f1835F;
    public EdgeEffect G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public D f1836H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f1837I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f1838J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public VelocityTracker f1839K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f1840L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f1841M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f1842N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f1843O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f1844P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public J f1845Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public final int f1846R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final int f1847S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final float f1848T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final float f1849U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f1850V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final V f1851W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f1852a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public RunnableC0458o f1853a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N f1854b;
    public final C0456m b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public P f1855c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final T f1856c0;
    public final I.d d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public K f1857d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0182l f1858e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ArrayList f1859e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f1860f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f1861f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1862g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f1863g0;
    public final Rect h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final C0467y f1864h0;
    public final Rect i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f1865i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f1866j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public Y f1867j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AbstractC0468z f1868k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final int[] f1869k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public H f1870l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public C0184n f1871l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f1872m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final int[] f1873m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f1874n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final int[] f1875n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C0455l f1876o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final int[] f1877o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1878p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final ArrayList f1879p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1880q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final i f1881q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1882r;
    public final C0467y r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1883s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1884t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1885u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1886v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1887w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final AccessibilityManager f1888x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1889y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1890z;

    static {
        Class cls = Integer.TYPE;
        f1828t0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f1829u0 = new d(1);
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.camera.com.R.attr.recyclerViewStyle);
    }

    public static RecyclerView D(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView recyclerViewD = D(viewGroup.getChildAt(i));
            if (recyclerViewD != null) {
                return recyclerViewD;
            }
        }
        return null;
    }

    public static W I(View view) {
        if (view == null) {
            return null;
        }
        return ((I) view.getLayoutParams()).f3448a;
    }

    private C0184n getScrollingChildHelper() {
        if (this.f1871l0 == null) {
            this.f1871l0 = new C0184n(this);
        }
        return this.f1871l0;
    }

    public static void j(W w2) {
        WeakReference weakReference = w2.f3488b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == w2.f3487a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            w2.f3488b = null;
        }
    }

    public final View A(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean B(android.view.MotionEvent r12) {
        /*
            r11 = this;
            int r0 = r12.getAction()
            java.util.ArrayList r1 = r11.f1874n
            int r2 = r1.size()
            r3 = 0
            r4 = r3
        Lc:
            if (r4 >= r2) goto L64
            java.lang.Object r5 = r1.get(r4)
            n0.l r5 = (n0.C0455l) r5
            int r6 = r5.f3602v
            r7 = 1
            r8 = 2
            if (r6 != r7) goto L59
            float r6 = r12.getX()
            float r9 = r12.getY()
            boolean r6 = r5.d(r6, r9)
            float r9 = r12.getX()
            float r10 = r12.getY()
            boolean r9 = r5.c(r9, r10)
            int r10 = r12.getAction()
            if (r10 != 0) goto L61
            if (r6 != 0) goto L3c
            if (r9 == 0) goto L61
        L3c:
            if (r9 == 0) goto L49
            r5.f3603w = r7
            float r6 = r12.getX()
            int r6 = (int) r6
            float r6 = (float) r6
            r5.f3596p = r6
            goto L55
        L49:
            if (r6 == 0) goto L55
            r5.f3603w = r8
            float r6 = r12.getY()
            int r6 = (int) r6
            float r6 = (float) r6
            r5.f3593m = r6
        L55:
            r5.f(r8)
            goto L5b
        L59:
            if (r6 != r8) goto L61
        L5b:
            r6 = 3
            if (r0 == r6) goto L61
            r11.f1876o = r5
            return r7
        L61:
            int r4 = r4 + 1
            goto Lc
        L64:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.B(android.view.MotionEvent):boolean");
    }

    public final void C(int[] iArr) {
        int iF = this.f1858e.f();
        if (iF == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < iF; i3++) {
            W wI = I(this.f1858e.e(i3));
            if (!wI.o()) {
                int iB = wI.b();
                if (iB < i) {
                    i = iB;
                }
                if (iB > i2) {
                    i2 = iB;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    public final W E(int i) {
        W w2 = null;
        if (this.f1889y) {
            return null;
        }
        int iN = this.f1858e.n();
        for (int i2 = 0; i2 < iN; i2++) {
            W wI = I(this.f1858e.m(i2));
            if (wI != null && !wI.h() && F(wI) == i) {
                if (!((ArrayList) this.f1858e.d).contains(wI.f3487a)) {
                    return wI;
                }
                w2 = wI;
            }
        }
        return w2;
    }

    public final int F(W w2) {
        if (((w2.f3493j & 524) != 0) || !w2.e()) {
            return -1;
        }
        I.d dVar = this.d;
        int i = w2.f3489c;
        ArrayList arrayList = (ArrayList) dVar.f441c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0444a c0444a = (C0444a) arrayList.get(i2);
            int i3 = c0444a.f3506a;
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = c0444a.f3507b;
                    if (i4 <= i) {
                        int i5 = c0444a.f3508c;
                        if (i4 + i5 > i) {
                            return -1;
                        }
                        i -= i5;
                    } else {
                        continue;
                    }
                } else if (i3 == 8) {
                    int i6 = c0444a.f3507b;
                    if (i6 == i) {
                        i = c0444a.f3508c;
                    } else {
                        if (i6 < i) {
                            i--;
                        }
                        if (c0444a.f3508c <= i) {
                            i++;
                        }
                    }
                }
            } else if (c0444a.f3507b <= i) {
                i += c0444a.f3508c;
            }
        }
        return i;
    }

    public final long G(W w2) {
        return this.f1868k.f3664b ? w2.f3490e : w2.f3489c;
    }

    public final W H(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return I(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public final Rect J(View view) {
        I i = (I) view.getLayoutParams();
        boolean z2 = i.f3450c;
        Rect rect = i.f3449b;
        if (!z2 || (this.f1856c0.f3474g && (i.f3448a.k() || i.f3448a.f()))) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.f1872m;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Rect rect2 = this.h;
            rect2.set(0, 0, 0, 0);
            ((E) arrayList.get(i2)).getClass();
            ((I) view.getLayoutParams()).f3448a.getClass();
            rect2.set(0, 0, 0, 0);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        i.f3450c = false;
        return rect;
    }

    public final boolean K() {
        return !this.f1882r || this.f1889y || this.d.f();
    }

    public final boolean L() {
        return this.f1830A > 0;
    }

    public final void M(int i) {
        if (this.f1870l == null) {
            return;
        }
        setScrollState(2);
        this.f1870l.n0(i);
        awakenScrollBars();
    }

    public final void N() {
        int iN = this.f1858e.n();
        for (int i = 0; i < iN; i++) {
            ((I) this.f1858e.m(i).getLayoutParams()).f3450c = true;
        }
        ArrayList arrayList = this.f1854b.f3458c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            I i3 = (I) ((W) arrayList.get(i2)).f3487a.getLayoutParams();
            if (i3 != null) {
                i3.f3450c = true;
            }
        }
    }

    public final void O(int i, int i2, boolean z2) {
        int i3 = i + i2;
        int iN = this.f1858e.n();
        for (int i4 = 0; i4 < iN; i4++) {
            W wI = I(this.f1858e.m(i4));
            if (wI != null && !wI.o()) {
                int i5 = wI.f3489c;
                T t2 = this.f1856c0;
                if (i5 >= i3) {
                    wI.l(-i2, z2);
                    t2.f3473f = true;
                } else if (i5 >= i) {
                    wI.a(8);
                    wI.l(-i2, z2);
                    wI.f3489c = i - 1;
                    t2.f3473f = true;
                }
            }
        }
        N n2 = this.f1854b;
        ArrayList arrayList = n2.f3458c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            W w2 = (W) arrayList.get(size);
            if (w2 != null) {
                int i6 = w2.f3489c;
                if (i6 >= i3) {
                    w2.l(-i2, z2);
                } else if (i6 >= i) {
                    w2.a(8);
                    n2.e(size);
                }
            }
        }
        requestLayout();
    }

    public final void P() {
        this.f1830A++;
    }

    public final void Q(boolean z2) {
        int i;
        AccessibilityManager accessibilityManager;
        int i2 = this.f1830A - 1;
        this.f1830A = i2;
        if (i2 < 1) {
            this.f1830A = 0;
            if (z2) {
                int i3 = this.f1887w;
                this.f1887w = 0;
                if (i3 != 0 && (accessibilityManager = this.f1888x) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(2048);
                    accessibilityEventObtain.setContentChangeTypes(i3);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                ArrayList arrayList = this.f1879p0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    W w2 = (W) arrayList.get(size);
                    if (w2.f3487a.getParent() == this && !w2.o() && (i = w2.f3500q) != -1) {
                        WeakHashMap weakHashMap = S.f493a;
                        w2.f3487a.setImportantForAccessibility(i);
                        w2.f3500q = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void R(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f1838J) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f1838J = motionEvent.getPointerId(i);
            int x2 = (int) (motionEvent.getX(i) + 0.5f);
            this.f1842N = x2;
            this.f1840L = x2;
            int y2 = (int) (motionEvent.getY(i) + 0.5f);
            this.f1843O = y2;
            this.f1841M = y2;
        }
    }

    public final void S() {
        if (this.f1865i0 || !this.f1878p) {
            return;
        }
        WeakHashMap weakHashMap = S.f493a;
        postOnAnimation(this.f1881q0);
        this.f1865i0 = true;
    }

    public final void T(W w2, C0187q c0187q) {
        w2.f3493j &= -8193;
        boolean z2 = this.f1856c0.h;
        j jVar = this.f1860f;
        if (z2 && w2.k() && !w2.h() && !w2.o()) {
            ((h) jVar.f242c).d(G(w2), w2);
        }
        o.j jVar2 = (o.j) jVar.f241b;
        g0 g0VarA = (g0) jVar2.get(w2);
        if (g0VarA == null) {
            g0VarA = g0.a();
            jVar2.put(w2, g0VarA);
        }
        g0VarA.f3560b = c0187q;
        g0VarA.f3559a |= 4;
    }

    public final void U(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.h;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof I) {
            I i = (I) layoutParams;
            if (!i.f3450c) {
                int i2 = rect.left;
                Rect rect2 = i.f3449b;
                rect.left = i2 - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.f1870l.k0(this, view, this.h, !this.f1882r, view2 == null);
    }

    public final void V() {
        VelocityTracker velocityTracker = this.f1839K;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        c0(0);
        EdgeEffect edgeEffect = this.f1833D;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f1833D.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f1834E;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f1834E.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f1835F;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f1835F.isFinished();
        }
        EdgeEffect edgeEffect4 = this.G;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.G.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = S.f493a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean W(int r18, int r19, android.view.MotionEvent r20) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.W(int, int, android.view.MotionEvent):boolean");
    }

    public final void X(int i, int i2, int[] iArr) {
        W w2;
        a0();
        P();
        Trace.beginSection("RV Scroll");
        T t2 = this.f1856c0;
        z(t2);
        N n2 = this.f1854b;
        int iM0 = i != 0 ? this.f1870l.m0(i, n2, t2) : 0;
        int iO0 = i2 != 0 ? this.f1870l.o0(i2, n2, t2) : 0;
        Trace.endSection();
        int iF = this.f1858e.f();
        for (int i3 = 0; i3 < iF; i3++) {
            View viewE = this.f1858e.e(i3);
            W wH = H(viewE);
            if (wH != null && (w2 = wH.i) != null) {
                int left = viewE.getLeft();
                int top = viewE.getTop();
                View view = w2.f3487a;
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        Q(true);
        b0(false);
        if (iArr != null) {
            iArr[0] = iM0;
            iArr[1] = iO0;
        }
    }

    public final void Y(int i) {
        C0464v c0464v;
        if (this.f1885u) {
            return;
        }
        setScrollState(0);
        V v2 = this.f1851W;
        v2.f3485g.removeCallbacks(v2);
        v2.f3482c.abortAnimation();
        H h = this.f1870l;
        if (h != null && (c0464v = h.f3439e) != null) {
            c0464v.i();
        }
        H h2 = this.f1870l;
        if (h2 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            h2.n0(i);
            awakenScrollBars();
        }
    }

    public final void Z(int i, int i2, boolean z2) {
        H h = this.f1870l;
        if (h == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f1885u) {
            return;
        }
        if (!h.d()) {
            i = 0;
        }
        if (!this.f1870l.e()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        if (z2) {
            int i3 = i != 0 ? 1 : 0;
            if (i2 != 0) {
                i3 |= 2;
            }
            getScrollingChildHelper().g(i3, 1);
        }
        this.f1851W.b(i, i2, Integer.MIN_VALUE, null);
    }

    public final void a0() {
        int i = this.f1883s + 1;
        this.f1883s = i;
        if (i != 1 || this.f1885u) {
            return;
        }
        this.f1884t = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        H h = this.f1870l;
        if (h != null) {
            h.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    public final void b0(boolean z2) {
        if (this.f1883s < 1) {
            this.f1883s = 1;
        }
        if (!z2 && !this.f1885u) {
            this.f1884t = false;
        }
        if (this.f1883s == 1) {
            if (z2 && this.f1884t && !this.f1885u && this.f1870l != null && this.f1868k != null) {
                o();
            }
            if (!this.f1885u) {
                this.f1884t = false;
            }
        }
        this.f1883s--;
    }

    public final void c0(int i) {
        getScrollingChildHelper().h(i);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof I) && this.f1870l.f((I) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        H h = this.f1870l;
        if (h != null && h.d()) {
            return this.f1870l.j(this.f1856c0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        H h = this.f1870l;
        if (h != null && h.d()) {
            return this.f1870l.k(this.f1856c0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        H h = this.f1870l;
        if (h != null && h.d()) {
            return this.f1870l.l(this.f1856c0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        H h = this.f1870l;
        if (h != null && h.e()) {
            return this.f1870l.m(this.f1856c0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        H h = this.f1870l;
        if (h != null && h.e()) {
            return this.f1870l.n(this.f1856c0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        H h = this.f1870l;
        if (h != null && h.e()) {
            return this.f1870l.o(this.f1856c0);
        }
        return 0;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f2, float f3, boolean z2) {
        return getScrollingChildHelper().a(f2, f3, z2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f2, float f3) {
        return getScrollingChildHelper().b(f2, f3);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().d(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z2;
        super.draw(canvas);
        ArrayList arrayList = this.f1872m;
        int size = arrayList.size();
        boolean z3 = false;
        for (int i = 0; i < size; i++) {
            ((E) arrayList.get(i)).b(canvas, this);
        }
        EdgeEffect edgeEffect = this.f1833D;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z2 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f1862g ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f1833D;
            z2 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f1834E;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f1862g) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f1834E;
            z2 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f1835F;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f1862g ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f1835F;
            z2 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.G;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f1862g) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.G;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z3 = true;
            }
            z2 |= z3;
            canvas.restoreToCount(iSave4);
        }
        if ((z2 || this.f1836H == null || arrayList.size() <= 0 || !this.f1836H.f()) ? z2 : true) {
            WeakHashMap weakHashMap = S.f493a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j2) {
        return super.drawChild(canvas, view, j2);
    }

    public final void f(W w2) {
        View view = w2.f3487a;
        boolean z2 = view.getParent() == this;
        this.f1854b.j(H(view));
        if (w2.j()) {
            this.f1858e.b(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z2) {
            this.f1858e.a(view, -1, true);
            return;
        }
        C0182l c0182l = this.f1858e;
        int iIndexOfChild = ((C0467y) c0182l.f543b).f3662a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            ((C0445b) c0182l.f544c).h(iIndexOfChild);
            c0182l.p(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0198 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cc A[ADDED_TO_REGION] */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View focusSearch(android.view.View r17, int r18) {
        /*
            Method dump skipped, instruction units count: 414
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.focusSearch(android.view.View, int):android.view.View");
    }

    public final void g(E e2) {
        H h = this.f1870l;
        if (h != null) {
            h.c("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.f1872m;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(e2);
        N();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        H h = this.f1870l;
        if (h != null) {
            return h.r();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + y());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        H h = this.f1870l;
        if (h != null) {
            return h.s(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + y());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public AbstractC0468z getAdapter() {
        return this.f1868k;
    }

    @Override // android.view.View
    public int getBaseline() {
        H h = this.f1870l;
        if (h == null) {
            return super.getBaseline();
        }
        h.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        return super.getChildDrawingOrder(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f1862g;
    }

    public Y getCompatAccessibilityDelegate() {
        return this.f1867j0;
    }

    public C getEdgeEffectFactory() {
        return this.f1832C;
    }

    public D getItemAnimator() {
        return this.f1836H;
    }

    public int getItemDecorationCount() {
        return this.f1872m.size();
    }

    public H getLayoutManager() {
        return this.f1870l;
    }

    public int getMaxFlingVelocity() {
        return this.f1847S;
    }

    public int getMinFlingVelocity() {
        return this.f1846R;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public J getOnFlingListener() {
        return this.f1845Q;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f1850V;
    }

    public M getRecycledViewPool() {
        return this.f1854b.c();
    }

    public int getScrollState() {
        return this.f1837I;
    }

    public final void h(K k2) {
        if (this.f1859e0 == null) {
            this.f1859e0 = new ArrayList();
        }
        this.f1859e0.add(k2);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final void i(String str) {
        if (L()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + y());
        }
        if (this.f1831B > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + y()));
        }
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.f1878p;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f1885u;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().d;
    }

    public final void k() {
        int iN = this.f1858e.n();
        for (int i = 0; i < iN; i++) {
            W wI = I(this.f1858e.m(i));
            if (!wI.o()) {
                wI.d = -1;
                wI.f3492g = -1;
            }
        }
        N n2 = this.f1854b;
        ArrayList arrayList = n2.f3458c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            W w2 = (W) arrayList.get(i2);
            w2.d = -1;
            w2.f3492g = -1;
        }
        ArrayList arrayList2 = n2.f3456a;
        int size2 = arrayList2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            W w3 = (W) arrayList2.get(i3);
            w3.d = -1;
            w3.f3492g = -1;
        }
        ArrayList arrayList3 = n2.f3457b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                W w4 = (W) n2.f3457b.get(i4);
                w4.d = -1;
                w4.f3492g = -1;
            }
        }
    }

    public final void l(int i, int i2) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f1833D;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            zIsFinished = false;
        } else {
            this.f1833D.onRelease();
            zIsFinished = this.f1833D.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f1835F;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.f1835F.onRelease();
            zIsFinished |= this.f1835F.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f1834E;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.f1834E.onRelease();
            zIsFinished |= this.f1834E.isFinished();
        }
        EdgeEffect edgeEffect4 = this.G;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.G.onRelease();
            zIsFinished |= this.G.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = S.f493a;
            postInvalidateOnAnimation();
        }
    }

    public final void m() {
        if (!this.f1882r || this.f1889y) {
            Trace.beginSection("RV FullInvalidate");
            o();
            Trace.endSection();
        } else if (this.d.f()) {
            this.d.getClass();
            if (this.d.f()) {
                Trace.beginSection("RV FullInvalidate");
                o();
                Trace.endSection();
            }
        }
    }

    public final void n(int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = S.f493a;
        setMeasuredDimension(H.g(i, paddingRight, getMinimumWidth()), H.g(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x039b  */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18, types: [int] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o() {
        /*
            Method dump skipped, instruction units count: 1025
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.o():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.f1830A = r0
            r1 = 1
            r5.f1878p = r1
            boolean r2 = r5.f1882r
            if (r2 == 0) goto L15
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L15
            r2 = r1
            goto L16
        L15:
            r2 = r0
        L16:
            r5.f1882r = r2
            n0.H r2 = r5.f1870l
            if (r2 == 0) goto L21
            r2.f3441g = r1
            r2.Q(r5)
        L21:
            r5.f1865i0 = r0
            java.lang.ThreadLocal r0 = n0.RunnableC0458o.f3614e
            java.lang.Object r1 = r0.get()
            n0.o r1 = (n0.RunnableC0458o) r1
            r5.f1853a0 = r1
            if (r1 != 0) goto L6b
            n0.o r1 = new n0.o
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f3616a = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.d = r2
            r5.f1853a0 = r1
            java.util.WeakHashMap r1 = L.S.f493a
            android.view.Display r1 = r5.getDisplay()
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L5d
            if (r1 == 0) goto L5d
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L5d
            goto L5f
        L5d:
            r1 = 1114636288(0x42700000, float:60.0)
        L5f:
            n0.o r2 = r5.f1853a0
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f3618c = r3
            r0.set(r2)
        L6b:
            n0.o r0 = r5.f1853a0
            java.util.ArrayList r0 = r0.f3616a
            r0.add(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C0464v c0464v;
        super.onDetachedFromWindow();
        D d = this.f1836H;
        if (d != null) {
            d.e();
        }
        setScrollState(0);
        V v2 = this.f1851W;
        v2.f3485g.removeCallbacks(v2);
        v2.f3482c.abortAnimation();
        H h = this.f1870l;
        if (h != null && (c0464v = h.f3439e) != null) {
            c0464v.i();
        }
        this.f1878p = false;
        H h2 = this.f1870l;
        if (h2 != null) {
            h2.f3441g = false;
            h2.R(this);
        }
        this.f1879p0.clear();
        removeCallbacks(this.f1881q0);
        this.f1860f.getClass();
        while (g0.d.a() != null) {
        }
        RunnableC0458o runnableC0458o = this.f1853a0;
        if (runnableC0458o != null) {
            runnableC0458o.f3616a.remove(this);
            this.f1853a0 = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.f1872m;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((E) arrayList.get(i)).a(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            n0.H r0 = r5.f1870l
            r1 = 0
            if (r0 != 0) goto L7
            goto L79
        L7:
            boolean r0 = r5.f1885u
            if (r0 == 0) goto Ld
            goto L79
        Ld:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L79
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L40
            n0.H r0 = r5.f1870l
            boolean r0 = r0.e()
            if (r0 == 0) goto L2e
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L2f
        L2e:
            r0 = r2
        L2f:
            n0.H r3 = r5.f1870l
            boolean r3 = r3.d()
            if (r3 == 0) goto L3e
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L66
        L3e:
            r3 = r2
            goto L66
        L40:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L64
            r0 = 26
            float r0 = r6.getAxisValue(r0)
            n0.H r3 = r5.f1870l
            boolean r3 = r3.e()
            if (r3 == 0) goto L59
            float r0 = -r0
            goto L3e
        L59:
            n0.H r3 = r5.f1870l
            boolean r3 = r3.d()
            if (r3 == 0) goto L64
            r3 = r0
            r0 = r2
            goto L66
        L64:
            r0 = r2
            r3 = r0
        L66:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L6e
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L79
        L6e:
            float r2 = r5.f1848T
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.f1849U
            float r0 = r0 * r3
            int r0 = (int) r0
            r5.W(r2, r0, r6)
        L79:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        if (!this.f1885u) {
            this.f1876o = null;
            if (B(motionEvent)) {
                V();
                setScrollState(0);
                return true;
            }
            H h = this.f1870l;
            if (h != null) {
                boolean zD = h.d();
                boolean zE = this.f1870l.e();
                if (this.f1839K == null) {
                    this.f1839K = VelocityTracker.obtain();
                }
                this.f1839K.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.f1886v) {
                        this.f1886v = false;
                    }
                    this.f1838J = motionEvent.getPointerId(0);
                    int x2 = (int) (motionEvent.getX() + 0.5f);
                    this.f1842N = x2;
                    this.f1840L = x2;
                    int y2 = (int) (motionEvent.getY() + 0.5f);
                    this.f1843O = y2;
                    this.f1841M = y2;
                    if (this.f1837I == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        c0(1);
                    }
                    int[] iArr = this.f1875n0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i = zD;
                    if (zE) {
                        i = (zD ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i, 0);
                } else if (actionMasked == 1) {
                    this.f1839K.clear();
                    c0(0);
                } else if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f1838J);
                    if (iFindPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f1838J + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x3 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                    int y3 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                    if (this.f1837I != 1) {
                        int i2 = x3 - this.f1840L;
                        int i3 = y3 - this.f1841M;
                        if (!zD || Math.abs(i2) <= this.f1844P) {
                            z2 = false;
                        } else {
                            this.f1842N = x3;
                            z2 = true;
                        }
                        if (zE && Math.abs(i3) > this.f1844P) {
                            this.f1843O = y3;
                            z2 = true;
                        }
                        if (z2) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    V();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.f1838J = motionEvent.getPointerId(actionIndex);
                    int x4 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.f1842N = x4;
                    this.f1840L = x4;
                    int y4 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.f1843O = y4;
                    this.f1841M = y4;
                } else if (actionMasked == 6) {
                    R(motionEvent);
                }
                if (this.f1837I == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        Trace.beginSection("RV OnLayout");
        o();
        Trace.endSection();
        this.f1882r = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        H h = this.f1870l;
        if (h == null) {
            n(i, i2);
            return;
        }
        boolean zL = h.L();
        T t2 = this.f1856c0;
        if (!zL) {
            if (this.f1880q) {
                this.f1870l.f3437b.n(i, i2);
                return;
            }
            if (t2.f3476k) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            AbstractC0468z abstractC0468z = this.f1868k;
            if (abstractC0468z != null) {
                t2.f3472e = abstractC0468z.a();
            } else {
                t2.f3472e = 0;
            }
            a0();
            this.f1870l.f3437b.n(i, i2);
            b0(false);
            t2.f3474g = false;
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.f1870l.f3437b.n(i, i2);
        if ((mode == 1073741824 && mode2 == 1073741824) || this.f1868k == null) {
            return;
        }
        if (t2.d == 1) {
            p();
        }
        this.f1870l.q0(i, i2);
        t2.i = true;
        q();
        this.f1870l.s0(i, i2);
        if (this.f1870l.v0()) {
            this.f1870l.q0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            t2.i = true;
            q();
            this.f1870l.s0(i, i2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (L()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof P)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        P p2 = (P) parcelable;
        this.f1855c = p2;
        super.onRestoreInstanceState(p2.f810a);
        H h = this.f1870l;
        if (h == null || (parcelable2 = this.f1855c.f3462c) == null) {
            return;
        }
        h.d0(parcelable2);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        P p2 = new P(super.onSaveInstanceState());
        P p3 = this.f1855c;
        if (p3 != null) {
            p2.f3462c = p3.f3462c;
            return p2;
        }
        H h = this.f1870l;
        if (h != null) {
            p2.f3462c = h.e0();
            return p2;
        }
        p2.f3462c = null;
        return p2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        this.G = null;
        this.f1834E = null;
        this.f1835F = null;
        this.f1833D = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01f8 A[PHI: r1
  0x01f8: PHI (r1v52 int) = (r1v37 int), (r1v56 int) binds: [B:90:0x01e1, B:94:0x01f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01fb  */
    /* JADX WARN: Type inference failed for: r9v43, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v45 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r31) {
        /*
            Method dump skipped, instruction units count: 1192
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:253:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0226 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p() {
        /*
            Method dump skipped, instruction units count: 1349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.p():void");
    }

    public final void q() {
        a0();
        P();
        T t2 = this.f1856c0;
        t2.a(6);
        this.d.b();
        t2.f3472e = this.f1868k.a();
        t2.f3471c = 0;
        t2.f3474g = false;
        this.f1870l.b0(this.f1854b, t2);
        t2.f3473f = false;
        this.f1855c = null;
        t2.f3475j = t2.f3475j && this.f1836H != null;
        t2.d = 4;
        Q(true);
        b0(false);
    }

    public final boolean r(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, i3, iArr, iArr2);
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z2) {
        W wI = I(view);
        if (wI != null) {
            if (wI.j()) {
                wI.f3493j &= -257;
            } else if (!wI.o()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + wI + y());
            }
        }
        view.clearAnimation();
        I(view);
        super.removeDetachedView(view, z2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        C0464v c0464v = this.f1870l.f3439e;
        if ((c0464v == null || !c0464v.f3649e) && !L() && view2 != null) {
            U(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        return this.f1870l.k0(this, view, rect, z2, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z2) {
        ArrayList arrayList = this.f1874n;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((C0455l) arrayList.get(i)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f1883s != 0 || this.f1885u) {
            this.f1884t = true;
        } else {
            super.requestLayout();
        }
    }

    public final void s(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().d(i, i2, i3, i4, iArr, i5, iArr2);
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        H h = this.f1870l;
        if (h == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f1885u) {
            return;
        }
        boolean zD = h.d();
        boolean zE = this.f1870l.e();
        if (zD || zE) {
            if (!zD) {
                i = 0;
            }
            if (!zE) {
                i2 = 0;
            }
            W(i, i2, null);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!L()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.f1887w |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(Y y2) {
        this.f1867j0 = y2;
        S.h(this, y2);
    }

    public void setAdapter(AbstractC0468z abstractC0468z) {
        setLayoutFrozen(false);
        AbstractC0468z abstractC0468z2 = this.f1868k;
        e eVar = this.f1852a;
        if (abstractC0468z2 != null) {
            abstractC0468z2.f3663a.unregisterObserver(eVar);
            this.f1868k.getClass();
        }
        D d = this.f1836H;
        if (d != null) {
            d.e();
        }
        H h = this.f1870l;
        N n2 = this.f1854b;
        if (h != null) {
            h.g0(n2);
            this.f1870l.h0(n2);
        }
        n2.f3456a.clear();
        n2.d();
        I.d dVar = this.d;
        dVar.i((ArrayList) dVar.f441c);
        dVar.i((ArrayList) dVar.d);
        AbstractC0468z abstractC0468z3 = this.f1868k;
        this.f1868k = abstractC0468z;
        if (abstractC0468z != null) {
            abstractC0468z.f3663a.registerObserver(eVar);
        }
        AbstractC0468z abstractC0468z4 = this.f1868k;
        n2.f3456a.clear();
        n2.d();
        M mC = n2.c();
        if (abstractC0468z3 != null) {
            mC.f3455b--;
        }
        if (mC.f3455b == 0) {
            int i = 0;
            while (true) {
                SparseArray sparseArray = mC.f3454a;
                if (i >= sparseArray.size()) {
                    break;
                }
                ((L) sparseArray.valueAt(i)).f3451a.clear();
                i++;
            }
        }
        if (abstractC0468z4 != null) {
            mC.f3455b++;
        }
        this.f1856c0.f3473f = true;
        this.f1890z |= false;
        this.f1889y = true;
        int iN = this.f1858e.n();
        for (int i2 = 0; i2 < iN; i2++) {
            W wI = I(this.f1858e.m(i2));
            if (wI != null && !wI.o()) {
                wI.a(6);
            }
        }
        N();
        N n3 = this.f1854b;
        ArrayList arrayList = n3.f3458c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            W w2 = (W) arrayList.get(i3);
            if (w2 != null) {
                w2.a(6);
                w2.a(1024);
            }
        }
        AbstractC0468z abstractC0468z5 = n3.h.f1868k;
        if (abstractC0468z5 == null || !abstractC0468z5.f3664b) {
            n3.d();
        }
        requestLayout();
    }

    public void setChildDrawingOrderCallback(B b2) {
        if (b2 == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z2) {
        if (z2 != this.f1862g) {
            this.G = null;
            this.f1834E = null;
            this.f1835F = null;
            this.f1833D = null;
        }
        this.f1862g = z2;
        super.setClipToPadding(z2);
        if (this.f1882r) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(C c2) {
        c2.getClass();
        this.f1832C = c2;
        this.G = null;
        this.f1834E = null;
        this.f1835F = null;
        this.f1833D = null;
    }

    public void setHasFixedSize(boolean z2) {
        this.f1880q = z2;
    }

    public void setItemAnimator(D d) {
        D d2 = this.f1836H;
        if (d2 != null) {
            d2.e();
            this.f1836H.f3426a = null;
        }
        this.f1836H = d;
        if (d != null) {
            d.f3426a = this.f1864h0;
        }
    }

    public void setItemViewCacheSize(int i) {
        N n2 = this.f1854b;
        n2.f3459e = i;
        n2.k();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z2) {
        suppressLayout(z2);
    }

    public void setLayoutManager(H h) {
        RecyclerView recyclerView;
        C0464v c0464v;
        if (h == this.f1870l) {
            return;
        }
        setScrollState(0);
        V v2 = this.f1851W;
        v2.f3485g.removeCallbacks(v2);
        v2.f3482c.abortAnimation();
        H h2 = this.f1870l;
        if (h2 != null && (c0464v = h2.f3439e) != null) {
            c0464v.i();
        }
        H h3 = this.f1870l;
        N n2 = this.f1854b;
        if (h3 != null) {
            D d = this.f1836H;
            if (d != null) {
                d.e();
            }
            this.f1870l.g0(n2);
            this.f1870l.h0(n2);
            n2.f3456a.clear();
            n2.d();
            if (this.f1878p) {
                H h4 = this.f1870l;
                h4.f3441g = false;
                h4.R(this);
            }
            this.f1870l.t0(null);
            this.f1870l = null;
        } else {
            n2.f3456a.clear();
            n2.d();
        }
        C0182l c0182l = this.f1858e;
        ((C0445b) c0182l.f544c).g();
        ArrayList arrayList = (ArrayList) c0182l.d;
        int size = arrayList.size() - 1;
        while (true) {
            recyclerView = ((C0467y) c0182l.f543b).f3662a;
            if (size < 0) {
                break;
            }
            W wI = I((View) arrayList.get(size));
            if (wI != null) {
                int i = wI.f3499p;
                if (recyclerView.L()) {
                    wI.f3500q = i;
                    recyclerView.f1879p0.add(wI);
                } else {
                    WeakHashMap weakHashMap = S.f493a;
                    wI.f3487a.setImportantForAccessibility(i);
                }
                wI.f3499p = 0;
            }
            arrayList.remove(size);
            size--;
        }
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            I(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.f1870l = h;
        if (h != null) {
            if (h.f3437b != null) {
                throw new IllegalArgumentException("LayoutManager " + h + " is already attached to a RecyclerView:" + h.f3437b.y());
            }
            h.t0(this);
            if (this.f1878p) {
                H h5 = this.f1870l;
                h5.f3441g = true;
                h5.Q(this);
            }
        }
        n2.k();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z2) {
        C0184n scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.d) {
            WeakHashMap weakHashMap = S.f493a;
            G.z(scrollingChildHelper.f549c);
        }
        scrollingChildHelper.d = z2;
    }

    public void setOnFlingListener(J j2) {
        this.f1845Q = j2;
    }

    @Deprecated
    public void setOnScrollListener(K k2) {
        this.f1857d0 = k2;
    }

    public void setPreserveFocusAfterLayout(boolean z2) {
        this.f1850V = z2;
    }

    public void setRecycledViewPool(M m2) {
        N n2 = this.f1854b;
        if (n2.f3461g != null) {
            r0.f3455b--;
        }
        n2.f3461g = m2;
        if (m2 == null || n2.h.getAdapter() == null) {
            return;
        }
        n2.f3461g.f3455b++;
    }

    public void setRecyclerListener(O o2) {
    }

    public void setScrollState(int i) {
        C0464v c0464v;
        if (i == this.f1837I) {
            return;
        }
        this.f1837I = i;
        if (i != 2) {
            V v2 = this.f1851W;
            v2.f3485g.removeCallbacks(v2);
            v2.f3482c.abortAnimation();
            H h = this.f1870l;
            if (h != null && (c0464v = h.f3439e) != null) {
                c0464v.i();
            }
        }
        H h2 = this.f1870l;
        if (h2 != null) {
            h2.f0(i);
        }
        K k2 = this.f1857d0;
        if (k2 != null) {
            k2.a(this, i);
        }
        ArrayList arrayList = this.f1859e0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((K) this.f1859e0.get(size)).a(this, i);
            }
        }
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.f1844P = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
        }
        this.f1844P = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(U u2) {
        this.f1854b.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return getScrollingChildHelper().g(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z2) {
        C0464v c0464v;
        if (z2 != this.f1885u) {
            i("Do not suppressLayout in layout or scroll");
            if (!z2) {
                this.f1885u = false;
                if (this.f1884t && this.f1870l != null && this.f1868k != null) {
                    requestLayout();
                }
                this.f1884t = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f1885u = true;
            this.f1886v = true;
            setScrollState(0);
            V v2 = this.f1851W;
            v2.f3485g.removeCallbacks(v2);
            v2.f3482c.abortAnimation();
            H h = this.f1870l;
            if (h == null || (c0464v = h.f3439e) == null) {
                return;
            }
            c0464v.i();
        }
    }

    public final void t(int i, int i2) {
        this.f1831B++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        K k2 = this.f1857d0;
        if (k2 != null) {
            k2.b(this, i, i2);
        }
        ArrayList arrayList = this.f1859e0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((K) this.f1859e0.get(size)).b(this, i, i2);
            }
        }
        this.f1831B--;
    }

    public final void u() {
        if (this.G != null) {
            return;
        }
        this.f1832C.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.G = edgeEffect;
        if (this.f1862g) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void v() {
        if (this.f1833D != null) {
            return;
        }
        this.f1832C.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f1833D = edgeEffect;
        if (this.f1862g) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void w() {
        if (this.f1835F != null) {
            return;
        }
        this.f1832C.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f1835F = edgeEffect;
        if (this.f1862g) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void x() {
        if (this.f1834E != null) {
            return;
        }
        this.f1832C.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f1834E = edgeEffect;
        if (this.f1862g) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final String y() {
        return " " + super.toString() + ", adapter:" + this.f1868k + ", layout:" + this.f1870l + ", context:" + getContext();
    }

    public final void z(T t2) {
        if (getScrollState() != 2) {
            t2.getClass();
            return;
        }
        OverScroller overScroller = this.f1851W.f3482c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        t2.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i) {
        char c2;
        TypedArray typedArray;
        char c3;
        int i2;
        Constructor constructor;
        Object[] objArr;
        super(context, attributeSet, i);
        this.f1852a = new e(this);
        this.f1854b = new N(this);
        this.f1860f = new j(13);
        this.h = new Rect();
        this.i = new Rect();
        this.f1866j = new RectF();
        this.f1872m = new ArrayList();
        this.f1874n = new ArrayList();
        this.f1883s = 0;
        this.f1889y = false;
        this.f1890z = false;
        this.f1830A = 0;
        this.f1831B = 0;
        this.f1832C = new C();
        C0452i c0452i = new C0452i();
        c0452i.f3426a = null;
        c0452i.f3427b = new ArrayList();
        c0452i.f3428c = 120L;
        c0452i.d = 120L;
        c0452i.f3429e = 250L;
        c0452i.f3430f = 250L;
        c0452i.f3567g = true;
        c0452i.h = new ArrayList();
        c0452i.i = new ArrayList();
        c0452i.f3568j = new ArrayList();
        c0452i.f3569k = new ArrayList();
        c0452i.f3570l = new ArrayList();
        c0452i.f3571m = new ArrayList();
        c0452i.f3572n = new ArrayList();
        c0452i.f3573o = new ArrayList();
        c0452i.f3574p = new ArrayList();
        c0452i.f3575q = new ArrayList();
        c0452i.f3576r = new ArrayList();
        this.f1836H = c0452i;
        this.f1837I = 0;
        this.f1838J = -1;
        this.f1848T = Float.MIN_VALUE;
        this.f1849U = Float.MIN_VALUE;
        this.f1850V = true;
        this.f1851W = new V(this);
        this.b0 = new C0456m();
        T t2 = new T();
        t2.f3469a = -1;
        t2.f3470b = 0;
        t2.f3471c = 0;
        t2.d = 1;
        t2.f3472e = 0;
        t2.f3473f = false;
        t2.f3474g = false;
        t2.h = false;
        t2.i = false;
        t2.f3475j = false;
        t2.f3476k = false;
        this.f1856c0 = t2;
        this.f1861f0 = false;
        this.f1863g0 = false;
        C0467y c0467y = new C0467y(this);
        this.f1864h0 = c0467y;
        this.f1865i0 = false;
        this.f1869k0 = new int[2];
        this.f1873m0 = new int[2];
        this.f1875n0 = new int[2];
        this.f1877o0 = new int[2];
        this.f1879p0 = new ArrayList();
        this.f1881q0 = new i(15, this);
        this.r0 = new C0467y(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f1844P = viewConfiguration.getScaledTouchSlop();
        this.f1848T = L.T.a(viewConfiguration);
        this.f1849U = L.T.b(viewConfiguration);
        this.f1846R = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f1847S = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f1836H.f3426a = c0467y;
        this.d = new I.d(new C0467y(this));
        this.f1858e = new C0182l(new C0467y(this));
        WeakHashMap weakHashMap = S.f493a;
        if (L.J.c(this) == 0) {
            L.J.m(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.f1888x = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new Y(this));
        int[] iArr = AbstractC0442a.f3411a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f1862g = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + y());
            }
            Resources resources = getContext().getResources();
            c2 = 3;
            c3 = 2;
            typedArray = typedArrayObtainStyledAttributes;
            i2 = 4;
            new C0455l(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.camera.com.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.camera.com.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.camera.com.R.dimen.fastscroll_margin));
        } else {
            c2 = 3;
            typedArray = typedArrayObtainStyledAttributes;
            c3 = 2;
            i2 = 4;
        }
        typedArray.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(0) == '.') {
                    strTrim = context.getPackageName() + strTrim;
                } else if (!strTrim.contains(".")) {
                    strTrim = RecyclerView.class.getPackage().getName() + '.' + strTrim;
                }
                String str = strTrim;
                try {
                    Class<? extends U> clsAsSubclass = Class.forName(str, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(H.class);
                    try {
                        constructor = clsAsSubclass.getConstructor(f1828t0);
                        Object[] objArr2 = new Object[i2];
                        objArr2[0] = context;
                        objArr2[1] = attributeSet;
                        objArr2[c3] = Integer.valueOf(i);
                        objArr2[c2] = 0;
                        objArr = objArr2;
                    } catch (NoSuchMethodException e2) {
                        try {
                            constructor = clsAsSubclass.getConstructor(new Class[0]);
                            objArr = null;
                        } catch (NoSuchMethodException e3) {
                            e3.initCause(e2);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e3);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((H) constructor.newInstance(objArr));
                } catch (ClassCastException e4) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e4);
                } catch (ClassNotFoundException e5) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e5);
                } catch (IllegalAccessException e6) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e6);
                } catch (InstantiationException e7) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e7);
                } catch (InvocationTargetException e8) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e8);
                }
            }
        }
        int[] iArr2 = f1827s0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        saveAttributeDataForStyleable(context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i, 0);
        boolean z2 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        H h = this.f1870l;
        if (h != null) {
            return h.t(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + y());
    }
}
