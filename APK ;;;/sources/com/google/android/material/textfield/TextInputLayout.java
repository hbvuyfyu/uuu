package com.google.android.material.textfield;

import D0.c;
import D0.d;
import L.C0177g;
import L.C0182l;
import L.J;
import L.S;
import M0.b;
import M0.m;
import T0.e;
import T0.f;
import T0.g;
import T0.j;
import T0.k;
import W0.A;
import W0.B;
import W0.C;
import W0.h;
import W0.p;
import W0.s;
import W0.t;
import W0.w;
import W0.y;
import W0.z;
import Y0.a;
import Z0.i;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import l.AbstractC0408k0;
import l.C0390b0;
import l.C0429v;
import w0.AbstractC0539a;
import x0.AbstractC0541a;

/* JADX INFO: loaded from: classes2.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final int[][] f2184C0 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ColorStateList f2185A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public boolean f2186A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public ColorStateList f2187B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public boolean f2188B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f2189C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public CharSequence f2190D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f2191E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public g f2192F;
    public g G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public StateListDrawable f2193H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f2194I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public g f2195J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public g f2196K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public k f2197L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f2198M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final int f2199N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f2200O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f2201P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f2202Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f2203R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f2204S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f2205T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f2206U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final Rect f2207V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final Rect f2208W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f2209a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final RectF f2210a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f2211b;
    public Typeface b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f2212c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public ColorDrawable f2213c0;
    public EditText d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f2214d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f2215e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final LinkedHashSet f2216e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2217f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ColorDrawable f2218f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2219g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f2220g0;
    public int h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Drawable f2221h0;
    public int i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public ColorStateList f2222i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t f2223j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public ColorStateList f2224j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2225k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f2226k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2227l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f2228l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2229m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f2230m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public B f2231n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public ColorStateList f2232n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C0390b0 f2233o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f2234o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2235p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f2236p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2237q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f2238q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f2239r;
    public int r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2240s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f2241s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C0390b0 f2242t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f2243t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ColorStateList f2244u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f2245u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2246v;
    public final b v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public s0.g f2247w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f2248w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public s0.g f2249x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f2250x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ColorStateList f2251y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public ValueAnimator f2252y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ColorStateList f2253z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f2254z0;

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, com.camera.com.R.attr.textInputStyle, com.camera.com.R.style.Widget_Design_TextInputLayout), attributeSet, com.camera.com.R.attr.textInputStyle);
        this.f2217f = -1;
        this.f2219g = -1;
        this.h = -1;
        this.i = -1;
        this.f2223j = new t(this);
        this.f2231n = new C0177g(2);
        this.f2207V = new Rect();
        this.f2208W = new Rect();
        this.f2210a0 = new RectF();
        this.f2216e0 = new LinkedHashSet();
        b bVar = new b(this);
        this.v0 = bVar;
        this.f2188B0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f2209a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = AbstractC0541a.f4379a;
        bVar.f618Q = linearInterpolator;
        bVar.h(false);
        bVar.f617P = linearInterpolator;
        bVar.h(false);
        if (bVar.f638g != 8388659) {
            bVar.f638g = 8388659;
            bVar.h(false);
        }
        C0182l c0182lH = m.h(context2, attributeSet, AbstractC0539a.f4338E, com.camera.com.R.attr.textInputStyle, com.camera.com.R.style.Widget_Design_TextInputLayout, 22, 20, 40, 45, 49);
        y yVar = new y(this, c0182lH);
        this.f2211b = yVar;
        TypedArray typedArray = (TypedArray) c0182lH.f544c;
        this.f2189C = typedArray.getBoolean(48, true);
        setHint(typedArray.getText(4));
        this.f2250x0 = typedArray.getBoolean(47, true);
        this.f2248w0 = typedArray.getBoolean(42, true);
        if (typedArray.hasValue(6)) {
            setMinEms(typedArray.getInt(6, -1));
        } else if (typedArray.hasValue(3)) {
            setMinWidth(typedArray.getDimensionPixelSize(3, -1));
        }
        if (typedArray.hasValue(5)) {
            setMaxEms(typedArray.getInt(5, -1));
        } else if (typedArray.hasValue(2)) {
            setMaxWidth(typedArray.getDimensionPixelSize(2, -1));
        }
        this.f2197L = k.b(context2, attributeSet, com.camera.com.R.attr.textInputStyle, com.camera.com.R.style.Widget_Design_TextInputLayout).a();
        this.f2199N = context2.getResources().getDimensionPixelOffset(com.camera.com.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.f2201P = typedArray.getDimensionPixelOffset(9, 0);
        this.f2203R = typedArray.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(com.camera.com.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.f2204S = typedArray.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(com.camera.com.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.f2202Q = this.f2203R;
        float dimension = typedArray.getDimension(13, -1.0f);
        float dimension2 = typedArray.getDimension(12, -1.0f);
        float dimension3 = typedArray.getDimension(10, -1.0f);
        float dimension4 = typedArray.getDimension(11, -1.0f);
        j jVarE = this.f2197L.e();
        if (dimension >= 0.0f) {
            jVarE.f886e = new T0.a(dimension);
        }
        if (dimension2 >= 0.0f) {
            jVarE.f887f = new T0.a(dimension2);
        }
        if (dimension3 >= 0.0f) {
            jVarE.f888g = new T0.a(dimension3);
        }
        if (dimension4 >= 0.0f) {
            jVarE.h = new T0.a(dimension4);
        }
        this.f2197L = jVarE.a();
        ColorStateList colorStateListW = i.w(context2, c0182lH, 7);
        if (colorStateListW != null) {
            int defaultColor = colorStateListW.getDefaultColor();
            this.f2234o0 = defaultColor;
            this.f2206U = defaultColor;
            if (colorStateListW.isStateful()) {
                this.f2236p0 = colorStateListW.getColorForState(new int[]{-16842910}, -1);
                this.f2238q0 = colorStateListW.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.r0 = colorStateListW.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f2238q0 = this.f2234o0;
                ColorStateList colorStateListV = i.v(context2, com.camera.com.R.color.mtrl_filled_background_color);
                this.f2236p0 = colorStateListV.getColorForState(new int[]{-16842910}, -1);
                this.r0 = colorStateListV.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f2206U = 0;
            this.f2234o0 = 0;
            this.f2236p0 = 0;
            this.f2238q0 = 0;
            this.r0 = 0;
        }
        if (typedArray.hasValue(1)) {
            ColorStateList colorStateListG = c0182lH.g(1);
            this.f2224j0 = colorStateListG;
            this.f2222i0 = colorStateListG;
        }
        ColorStateList colorStateListW2 = i.w(context2, c0182lH, 14);
        this.f2230m0 = typedArray.getColor(14, 0);
        this.f2226k0 = B.b.a(context2, com.camera.com.R.color.mtrl_textinput_default_box_stroke_color);
        this.f2241s0 = B.b.a(context2, com.camera.com.R.color.mtrl_textinput_disabled_color);
        this.f2228l0 = B.b.a(context2, com.camera.com.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListW2 != null) {
            setBoxStrokeColorStateList(colorStateListW2);
        }
        if (typedArray.hasValue(15)) {
            setBoxStrokeErrorColor(i.w(context2, c0182lH, 15));
        }
        if (typedArray.getResourceId(49, -1) != -1) {
            setHintTextAppearance(typedArray.getResourceId(49, 0));
        }
        this.f2185A = c0182lH.g(24);
        this.f2187B = c0182lH.g(25);
        int resourceId = typedArray.getResourceId(40, 0);
        CharSequence text = typedArray.getText(35);
        int i = typedArray.getInt(34, 1);
        boolean z2 = typedArray.getBoolean(36, false);
        int resourceId2 = typedArray.getResourceId(45, 0);
        boolean z3 = typedArray.getBoolean(44, false);
        CharSequence text2 = typedArray.getText(43);
        int resourceId3 = typedArray.getResourceId(57, 0);
        CharSequence text3 = typedArray.getText(56);
        boolean z4 = typedArray.getBoolean(18, false);
        setCounterMaxLength(typedArray.getInt(19, -1));
        this.f2237q = typedArray.getResourceId(22, 0);
        this.f2235p = typedArray.getResourceId(20, 0);
        setBoxBackgroundMode(typedArray.getInt(8, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i);
        setCounterOverflowTextAppearance(this.f2235p);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.f2237q);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (typedArray.hasValue(41)) {
            setErrorTextColor(c0182lH.g(41));
        }
        if (typedArray.hasValue(46)) {
            setHelperTextColor(c0182lH.g(46));
        }
        if (typedArray.hasValue(50)) {
            setHintTextColor(c0182lH.g(50));
        }
        if (typedArray.hasValue(23)) {
            setCounterTextColor(c0182lH.g(23));
        }
        if (typedArray.hasValue(21)) {
            setCounterOverflowTextColor(c0182lH.g(21));
        }
        if (typedArray.hasValue(58)) {
            setPlaceholderTextColor(c0182lH.g(58));
        }
        p pVar = new p(this, c0182lH);
        this.f2212c = pVar;
        boolean z5 = typedArray.getBoolean(0, true);
        c0182lH.u();
        WeakHashMap weakHashMap = S.f493a;
        setImportantForAccessibility(2);
        J.m(this, 1);
        frameLayout.addView(yVar);
        frameLayout.addView(pVar);
        addView(frameLayout);
        setEnabled(z5);
        setHelperTextEnabled(z3);
        setErrorEnabled(z2);
        setCounterEnabled(z4);
        setHelperText(text2);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.d;
        if (!(editText instanceof AutoCompleteTextView) || U.t.H(editText)) {
            return this.f2192F;
        }
        int iU = i.u(this.d, com.camera.com.R.attr.colorControlHighlight);
        int i = this.f2200O;
        int[][] iArr = f2184C0;
        if (i != 2) {
            if (i != 1) {
                return null;
            }
            g gVar = this.f2192F;
            int i2 = this.f2206U;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{i.L(iU, i2, 0.1f), i2}), gVar, gVar);
        }
        Context context = getContext();
        g gVar2 = this.f2192F;
        TypedValue typedValueD0 = i.d0(com.camera.com.R.attr.colorSurface, context, "TextInputLayout");
        int i3 = typedValueD0.resourceId;
        int iA = i3 != 0 ? B.b.a(context, i3) : typedValueD0.data;
        g gVar3 = new g(gVar2.f865a.f851a);
        int iL = i.L(iU, iA, 0.1f);
        gVar3.j(new ColorStateList(iArr, new int[]{iL, 0}));
        gVar3.setTint(iA);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iL, iA});
        g gVar4 = new g(gVar2.f865a.f851a);
        gVar4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar3, gVar4), gVar2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f2193H == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f2193H = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f2193H.addState(new int[0], f(false));
        }
        return this.f2193H;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.G == null) {
            this.G = f(true);
        }
        return this.G;
    }

    public static void k(ViewGroup viewGroup, boolean z2) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z2);
            if (childAt instanceof ViewGroup) {
                k((ViewGroup) childAt, z2);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.d != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.d = editText;
        int i = this.f2217f;
        if (i != -1) {
            setMinEms(i);
        } else {
            setMinWidth(this.h);
        }
        int i2 = this.f2219g;
        if (i2 != -1) {
            setMaxEms(i2);
        } else {
            setMaxWidth(this.i);
        }
        this.f2194I = false;
        i();
        setTextInputAccessibilityDelegate(new A(this));
        Typeface typeface = this.d.getTypeface();
        b bVar = this.v0;
        bVar.m(typeface);
        float textSize = this.d.getTextSize();
        if (bVar.h != textSize) {
            bVar.h = textSize;
            bVar.h(false);
        }
        float letterSpacing = this.d.getLetterSpacing();
        if (bVar.f624W != letterSpacing) {
            bVar.f624W = letterSpacing;
            bVar.h(false);
        }
        int gravity = this.d.getGravity();
        int i3 = (gravity & (-113)) | 48;
        if (bVar.f638g != i3) {
            bVar.f638g = i3;
            bVar.h(false);
        }
        if (bVar.f636f != gravity) {
            bVar.f636f = gravity;
            bVar.h(false);
        }
        WeakHashMap weakHashMap = S.f493a;
        this.f2243t0 = editText.getMinimumHeight();
        this.d.addTextChangedListener(new z(this, editText));
        if (this.f2222i0 == null) {
            this.f2222i0 = this.d.getHintTextColors();
        }
        if (this.f2189C) {
            if (TextUtils.isEmpty(this.f2190D)) {
                CharSequence hint = this.d.getHint();
                this.f2215e = hint;
                setHint(hint);
                this.d.setHint((CharSequence) null);
            }
            this.f2191E = true;
        }
        p();
        if (this.f2233o != null) {
            n(this.d.getText());
        }
        r();
        this.f2223j.b();
        this.f2211b.bringToFront();
        p pVar = this.f2212c;
        pVar.bringToFront();
        Iterator it = this.f2216e0.iterator();
        while (it.hasNext()) {
            ((W0.m) it.next()).a(this);
        }
        pVar.m();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        u(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f2190D)) {
            return;
        }
        this.f2190D = charSequence;
        b bVar = this.v0;
        if (charSequence == null || !TextUtils.equals(bVar.f603A, charSequence)) {
            bVar.f603A = charSequence;
            bVar.f604B = null;
            Bitmap bitmap = bVar.f607E;
            if (bitmap != null) {
                bitmap.recycle();
                bVar.f607E = null;
            }
            bVar.h(false);
        }
        if (this.f2245u0) {
            return;
        }
        j();
    }

    private void setPlaceholderTextEnabled(boolean z2) {
        if (this.f2240s == z2) {
            return;
        }
        if (z2) {
            C0390b0 c0390b0 = this.f2242t;
            if (c0390b0 != null) {
                this.f2209a.addView(c0390b0);
                this.f2242t.setVisibility(0);
            }
        } else {
            C0390b0 c0390b02 = this.f2242t;
            if (c0390b02 != null) {
                c0390b02.setVisibility(8);
            }
            this.f2242t = null;
        }
        this.f2240s = z2;
    }

    public final void a(float f2) {
        int i = 2;
        b bVar = this.v0;
        if (bVar.f630b == f2) {
            return;
        }
        if (this.f2252y0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f2252y0 = valueAnimator;
            valueAnimator.setInterpolator(i.c0(getContext(), com.camera.com.R.attr.motionEasingEmphasizedInterpolator, AbstractC0541a.f4380b));
            this.f2252y0.setDuration(i.b0(getContext(), com.camera.com.R.attr.motionDurationMedium4, 167));
            this.f2252y0.addUpdateListener(new c(i, this));
        }
        this.f2252y0.setFloatValues(bVar.f630b, f2);
        this.f2252y0.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.f2209a;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        t();
        setEditText((EditText) view);
    }

    public final void b() {
        int i;
        int i2;
        g gVar = this.f2192F;
        if (gVar == null) {
            return;
        }
        k kVar = gVar.f865a.f851a;
        k kVar2 = this.f2197L;
        if (kVar != kVar2) {
            gVar.setShapeAppearanceModel(kVar2);
        }
        if (this.f2200O == 2 && (i = this.f2202Q) > -1 && (i2 = this.f2205T) != 0) {
            g gVar2 = this.f2192F;
            gVar2.f865a.f857j = i;
            gVar2.invalidateSelf();
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(i2);
            f fVar = gVar2.f865a;
            if (fVar.d != colorStateListValueOf) {
                fVar.d = colorStateListValueOf;
                gVar2.onStateChange(gVar2.getState());
            }
        }
        int iB = this.f2206U;
        if (this.f2200O == 1) {
            iB = D.a.b(this.f2206U, i.t(getContext(), com.camera.com.R.attr.colorSurface, 0));
        }
        this.f2206U = iB;
        this.f2192F.j(ColorStateList.valueOf(iB));
        g gVar3 = this.f2195J;
        if (gVar3 != null && this.f2196K != null) {
            if (this.f2202Q > -1 && this.f2205T != 0) {
                gVar3.j(this.d.isFocused() ? ColorStateList.valueOf(this.f2226k0) : ColorStateList.valueOf(this.f2205T));
                this.f2196K.j(ColorStateList.valueOf(this.f2205T));
            }
            invalidate();
        }
        s();
    }

    public final int c() {
        float fD;
        if (!this.f2189C) {
            return 0;
        }
        int i = this.f2200O;
        b bVar = this.v0;
        if (i == 0) {
            fD = bVar.d();
        } else {
            if (i != 2) {
                return 0;
            }
            fD = bVar.d() / 2.0f;
        }
        return (int) fD;
    }

    public final s0.g d() {
        s0.g gVar = new s0.g();
        gVar.f3810c = i.b0(getContext(), com.camera.com.R.attr.motionDurationShort2, 87);
        gVar.d = i.c0(getContext(), com.camera.com.R.attr.motionEasingLinearInterpolator, AbstractC0541a.f4379a);
        return gVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.d;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.f2215e != null) {
            boolean z2 = this.f2191E;
            this.f2191E = false;
            CharSequence hint = editText.getHint();
            this.d.setHint(this.f2215e);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.d.setHint(hint);
                this.f2191E = z2;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        FrameLayout frameLayout = this.f2209a;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i2 = 0; i2 < frameLayout.getChildCount(); i2++) {
            View childAt = frameLayout.getChildAt(i2);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i);
            if (childAt == this.d) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f2186A0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f2186A0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        g gVar;
        Canvas canvas2 = canvas;
        super.draw(canvas);
        boolean z2 = this.f2189C;
        b bVar = this.v0;
        if (z2) {
            bVar.getClass();
            int iSave = canvas2.save();
            if (bVar.f604B != null) {
                RectF rectF = bVar.f634e;
                if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                    TextPaint textPaint = bVar.f615N;
                    textPaint.setTextSize(bVar.G);
                    float f2 = bVar.f645p;
                    float f3 = bVar.f646q;
                    float f4 = bVar.f608F;
                    if (f4 != 1.0f) {
                        canvas2.scale(f4, f4, f2, f3);
                    }
                    if (bVar.f633d0 <= 1 || bVar.f605C) {
                        canvas2.translate(f2, f3);
                        bVar.f626Y.draw(canvas2);
                    } else {
                        float lineStart = bVar.f645p - bVar.f626Y.getLineStart(0);
                        int alpha = textPaint.getAlpha();
                        canvas2.translate(lineStart, f3);
                        float f5 = alpha;
                        textPaint.setAlpha((int) (bVar.b0 * f5));
                        int i = Build.VERSION.SDK_INT;
                        if (i >= 31) {
                            float f6 = bVar.f609H;
                            float f7 = bVar.f610I;
                            float f8 = bVar.f611J;
                            int i2 = bVar.f612K;
                            textPaint.setShadowLayer(f6, f7, f8, D.a.d(i2, (textPaint.getAlpha() * Color.alpha(i2)) / 255));
                        }
                        bVar.f626Y.draw(canvas2);
                        textPaint.setAlpha((int) (bVar.f629a0 * f5));
                        if (i >= 31) {
                            float f9 = bVar.f609H;
                            float f10 = bVar.f610I;
                            float f11 = bVar.f611J;
                            int i3 = bVar.f612K;
                            textPaint.setShadowLayer(f9, f10, f11, D.a.d(i3, (Color.alpha(i3) * textPaint.getAlpha()) / 255));
                        }
                        int lineBaseline = bVar.f626Y.getLineBaseline(0);
                        CharSequence charSequence = bVar.f632c0;
                        float f12 = lineBaseline;
                        canvas2.drawText(charSequence, 0, charSequence.length(), 0.0f, f12, textPaint);
                        if (i >= 31) {
                            textPaint.setShadowLayer(bVar.f609H, bVar.f610I, bVar.f611J, bVar.f612K);
                        }
                        String strTrim = bVar.f632c0.toString().trim();
                        if (strTrim.endsWith("…")) {
                            strTrim = strTrim.substring(0, strTrim.length() - 1);
                        }
                        String str = strTrim;
                        textPaint.setAlpha(alpha);
                        canvas2 = canvas;
                        canvas2.drawText(str, 0, Math.min(bVar.f626Y.getLineEnd(0), str.length()), 0.0f, f12, (Paint) textPaint);
                    }
                    canvas2.restoreToCount(iSave);
                }
            }
        }
        if (this.f2196K == null || (gVar = this.f2195J) == null) {
            return;
        }
        gVar.draw(canvas2);
        if (this.d.isFocused()) {
            Rect bounds = this.f2196K.getBounds();
            Rect bounds2 = this.f2195J.getBounds();
            float f13 = bVar.f630b;
            int iCenterX = bounds2.centerX();
            bounds.left = AbstractC0541a.c(iCenterX, bounds2.left, f13);
            bounds.right = AbstractC0541a.c(iCenterX, bounds2.right, f13);
            this.f2196K.draw(canvas2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void drawableStateChanged() {
        /*
            r4 = this;
            boolean r0 = r4.f2254z0
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r4.f2254z0 = r0
            super.drawableStateChanged()
            int[] r1 = r4.getDrawableState()
            r2 = 0
            M0.b r3 = r4.v0
            if (r3 == 0) goto L2f
            r3.f613L = r1
            android.content.res.ColorStateList r1 = r3.f640k
            if (r1 == 0) goto L20
            boolean r1 = r1.isStateful()
            if (r1 != 0) goto L2a
        L20:
            android.content.res.ColorStateList r1 = r3.f639j
            if (r1 == 0) goto L2f
            boolean r1 = r1.isStateful()
            if (r1 == 0) goto L2f
        L2a:
            r3.h(r2)
            r1 = r0
            goto L30
        L2f:
            r1 = r2
        L30:
            android.widget.EditText r3 = r4.d
            if (r3 == 0) goto L47
            java.util.WeakHashMap r3 = L.S.f493a
            boolean r3 = r4.isLaidOut()
            if (r3 == 0) goto L43
            boolean r3 = r4.isEnabled()
            if (r3 == 0) goto L43
            goto L44
        L43:
            r0 = r2
        L44:
            r4.u(r0, r2)
        L47:
            r4.r()
            r4.x()
            if (r1 == 0) goto L52
            r4.invalidate()
        L52:
            r4.f2254z0 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.drawableStateChanged():void");
    }

    public final boolean e() {
        return this.f2189C && !TextUtils.isEmpty(this.f2190D) && (this.f2192F instanceof h);
    }

    public final g f(boolean z2) {
        int i = 0;
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(com.camera.com.R.dimen.mtrl_shape_corner_size_small_component);
        float f2 = z2 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.d;
        float popupElevation = editText instanceof w ? ((w) editText).getPopupElevation() : getResources().getDimensionPixelOffset(com.camera.com.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.camera.com.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        T0.i iVar = new T0.i();
        T0.i iVar2 = new T0.i();
        T0.i iVar3 = new T0.i();
        T0.i iVar4 = new T0.i();
        e eVar = new e(i);
        e eVar2 = new e(i);
        e eVar3 = new e(i);
        e eVar4 = new e(i);
        T0.a aVar = new T0.a(f2);
        T0.a aVar2 = new T0.a(f2);
        T0.a aVar3 = new T0.a(dimensionPixelOffset);
        T0.a aVar4 = new T0.a(dimensionPixelOffset);
        k kVar = new k();
        kVar.f892a = iVar;
        kVar.f893b = iVar2;
        kVar.f894c = iVar3;
        kVar.d = iVar4;
        kVar.f895e = aVar;
        kVar.f896f = aVar2;
        kVar.f897g = aVar4;
        kVar.h = aVar3;
        kVar.i = eVar;
        kVar.f898j = eVar2;
        kVar.f899k = eVar3;
        kVar.f900l = eVar4;
        EditText editText2 = this.d;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof w ? ((w) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            int i2 = g.f864u;
            TypedValue typedValueD0 = i.d0(com.camera.com.R.attr.colorSurface, context, g.class.getSimpleName());
            int i3 = typedValueD0.resourceId;
            dropDownBackgroundTintList = ColorStateList.valueOf(i3 != 0 ? B.b.a(context, i3) : typedValueD0.data);
        }
        g gVar = new g();
        gVar.h(context);
        gVar.j(dropDownBackgroundTintList);
        gVar.i(popupElevation);
        gVar.setShapeAppearanceModel(kVar);
        f fVar = gVar.f865a;
        if (fVar.f856g == null) {
            fVar.f856g = new Rect();
        }
        gVar.f865a.f856g.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        gVar.invalidateSelf();
        return gVar;
    }

    public final int g(int i, boolean z2) {
        return ((z2 || getPrefixText() == null) ? (!z2 || getSuffixText() == null) ? this.d.getCompoundPaddingLeft() : this.f2212c.c() : this.f2211b.a()) + i;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.d;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    public g getBoxBackground() {
        int i = this.f2200O;
        if (i == 1 || i == 2) {
            return this.f2192F;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f2206U;
    }

    public int getBoxBackgroundMode() {
        return this.f2200O;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f2201P;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean zF = m.f(this);
        RectF rectF = this.f2210a0;
        return zF ? this.f2197L.h.a(rectF) : this.f2197L.f897g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean zF = m.f(this);
        RectF rectF = this.f2210a0;
        return zF ? this.f2197L.f897g.a(rectF) : this.f2197L.h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean zF = m.f(this);
        RectF rectF = this.f2210a0;
        return zF ? this.f2197L.f895e.a(rectF) : this.f2197L.f896f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean zF = m.f(this);
        RectF rectF = this.f2210a0;
        return zF ? this.f2197L.f896f.a(rectF) : this.f2197L.f895e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.f2230m0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f2232n0;
    }

    public int getBoxStrokeWidth() {
        return this.f2203R;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f2204S;
    }

    public int getCounterMaxLength() {
        return this.f2227l;
    }

    public CharSequence getCounterOverflowDescription() {
        C0390b0 c0390b0;
        if (this.f2225k && this.f2229m && (c0390b0 = this.f2233o) != null) {
            return c0390b0.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f2253z;
    }

    public ColorStateList getCounterTextColor() {
        return this.f2251y;
    }

    public ColorStateList getCursorColor() {
        return this.f2185A;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f2187B;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f2222i0;
    }

    public EditText getEditText() {
        return this.d;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f2212c.f1065g.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f2212c.f1065g.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.f2212c.f1069m;
    }

    public int getEndIconMode() {
        return this.f2212c.i;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f2212c.f1070n;
    }

    public CheckableImageButton getEndIconView() {
        return this.f2212c.f1065g;
    }

    public CharSequence getError() {
        t tVar = this.f2223j;
        if (tVar.f1102q) {
            return tVar.f1101p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f2223j.f1105t;
    }

    public CharSequence getErrorContentDescription() {
        return this.f2223j.f1104s;
    }

    public int getErrorCurrentTextColors() {
        C0390b0 c0390b0 = this.f2223j.f1103r;
        if (c0390b0 != null) {
            return c0390b0.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.f2212c.f1062c.getDrawable();
    }

    public CharSequence getHelperText() {
        t tVar = this.f2223j;
        if (tVar.f1109x) {
            return tVar.f1108w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        C0390b0 c0390b0 = this.f2223j.f1110y;
        if (c0390b0 != null) {
            return c0390b0.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.f2189C) {
            return this.f2190D;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.v0.d();
    }

    public final int getHintCurrentCollapsedTextColor() {
        b bVar = this.v0;
        return bVar.e(bVar.f640k);
    }

    public ColorStateList getHintTextColor() {
        return this.f2224j0;
    }

    public B getLengthCounter() {
        return this.f2231n;
    }

    public int getMaxEms() {
        return this.f2219g;
    }

    public int getMaxWidth() {
        return this.i;
    }

    public int getMinEms() {
        return this.f2217f;
    }

    public int getMinWidth() {
        return this.h;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f2212c.f1065g.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f2212c.f1065g.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f2240s) {
            return this.f2239r;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f2246v;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f2244u;
    }

    public CharSequence getPrefixText() {
        return this.f2211b.f1128c;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f2211b.f1127b.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f2211b.f1127b;
    }

    public k getShapeAppearanceModel() {
        return this.f2197L;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f2211b.d.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f2211b.d.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.f2211b.f1131g;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f2211b.h;
    }

    public CharSequence getSuffixText() {
        return this.f2212c.f1072p;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f2212c.f1073q.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f2212c.f1073q;
    }

    public Typeface getTypeface() {
        return this.b0;
    }

    public final int h(int i, boolean z2) {
        return i - ((z2 || getSuffixText() == null) ? (!z2 || getPrefixText() == null) ? this.d.getCompoundPaddingRight() : this.f2211b.a() : this.f2212c.c());
    }

    public final void i() {
        int i = this.f2200O;
        if (i == 0) {
            this.f2192F = null;
            this.f2195J = null;
            this.f2196K = null;
        } else if (i == 1) {
            this.f2192F = new g(this.f2197L);
            this.f2195J = new g();
            this.f2196K = new g();
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(this.f2200O + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.f2189C || (this.f2192F instanceof h)) {
                this.f2192F = new g(this.f2197L);
            } else {
                k kVar = this.f2197L;
                int i2 = h.f1037w;
                if (kVar == null) {
                    kVar = new k();
                }
                W0.g gVar = new W0.g(kVar, new RectF());
                h hVar = new h(gVar);
                hVar.f1038v = gVar;
                this.f2192F = hVar;
            }
            this.f2195J = null;
            this.f2196K = null;
        }
        s();
        x();
        if (this.f2200O == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.f2201P = getResources().getDimensionPixelSize(com.camera.com.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (i.J(getContext())) {
                this.f2201P = getResources().getDimensionPixelSize(com.camera.com.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.d != null && this.f2200O == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.d;
                WeakHashMap weakHashMap = S.f493a;
                editText.setPaddingRelative(editText.getPaddingStart(), getResources().getDimensionPixelSize(com.camera.com.R.dimen.material_filled_edittext_font_2_0_padding_top), this.d.getPaddingEnd(), getResources().getDimensionPixelSize(com.camera.com.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (i.J(getContext())) {
                EditText editText2 = this.d;
                WeakHashMap weakHashMap2 = S.f493a;
                editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(com.camera.com.R.dimen.material_filled_edittext_font_1_3_padding_top), this.d.getPaddingEnd(), getResources().getDimensionPixelSize(com.camera.com.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.f2200O != 0) {
            t();
        }
        EditText editText3 = this.d;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i3 = this.f2200O;
                if (i3 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i3 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j() {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.j():void");
    }

    public final void l(C0390b0 c0390b0, int i) {
        try {
            c0390b0.setTextAppearance(i);
            if (c0390b0.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        c0390b0.setTextAppearance(com.camera.com.R.style.TextAppearance_AppCompat_Caption);
        c0390b0.setTextColor(B.b.a(getContext(), com.camera.com.R.color.design_error));
    }

    public final boolean m() {
        t tVar = this.f2223j;
        return (tVar.f1100o != 1 || tVar.f1103r == null || TextUtils.isEmpty(tVar.f1101p)) ? false : true;
    }

    public final void n(Editable editable) {
        ((C0177g) this.f2231n).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z2 = this.f2229m;
        int i = this.f2227l;
        String string = null;
        if (i == -1) {
            this.f2233o.setText(String.valueOf(length));
            this.f2233o.setContentDescription(null);
            this.f2229m = false;
        } else {
            this.f2229m = length > i;
            Context context = getContext();
            this.f2233o.setContentDescription(context.getString(this.f2229m ? com.camera.com.R.string.character_counter_overflowed_content_description : com.camera.com.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.f2227l)));
            if (z2 != this.f2229m) {
                o();
            }
            String str = J.b.f467b;
            J.b bVar = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? J.b.f469e : J.b.d;
            C0390b0 c0390b0 = this.f2233o;
            String string2 = getContext().getString(com.camera.com.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.f2227l));
            if (string2 == null) {
                bVar.getClass();
            } else {
                bVar.getClass();
                d dVar = J.g.f475a;
                string = bVar.c(string2).toString();
            }
            c0390b0.setText(string);
        }
        if (this.d == null || z2 == this.f2229m) {
            return;
        }
        u(false, false);
        x();
        r();
    }

    public final void o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        C0390b0 c0390b0 = this.f2233o;
        if (c0390b0 != null) {
            l(c0390b0, this.f2229m ? this.f2235p : this.f2237q);
            if (!this.f2229m && (colorStateList2 = this.f2251y) != null) {
                this.f2233o.setTextColor(colorStateList2);
            }
            if (!this.f2229m || (colorStateList = this.f2253z) == null) {
                return;
            }
            this.f2233o.setTextColor(colorStateList);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.v0.g(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iMax;
        p pVar = this.f2212c;
        pVar.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z2 = false;
        this.f2188B0 = false;
        if (this.d != null && this.d.getMeasuredHeight() < (iMax = Math.max(pVar.getMeasuredHeight(), this.f2211b.getMeasuredHeight()))) {
            this.d.setMinimumHeight(iMax);
            z2 = true;
        }
        boolean zQ = q();
        if (z2 || zQ) {
            this.d.post(new F0.b(6, this));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        super.onLayout(z2, i, i2, i3, i4);
        EditText editText = this.d;
        if (editText != null) {
            ThreadLocal threadLocal = M0.c.f656a;
            int width = editText.getWidth();
            int height = editText.getHeight();
            Rect rect = this.f2207V;
            rect.set(0, 0, width, height);
            ThreadLocal threadLocal2 = M0.c.f656a;
            Matrix matrix = (Matrix) threadLocal2.get();
            if (matrix == null) {
                matrix = new Matrix();
                threadLocal2.set(matrix);
            } else {
                matrix.reset();
            }
            M0.c.a(this, editText, matrix);
            ThreadLocal threadLocal3 = M0.c.f657b;
            RectF rectF = (RectF) threadLocal3.get();
            if (rectF == null) {
                rectF = new RectF();
                threadLocal3.set(rectF);
            }
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
            g gVar = this.f2195J;
            if (gVar != null) {
                int i5 = rect.bottom;
                gVar.setBounds(rect.left, i5 - this.f2203R, rect.right, i5);
            }
            g gVar2 = this.f2196K;
            if (gVar2 != null) {
                int i6 = rect.bottom;
                gVar2.setBounds(rect.left, i6 - this.f2204S, rect.right, i6);
            }
            if (this.f2189C) {
                float textSize = this.d.getTextSize();
                b bVar = this.v0;
                if (bVar.h != textSize) {
                    bVar.h = textSize;
                    bVar.h(false);
                }
                int gravity = this.d.getGravity();
                int i7 = (gravity & (-113)) | 48;
                if (bVar.f638g != i7) {
                    bVar.f638g = i7;
                    bVar.h(false);
                }
                if (bVar.f636f != gravity) {
                    bVar.f636f = gravity;
                    bVar.h(false);
                }
                if (this.d == null) {
                    throw new IllegalStateException();
                }
                boolean zF = m.f(this);
                int i8 = rect.bottom;
                Rect rect2 = this.f2208W;
                rect2.bottom = i8;
                int i9 = this.f2200O;
                if (i9 == 1) {
                    rect2.left = g(rect.left, zF);
                    rect2.top = rect.top + this.f2201P;
                    rect2.right = h(rect.right, zF);
                } else if (i9 != 2) {
                    rect2.left = g(rect.left, zF);
                    rect2.top = getPaddingTop();
                    rect2.right = h(rect.right, zF);
                } else {
                    rect2.left = this.d.getPaddingLeft() + rect.left;
                    rect2.top = rect.top - c();
                    rect2.right = rect.right - this.d.getPaddingRight();
                }
                int i10 = rect2.left;
                int i11 = rect2.top;
                int i12 = rect2.right;
                int i13 = rect2.bottom;
                Rect rect3 = bVar.d;
                if (rect3.left != i10 || rect3.top != i11 || rect3.right != i12 || rect3.bottom != i13) {
                    rect3.set(i10, i11, i12, i13);
                    bVar.f614M = true;
                }
                if (this.d == null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint = bVar.f616O;
                textPaint.setTextSize(bVar.h);
                textPaint.setTypeface(bVar.f650u);
                textPaint.setLetterSpacing(bVar.f624W);
                float f2 = -textPaint.ascent();
                rect2.left = this.d.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.f2200O != 1 || this.d.getMinLines() > 1) ? rect.top + this.d.getCompoundPaddingTop() : (int) (rect.centerY() - (f2 / 2.0f));
                rect2.right = rect.right - this.d.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.f2200O != 1 || this.d.getMinLines() > 1) ? rect.bottom - this.d.getCompoundPaddingBottom() : (int) (rect2.top + f2);
                rect2.bottom = compoundPaddingBottom;
                int i14 = rect2.left;
                int i15 = rect2.top;
                int i16 = rect2.right;
                Rect rect4 = bVar.f631c;
                if (rect4.left != i14 || rect4.top != i15 || rect4.right != i16 || rect4.bottom != compoundPaddingBottom) {
                    rect4.set(i14, i15, i16, compoundPaddingBottom);
                    bVar.f614M = true;
                }
                bVar.h(false);
                if (!e() || this.f2245u0) {
                    return;
                }
                j();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        EditText editText;
        super.onMeasure(i, i2);
        boolean z2 = this.f2188B0;
        p pVar = this.f2212c;
        if (!z2) {
            pVar.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f2188B0 = true;
        }
        if (this.f2242t != null && (editText = this.d) != null) {
            this.f2242t.setGravity(editText.getGravity());
            this.f2242t.setPadding(this.d.getCompoundPaddingLeft(), this.d.getCompoundPaddingTop(), this.d.getCompoundPaddingRight(), this.d.getCompoundPaddingBottom());
        }
        pVar.m();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C c2 = (C) parcelable;
        super.onRestoreInstanceState(c2.f810a);
        setError(c2.f1019c);
        if (c2.d) {
            post(new D0.i(3, this));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        boolean z2 = i == 1;
        if (z2 != this.f2198M) {
            T0.c cVar = this.f2197L.f895e;
            RectF rectF = this.f2210a0;
            float fA = cVar.a(rectF);
            float fA2 = this.f2197L.f896f.a(rectF);
            float fA3 = this.f2197L.h.a(rectF);
            float fA4 = this.f2197L.f897g.a(rectF);
            k kVar = this.f2197L;
            i iVar = kVar.f892a;
            i iVar2 = kVar.f893b;
            i iVar3 = kVar.d;
            i iVar4 = kVar.f894c;
            e eVar = new e(0);
            e eVar2 = new e(0);
            e eVar3 = new e(0);
            e eVar4 = new e(0);
            j.b(iVar2);
            j.b(iVar);
            j.b(iVar4);
            j.b(iVar3);
            T0.a aVar = new T0.a(fA2);
            T0.a aVar2 = new T0.a(fA);
            T0.a aVar3 = new T0.a(fA4);
            T0.a aVar4 = new T0.a(fA3);
            k kVar2 = new k();
            kVar2.f892a = iVar2;
            kVar2.f893b = iVar;
            kVar2.f894c = iVar3;
            kVar2.d = iVar4;
            kVar2.f895e = aVar;
            kVar2.f896f = aVar2;
            kVar2.f897g = aVar4;
            kVar2.h = aVar3;
            kVar2.i = eVar;
            kVar2.f898j = eVar2;
            kVar2.f899k = eVar3;
            kVar2.f900l = eVar4;
            this.f2198M = z2;
            setShapeAppearanceModel(kVar2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C c2 = new C(super.onSaveInstanceState());
        if (m()) {
            c2.f1019c = getError();
        }
        p pVar = this.f2212c;
        c2.d = pVar.i != 0 && pVar.f1065g.d;
        return c2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p() {
        /*
            r4 = this;
            android.content.res.ColorStateList r0 = r4.f2185A
            if (r0 == 0) goto L5
            goto L26
        L5:
            android.content.Context r0 = r4.getContext()
            r1 = 2130903293(0x7f0300fd, float:1.74134E38)
            android.util.TypedValue r1 = Z0.i.Z(r0, r1)
            r2 = 0
            if (r1 != 0) goto L15
        L13:
            r0 = r2
            goto L26
        L15:
            int r3 = r1.resourceId
            if (r3 == 0) goto L1e
            android.content.res.ColorStateList r0 = Z0.i.v(r0, r3)
            goto L26
        L1e:
            int r0 = r1.data
            if (r0 == 0) goto L13
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
        L26:
            android.widget.EditText r1 = r4.d
            if (r1 == 0) goto L51
            android.graphics.drawable.Drawable r1 = r1.getTextCursorDrawable()
            if (r1 != 0) goto L31
            goto L51
        L31:
            android.widget.EditText r1 = r4.d
            android.graphics.drawable.Drawable r1 = r1.getTextCursorDrawable()
            android.graphics.drawable.Drawable r1 = r1.mutate()
            boolean r2 = r4.m()
            if (r2 != 0) goto L49
            l.b0 r2 = r4.f2233o
            if (r2 == 0) goto L4e
            boolean r2 = r4.f2229m
            if (r2 == 0) goto L4e
        L49:
            android.content.res.ColorStateList r4 = r4.f2187B
            if (r4 == 0) goto L4e
            r0 = r4
        L4e:
            E.a.h(r1, r0)
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.p():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean q() {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.q():boolean");
    }

    public final void r() {
        Drawable background;
        C0390b0 c0390b0;
        EditText editText = this.d;
        if (editText == null || this.f2200O != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = AbstractC0408k0.f3275a;
        Drawable drawableMutate = background.mutate();
        if (m()) {
            drawableMutate.setColorFilter(C0429v.c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f2229m && (c0390b0 = this.f2233o) != null) {
            drawableMutate.setColorFilter(C0429v.c(c0390b0.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            drawableMutate.clearColorFilter();
            this.d.refreshDrawableState();
        }
    }

    public final void s() {
        EditText editText = this.d;
        if (editText == null || this.f2192F == null) {
            return;
        }
        if ((this.f2194I || editText.getBackground() == null) && this.f2200O != 0) {
            Drawable editTextBoxBackground = getEditTextBoxBackground();
            EditText editText2 = this.d;
            WeakHashMap weakHashMap = S.f493a;
            editText2.setBackground(editTextBoxBackground);
            this.f2194I = true;
        }
    }

    public void setBoxBackgroundColor(int i) {
        if (this.f2206U != i) {
            this.f2206U = i;
            this.f2234o0 = i;
            this.f2238q0 = i;
            this.r0 = i;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(B.b.a(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f2234o0 = defaultColor;
        this.f2206U = defaultColor;
        this.f2236p0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f2238q0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.r0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.f2200O) {
            return;
        }
        this.f2200O = i;
        if (this.d != null) {
            i();
        }
    }

    public void setBoxCollapsedPaddingTop(int i) {
        this.f2201P = i;
    }

    public void setBoxCornerFamily(int i) {
        j jVarE = this.f2197L.e();
        T0.c cVar = this.f2197L.f895e;
        i iVarQ = i.q(i);
        jVarE.f883a = iVarQ;
        j.b(iVarQ);
        jVarE.f886e = cVar;
        T0.c cVar2 = this.f2197L.f896f;
        i iVarQ2 = i.q(i);
        jVarE.f884b = iVarQ2;
        j.b(iVarQ2);
        jVarE.f887f = cVar2;
        T0.c cVar3 = this.f2197L.h;
        i iVarQ3 = i.q(i);
        jVarE.d = iVarQ3;
        j.b(iVarQ3);
        jVarE.h = cVar3;
        T0.c cVar4 = this.f2197L.f897g;
        i iVarQ4 = i.q(i);
        jVarE.f885c = iVarQ4;
        j.b(iVarQ4);
        jVarE.f888g = cVar4;
        this.f2197L = jVarE.a();
        b();
    }

    public void setBoxStrokeColor(int i) {
        if (this.f2230m0 != i) {
            this.f2230m0 = i;
            x();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f2226k0 = colorStateList.getDefaultColor();
            this.f2241s0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f2228l0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f2230m0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f2230m0 != colorStateList.getDefaultColor()) {
            this.f2230m0 = colorStateList.getDefaultColor();
        }
        x();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f2232n0 != colorStateList) {
            this.f2232n0 = colorStateList;
            x();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.f2203R = i;
        x();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.f2204S = i;
        x();
    }

    public void setBoxStrokeWidthFocusedResource(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z2) {
        if (this.f2225k != z2) {
            t tVar = this.f2223j;
            if (z2) {
                C0390b0 c0390b0 = new C0390b0(getContext(), null);
                this.f2233o = c0390b0;
                c0390b0.setId(com.camera.com.R.id.textinput_counter);
                Typeface typeface = this.b0;
                if (typeface != null) {
                    this.f2233o.setTypeface(typeface);
                }
                this.f2233o.setMaxLines(1);
                tVar.a(this.f2233o, 2);
                ((ViewGroup.MarginLayoutParams) this.f2233o.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(com.camera.com.R.dimen.mtrl_textinput_counter_margin_start));
                o();
                if (this.f2233o != null) {
                    EditText editText = this.d;
                    n(editText != null ? editText.getText() : null);
                }
            } else {
                tVar.g(this.f2233o, 2);
                this.f2233o = null;
            }
            this.f2225k = z2;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.f2227l != i) {
            if (i > 0) {
                this.f2227l = i;
            } else {
                this.f2227l = -1;
            }
            if (!this.f2225k || this.f2233o == null) {
                return;
            }
            EditText editText = this.d;
            n(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.f2235p != i) {
            this.f2235p = i;
            o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f2253z != colorStateList) {
            this.f2253z = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.f2237q != i) {
            this.f2237q = i;
            o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f2251y != colorStateList) {
            this.f2251y = colorStateList;
            o();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f2185A != colorStateList) {
            this.f2185A = colorStateList;
            p();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f2187B != colorStateList) {
            this.f2187B = colorStateList;
            if (m() || (this.f2233o != null && this.f2229m)) {
                p();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f2222i0 = colorStateList;
        this.f2224j0 = colorStateList;
        if (this.d != null) {
            u(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z2) {
        k(this, z2);
        super.setEnabled(z2);
    }

    public void setEndIconActivated(boolean z2) {
        this.f2212c.f1065g.setActivated(z2);
    }

    public void setEndIconCheckable(boolean z2) {
        this.f2212c.f1065g.setCheckable(z2);
    }

    public void setEndIconContentDescription(int i) {
        p pVar = this.f2212c;
        CharSequence text = i != 0 ? pVar.getResources().getText(i) : null;
        CheckableImageButton checkableImageButton = pVar.f1065g;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i) {
        p pVar = this.f2212c;
        Drawable drawableU = i != 0 ? U.t.u(pVar.getContext(), i) : null;
        CheckableImageButton checkableImageButton = pVar.f1065g;
        checkableImageButton.setImageDrawable(drawableU);
        if (drawableU != null) {
            ColorStateList colorStateList = pVar.f1067k;
            PorterDuff.Mode mode = pVar.f1068l;
            TextInputLayout textInputLayout = pVar.f1060a;
            U.t.h(textInputLayout, checkableImageButton, colorStateList, mode);
            U.t.V(textInputLayout, checkableImageButton, pVar.f1067k);
        }
    }

    public void setEndIconMinSize(int i) {
        p pVar = this.f2212c;
        if (i < 0) {
            pVar.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i != pVar.f1069m) {
            pVar.f1069m = i;
            CheckableImageButton checkableImageButton = pVar.f1065g;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
            CheckableImageButton checkableImageButton2 = pVar.f1062c;
            checkableImageButton2.setMinimumWidth(i);
            checkableImageButton2.setMinimumHeight(i);
        }
    }

    public void setEndIconMode(int i) {
        this.f2212c.g(i);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        p pVar = this.f2212c;
        View.OnLongClickListener onLongClickListener = pVar.f1071o;
        CheckableImageButton checkableImageButton = pVar.f1065g;
        checkableImageButton.setOnClickListener(onClickListener);
        U.t.b0(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        p pVar = this.f2212c;
        pVar.f1071o = onLongClickListener;
        CheckableImageButton checkableImageButton = pVar.f1065g;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        U.t.b0(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        p pVar = this.f2212c;
        pVar.f1070n = scaleType;
        pVar.f1065g.setScaleType(scaleType);
        pVar.f1062c.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        p pVar = this.f2212c;
        if (pVar.f1067k != colorStateList) {
            pVar.f1067k = colorStateList;
            U.t.h(pVar.f1060a, pVar.f1065g, colorStateList, pVar.f1068l);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        p pVar = this.f2212c;
        if (pVar.f1068l != mode) {
            pVar.f1068l = mode;
            U.t.h(pVar.f1060a, pVar.f1065g, pVar.f1067k, mode);
        }
    }

    public void setEndIconVisible(boolean z2) {
        this.f2212c.h(z2);
    }

    public void setError(CharSequence charSequence) {
        t tVar = this.f2223j;
        if (!tVar.f1102q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            tVar.f();
            return;
        }
        tVar.c();
        tVar.f1101p = charSequence;
        tVar.f1103r.setText(charSequence);
        int i = tVar.f1099n;
        if (i != 1) {
            tVar.f1100o = 1;
        }
        tVar.i(i, tVar.f1100o, tVar.h(tVar.f1103r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i) {
        t tVar = this.f2223j;
        tVar.f1105t = i;
        C0390b0 c0390b0 = tVar.f1103r;
        if (c0390b0 != null) {
            WeakHashMap weakHashMap = S.f493a;
            c0390b0.setAccessibilityLiveRegion(i);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        t tVar = this.f2223j;
        tVar.f1104s = charSequence;
        C0390b0 c0390b0 = tVar.f1103r;
        if (c0390b0 != null) {
            c0390b0.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z2) {
        t tVar = this.f2223j;
        if (tVar.f1102q == z2) {
            return;
        }
        tVar.c();
        TextInputLayout textInputLayout = tVar.h;
        if (z2) {
            C0390b0 c0390b0 = new C0390b0(tVar.f1094g, null);
            tVar.f1103r = c0390b0;
            c0390b0.setId(com.camera.com.R.id.textinput_error);
            tVar.f1103r.setTextAlignment(5);
            Typeface typeface = tVar.f1088B;
            if (typeface != null) {
                tVar.f1103r.setTypeface(typeface);
            }
            int i = tVar.f1106u;
            tVar.f1106u = i;
            C0390b0 c0390b02 = tVar.f1103r;
            if (c0390b02 != null) {
                textInputLayout.l(c0390b02, i);
            }
            ColorStateList colorStateList = tVar.f1107v;
            tVar.f1107v = colorStateList;
            C0390b0 c0390b03 = tVar.f1103r;
            if (c0390b03 != null && colorStateList != null) {
                c0390b03.setTextColor(colorStateList);
            }
            CharSequence charSequence = tVar.f1104s;
            tVar.f1104s = charSequence;
            C0390b0 c0390b04 = tVar.f1103r;
            if (c0390b04 != null) {
                c0390b04.setContentDescription(charSequence);
            }
            int i2 = tVar.f1105t;
            tVar.f1105t = i2;
            C0390b0 c0390b05 = tVar.f1103r;
            if (c0390b05 != null) {
                WeakHashMap weakHashMap = S.f493a;
                c0390b05.setAccessibilityLiveRegion(i2);
            }
            tVar.f1103r.setVisibility(4);
            tVar.a(tVar.f1103r, 0);
        } else {
            tVar.f();
            tVar.g(tVar.f1103r, 0);
            tVar.f1103r = null;
            textInputLayout.r();
            textInputLayout.x();
        }
        tVar.f1102q = z2;
    }

    public void setErrorIconDrawable(int i) {
        p pVar = this.f2212c;
        pVar.i(i != 0 ? U.t.u(pVar.getContext(), i) : null);
        U.t.V(pVar.f1060a, pVar.f1062c, pVar.d);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        p pVar = this.f2212c;
        CheckableImageButton checkableImageButton = pVar.f1062c;
        View.OnLongClickListener onLongClickListener = pVar.f1064f;
        checkableImageButton.setOnClickListener(onClickListener);
        U.t.b0(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        p pVar = this.f2212c;
        pVar.f1064f = onLongClickListener;
        CheckableImageButton checkableImageButton = pVar.f1062c;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        U.t.b0(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        p pVar = this.f2212c;
        if (pVar.d != colorStateList) {
            pVar.d = colorStateList;
            U.t.h(pVar.f1060a, pVar.f1062c, colorStateList, pVar.f1063e);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        p pVar = this.f2212c;
        if (pVar.f1063e != mode) {
            pVar.f1063e = mode;
            U.t.h(pVar.f1060a, pVar.f1062c, pVar.d, mode);
        }
    }

    public void setErrorTextAppearance(int i) {
        t tVar = this.f2223j;
        tVar.f1106u = i;
        C0390b0 c0390b0 = tVar.f1103r;
        if (c0390b0 != null) {
            tVar.h.l(c0390b0, i);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        t tVar = this.f2223j;
        tVar.f1107v = colorStateList;
        C0390b0 c0390b0 = tVar.f1103r;
        if (c0390b0 == null || colorStateList == null) {
            return;
        }
        c0390b0.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z2) {
        if (this.f2248w0 != z2) {
            this.f2248w0 = z2;
            u(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        t tVar = this.f2223j;
        if (zIsEmpty) {
            if (tVar.f1109x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!tVar.f1109x) {
            setHelperTextEnabled(true);
        }
        tVar.c();
        tVar.f1108w = charSequence;
        tVar.f1110y.setText(charSequence);
        int i = tVar.f1099n;
        if (i != 2) {
            tVar.f1100o = 2;
        }
        tVar.i(i, tVar.f1100o, tVar.h(tVar.f1110y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        t tVar = this.f2223j;
        tVar.f1087A = colorStateList;
        C0390b0 c0390b0 = tVar.f1110y;
        if (c0390b0 == null || colorStateList == null) {
            return;
        }
        c0390b0.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z2) {
        t tVar = this.f2223j;
        if (tVar.f1109x == z2) {
            return;
        }
        tVar.c();
        if (z2) {
            C0390b0 c0390b0 = new C0390b0(tVar.f1094g, null);
            tVar.f1110y = c0390b0;
            c0390b0.setId(com.camera.com.R.id.textinput_helper_text);
            tVar.f1110y.setTextAlignment(5);
            Typeface typeface = tVar.f1088B;
            if (typeface != null) {
                tVar.f1110y.setTypeface(typeface);
            }
            tVar.f1110y.setVisibility(4);
            C0390b0 c0390b02 = tVar.f1110y;
            WeakHashMap weakHashMap = S.f493a;
            c0390b02.setAccessibilityLiveRegion(1);
            int i = tVar.f1111z;
            tVar.f1111z = i;
            C0390b0 c0390b03 = tVar.f1110y;
            if (c0390b03 != null) {
                c0390b03.setTextAppearance(i);
            }
            ColorStateList colorStateList = tVar.f1087A;
            tVar.f1087A = colorStateList;
            C0390b0 c0390b04 = tVar.f1110y;
            if (c0390b04 != null && colorStateList != null) {
                c0390b04.setTextColor(colorStateList);
            }
            tVar.a(tVar.f1110y, 1);
            tVar.f1110y.setAccessibilityDelegate(new s(tVar));
        } else {
            tVar.c();
            int i2 = tVar.f1099n;
            if (i2 == 2) {
                tVar.f1100o = 0;
            }
            tVar.i(i2, tVar.f1100o, tVar.h(tVar.f1110y, ""));
            tVar.g(tVar.f1110y, 1);
            tVar.f1110y = null;
            TextInputLayout textInputLayout = tVar.h;
            textInputLayout.r();
            textInputLayout.x();
        }
        tVar.f1109x = z2;
    }

    public void setHelperTextTextAppearance(int i) {
        t tVar = this.f2223j;
        tVar.f1111z = i;
        C0390b0 c0390b0 = tVar.f1110y;
        if (c0390b0 != null) {
            c0390b0.setTextAppearance(i);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.f2189C) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z2) {
        this.f2250x0 = z2;
    }

    public void setHintEnabled(boolean z2) {
        if (z2 != this.f2189C) {
            this.f2189C = z2;
            if (z2) {
                CharSequence hint = this.d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f2190D)) {
                        setHint(hint);
                    }
                    this.d.setHint((CharSequence) null);
                }
                this.f2191E = true;
            } else {
                this.f2191E = false;
                if (!TextUtils.isEmpty(this.f2190D) && TextUtils.isEmpty(this.d.getHint())) {
                    this.d.setHint(this.f2190D);
                }
                setHintInternal(null);
            }
            if (this.d != null) {
                t();
            }
        }
    }

    public void setHintTextAppearance(int i) {
        b bVar = this.v0;
        TextInputLayout textInputLayout = bVar.f628a;
        Q0.d dVar = new Q0.d(textInputLayout.getContext(), i);
        ColorStateList colorStateList = dVar.f779j;
        if (colorStateList != null) {
            bVar.f640k = colorStateList;
        }
        float f2 = dVar.f780k;
        if (f2 != 0.0f) {
            bVar.i = f2;
        }
        ColorStateList colorStateList2 = dVar.f773a;
        if (colorStateList2 != null) {
            bVar.f622U = colorStateList2;
        }
        bVar.f620S = dVar.f776e;
        bVar.f621T = dVar.f777f;
        bVar.f619R = dVar.f778g;
        bVar.f623V = dVar.i;
        Q0.a aVar = bVar.f654y;
        if (aVar != null) {
            aVar.h = true;
        }
        A0.c cVar = new A0.c(6, bVar);
        dVar.a();
        bVar.f654y = new Q0.a(cVar, dVar.f783n);
        dVar.c(textInputLayout.getContext(), bVar.f654y);
        bVar.h(false);
        this.f2224j0 = bVar.f640k;
        if (this.d != null) {
            u(false, false);
            t();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f2224j0 != colorStateList) {
            if (this.f2222i0 == null) {
                b bVar = this.v0;
                if (bVar.f640k != colorStateList) {
                    bVar.f640k = colorStateList;
                    bVar.h(false);
                }
            }
            this.f2224j0 = colorStateList;
            if (this.d != null) {
                u(false, false);
            }
        }
    }

    public void setLengthCounter(B b2) {
        this.f2231n = b2;
    }

    public void setMaxEms(int i) {
        this.f2219g = i;
        EditText editText = this.d;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxEms(i);
    }

    public void setMaxWidth(int i) {
        this.i = i;
        EditText editText = this.d;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxWidth(i);
    }

    public void setMaxWidthResource(int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinEms(int i) {
        this.f2217f = i;
        EditText editText = this.d;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinEms(i);
    }

    public void setMinWidth(int i) {
        this.h = i;
        EditText editText = this.d;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinWidth(i);
    }

    public void setMinWidthResource(int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        p pVar = this.f2212c;
        pVar.f1065g.setContentDescription(i != 0 ? pVar.getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        p pVar = this.f2212c;
        pVar.f1065g.setImageDrawable(i != 0 ? U.t.u(pVar.getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z2) {
        p pVar = this.f2212c;
        if (z2 && pVar.i != 1) {
            pVar.g(1);
        } else if (z2) {
            pVar.getClass();
        } else {
            pVar.g(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        p pVar = this.f2212c;
        pVar.f1067k = colorStateList;
        U.t.h(pVar.f1060a, pVar.f1065g, colorStateList, pVar.f1068l);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        p pVar = this.f2212c;
        pVar.f1068l = mode;
        U.t.h(pVar.f1060a, pVar.f1065g, pVar.f1067k, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f2242t == null) {
            C0390b0 c0390b0 = new C0390b0(getContext(), null);
            this.f2242t = c0390b0;
            c0390b0.setId(com.camera.com.R.id.textinput_placeholder);
            C0390b0 c0390b02 = this.f2242t;
            WeakHashMap weakHashMap = S.f493a;
            c0390b02.setImportantForAccessibility(2);
            s0.g gVarD = d();
            this.f2247w = gVarD;
            gVarD.f3809b = 67L;
            this.f2249x = d();
            setPlaceholderTextAppearance(this.f2246v);
            setPlaceholderTextColor(this.f2244u);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f2240s) {
                setPlaceholderTextEnabled(true);
            }
            this.f2239r = charSequence;
        }
        EditText editText = this.d;
        v(editText != null ? editText.getText() : null);
    }

    public void setPlaceholderTextAppearance(int i) {
        this.f2246v = i;
        C0390b0 c0390b0 = this.f2242t;
        if (c0390b0 != null) {
            c0390b0.setTextAppearance(i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f2244u != colorStateList) {
            this.f2244u = colorStateList;
            C0390b0 c0390b0 = this.f2242t;
            if (c0390b0 == null || colorStateList == null) {
                return;
            }
            c0390b0.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        y yVar = this.f2211b;
        yVar.getClass();
        yVar.f1128c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        yVar.f1127b.setText(charSequence);
        yVar.e();
    }

    public void setPrefixTextAppearance(int i) {
        this.f2211b.f1127b.setTextAppearance(i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f2211b.f1127b.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(k kVar) {
        g gVar = this.f2192F;
        if (gVar == null || gVar.f865a.f851a == kVar) {
            return;
        }
        this.f2197L = kVar;
        b();
    }

    public void setStartIconCheckable(boolean z2) {
        this.f2211b.d.setCheckable(z2);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f2211b.d;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? U.t.u(getContext(), i) : null);
    }

    public void setStartIconMinSize(int i) {
        y yVar = this.f2211b;
        if (i < 0) {
            yVar.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i != yVar.f1131g) {
            yVar.f1131g = i;
            CheckableImageButton checkableImageButton = yVar.d;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        y yVar = this.f2211b;
        View.OnLongClickListener onLongClickListener = yVar.i;
        CheckableImageButton checkableImageButton = yVar.d;
        checkableImageButton.setOnClickListener(onClickListener);
        U.t.b0(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        y yVar = this.f2211b;
        yVar.i = onLongClickListener;
        CheckableImageButton checkableImageButton = yVar.d;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        U.t.b0(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        y yVar = this.f2211b;
        yVar.h = scaleType;
        yVar.d.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        y yVar = this.f2211b;
        if (yVar.f1129e != colorStateList) {
            yVar.f1129e = colorStateList;
            U.t.h(yVar.f1126a, yVar.d, colorStateList, yVar.f1130f);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        y yVar = this.f2211b;
        if (yVar.f1130f != mode) {
            yVar.f1130f = mode;
            U.t.h(yVar.f1126a, yVar.d, yVar.f1129e, mode);
        }
    }

    public void setStartIconVisible(boolean z2) {
        this.f2211b.c(z2);
    }

    public void setSuffixText(CharSequence charSequence) {
        p pVar = this.f2212c;
        pVar.getClass();
        pVar.f1072p = TextUtils.isEmpty(charSequence) ? null : charSequence;
        pVar.f1073q.setText(charSequence);
        pVar.n();
    }

    public void setSuffixTextAppearance(int i) {
        this.f2212c.f1073q.setTextAppearance(i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f2212c.f1073q.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(A a2) {
        EditText editText = this.d;
        if (editText != null) {
            S.h(editText, a2);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.b0) {
            this.b0 = typeface;
            this.v0.m(typeface);
            t tVar = this.f2223j;
            if (typeface != tVar.f1088B) {
                tVar.f1088B = typeface;
                C0390b0 c0390b0 = tVar.f1103r;
                if (c0390b0 != null) {
                    c0390b0.setTypeface(typeface);
                }
                C0390b0 c0390b02 = tVar.f1110y;
                if (c0390b02 != null) {
                    c0390b02.setTypeface(typeface);
                }
            }
            C0390b0 c0390b03 = this.f2233o;
            if (c0390b03 != null) {
                c0390b03.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        if (this.f2200O != 1) {
            FrameLayout frameLayout = this.f2209a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iC = c();
            if (iC != layoutParams.topMargin) {
                layoutParams.topMargin = iC;
                frameLayout.requestLayout();
            }
        }
    }

    public final void u(boolean z2, boolean z3) {
        ColorStateList colorStateList;
        C0390b0 c0390b0;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.d;
        boolean z4 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.d;
        boolean z5 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.f2222i0;
        b bVar = this.v0;
        if (colorStateList2 != null) {
            bVar.i(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f2222i0;
            bVar.i(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f2241s0) : this.f2241s0));
        } else if (m()) {
            C0390b0 c0390b02 = this.f2223j.f1103r;
            bVar.i(c0390b02 != null ? c0390b02.getTextColors() : null);
        } else if (this.f2229m && (c0390b0 = this.f2233o) != null) {
            bVar.i(c0390b0.getTextColors());
        } else if (z5 && (colorStateList = this.f2224j0) != null && bVar.f640k != colorStateList) {
            bVar.f640k = colorStateList;
            bVar.h(false);
        }
        p pVar = this.f2212c;
        y yVar = this.f2211b;
        if (z4 || !this.f2248w0 || (isEnabled() && z5)) {
            if (z3 || this.f2245u0) {
                ValueAnimator valueAnimator = this.f2252y0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f2252y0.cancel();
                }
                if (z2 && this.f2250x0) {
                    a(1.0f);
                } else {
                    bVar.k(1.0f);
                }
                this.f2245u0 = false;
                if (e()) {
                    j();
                }
                EditText editText3 = this.d;
                v(editText3 != null ? editText3.getText() : null);
                yVar.f1132j = false;
                yVar.e();
                pVar.f1074r = false;
                pVar.n();
                return;
            }
            return;
        }
        if (z3 || !this.f2245u0) {
            ValueAnimator valueAnimator2 = this.f2252y0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f2252y0.cancel();
            }
            if (z2 && this.f2250x0) {
                a(0.0f);
            } else {
                bVar.k(0.0f);
            }
            if (e() && !((h) this.f2192F).f1038v.f1036q.isEmpty() && e()) {
                ((h) this.f2192F).n(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.f2245u0 = true;
            C0390b0 c0390b03 = this.f2242t;
            if (c0390b03 != null && this.f2240s) {
                c0390b03.setText((CharSequence) null);
                s0.p.a(this.f2209a, this.f2249x);
                this.f2242t.setVisibility(4);
            }
            yVar.f1132j = true;
            yVar.e();
            pVar.f1074r = true;
            pVar.n();
        }
    }

    public final void v(Editable editable) {
        ((C0177g) this.f2231n).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.f2209a;
        if (length != 0 || this.f2245u0) {
            C0390b0 c0390b0 = this.f2242t;
            if (c0390b0 == null || !this.f2240s) {
                return;
            }
            c0390b0.setText((CharSequence) null);
            s0.p.a(frameLayout, this.f2249x);
            this.f2242t.setVisibility(4);
            return;
        }
        if (this.f2242t == null || !this.f2240s || TextUtils.isEmpty(this.f2239r)) {
            return;
        }
        this.f2242t.setText(this.f2239r);
        s0.p.a(frameLayout, this.f2247w);
        this.f2242t.setVisibility(0);
        this.f2242t.bringToFront();
        announceForAccessibility(this.f2239r);
    }

    public final void w(boolean z2, boolean z3) {
        int defaultColor = this.f2232n0.getDefaultColor();
        int colorForState = this.f2232n0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f2232n0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z2) {
            this.f2205T = colorForState2;
        } else if (z3) {
            this.f2205T = colorForState;
        } else {
            this.f2205T = defaultColor;
        }
    }

    public final void x() {
        C0390b0 c0390b0;
        EditText editText;
        EditText editText2;
        if (this.f2192F == null || this.f2200O == 0) {
            return;
        }
        boolean z2 = false;
        boolean z3 = isFocused() || ((editText2 = this.d) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.d) != null && editText.isHovered())) {
            z2 = true;
        }
        if (!isEnabled()) {
            this.f2205T = this.f2241s0;
        } else if (m()) {
            if (this.f2232n0 != null) {
                w(z3, z2);
            } else {
                this.f2205T = getErrorCurrentTextColors();
            }
        } else if (!this.f2229m || (c0390b0 = this.f2233o) == null) {
            if (z3) {
                this.f2205T = this.f2230m0;
            } else if (z2) {
                this.f2205T = this.f2228l0;
            } else {
                this.f2205T = this.f2226k0;
            }
        } else if (this.f2232n0 != null) {
            w(z3, z2);
        } else {
            this.f2205T = c0390b0.getCurrentTextColor();
        }
        p();
        p pVar = this.f2212c;
        pVar.l();
        CheckableImageButton checkableImageButton = pVar.f1062c;
        ColorStateList colorStateList = pVar.d;
        TextInputLayout textInputLayout = pVar.f1060a;
        U.t.V(textInputLayout, checkableImageButton, colorStateList);
        ColorStateList colorStateList2 = pVar.f1067k;
        CheckableImageButton checkableImageButton2 = pVar.f1065g;
        U.t.V(textInputLayout, checkableImageButton2, colorStateList2);
        if (pVar.b() instanceof W0.k) {
            if (!textInputLayout.m() || checkableImageButton2.getDrawable() == null) {
                U.t.h(textInputLayout, checkableImageButton2, pVar.f1067k, pVar.f1068l);
            } else {
                Drawable drawableMutate = checkableImageButton2.getDrawable().mutate();
                E.a.g(drawableMutate, textInputLayout.getErrorCurrentTextColors());
                checkableImageButton2.setImageDrawable(drawableMutate);
            }
        }
        y yVar = this.f2211b;
        U.t.V(yVar.f1126a, yVar.d, yVar.f1129e);
        if (this.f2200O == 2) {
            int i = this.f2202Q;
            if (z3 && isEnabled()) {
                this.f2202Q = this.f2204S;
            } else {
                this.f2202Q = this.f2203R;
            }
            if (this.f2202Q != i && e() && !this.f2245u0) {
                if (e()) {
                    ((h) this.f2192F).n(0.0f, 0.0f, 0.0f, 0.0f);
                }
                j();
            }
        }
        if (this.f2200O == 1) {
            if (!isEnabled()) {
                this.f2206U = this.f2236p0;
            } else if (z2 && !z3) {
                this.f2206U = this.r0;
            } else if (z3) {
                this.f2206U = this.f2238q0;
            } else {
                this.f2206U = this.f2234o0;
            }
        }
        b();
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f2211b.b(drawable);
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f2212c.f1065g.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f2212c.f1065g.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f2212c.i(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f2212c.f1065g;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        p pVar = this.f2212c;
        CheckableImageButton checkableImageButton = pVar.f1065g;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = pVar.f1067k;
            PorterDuff.Mode mode = pVar.f1068l;
            TextInputLayout textInputLayout = pVar.f1060a;
            U.t.h(textInputLayout, checkableImageButton, colorStateList, mode);
            U.t.V(textInputLayout, checkableImageButton, pVar.f1067k);
        }
    }
}
