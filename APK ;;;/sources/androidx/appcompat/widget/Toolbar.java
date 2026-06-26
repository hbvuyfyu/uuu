package androidx.appcompat.widget;

import D0.i;
import L.C0182l;
import L.M;
import L.S;
import O0.e;
import U.t;
import Y.J;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.support.v4.view.GravityCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.camera.com.R;
import f.AbstractC0283a;
import j.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import k.m;
import k.o;
import l.AbstractC0381V0;
import l.C0339A;
import l.C0341B;
import l.C0364M0;
import l.C0379U0;
import l.C0383W0;
import l.C0390b0;
import l.C0409l;
import l.InterfaceC0406j0;
import l.RunnableC0377T0;
import l.X0;
import l.Y0;
import l.Z0;
import l.a1;
import l.b1;
import l.c1;

/* JADX INFO: loaded from: classes2.dex */
public class Toolbar extends ViewGroup {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ColorStateList f1609A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f1610B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f1611C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final ArrayList f1612D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final ArrayList f1613E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final int[] f1614F;
    public final C0182l G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public ArrayList f1615H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final C0379U0 f1616I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public b1 f1617J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public C0409l f1618K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public C0383W0 f1619L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f1620M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public OnBackInvokedCallback f1621N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public OnBackInvokedDispatcher f1622O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f1623P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final i f1624Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ActionMenuView f1625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0390b0 f1626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0390b0 f1627c;
    public C0339A d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0341B f1628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f1629f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f1630g;
    public C0339A h;
    public View i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Context f1631j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1632k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1633l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1634m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f1635n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f1636o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1637p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1638q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1639r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1640s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C0364M0 f1641t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1642u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1643v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f1644w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f1645x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public CharSequence f1646y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ColorStateList f1647z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new h(getContext());
    }

    public static X0 h() {
        X0 x02 = new X0(-2, -2);
        x02.f3221b = 0;
        x02.f3220a = 8388627;
        return x02;
    }

    public static X0 i(ViewGroup.LayoutParams layoutParams) {
        boolean z2 = layoutParams instanceof X0;
        if (z2) {
            X0 x02 = (X0) layoutParams;
            X0 x03 = new X0(x02);
            x03.f3221b = 0;
            x03.f3221b = x02.f3221b;
            return x03;
        }
        if (z2) {
            X0 x04 = new X0((X0) layoutParams);
            x04.f3221b = 0;
            return x04;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            X0 x05 = new X0(layoutParams);
            x05.f3221b = 0;
            return x05;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        X0 x06 = new X0(marginLayoutParams);
        x06.f3221b = 0;
        ((ViewGroup.MarginLayoutParams) x06).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) x06).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) x06).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) x06).bottomMargin = marginLayoutParams.bottomMargin;
        return x06;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(ArrayList arrayList, int i) {
        boolean z2 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z2) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                X0 x02 = (X0) childAt.getLayoutParams();
                if (x02.f3221b == 0 && t(childAt)) {
                    int i3 = x02.f3220a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            X0 x03 = (X0) childAt2.getLayoutParams();
            if (x03.f3221b == 0 && t(childAt2)) {
                int i5 = x03.f3220a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i5, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        X0 x0H = layoutParams == null ? h() : !checkLayoutParams(layoutParams) ? i(layoutParams) : (X0) layoutParams;
        x0H.f3221b = 1;
        if (!z2 || this.i == null) {
            addView(view, x0H);
        } else {
            view.setLayoutParams(x0H);
            this.f1613E.add(view);
        }
    }

    public final void c() {
        if (this.h == null) {
            C0339A c0339a = new C0339A(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.h = c0339a;
            c0339a.setImageDrawable(this.f1629f);
            this.h.setContentDescription(this.f1630g);
            X0 x0H = h();
            x0H.f3220a = (this.f1635n & android.support.design.R.styleable.AppCompatTheme_windowActionBarOverlay) | GravityCompat.START;
            x0H.f3221b = 2;
            this.h.setLayoutParams(x0H);
            this.h.setOnClickListener(new e(4, this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof X0);
    }

    public final void d() {
        if (this.f1641t == null) {
            C0364M0 c0364m0 = new C0364M0();
            c0364m0.f3179a = 0;
            c0364m0.f3180b = 0;
            c0364m0.f3181c = Integer.MIN_VALUE;
            c0364m0.d = Integer.MIN_VALUE;
            c0364m0.f3182e = 0;
            c0364m0.f3183f = 0;
            c0364m0.f3184g = false;
            c0364m0.h = false;
            this.f1641t = c0364m0;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.f1625a;
        if (actionMenuView.f1585p == null) {
            m mVar = (m) actionMenuView.getMenu();
            if (this.f1619L == null) {
                this.f1619L = new C0383W0(this);
            }
            this.f1625a.setExpandedActionViewsExclusive(true);
            mVar.b(this.f1619L, this.f1631j);
            u();
        }
    }

    public final void f() {
        if (this.f1625a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f1625a = actionMenuView;
            actionMenuView.setPopupTheme(this.f1632k);
            this.f1625a.setOnMenuItemClickListener(this.f1616I);
            ActionMenuView actionMenuView2 = this.f1625a;
            C0379U0 c0379u0 = new C0379U0(this);
            actionMenuView2.getClass();
            actionMenuView2.f1590u = c0379u0;
            X0 x0H = h();
            x0H.f3220a = (this.f1635n & android.support.design.R.styleable.AppCompatTheme_windowActionBarOverlay) | GravityCompat.END;
            this.f1625a.setLayoutParams(x0H);
            b(this.f1625a, false);
        }
    }

    public final void g() {
        if (this.d == null) {
            this.d = new C0339A(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            X0 x0H = h();
            x0H.f3220a = (this.f1635n & android.support.design.R.styleable.AppCompatTheme_windowActionBarOverlay) | GravityCompat.START;
            this.d.setLayoutParams(x0H);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C0339A c0339a = this.h;
        if (c0339a != null) {
            return c0339a.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C0339A c0339a = this.h;
        if (c0339a != null) {
            return c0339a.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C0364M0 c0364m0 = this.f1641t;
        if (c0364m0 != null) {
            return c0364m0.f3184g ? c0364m0.f3179a : c0364m0.f3180b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.f1643v;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C0364M0 c0364m0 = this.f1641t;
        if (c0364m0 != null) {
            return c0364m0.f3179a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        C0364M0 c0364m0 = this.f1641t;
        if (c0364m0 != null) {
            return c0364m0.f3180b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        C0364M0 c0364m0 = this.f1641t;
        if (c0364m0 != null) {
            return c0364m0.f3184g ? c0364m0.f3180b : c0364m0.f3179a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.f1642u;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        m mVar;
        ActionMenuView actionMenuView = this.f1625a;
        return (actionMenuView == null || (mVar = actionMenuView.f1585p) == null || !mVar.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f1643v, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f1642u, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        C0341B c0341b = this.f1628e;
        if (c0341b != null) {
            return c0341b.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        C0341B c0341b = this.f1628e;
        if (c0341b != null) {
            return c0341b.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f1625a.getMenu();
    }

    public View getNavButtonView() {
        return this.d;
    }

    public CharSequence getNavigationContentDescription() {
        C0339A c0339a = this.d;
        if (c0339a != null) {
            return c0339a.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C0339A c0339a = this.d;
        if (c0339a != null) {
            return c0339a.getDrawable();
        }
        return null;
    }

    public C0409l getOuterActionMenuPresenter() {
        return this.f1618K;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f1625a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f1631j;
    }

    public int getPopupTheme() {
        return this.f1632k;
    }

    public CharSequence getSubtitle() {
        return this.f1646y;
    }

    public final TextView getSubtitleTextView() {
        return this.f1627c;
    }

    public CharSequence getTitle() {
        return this.f1645x;
    }

    public int getTitleMarginBottom() {
        return this.f1640s;
    }

    public int getTitleMarginEnd() {
        return this.f1638q;
    }

    public int getTitleMarginStart() {
        return this.f1637p;
    }

    public int getTitleMarginTop() {
        return this.f1639r;
    }

    public final TextView getTitleTextView() {
        return this.f1626b;
    }

    public InterfaceC0406j0 getWrapper() {
        Drawable drawable;
        if (this.f1617J == null) {
            b1 b1Var = new b1();
            b1Var.f3255n = 0;
            b1Var.f3245a = this;
            b1Var.h = getTitle();
            b1Var.i = getSubtitle();
            b1Var.f3250g = b1Var.h != null;
            b1Var.f3249f = getNavigationIcon();
            C0182l c0182lS = C0182l.s(getContext(), null, AbstractC0283a.f2425a, R.attr.actionBarStyle);
            b1Var.f3256o = c0182lS.h(15);
            TypedArray typedArray = (TypedArray) c0182lS.f544c;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                b1Var.f3250g = true;
                b1Var.h = text;
                if ((b1Var.f3246b & 8) != 0) {
                    Toolbar toolbar = b1Var.f3245a;
                    toolbar.setTitle(text);
                    if (b1Var.f3250g) {
                        S.i(toolbar.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                b1Var.i = text2;
                if ((b1Var.f3246b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable drawableH = c0182lS.h(20);
            if (drawableH != null) {
                b1Var.f3248e = drawableH;
                b1Var.c();
            }
            Drawable drawableH2 = c0182lS.h(17);
            if (drawableH2 != null) {
                b1Var.d = drawableH2;
                b1Var.c();
            }
            if (b1Var.f3249f == null && (drawable = b1Var.f3256o) != null) {
                b1Var.f3249f = drawable;
                int i = b1Var.f3246b & 4;
                Toolbar toolbar2 = b1Var.f3245a;
                if (i != 0) {
                    toolbar2.setNavigationIcon(drawable);
                } else {
                    toolbar2.setNavigationIcon((Drawable) null);
                }
            }
            b1Var.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = b1Var.f3247c;
                if (view != null && (b1Var.f3246b & 16) != 0) {
                    removeView(view);
                }
                b1Var.f3247c = viewInflate;
                if (viewInflate != null && (b1Var.f3246b & 16) != 0) {
                    addView(viewInflate);
                }
                b1Var.a(b1Var.f3246b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                d();
                this.f1641t.a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.f1633l = resourceId2;
                C0390b0 c0390b0 = this.f1626b;
                if (c0390b0 != null) {
                    c0390b0.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.f1634m = resourceId3;
                C0390b0 c0390b02 = this.f1627c;
                if (c0390b02 != null) {
                    c0390b02.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            c0182lS.u();
            if (R.string.abc_action_bar_up_description != b1Var.f3255n) {
                b1Var.f3255n = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i2 = b1Var.f3255n;
                    b1Var.f3251j = i2 != 0 ? getContext().getString(i2) : null;
                    b1Var.b();
                }
            }
            b1Var.f3251j = getNavigationContentDescription();
            setNavigationOnClickListener(new a1(b1Var));
            this.f1617J = b1Var;
        }
        return this.f1617J;
    }

    public final int j(View view, int i) {
        X0 x02 = (X0) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = x02.f3220a & android.support.design.R.styleable.AppCompatTheme_windowActionBarOverlay;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.f1644w & android.support.design.R.styleable.AppCompatTheme_windowActionBarOverlay;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) x02).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) x02).topMargin;
        if (iMax < i4) {
            iMax = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) x02).bottomMargin;
            if (i5 < i6) {
                iMax = Math.max(0, iMax - (i6 - i5));
            }
        }
        return paddingTop + iMax;
    }

    public void m(int i) {
        getMenuInflater().inflate(i, getMenu());
    }

    public final void n() {
        Iterator it = this.f1615H.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it2 = ((CopyOnWriteArrayList) this.G.f544c).iterator();
        while (it2.hasNext()) {
            ((J) it2.next()).f1160a.j();
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f1615H = currentMenuItems2;
    }

    public final boolean o(View view) {
        return view.getParent() == this || this.f1613E.contains(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        u();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f1624Q);
        u();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1611C = false;
        }
        if (!this.f1611C) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f1611C = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f1611C = false;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x028f A[LOOP:0: B:102:0x028d->B:103:0x028f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02a7 A[LOOP:1: B:105:0x02a5->B:106:0x02a7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02c8 A[LOOP:2: B:108:0x02c6->B:109:0x02c8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0318 A[LOOP:3: B:117:0x0316->B:118:0x0318, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0218  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 809
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b2;
        byte b3;
        int iK;
        int iMax;
        int iCombineMeasuredStates;
        int iK2;
        int iL;
        int iCombineMeasuredStates2;
        int iMax2;
        int i3 = 0;
        if (getLayoutDirection() == 1) {
            b3 = true;
            b2 = 0;
        } else {
            b2 = 1;
            b3 = false;
        }
        if (t(this.d)) {
            s(this.d, i, 0, i2, this.f1636o);
            iK = k(this.d) + this.d.getMeasuredWidth();
            iMax = Math.max(0, l(this.d) + this.d.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.d.getMeasuredState());
        } else {
            iK = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (t(this.h)) {
            s(this.h, i, 0, i2, this.f1636o);
            iK = k(this.h) + this.h.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.h) + this.h.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iK);
        int iMax4 = Math.max(0, currentContentInsetStart - iK);
        byte b4 = b3;
        int[] iArr = this.f1614F;
        iArr[b4 == true ? 1 : 0] = iMax4;
        if (t(this.f1625a)) {
            s(this.f1625a, i, iMax3, i2, this.f1636o);
            iK2 = k(this.f1625a) + this.f1625a.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.f1625a) + this.f1625a.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1625a.getMeasuredState());
        } else {
            iK2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iK2);
        iArr[b2] = Math.max(0, currentContentInsetEnd - iK2);
        if (t(this.i)) {
            iMax5 += r(this.i, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.i) + this.i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.i.getMeasuredState());
        }
        if (t(this.f1628e)) {
            iMax5 += r(this.f1628e, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.f1628e) + this.f1628e.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1628e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (((X0) childAt.getLayoutParams()).f3221b == 0 && t(childAt)) {
                iMax5 += r(childAt, i, iMax5, i2, 0, iArr);
                int iMax6 = Math.max(iMax, l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i5 = iMax5;
        int i6 = this.f1639r + this.f1640s;
        int i7 = this.f1637p + this.f1638q;
        if (t(this.f1626b)) {
            r(this.f1626b, i, i5 + i7, i2, i6, iArr);
            int iK3 = k(this.f1626b) + this.f1626b.getMeasuredWidth();
            iL = l(this.f1626b) + this.f1626b.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f1626b.getMeasuredState());
            iMax2 = iK3;
        } else {
            iL = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (t(this.f1627c)) {
            iMax2 = Math.max(iMax2, r(this.f1627c, i, i5 + i7, i2, i6 + iL, iArr));
            iL += l(this.f1627c) + this.f1627c.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f1627c.getMeasuredState());
        }
        int iMax7 = Math.max(iMax, iL);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i5 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax7;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16);
        if (!this.f1620M) {
            i3 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt(i8);
            if (t(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i3 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i3);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof Z0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Z0 z02 = (Z0) parcelable;
        super.onRestoreInstanceState(z02.f810a);
        ActionMenuView actionMenuView = this.f1625a;
        m mVar = actionMenuView != null ? actionMenuView.f1585p : null;
        int i = z02.f3232c;
        if (i != 0 && this.f1619L != null && mVar != null && (menuItemFindItem = mVar.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (z02.d) {
            i iVar = this.f1624Q;
            removeCallbacks(iVar);
            post(iVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        d();
        C0364M0 c0364m0 = this.f1641t;
        boolean z2 = i == 1;
        if (z2 == c0364m0.f3184g) {
            return;
        }
        c0364m0.f3184g = z2;
        if (!c0364m0.h) {
            c0364m0.f3179a = c0364m0.f3182e;
            c0364m0.f3180b = c0364m0.f3183f;
            return;
        }
        if (z2) {
            int i2 = c0364m0.d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = c0364m0.f3182e;
            }
            c0364m0.f3179a = i2;
            int i3 = c0364m0.f3181c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = c0364m0.f3183f;
            }
            c0364m0.f3180b = i3;
            return;
        }
        int i4 = c0364m0.f3181c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = c0364m0.f3182e;
        }
        c0364m0.f3179a = i4;
        int i5 = c0364m0.d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = c0364m0.f3183f;
        }
        c0364m0.f3180b = i5;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C0409l c0409l;
        o oVar;
        Z0 z02 = new Z0(super.onSaveInstanceState());
        C0383W0 c0383w0 = this.f1619L;
        if (c0383w0 != null && (oVar = c0383w0.f3218b) != null) {
            z02.f3232c = oVar.f3055a;
        }
        ActionMenuView actionMenuView = this.f1625a;
        z02.d = (actionMenuView == null || (c0409l = actionMenuView.f1589t) == null || !c0409l.n()) ? false : true;
        return z02;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1610B = false;
        }
        if (!this.f1610B) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f1610B = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f1610B = false;
        return true;
    }

    public final int p(View view, int i, int i2, int[] iArr) {
        X0 x02 = (X0) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) x02).leftMargin - iArr[0];
        int iMax = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iJ, iMax + measuredWidth, view.getMeasuredHeight() + iJ);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) x02).rightMargin + iMax;
    }

    public final int q(View view, int i, int i2, int[] iArr) {
        X0 x02 = (X0) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) x02).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iJ, iMax, view.getMeasuredHeight() + iJ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) x02).leftMargin);
    }

    public final int r(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void s(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public void setBackInvokedCallbackEnabled(boolean z2) {
        if (this.f1623P != z2) {
            this.f1623P = z2;
            u();
        }
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(t.u(getContext(), i));
    }

    public void setCollapsible(boolean z2) {
        this.f1620M = z2;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f1643v) {
            this.f1643v = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f1642u) {
            this.f1642u = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i) {
        setLogo(t.u(getContext(), i));
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(t.u(getContext(), i));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(Y0 y02) {
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f1625a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.f1632k != i) {
            this.f1632k = i;
            if (i == 0) {
                this.f1631j = getContext();
            } else {
                this.f1631j = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitleMarginBottom(int i) {
        this.f1640s = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.f1638q = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.f1637p = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.f1639r = i;
        requestLayout();
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public final boolean t(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public final void u() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = AbstractC0381V0.a(this);
            C0383W0 c0383w0 = this.f1619L;
            boolean z2 = (c0383w0 == null || c0383w0.f3218b == null || onBackInvokedDispatcherA == null || !isAttachedToWindow() || !this.f1623P) ? false : true;
            if (z2 && this.f1622O == null) {
                if (this.f1621N == null) {
                    this.f1621N = AbstractC0381V0.b(new RunnableC0377T0(this, 0));
                }
                AbstractC0381V0.c(onBackInvokedDispatcherA, this.f1621N);
                this.f1622O = onBackInvokedDispatcherA;
                return;
            }
            if (z2 || (onBackInvokedDispatcher = this.f1622O) == null) {
                return;
            }
            AbstractC0381V0.d(onBackInvokedDispatcher, this.f1621N);
            this.f1622O = null;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.f1644w = 8388627;
        this.f1612D = new ArrayList();
        this.f1613E = new ArrayList();
        this.f1614F = new int[2];
        this.G = new C0182l(new RunnableC0377T0(this, 1));
        this.f1615H = new ArrayList();
        this.f1616I = new C0379U0(this);
        this.f1624Q = new i(13, this);
        Context context2 = getContext();
        int[] iArr = AbstractC0283a.f2444w;
        C0182l c0182lS = C0182l.s(context2, attributeSet, iArr, R.attr.toolbarStyle);
        WeakHashMap weakHashMap = S.f493a;
        M.d(this, context, iArr, attributeSet, (TypedArray) c0182lS.f544c, R.attr.toolbarStyle, 0);
        TypedArray typedArray = (TypedArray) c0182lS.f544c;
        this.f1633l = typedArray.getResourceId(28, 0);
        this.f1634m = typedArray.getResourceId(19, 0);
        this.f1644w = typedArray.getInteger(0, 8388627);
        this.f1635n = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f1640s = dimensionPixelOffset;
        this.f1639r = dimensionPixelOffset;
        this.f1638q = dimensionPixelOffset;
        this.f1637p = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f1637p = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f1638q = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f1639r = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f1640s = dimensionPixelOffset5;
        }
        this.f1636o = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        C0364M0 c0364m0 = this.f1641t;
        c0364m0.h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            c0364m0.f3182e = dimensionPixelSize;
            c0364m0.f3179a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            c0364m0.f3183f = dimensionPixelSize2;
            c0364m0.f3180b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            c0364m0.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f1642u = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f1643v = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f1629f = c0182lS.h(4);
        this.f1630g = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f1631j = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableH = c0182lS.h(16);
        if (drawableH != null) {
            setNavigationIcon(drawableH);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableH2 = c0182lS.h(11);
        if (drawableH2 != null) {
            setLogo(drawableH2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(c0182lS.g(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(c0182lS.g(20));
        }
        if (typedArray.hasValue(14)) {
            m(typedArray.getResourceId(14, 0));
        }
        c0182lS.u();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        X0 x02 = new X0(context, attributeSet);
        x02.f3220a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0283a.f2426b);
        x02.f3220a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        x02.f3221b = 0;
        return x02;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        C0339A c0339a = this.h;
        if (c0339a != null) {
            c0339a.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.h.setImageDrawable(drawable);
        } else {
            C0339A c0339a = this.h;
            if (c0339a != null) {
                c0339a.setImageDrawable(this.f1629f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f1628e == null) {
                this.f1628e = new C0341B(getContext(), null, 0);
            }
            if (!o(this.f1628e)) {
                b(this.f1628e, true);
            }
        } else {
            C0341B c0341b = this.f1628e;
            if (c0341b != null && o(c0341b)) {
                removeView(this.f1628e);
                this.f1613E.remove(this.f1628e);
            }
        }
        C0341B c0341b2 = this.f1628e;
        if (c0341b2 != null) {
            c0341b2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f1628e == null) {
            this.f1628e = new C0341B(getContext(), null, 0);
        }
        C0341B c0341b = this.f1628e;
        if (c0341b != null) {
            c0341b.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        C0339A c0339a = this.d;
        if (c0339a != null) {
            c0339a.setContentDescription(charSequence);
            c1.a(this.d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!o(this.d)) {
                b(this.d, true);
            }
        } else {
            C0339A c0339a = this.d;
            if (c0339a != null && o(c0339a)) {
                removeView(this.d);
                this.f1613E.remove(this.d);
            }
        }
        C0339A c0339a2 = this.d;
        if (c0339a2 != null) {
            c0339a2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C0390b0 c0390b0 = this.f1627c;
            if (c0390b0 != null && o(c0390b0)) {
                removeView(this.f1627c);
                this.f1613E.remove(this.f1627c);
            }
        } else {
            if (this.f1627c == null) {
                Context context = getContext();
                C0390b0 c0390b02 = new C0390b0(context, null);
                this.f1627c = c0390b02;
                c0390b02.setSingleLine();
                this.f1627c.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f1634m;
                if (i != 0) {
                    this.f1627c.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f1609A;
                if (colorStateList != null) {
                    this.f1627c.setTextColor(colorStateList);
                }
            }
            if (!o(this.f1627c)) {
                b(this.f1627c, true);
            }
        }
        C0390b0 c0390b03 = this.f1627c;
        if (c0390b03 != null) {
            c0390b03.setText(charSequence);
        }
        this.f1646y = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f1609A = colorStateList;
        C0390b0 c0390b0 = this.f1627c;
        if (c0390b0 != null) {
            c0390b0.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C0390b0 c0390b0 = this.f1626b;
            if (c0390b0 != null && o(c0390b0)) {
                removeView(this.f1626b);
                this.f1613E.remove(this.f1626b);
            }
        } else {
            if (this.f1626b == null) {
                Context context = getContext();
                C0390b0 c0390b02 = new C0390b0(context, null);
                this.f1626b = c0390b02;
                c0390b02.setSingleLine();
                this.f1626b.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f1633l;
                if (i != 0) {
                    this.f1626b.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f1647z;
                if (colorStateList != null) {
                    this.f1626b.setTextColor(colorStateList);
                }
            }
            if (!o(this.f1626b)) {
                b(this.f1626b, true);
            }
        }
        C0390b0 c0390b03 = this.f1626b;
        if (c0390b03 != null) {
            c0390b03.setText(charSequence);
        }
        this.f1645x = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f1647z = colorStateList;
        C0390b0 c0390b0 = this.f1626b;
        if (c0390b0 != null) {
            c0390b0.setTextColor(colorStateList);
        }
    }
}
