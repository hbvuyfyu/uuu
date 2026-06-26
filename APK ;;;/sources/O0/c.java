package O0;

import L.AbstractC0191v;
import L.I;
import L.S;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.support.v4.view.PointerIconCompat;
import android.text.TextUtils;
import android.util.Log;
import android.util.StateSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.WeakHashMap;
import k.o;
import k.z;
import l.c1;
import x0.AbstractC0541a;
import z0.C0551a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends FrameLayout implements z {
    public static final int[] G = {R.attr.state_checked};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final Z0.f f687H = new Z0.f();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final b f688I = new b();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f689A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f690B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f691C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f692D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f693E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public C0551a f694F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f697c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f700g;
    public float h;
    public float i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f701j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f702k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final FrameLayout f703l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final View f704m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ImageView f705n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ViewGroup f706o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final TextView f707p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final TextView f708q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f709r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f710s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public o f711t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ColorStateList f712u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Drawable f713v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Drawable f714w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ValueAnimator f715x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Z0.f f716y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f717z;

    public c(Context context) {
        super(context);
        this.f695a = false;
        this.f709r = -1;
        this.f710s = 0;
        this.f716y = f687H;
        this.f717z = 0.0f;
        this.f689A = false;
        this.f690B = 0;
        this.f691C = 0;
        this.f692D = false;
        this.f693E = 0;
        int i = 1;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.f703l = (FrameLayout) findViewById(com.camera.com.R.id.navigation_bar_item_icon_container);
        this.f704m = findViewById(com.camera.com.R.id.navigation_bar_item_active_indicator_view);
        ImageView imageView = (ImageView) findViewById(com.camera.com.R.id.navigation_bar_item_icon_view);
        this.f705n = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(com.camera.com.R.id.navigation_bar_item_labels_group);
        this.f706o = viewGroup;
        TextView textView = (TextView) findViewById(com.camera.com.R.id.navigation_bar_item_small_label_view);
        this.f707p = textView;
        TextView textView2 = (TextView) findViewById(com.camera.com.R.id.navigation_bar_item_large_label_view);
        this.f708q = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.d = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.f698e = viewGroup.getPaddingBottom();
        this.f699f = getResources().getDimensionPixelSize(com.camera.com.R.dimen.m3_navigation_item_active_indicator_label_padding);
        WeakHashMap weakHashMap = S.f493a;
        textView.setImportantForAccessibility(2);
        textView2.setImportantForAccessibility(2);
        setFocusable(true);
        b(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new B0.a(i, (C0.a) this));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void f(android.widget.TextView r4, int r5) {
        /*
            r4.setTextAppearance(r5)
            android.content.Context r0 = r4.getContext()
            r1 = 0
            if (r5 != 0) goto Lb
            goto L1f
        Lb:
            int[] r2 = w0.AbstractC0539a.f4336C
            android.content.res.TypedArray r5 = r0.obtainStyledAttributes(r5, r2)
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            boolean r3 = r5.getValue(r1, r2)
            r5.recycle()
            if (r3 != 0) goto L21
        L1f:
            r5 = r1
            goto L4c
        L21:
            int r5 = r2.getComplexUnit()
            r3 = 2
            if (r5 != r3) goto L3e
            int r5 = r2.data
            float r5 = android.util.TypedValue.complexToFloat(r5)
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            float r5 = r5 * r0
            int r5 = java.lang.Math.round(r5)
            goto L4c
        L3e:
            int r5 = r2.data
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r5 = android.util.TypedValue.complexToDimensionPixelSize(r5, r0)
        L4c:
            if (r5 == 0) goto L52
            float r5 = (float) r5
            r4.setTextSize(r1, r5)
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: O0.c.f(android.widget.TextView, int):void");
    }

    public static void g(View view, float f2, float f3, int i) {
        view.setScaleX(f2);
        view.setScaleY(f3);
        view.setVisibility(i);
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.f703l;
        return frameLayout != null ? frameLayout : this.f705n;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i = 0;
        for (int i2 = 0; i2 < iIndexOfChild; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if ((childAt instanceof c) && childAt.getVisibility() == 0) {
                i++;
            }
        }
        return i;
    }

    private int getSuggestedIconHeight() {
        return getIconOrContainer().getMeasuredHeight() + ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin;
    }

    private int getSuggestedIconWidth() {
        C0551a c0551a = this.f694F;
        int minimumWidth = c0551a == null ? 0 : c0551a.getMinimumWidth() - this.f694F.f4422e.f4457b.f4452w.intValue();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.rightMargin) + this.f705n.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.leftMargin);
    }

    public static void h(View view, int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.bottomMargin = i;
        layoutParams.gravity = i2;
        view.setLayoutParams(layoutParams);
    }

    public static void k(View view, int i) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
    }

    @Override // k.z
    public final void a(o oVar) {
        this.f711t = oVar;
        setCheckable(oVar.isCheckable());
        setChecked(oVar.isChecked());
        setEnabled(oVar.isEnabled());
        setIcon(oVar.getIcon());
        setTitle(oVar.f3058e);
        setId(oVar.f3055a);
        if (!TextUtils.isEmpty(oVar.f3068q)) {
            setContentDescription(oVar.f3068q);
        }
        c1.a(this, !TextUtils.isEmpty(oVar.f3069r) ? oVar.f3069r : oVar.f3058e);
        setVisibility(oVar.isVisible() ? 0 : 8);
        this.f695a = true;
    }

    public final void b(float f2, float f3) {
        this.f700g = f2 - f3;
        this.h = (f3 * 1.0f) / f2;
        this.i = (f2 * 1.0f) / f3;
    }

    public final void c() {
        o oVar = this.f711t;
        if (oVar != null) {
            setChecked(oVar.isChecked());
        }
    }

    public final void d() {
        Drawable rippleDrawable = this.f697c;
        ColorStateList colorStateList = this.f696b;
        FrameLayout frameLayout = this.f703l;
        RippleDrawable rippleDrawable2 = null;
        boolean z2 = true;
        if (colorStateList != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.f689A && getActiveIndicatorDrawable() != null && frameLayout != null && activeIndicatorDrawable != null) {
                rippleDrawable2 = new RippleDrawable(R0.a.b(this.f696b), null, activeIndicatorDrawable);
                z2 = false;
            } else if (rippleDrawable == null) {
                ColorStateList colorStateList2 = this.f696b;
                int[] iArr = R0.a.d;
                int iA = R0.a.a(colorStateList2, R0.a.f808c);
                int[] iArr2 = R0.a.f807b;
                rippleDrawable = new RippleDrawable(new ColorStateList(new int[][]{iArr, iArr2, StateSet.NOTHING}, new int[]{iA, R0.a.a(colorStateList2, iArr2), R0.a.a(colorStateList2, R0.a.f806a)}), null, null);
            }
        }
        if (frameLayout != null) {
            frameLayout.setPadding(0, 0, 0, 0);
            frameLayout.setForeground(rippleDrawable2);
        }
        WeakHashMap weakHashMap = S.f493a;
        setBackground(rippleDrawable);
        setDefaultFocusHighlightEnabled(z2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.f703l;
        if (frameLayout != null && this.f689A) {
            frameLayout.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(float f2, float f3) {
        View view = this.f704m;
        if (view != null) {
            Z0.f fVar = this.f716y;
            fVar.getClass();
            view.setScaleX(AbstractC0541a.a(0.4f, 1.0f, f2));
            view.setScaleY(fVar.c(f2, f3));
            view.setAlpha(AbstractC0541a.b(0.0f, 1.0f, f3 == 0.0f ? 0.8f : 0.0f, f3 == 0.0f ? 1.0f : 0.2f, f2));
        }
        this.f717z = f2;
    }

    public Drawable getActiveIndicatorDrawable() {
        View view = this.f704m;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    public C0551a getBadge() {
        return this.f694F;
    }

    public int getItemBackgroundResId() {
        return com.camera.com.R.drawable.mtrl_navigation_bar_item_background;
    }

    @Override // k.z
    public o getItemData() {
        return this.f711t;
    }

    public int getItemDefaultMarginResId() {
        return com.camera.com.R.dimen.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f709r;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        ViewGroup viewGroup = this.f706o;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return viewGroup.getMeasuredHeight() + getSuggestedIconHeight() + (viewGroup.getVisibility() == 0 ? this.f699f : 0) + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        ViewGroup viewGroup = this.f706o;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), viewGroup.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
    }

    public final void i(View view) {
        if (this.f694F != null) {
            if (view != null) {
                setClipChildren(true);
                setClipToPadding(true);
                C0551a c0551a = this.f694F;
                if (c0551a != null) {
                    if (c0551a.c() != null) {
                        c0551a.c().setForeground(null);
                    } else {
                        view.getOverlay().remove(c0551a);
                    }
                }
            }
            this.f694F = null;
        }
    }

    public final void j(int i) {
        View view = this.f704m;
        if (view == null || i <= 0) {
            return;
        }
        int iMin = Math.min(this.f690B, i - (this.f693E * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.height = (this.f692D && this.f701j == 2) ? iMin : this.f691C;
        layoutParams.width = iMin;
        view.setLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        o oVar = this.f711t;
        if (oVar != null && oVar.isCheckable() && this.f711t.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, G);
        }
        return iArrOnCreateDrawableState;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r9) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: O0.c.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        post(new I.a(this, i, 1));
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        View view = this.f704m;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
        d();
    }

    public void setActiveIndicatorEnabled(boolean z2) {
        this.f689A = z2;
        d();
        View view = this.f704m;
        if (view != null) {
            view.setVisibility(z2 ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i) {
        this.f691C = i;
        j(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i) {
        if (this.f699f != i) {
            this.f699f = i;
            c();
        }
    }

    public void setActiveIndicatorMarginHorizontal(int i) {
        this.f693E = i;
        j(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z2) {
        this.f692D = z2;
    }

    public void setActiveIndicatorWidth(int i) {
        this.f690B = i;
        j(getWidth());
    }

    public void setBadge(C0551a c0551a) {
        C0551a c0551a2 = this.f694F;
        if (c0551a2 == c0551a) {
            return;
        }
        boolean z2 = c0551a2 != null;
        ImageView imageView = this.f705n;
        if (z2 && imageView != null) {
            Log.w("NavigationBar", "Multiple badges shouldn't be attached to one item.");
            i(imageView);
        }
        this.f694F = c0551a;
        if (imageView == null || c0551a == null) {
            return;
        }
        setClipChildren(false);
        setClipToPadding(false);
        C0551a c0551a3 = this.f694F;
        Rect rect = new Rect();
        imageView.getDrawingRect(rect);
        c0551a3.setBounds(rect);
        c0551a3.h(imageView, null);
        if (c0551a3.c() != null) {
            c0551a3.c().setForeground(c0551a3);
        } else {
            imageView.getOverlay().add(c0551a3);
        }
    }

    public void setCheckable(boolean z2) {
        refreshDrawableState();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setChecked(boolean r13) {
        /*
            Method dump skipped, instruction units count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: O0.c.setChecked(boolean):void");
    }

    @Override // android.view.View
    public void setEnabled(boolean z2) {
        super.setEnabled(z2);
        this.f707p.setEnabled(z2);
        this.f708q.setEnabled(z2);
        this.f705n.setEnabled(z2);
        if (z2) {
            I.d(this, AbstractC0191v.b(getContext(), PointerIconCompat.TYPE_HAND));
        } else {
            WeakHashMap weakHashMap = S.f493a;
            I.d(this, null);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.f713v) {
            return;
        }
        this.f713v = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = drawable.mutate();
            this.f714w = drawable;
            ColorStateList colorStateList = this.f712u;
            if (colorStateList != null) {
                E.a.h(drawable, colorStateList);
            }
        }
        this.f705n.setImageDrawable(drawable);
    }

    public void setIconSize(int i) {
        ImageView imageView = this.f705n;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        imageView.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f712u = colorStateList;
        if (this.f711t == null || (drawable = this.f714w) == null) {
            return;
        }
        E.a.h(drawable, colorStateList);
        this.f714w.invalidateSelf();
    }

    public void setItemBackground(int i) {
        setItemBackground(i == 0 ? null : B.a.b(getContext(), i));
    }

    public void setItemPaddingBottom(int i) {
        if (this.f698e != i) {
            this.f698e = i;
            c();
        }
    }

    public void setItemPaddingTop(int i) {
        if (this.d != i) {
            this.d = i;
            c();
        }
    }

    public void setItemPosition(int i) {
        this.f709r = i;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f696b = colorStateList;
        d();
    }

    public void setLabelVisibilityMode(int i) {
        if (this.f701j != i) {
            this.f701j = i;
            if (this.f692D && i == 2) {
                this.f716y = f688I;
            } else {
                this.f716y = f687H;
            }
            j(getWidth());
            c();
        }
    }

    public void setShifting(boolean z2) {
        if (this.f702k != z2) {
            this.f702k = z2;
            c();
        }
    }

    public void setTextAppearanceActive(int i) {
        this.f710s = i;
        TextView textView = this.f708q;
        f(textView, i);
        b(this.f707p.getTextSize(), textView.getTextSize());
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z2) {
        setTextAppearanceActive(this.f710s);
        TextView textView = this.f708q;
        textView.setTypeface(textView.getTypeface(), z2 ? 1 : 0);
    }

    public void setTextAppearanceInactive(int i) {
        TextView textView = this.f707p;
        f(textView, i);
        b(textView.getTextSize(), this.f708q.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f707p.setTextColor(colorStateList);
            this.f708q.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f707p.setText(charSequence);
        this.f708q.setText(charSequence);
        o oVar = this.f711t;
        if (oVar == null || TextUtils.isEmpty(oVar.f3068q)) {
            setContentDescription(charSequence);
        }
        o oVar2 = this.f711t;
        if (oVar2 != null && !TextUtils.isEmpty(oVar2.f3069r)) {
            charSequence = this.f711t.f3069r;
        }
        c1.a(this, charSequence);
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.f697c = drawable;
        d();
    }
}
