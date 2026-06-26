package androidx.appcompat.widget;

import L.S;
import L.Y;
import O0.e;
import U.t;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.camera.com.R;
import f.AbstractC0283a;
import j.AbstractC0322a;
import k.InterfaceC0330A;
import k.m;
import l.C0387a;
import l.C0399g;
import l.C0409l;

/* JADX INFO: loaded from: classes2.dex */
public class ActionBarContextView extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0387a f1540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f1541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionMenuView f1542c;
    public C0409l d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Y f1544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1545g;
    public boolean h;
    public CharSequence i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f1546j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f1547k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f1548l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f1549m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LinearLayout f1550n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TextView f1551o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public TextView f1552p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f1553q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f1554r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1555s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f1556t;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        int resourceId;
        super(context, attributeSet, R.attr.actionModeStyle);
        this.f1540a = new C0387a(this);
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f1541b = context;
        } else {
            this.f1541b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0283a.d, R.attr.actionModeStyle, 0);
        setBackground((!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : t.u(context, resourceId));
        this.f1553q = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f1554r = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.f1543e = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.f1556t = typedArrayObtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static int f(View view, int i, int i2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, i - view.getMeasuredWidth());
    }

    public static int g(View view, int i, int i2, int i3, boolean z2) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = ((i3 - measuredHeight) / 2) + i2;
        if (z2) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z2 ? -measuredWidth : measuredWidth;
    }

    public final void c(AbstractC0322a abstractC0322a) {
        View view = this.f1547k;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f1556t, (ViewGroup) this, false);
            this.f1547k = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f1547k);
        }
        View viewFindViewById = this.f1547k.findViewById(R.id.action_mode_close_button);
        this.f1548l = viewFindViewById;
        viewFindViewById.setOnClickListener(new e(3, abstractC0322a));
        m mVarC = abstractC0322a.c();
        C0409l c0409l = this.d;
        if (c0409l != null) {
            c0409l.e();
            C0399g c0399g = c0409l.f3294u;
            if (c0399g != null && c0399g.b()) {
                c0399g.i.dismiss();
            }
        }
        C0409l c0409l2 = new C0409l(getContext());
        this.d = c0409l2;
        c0409l2.f3286m = true;
        c0409l2.f3287n = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        mVarC.b(this.d, this.f1541b);
        C0409l c0409l3 = this.d;
        InterfaceC0330A interfaceC0330A = c0409l3.h;
        if (interfaceC0330A == null) {
            InterfaceC0330A interfaceC0330A2 = (InterfaceC0330A) c0409l3.d.inflate(c0409l3.f3281f, (ViewGroup) this, false);
            c0409l3.h = interfaceC0330A2;
            interfaceC0330A2.c(c0409l3.f3279c);
            c0409l3.l(true);
        }
        InterfaceC0330A interfaceC0330A3 = c0409l3.h;
        if (interfaceC0330A != interfaceC0330A3) {
            ((ActionMenuView) interfaceC0330A3).setPresenter(c0409l3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) interfaceC0330A3;
        this.f1542c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f1542c, layoutParams);
    }

    public final void d() {
        if (this.f1550n == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f1550n = linearLayout;
            this.f1551o = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f1552p = (TextView) this.f1550n.findViewById(R.id.action_bar_subtitle);
            int i = this.f1553q;
            if (i != 0) {
                this.f1551o.setTextAppearance(getContext(), i);
            }
            int i2 = this.f1554r;
            if (i2 != 0) {
                this.f1552p.setTextAppearance(getContext(), i2);
            }
        }
        this.f1551o.setText(this.i);
        this.f1552p.setText(this.f1546j);
        boolean zIsEmpty = TextUtils.isEmpty(this.i);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f1546j);
        this.f1552p.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f1550n.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f1550n.getParent() == null) {
            addView(this.f1550n);
        }
    }

    public final void e() {
        removeAllViews();
        this.f1549m = null;
        this.f1542c = null;
        this.d = null;
        View view = this.f1548l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.f1544f != null ? this.f1540a.f3234b : getVisibility();
    }

    public int getContentHeight() {
        return this.f1543e;
    }

    public CharSequence getSubtitle() {
        return this.f1546j;
    }

    public CharSequence getTitle() {
        return this.i;
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i) {
        if (i != getVisibility()) {
            Y y2 = this.f1544f;
            if (y2 != null) {
                y2.b();
            }
            super.setVisibility(i);
        }
    }

    public final Y i(int i, long j2) {
        Y y2 = this.f1544f;
        if (y2 != null) {
            y2.b();
        }
        C0387a c0387a = this.f1540a;
        if (i != 0) {
            Y yA = S.a(this);
            yA.a(0.0f);
            yA.c(j2);
            c0387a.f3235c.f1544f = yA;
            c0387a.f3234b = i;
            yA.d(c0387a);
            return yA;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        Y yA2 = S.a(this);
        yA2.a(1.0f);
        yA2.c(j2);
        c0387a.f3235c.f1544f = yA2;
        c0387a.f3234b = i;
        yA2.d(c0387a);
        return yA2;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC0283a.f2425a, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        C0409l c0409l = this.d;
        if (c0409l != null) {
            Configuration configuration2 = c0409l.f3278b.getResources().getConfiguration();
            int i = configuration2.screenWidthDp;
            int i2 = configuration2.screenHeightDp;
            c0409l.f3290q = (configuration2.smallestScreenWidthDp > 600 || i > 600 || (i > 960 && i2 > 720) || (i > 720 && i2 > 960)) ? 5 : (i >= 500 || (i > 640 && i2 > 480) || (i > 480 && i2 > 640)) ? 4 : i >= 360 ? 3 : 2;
            m mVar = c0409l.f3279c;
            if (mVar != null) {
                mVar.p(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0409l c0409l = this.d;
        if (c0409l != null) {
            c0409l.e();
            C0399g c0399g = this.d.f3294u;
            if (c0399g == null || !c0399g.b()) {
                return;
            }
            c0399g.i.dismiss();
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.h = false;
        }
        if (!this.h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.h = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.h = false;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        boolean z3 = getLayoutDirection() == 1;
        int paddingRight = z3 ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.f1547k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1547k.getLayoutParams();
            int i5 = z3 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i6 = z3 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i7 = z3 ? paddingRight - i5 : paddingRight + i5;
            int iG = g(this.f1547k, i7, paddingTop, paddingTop2, z3) + i7;
            paddingRight = z3 ? iG - i6 : iG + i6;
        }
        LinearLayout linearLayout = this.f1550n;
        if (linearLayout != null && this.f1549m == null && linearLayout.getVisibility() != 8) {
            paddingRight += g(this.f1550n, paddingRight, paddingTop, paddingTop2, z3);
        }
        View view2 = this.f1549m;
        if (view2 != null) {
            g(view2, paddingRight, paddingTop, paddingTop2, z3);
        }
        int paddingLeft = z3 ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        ActionMenuView actionMenuView = this.f1542c;
        if (actionMenuView != null) {
            g(actionMenuView, paddingLeft, paddingTop, paddingTop2, !z3);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i2) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = this.f1543e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i2);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f1547k;
        if (view != null) {
            int iF = f(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1547k.getLayoutParams();
            paddingLeft = iF - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f1542c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = f(this.f1542c, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.f1550n;
        if (linearLayout != null && this.f1549m == null) {
            if (this.f1555s) {
                this.f1550n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f1550n.getMeasuredWidth();
                boolean z2 = measuredWidth <= paddingLeft;
                if (z2) {
                    paddingLeft -= measuredWidth;
                }
                this.f1550n.setVisibility(z2 ? 0 : 8);
            } else {
                paddingLeft = f(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.f1549m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = i3 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i3 >= 0) {
                paddingLeft = Math.min(i3, paddingLeft);
            }
            int i5 = layoutParams.height;
            int i6 = i5 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i5 >= 0) {
                iMin = Math.min(i5, iMin);
            }
            this.f1549m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i4), View.MeasureSpec.makeMeasureSpec(iMin, i6));
        }
        if (this.f1543e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            int measuredHeight = getChildAt(i8).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i7) {
                i7 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i7);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1545g = false;
        }
        if (!this.f1545g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f1545g = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f1545g = false;
        return true;
    }

    public void setContentHeight(int i) {
        this.f1543e = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f1549m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f1549m = view;
        if (view != null && (linearLayout = this.f1550n) != null) {
            removeView(linearLayout);
            this.f1550n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f1546j = charSequence;
        d();
    }

    public void setTitle(CharSequence charSequence) {
        this.i = charSequence;
        d();
        S.i(this, charSequence);
    }

    public void setTitleOptional(boolean z2) {
        if (z2 != this.f1555s) {
            requestLayout();
        }
        this.f1555s = z2;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
