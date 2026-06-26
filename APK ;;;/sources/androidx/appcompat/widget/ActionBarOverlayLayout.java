package androidx.appcompat.widget;

import A0.a;
import D.c;
import L.C0187q;
import L.E;
import L.G;
import L.InterfaceC0185o;
import L.InterfaceC0186p;
import L.S;
import L.k0;
import L.l0;
import L.m0;
import L.s0;
import L.u0;
import U.t;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v7.widget.ActivityChooserView;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import com.camera.com.R;
import g.L;
import j.j;
import java.util.WeakHashMap;
import k.m;
import k.x;
import l.C0383W0;
import l.C0395e;
import l.C0397f;
import l.C0409l;
import l.InterfaceC0393d;
import l.InterfaceC0404i0;
import l.InterfaceC0406j0;
import l.RunnableC0391c;
import l.b1;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC0404i0, InterfaceC0185o, InterfaceC0186p {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f1557C = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final u0 f1558D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final Rect f1559E;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final C0187q f1560A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final C0397f f1561B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ContentFrameLayout f1564c;
    public ActionBarContainer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC0406j0 f1565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f1566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1567g;
    public boolean h;
    public boolean i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1568j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1569k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1570l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f1571m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Rect f1572n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Rect f1573o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f1574p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public u0 f1575q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public u0 f1576r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u0 f1577s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public u0 f1578t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public InterfaceC0393d f1579u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public OverScroller f1580v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ViewPropertyAnimator f1581w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final a f1582x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RunnableC0391c f1583y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RunnableC0391c f1584z;

    static {
        m0 l0Var = Build.VERSION.SDK_INT >= 30 ? new l0() : new k0();
        l0Var.f(c.b(0, 1, 0, 1));
        f1558D = l0Var.b();
        f1559E = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1563b = 0;
        this.f1571m = new Rect();
        this.f1572n = new Rect();
        this.f1573o = new Rect();
        this.f1574p = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        u0 u0Var = u0.f570b;
        this.f1575q = u0Var;
        this.f1576r = u0Var;
        this.f1577s = u0Var;
        this.f1578t = u0Var;
        this.f1582x = new a(3, this);
        this.f1583y = new RunnableC0391c(this, 0);
        this.f1584z = new RunnableC0391c(this, 1);
        i(context);
        this.f1560A = new C0187q();
        C0397f c0397f = new C0397f(context);
        c0397f.setWillNotDraw(true);
        this.f1561B = c0397f;
        addView(c0397f);
    }

    public static boolean g(View view, Rect rect, boolean z2) {
        boolean z3;
        C0395e c0395e = (C0395e) view.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) c0395e).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) c0395e).leftMargin = i2;
            z3 = true;
        } else {
            z3 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) c0395e).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) c0395e).topMargin = i4;
            z3 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) c0395e).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) c0395e).rightMargin = i6;
            z3 = true;
        }
        if (z2) {
            int i7 = ((ViewGroup.MarginLayoutParams) c0395e).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) c0395e).bottomMargin = i8;
                return true;
            }
        }
        return z3;
    }

    @Override // L.InterfaceC0185o
    public final void a(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // L.InterfaceC0186p
    public final void b(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        c(view, i, i2, i3, i4, i5);
    }

    @Override // L.InterfaceC0185o
    public final void c(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0395e;
    }

    @Override // L.InterfaceC0185o
    public final void d(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f1566f != null) {
            if (this.d.getVisibility() == 0) {
                translationY = (int) (this.d.getTranslationY() + this.d.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.f1566f.setBounds(0, translationY, getWidth(), this.f1566f.getIntrinsicHeight() + translationY);
            this.f1566f.draw(canvas);
        }
    }

    @Override // L.InterfaceC0185o
    public final void e(View view, int i, int i2, int[] iArr, int i3) {
    }

    @Override // L.InterfaceC0185o
    public final boolean f(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0395e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0395e(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0187q c0187q = this.f1560A;
        return c0187q.f560b | c0187q.f559a;
    }

    public CharSequence getTitle() {
        k();
        return ((b1) this.f1565e).f3245a.getTitle();
    }

    public final void h() {
        removeCallbacks(this.f1583y);
        removeCallbacks(this.f1584z);
        ViewPropertyAnimator viewPropertyAnimator = this.f1581w;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void i(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f1557C);
        this.f1562a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f1566f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f1580v = new OverScroller(context);
    }

    public final void j(int i) {
        k();
        if (i == 2) {
            ((b1) this.f1565e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i == 5) {
            ((b1) this.f1565e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public final void k() {
        InterfaceC0406j0 wrapper;
        if (this.f1564c == null) {
            this.f1564c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof InterfaceC0406j0) {
                wrapper = (InterfaceC0406j0) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f1565e = wrapper;
        }
    }

    public final void l(m mVar, x xVar) {
        k();
        b1 b1Var = (b1) this.f1565e;
        C0409l c0409l = b1Var.f3254m;
        Toolbar toolbar = b1Var.f3245a;
        if (c0409l == null) {
            C0409l c0409l2 = new C0409l(toolbar.getContext());
            b1Var.f3254m = c0409l2;
            c0409l2.i = R.id.action_menu_presenter;
        }
        C0409l c0409l3 = b1Var.f3254m;
        c0409l3.f3280e = xVar;
        if (mVar == null && toolbar.f1625a == null) {
            return;
        }
        toolbar.f();
        m mVar2 = toolbar.f1625a.f1585p;
        if (mVar2 == mVar) {
            return;
        }
        if (mVar2 != null) {
            mVar2.r(toolbar.f1618K);
            mVar2.r(toolbar.f1619L);
        }
        if (toolbar.f1619L == null) {
            toolbar.f1619L = new C0383W0(toolbar);
        }
        c0409l3.f3291r = true;
        if (mVar != null) {
            mVar.b(c0409l3, toolbar.f1631j);
            mVar.b(toolbar.f1619L, toolbar.f1631j);
        } else {
            c0409l3.i(toolbar.f1631j, null);
            toolbar.f1619L.i(toolbar.f1631j, null);
            c0409l3.l(true);
            toolbar.f1619L.l(true);
        }
        toolbar.f1625a.setPopupTheme(toolbar.f1632k);
        toolbar.f1625a.setPresenter(c0409l3);
        toolbar.f1618K = c0409l3;
        toolbar.u();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        k();
        u0 u0VarF = u0.f(this, windowInsets);
        boolean zG = g(this.d, new Rect(u0VarF.b(), u0VarF.d(), u0VarF.c(), u0VarF.a()), false);
        WeakHashMap weakHashMap = S.f493a;
        Rect rect = this.f1571m;
        G.b(this, u0VarF, rect);
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        s0 s0Var = u0VarF.f571a;
        u0 u0VarL = s0Var.l(i, i2, i3, i4);
        this.f1575q = u0VarL;
        boolean z2 = true;
        if (!this.f1576r.equals(u0VarL)) {
            this.f1576r = this.f1575q;
            zG = true;
        }
        Rect rect2 = this.f1572n;
        if (rect2.equals(rect)) {
            z2 = zG;
        } else {
            rect2.set(rect);
        }
        if (z2) {
            requestLayout();
        }
        return s0Var.a().f571a.c().f571a.b().e();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        WeakHashMap weakHashMap = S.f493a;
        E.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                C0395e c0395e = (C0395e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) c0395e).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) c0395e).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00aa  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r13, int r14) {
        /*
            Method dump skipped, instruction units count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f2, float f3, boolean z2) {
        if (!this.i || !z2) {
            return false;
        }
        this.f1580v.fling(0, 0, 0, (int) f3, 0, 0, Integer.MIN_VALUE, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
        if (this.f1580v.getFinalY() > this.d.getHeight()) {
            h();
            this.f1584z.run();
        } else {
            h();
            this.f1583y.run();
        }
        this.f1568j = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f2, float f3) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.f1569k + i2;
        this.f1569k = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        L l2;
        j jVar;
        this.f1560A.f559a = i;
        this.f1569k = getActionBarHideOffset();
        h();
        InterfaceC0393d interfaceC0393d = this.f1579u;
        if (interfaceC0393d == null || (jVar = (l2 = (L) interfaceC0393d).f2686w) == null) {
            return;
        }
        jVar.a();
        l2.f2686w = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.d.getVisibility() != 0) {
            return false;
        }
        return this.i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.i || this.f1568j) {
            return;
        }
        if (this.f1569k <= this.d.getHeight()) {
            h();
            postDelayed(this.f1583y, 600L);
        } else {
            h();
            postDelayed(this.f1584z, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        k();
        int i2 = this.f1570l ^ i;
        this.f1570l = i;
        boolean z2 = (i & 4) == 0;
        boolean z3 = (i & 256) != 0;
        InterfaceC0393d interfaceC0393d = this.f1579u;
        if (interfaceC0393d != null) {
            L l2 = (L) interfaceC0393d;
            l2.f2682s = !z3;
            if (z2 || !z3) {
                if (l2.f2683t) {
                    l2.f2683t = false;
                    l2.m0(true);
                }
            } else if (!l2.f2683t) {
                l2.f2683t = true;
                l2.m0(true);
            }
        }
        if ((i2 & 256) == 0 || this.f1579u == null) {
            return;
        }
        WeakHashMap weakHashMap = S.f493a;
        E.c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.f1563b = i;
        InterfaceC0393d interfaceC0393d = this.f1579u;
        if (interfaceC0393d != null) {
            ((L) interfaceC0393d).f2681r = i;
        }
    }

    public void setActionBarHideOffset(int i) {
        h();
        this.d.setTranslationY(-Math.max(0, Math.min(i, this.d.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC0393d interfaceC0393d) {
        this.f1579u = interfaceC0393d;
        if (getWindowToken() != null) {
            ((L) this.f1579u).f2681r = this.f1563b;
            int i = this.f1570l;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                WeakHashMap weakHashMap = S.f493a;
                E.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z2) {
        this.h = z2;
    }

    public void setHideOnContentScrollEnabled(boolean z2) {
        if (z2 != this.i) {
            this.i = z2;
            if (z2) {
                return;
            }
            h();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        k();
        b1 b1Var = (b1) this.f1565e;
        b1Var.d = i != 0 ? t.u(b1Var.f3245a.getContext(), i) : null;
        b1Var.c();
    }

    public void setLogo(int i) {
        k();
        b1 b1Var = (b1) this.f1565e;
        b1Var.f3248e = i != 0 ? t.u(b1Var.f3245a.getContext(), i) : null;
        b1Var.c();
    }

    public void setOverlayMode(boolean z2) {
        this.f1567g = z2;
    }

    public void setShowingForActionMode(boolean z2) {
    }

    public void setUiOptions(int i) {
    }

    @Override // l.InterfaceC0404i0
    public void setWindowCallback(Window.Callback callback) {
        k();
        ((b1) this.f1565e).f3252k = callback;
    }

    @Override // l.InterfaceC0404i0
    public void setWindowTitle(CharSequence charSequence) {
        k();
        b1 b1Var = (b1) this.f1565e;
        if (b1Var.f3250g) {
            return;
        }
        b1Var.h = charSequence;
        if ((b1Var.f3246b & 8) != 0) {
            Toolbar toolbar = b1Var.f3245a;
            toolbar.setTitle(charSequence);
            if (b1Var.f3250g) {
                S.i(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0395e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        k();
        b1 b1Var = (b1) this.f1565e;
        b1Var.d = drawable;
        b1Var.c();
    }
}
