package androidx.appcompat.widget;

import A0.c;
import Z0.f;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.ActivityChooserView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import k.InterfaceC0330A;
import k.l;
import k.m;
import k.o;
import l.AbstractC0430v0;
import l.C0379U0;
import l.C0399g;
import l.C0405j;
import l.C0409l;
import l.C0413n;
import l.C0428u0;
import l.InterfaceC0411m;
import l.InterfaceC0415o;

/* JADX INFO: loaded from: classes2.dex */
public class ActionMenuView extends AbstractC0430v0 implements l, InterfaceC0330A {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public m f1585p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Context f1586q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1587r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1588s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C0409l f1589t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C0379U0 f1590u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1591v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1592w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f1593x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f1594y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public InterfaceC0415o f1595z;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.f1593x = (int) (56.0f * f2);
        this.f1594y = (int) (f2 * 4.0f);
        this.f1586q = context;
        this.f1587r = 0;
    }

    public static C0413n j() {
        C0413n c0413n = new C0413n(-2, -2);
        c0413n.f3302a = false;
        ((LinearLayout.LayoutParams) c0413n).gravity = 16;
        return c0413n;
    }

    public static C0413n k(ViewGroup.LayoutParams layoutParams) {
        C0413n c0413n;
        if (layoutParams == null) {
            return j();
        }
        if (layoutParams instanceof C0413n) {
            C0413n c0413n2 = (C0413n) layoutParams;
            c0413n = new C0413n(c0413n2);
            c0413n.f3302a = c0413n2.f3302a;
        } else {
            c0413n = new C0413n(layoutParams);
        }
        if (((LinearLayout.LayoutParams) c0413n).gravity <= 0) {
            ((LinearLayout.LayoutParams) c0413n).gravity = 16;
        }
        return c0413n;
    }

    @Override // k.l
    public final boolean b(o oVar) {
        return this.f1585p.q(oVar, null, 0);
    }

    @Override // k.InterfaceC0330A
    public final void c(m mVar) {
        this.f1585p = mVar;
    }

    @Override // l.AbstractC0430v0, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0413n;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // l.AbstractC0430v0
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ C0428u0 generateDefaultLayoutParams() {
        return j();
    }

    @Override // l.AbstractC0430v0
    /* JADX INFO: renamed from: g */
    public final C0428u0 generateLayoutParams(AttributeSet attributeSet) {
        return new C0413n(getContext(), attributeSet);
    }

    @Override // l.AbstractC0430v0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return j();
    }

    @Override // l.AbstractC0430v0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return k(layoutParams);
    }

    public Menu getMenu() {
        if (this.f1585p == null) {
            Context context = getContext();
            m mVar = new m(context);
            this.f1585p = mVar;
            mVar.f3031e = new c(24, this);
            C0409l c0409l = new C0409l(context);
            this.f1589t = c0409l;
            c0409l.f3286m = true;
            c0409l.f3287n = true;
            c0409l.f3280e = new f();
            this.f1585p.b(c0409l, this.f1586q);
            C0409l c0409l2 = this.f1589t;
            c0409l2.h = this;
            this.f1585p = c0409l2.f3279c;
        }
        return this.f1585p;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C0409l c0409l = this.f1589t;
        C0405j c0405j = c0409l.f3283j;
        if (c0405j != null) {
            return c0405j.getDrawable();
        }
        if (c0409l.f3285l) {
            return c0409l.f3284k;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f1587r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // l.AbstractC0430v0
    /* JADX INFO: renamed from: h */
    public final /* bridge */ /* synthetic */ C0428u0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return k(layoutParams);
    }

    public final boolean l(int i) {
        boolean zC = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof InterfaceC0411m)) {
            zC = ((InterfaceC0411m) childAt).c();
        }
        return (i <= 0 || !(childAt2 instanceof InterfaceC0411m)) ? zC : ((InterfaceC0411m) childAt2).b() | zC;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C0409l c0409l = this.f1589t;
        if (c0409l != null) {
            c0409l.l(false);
            if (this.f1589t.n()) {
                this.f1589t.e();
                this.f1589t.o();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0409l c0409l = this.f1589t;
        if (c0409l != null) {
            c0409l.e();
            C0399g c0399g = c0409l.f3294u;
            if (c0399g == null || !c0399g.b()) {
                return;
            }
            c0399g.i.dismiss();
        }
    }

    @Override // l.AbstractC0430v0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        int width;
        int paddingLeft;
        if (!this.f1591v) {
            super.onLayout(z2, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i5 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i6 = i3 - i;
        int paddingRight = (i6 - getPaddingRight()) - getPaddingLeft();
        boolean z3 = getLayoutDirection() == 1;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                C0413n c0413n = (C0413n) childAt.getLayoutParams();
                if (c0413n.f3302a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (l(i9)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z3) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) c0413n).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c0413n).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i10 = i5 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i10, width, measuredHeight + i10);
                    paddingRight -= measuredWidth;
                    i7 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c0413n).leftMargin) + ((LinearLayout.LayoutParams) c0413n).rightMargin;
                    l(i9);
                    i8++;
                }
            }
        }
        if (childCount == 1 && i7 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i11 = (i6 / 2) - (measuredWidth2 / 2);
            int i12 = i5 - (measuredHeight2 / 2);
            childAt2.layout(i11, i12, measuredWidth2 + i11, measuredHeight2 + i12);
            return;
        }
        int i13 = i8 - (i7 ^ 1);
        int iMax = Math.max(0, i13 > 0 ? paddingRight / i13 : 0);
        if (z3) {
            int width2 = getWidth() - getPaddingRight();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt3 = getChildAt(i14);
                C0413n c0413n2 = (C0413n) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c0413n2.f3302a) {
                    int i15 = width2 - ((LinearLayout.LayoutParams) c0413n2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i16 = i5 - (measuredHeight3 / 2);
                    childAt3.layout(i15 - measuredWidth3, i16, i15, measuredHeight3 + i16);
                    width2 = i15 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c0413n2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt4 = getChildAt(i17);
            C0413n c0413n3 = (C0413n) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c0413n3.f3302a) {
                int i18 = paddingLeft2 + ((LinearLayout.LayoutParams) c0413n3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i19 = i5 - (measuredHeight4 / 2);
                childAt4.layout(i18, i19, i18 + measuredWidth4, measuredHeight4 + i19);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) c0413n3).rightMargin + iMax + i18;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v40 */
    @Override // l.AbstractC0430v0, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        ?? r11;
        int i5;
        int i6;
        m mVar;
        boolean z2 = this.f1591v;
        boolean z3 = View.MeasureSpec.getMode(i) == 1073741824;
        this.f1591v = z3;
        if (z2 != z3) {
            this.f1592w = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.f1591v && (mVar = this.f1585p) != null && size != this.f1592w) {
            this.f1592w = size;
            mVar.p(true);
        }
        int childCount = getChildCount();
        if (!this.f1591v || childCount <= 0) {
            for (int i7 = 0; i7 < childCount; i7++) {
                C0413n c0413n = (C0413n) getChildAt(i7).getLayoutParams();
                ((LinearLayout.LayoutParams) c0413n).rightMargin = 0;
                ((LinearLayout.LayoutParams) c0413n).leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(i2);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
        int i8 = size2 - paddingRight;
        int i9 = this.f1593x;
        int i10 = i8 / i9;
        int i11 = i8 % i9;
        if (i10 == 0) {
            setMeasuredDimension(i8, 0);
            return;
        }
        int i12 = (i11 / i10) + i9;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i13 = 0;
        int iMax2 = 0;
        int i14 = 0;
        boolean z4 = false;
        int i15 = 0;
        long j2 = 0;
        while (true) {
            i3 = this.f1594y;
            if (i14 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i14);
            int i16 = size3;
            int i17 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i5 = i12;
            } else {
                boolean z5 = childAt instanceof ActionMenuItemView;
                i13++;
                if (z5) {
                    childAt.setPadding(i3, 0, i3, 0);
                }
                C0413n c0413n2 = (C0413n) childAt.getLayoutParams();
                c0413n2.f3306f = false;
                c0413n2.f3304c = 0;
                c0413n2.f3303b = 0;
                c0413n2.d = false;
                ((LinearLayout.LayoutParams) c0413n2).leftMargin = 0;
                ((LinearLayout.LayoutParams) c0413n2).rightMargin = 0;
                c0413n2.f3305e = z5 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i18 = c0413n2.f3302a ? 1 : i10;
                C0413n c0413n3 = (C0413n) childAt.getLayoutParams();
                int i19 = i10;
                i5 = i12;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i17, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z5 ? (ActionMenuItemView) childAt : null;
                boolean z6 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                boolean z7 = z6;
                if (i18 <= 0 || (z6 && i18 < 2)) {
                    i6 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i5 * i18, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i6 = measuredWidth / i5;
                    if (measuredWidth % i5 != 0) {
                        i6++;
                    }
                    if (z7 && i6 < 2) {
                        i6 = 2;
                    }
                }
                c0413n3.d = !c0413n3.f3302a && z7;
                c0413n3.f3303b = i6;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6 * i5, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i6);
                if (c0413n2.d) {
                    i15++;
                }
                if (c0413n2.f3302a) {
                    z4 = true;
                }
                i10 = i19 - i6;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i6 == 1) {
                    j2 |= (long) (1 << i14);
                }
            }
            i14++;
            size3 = i16;
            paddingBottom = i17;
            i12 = i5;
        }
        int i20 = size3;
        int i21 = i10;
        int i22 = i12;
        boolean z8 = z4 && i13 == 2;
        int i23 = i21;
        boolean z9 = false;
        while (i15 > 0 && i23 > 0) {
            int i24 = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
            long j3 = 0;
            int i25 = 0;
            int i26 = 0;
            while (i26 < childCount2) {
                boolean z10 = z8;
                C0413n c0413n4 = (C0413n) getChildAt(i26).getLayoutParams();
                int i27 = iMax;
                if (c0413n4.d) {
                    int i28 = c0413n4.f3303b;
                    if (i28 < i24) {
                        j3 = 1 << i26;
                        i24 = i28;
                        i25 = 1;
                    } else if (i28 == i24) {
                        j3 |= 1 << i26;
                        i25++;
                    }
                }
                i26++;
                iMax = i27;
                z8 = z10;
            }
            boolean z11 = z8;
            i4 = iMax;
            j2 |= j3;
            if (i25 > i23) {
                break;
            }
            int i29 = i24 + 1;
            int i30 = 0;
            while (i30 < childCount2) {
                View childAt2 = getChildAt(i30);
                C0413n c0413n5 = (C0413n) childAt2.getLayoutParams();
                boolean z12 = z4;
                long j4 = 1 << i30;
                if ((j3 & j4) != 0) {
                    if (z11 && c0413n5.f3305e) {
                        r11 = 1;
                        r11 = 1;
                        if (i23 == 1) {
                            childAt2.setPadding(i3 + i22, 0, i3, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    c0413n5.f3303b += r11;
                    c0413n5.f3306f = r11;
                    i23--;
                } else if (c0413n5.f3303b == i29) {
                    j2 |= j4;
                }
                i30++;
                z4 = z12;
            }
            iMax = i4;
            z8 = z11;
            z9 = true;
        }
        i4 = iMax;
        boolean z13 = !z4 && i13 == 1;
        if (i23 > 0 && j2 != 0 && (i23 < i13 - 1 || z13 || iMax2 > 1)) {
            float fBitCount = Long.bitCount(j2);
            if (!z13) {
                if ((j2 & 1) != 0 && !((C0413n) getChildAt(0).getLayoutParams()).f3305e) {
                    fBitCount -= 0.5f;
                }
                int i31 = childCount2 - 1;
                if ((j2 & ((long) (1 << i31))) != 0 && !((C0413n) getChildAt(i31).getLayoutParams()).f3305e) {
                    fBitCount -= 0.5f;
                }
            }
            int i32 = fBitCount > 0.0f ? (int) ((i23 * i22) / fBitCount) : 0;
            boolean z14 = z9;
            for (int i33 = 0; i33 < childCount2; i33++) {
                if ((j2 & ((long) (1 << i33))) != 0) {
                    View childAt3 = getChildAt(i33);
                    C0413n c0413n6 = (C0413n) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c0413n6.f3304c = i32;
                        c0413n6.f3306f = true;
                        if (i33 == 0 && !c0413n6.f3305e) {
                            ((LinearLayout.LayoutParams) c0413n6).leftMargin = (-i32) / 2;
                        }
                        z14 = true;
                    } else if (c0413n6.f3302a) {
                        c0413n6.f3304c = i32;
                        c0413n6.f3306f = true;
                        ((LinearLayout.LayoutParams) c0413n6).rightMargin = (-i32) / 2;
                        z14 = true;
                    } else {
                        if (i33 != 0) {
                            ((LinearLayout.LayoutParams) c0413n6).leftMargin = i32 / 2;
                        }
                        if (i33 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) c0413n6).rightMargin = i32 / 2;
                        }
                    }
                }
            }
            z9 = z14;
        }
        if (z9) {
            for (int i34 = 0; i34 < childCount2; i34++) {
                View childAt4 = getChildAt(i34);
                C0413n c0413n7 = (C0413n) childAt4.getLayoutParams();
                if (c0413n7.f3306f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c0413n7.f3303b * i22) + c0413n7.f3304c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i8, mode != 1073741824 ? i4 : i20);
    }

    public void setExpandedActionViewsExclusive(boolean z2) {
        this.f1589t.f3291r = z2;
    }

    public void setOnMenuItemClickListener(InterfaceC0415o interfaceC0415o) {
        this.f1595z = interfaceC0415o;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C0409l c0409l = this.f1589t;
        C0405j c0405j = c0409l.f3283j;
        if (c0405j != null) {
            c0405j.setImageDrawable(drawable);
        } else {
            c0409l.f3285l = true;
            c0409l.f3284k = drawable;
        }
    }

    public void setOverflowReserved(boolean z2) {
        this.f1588s = z2;
    }

    public void setPopupTheme(int i) {
        if (this.f1587r != i) {
            this.f1587r = i;
            if (i == 0) {
                this.f1586q = getContext();
            } else {
                this.f1586q = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(C0409l c0409l) {
        this.f1589t = c0409l;
        c0409l.h = this;
        this.f1585p = c0409l.f3279c;
    }

    @Override // l.AbstractC0430v0, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0413n(getContext(), attributeSet);
    }
}
