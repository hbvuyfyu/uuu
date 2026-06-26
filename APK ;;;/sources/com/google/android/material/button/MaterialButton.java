package com.google.android.material.button;

import E0.a;
import E0.b;
import E0.c;
import L.S;
import M0.m;
import T0.j;
import T0.k;
import T0.u;
import U.t;
import Z0.i;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.support.v4.view.GravityCompat;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import l.C0419q;
import w0.AbstractC0539a;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialButton extends C0419q implements Checkable, u {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f2021r = {R.attr.state_checkable};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int[] f2022s = {R.attr.state_checked};
    public final c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f2023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f2024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f2025g;
    public ColorStateList h;
    public Drawable i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f2026j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2027k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2028l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2029m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2030n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f2031o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2032p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2033q;

    public MaterialButton(Context context, AttributeSet attributeSet) {
        super(Y0.a.a(context, attributeSet, com.camera.com.R.attr.materialButtonStyle, com.camera.com.R.style.Widget_MaterialComponents_Button), attributeSet, com.camera.com.R.attr.materialButtonStyle);
        this.f2023e = new LinkedHashSet();
        this.f2031o = false;
        this.f2032p = false;
        Context context2 = getContext();
        TypedArray typedArrayG = m.g(context2, attributeSet, AbstractC0539a.f4348l, com.camera.com.R.attr.materialButtonStyle, com.camera.com.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.f2030n = typedArrayG.getDimensionPixelSize(12, 0);
        int i = typedArrayG.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f2025g = m.i(i, mode);
        this.h = i.x(getContext(), typedArrayG, 14);
        this.i = i.B(getContext(), typedArrayG, 10);
        this.f2033q = typedArrayG.getInteger(11, 1);
        this.f2027k = typedArrayG.getDimensionPixelSize(13, 0);
        c cVar = new c(this, k.b(context2, attributeSet, com.camera.com.R.attr.materialButtonStyle, com.camera.com.R.style.Widget_MaterialComponents_Button).a());
        this.d = cVar;
        cVar.f307c = typedArrayG.getDimensionPixelOffset(1, 0);
        cVar.d = typedArrayG.getDimensionPixelOffset(2, 0);
        cVar.f308e = typedArrayG.getDimensionPixelOffset(3, 0);
        cVar.f309f = typedArrayG.getDimensionPixelOffset(4, 0);
        if (typedArrayG.hasValue(8)) {
            int dimensionPixelSize = typedArrayG.getDimensionPixelSize(8, -1);
            cVar.f310g = dimensionPixelSize;
            float f2 = dimensionPixelSize;
            j jVarE = cVar.f306b.e();
            jVarE.f886e = new T0.a(f2);
            jVarE.f887f = new T0.a(f2);
            jVarE.f888g = new T0.a(f2);
            jVarE.h = new T0.a(f2);
            cVar.c(jVarE.a());
            cVar.f317p = true;
        }
        cVar.h = typedArrayG.getDimensionPixelSize(20, 0);
        cVar.i = m.i(typedArrayG.getInt(7, -1), mode);
        cVar.f311j = i.x(getContext(), typedArrayG, 6);
        cVar.f312k = i.x(getContext(), typedArrayG, 19);
        cVar.f313l = i.x(getContext(), typedArrayG, 16);
        cVar.f318q = typedArrayG.getBoolean(5, false);
        cVar.f321t = typedArrayG.getDimensionPixelSize(9, 0);
        cVar.f319r = typedArrayG.getBoolean(21, true);
        WeakHashMap weakHashMap = S.f493a;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayG.hasValue(0)) {
            cVar.f316o = true;
            setSupportBackgroundTintList(cVar.f311j);
            setSupportBackgroundTintMode(cVar.i);
        } else {
            cVar.e();
        }
        setPaddingRelative(paddingStart + cVar.f307c, paddingTop + cVar.f308e, paddingEnd + cVar.d, paddingBottom + cVar.f309f);
        typedArrayG.recycle();
        setCompoundDrawablePadding(this.f2030n);
        c(this.i != null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        return textAlignment != 1 ? (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : getGravityTextAlignment();
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
        return gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(fMax);
    }

    public final boolean a() {
        c cVar = this.d;
        return (cVar == null || cVar.f316o) ? false : true;
    }

    public final void b() {
        int i = this.f2033q;
        boolean z2 = true;
        if (i != 1 && i != 2) {
            z2 = false;
        }
        if (z2) {
            setCompoundDrawablesRelative(this.i, null, null, null);
            return;
        }
        if (i == 3 || i == 4) {
            setCompoundDrawablesRelative(null, null, this.i, null);
        } else if (i == 16 || i == 32) {
            setCompoundDrawablesRelative(null, this.i, null, null);
        }
    }

    public final void c(boolean z2) {
        Drawable drawable = this.i;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.i = drawableMutate;
            E.a.h(drawableMutate, this.h);
            PorterDuff.Mode mode = this.f2025g;
            if (mode != null) {
                E.a.i(this.i, mode);
            }
            int intrinsicWidth = this.f2027k;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.i.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f2027k;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.i;
            int i = this.f2028l;
            int i2 = this.f2029m;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.i.setVisible(true, z2);
        }
        if (z2) {
            b();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i3 = this.f2033q;
        if (((i3 == 1 || i3 == 2) && drawable3 != this.i) || (((i3 == 3 || i3 == 4) && drawable5 != this.i) || ((i3 == 16 || i3 == 32) && drawable4 != this.i))) {
            b();
        }
    }

    public final void d(int i, int i2) {
        if (this.i == null || getLayout() == null) {
            return;
        }
        int i3 = this.f2033q;
        if (!(i3 == 1 || i3 == 2) && i3 != 3 && i3 != 4) {
            if (i3 == 16 || i3 == 32) {
                this.f2028l = 0;
                if (i3 == 16) {
                    this.f2029m = 0;
                    c(false);
                    return;
                }
                int intrinsicHeight = this.f2027k;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.i.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i2 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f2030n) - getPaddingBottom()) / 2);
                if (this.f2029m != iMax) {
                    this.f2029m = iMax;
                    c(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f2029m = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i4 = this.f2033q;
        if (i4 == 1 || i4 == 3 || ((i4 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i4 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f2028l = 0;
            c(false);
            return;
        }
        int intrinsicWidth = this.f2027k;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.i.getIntrinsicWidth();
        }
        int textLayoutWidth = i - getTextLayoutWidth();
        WeakHashMap weakHashMap = S.f493a;
        int paddingEnd = (((textLayoutWidth - getPaddingEnd()) - intrinsicWidth) - this.f2030n) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            paddingEnd /= 2;
        }
        if ((getLayoutDirection() == 1) != (this.f2033q == 4)) {
            paddingEnd = -paddingEnd;
        }
        if (this.f2028l != paddingEnd) {
            this.f2028l = paddingEnd;
            c(false);
        }
    }

    public String getA11yClassName() {
        if (!TextUtils.isEmpty(this.f2026j)) {
            return this.f2026j;
        }
        c cVar = this.d;
        return ((cVar == null || !cVar.f318q) ? Button.class : CompoundButton.class).getName();
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (a()) {
            return this.d.f310g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.i;
    }

    public int getIconGravity() {
        return this.f2033q;
    }

    public int getIconPadding() {
        return this.f2030n;
    }

    public int getIconSize() {
        return this.f2027k;
    }

    public ColorStateList getIconTint() {
        return this.h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f2025g;
    }

    public int getInsetBottom() {
        return this.d.f309f;
    }

    public int getInsetTop() {
        return this.d.f308e;
    }

    public ColorStateList getRippleColor() {
        if (a()) {
            return this.d.f313l;
        }
        return null;
    }

    public k getShapeAppearanceModel() {
        if (a()) {
            return this.d.f306b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (a()) {
            return this.d.f312k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (a()) {
            return this.d.h;
        }
        return 0;
    }

    @Override // l.C0419q
    public ColorStateList getSupportBackgroundTintList() {
        return a() ? this.d.f311j : super.getSupportBackgroundTintList();
    }

    @Override // l.C0419q
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return a() ? this.d.i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f2031o;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (a()) {
            i.h0(this, this.d.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        c cVar = this.d;
        if (cVar != null && cVar.f318q) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f2021r);
        }
        if (this.f2031o) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f2022s);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // l.C0419q, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.f2031o);
    }

    @Override // l.C0419q, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        c cVar = this.d;
        accessibilityNodeInfo.setCheckable(cVar != null && cVar.f318q);
        accessibilityNodeInfo.setChecked(this.f2031o);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // l.C0419q, android.widget.TextView, android.view.View
    public final void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        super.onLayout(z2, i, i2, i3, i4);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.f810a);
        setChecked(bVar.f304c);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        b bVar = new b(super.onSaveInstanceState());
        bVar.f304c = this.f2031o;
        return bVar;
    }

    @Override // l.C0419q, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.d.f319r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.i != null) {
            if (this.i.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.f2026j = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!a()) {
            super.setBackgroundColor(i);
            return;
        }
        c cVar = this.d;
        if (cVar.b(false) != null) {
            cVar.b(false).setTint(i);
        }
    }

    @Override // l.C0419q, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!a()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        c cVar = this.d;
        cVar.f316o = true;
        ColorStateList colorStateList = cVar.f311j;
        MaterialButton materialButton = cVar.f305a;
        materialButton.setSupportBackgroundTintList(colorStateList);
        materialButton.setSupportBackgroundTintMode(cVar.i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // l.C0419q, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? t.u(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z2) {
        if (a()) {
            this.d.f318q = z2;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z2) {
        c cVar = this.d;
        if (cVar == null || !cVar.f318q || !isEnabled() || this.f2031o == z2) {
            return;
        }
        this.f2031o = z2;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
            boolean z3 = this.f2031o;
            if (!materialButtonToggleGroup.f2039f) {
                materialButtonToggleGroup.b(getId(), z3);
            }
        }
        if (this.f2032p) {
            return;
        }
        this.f2032p = true;
        Iterator it = this.f2023e.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        this.f2032p = false;
    }

    public void setCornerRadius(int i) {
        if (a()) {
            c cVar = this.d;
            if (cVar.f317p && cVar.f310g == i) {
                return;
            }
            cVar.f310g = i;
            cVar.f317p = true;
            float f2 = i;
            j jVarE = cVar.f306b.e();
            jVarE.f886e = new T0.a(f2);
            jVarE.f887f = new T0.a(f2);
            jVarE.f888g = new T0.a(f2);
            jVarE.h = new T0.a(f2);
            cVar.c(jVarE.a());
        }
    }

    public void setCornerRadiusResource(int i) {
        if (a()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        super.setElevation(f2);
        if (a()) {
            this.d.b(false).i(f2);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.i != drawable) {
            this.i = drawable;
            c(true);
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.f2033q != i) {
            this.f2033q = i;
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i) {
        if (this.f2030n != i) {
            this.f2030n = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? t.u(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f2027k != i) {
            this.f2027k = i;
            c(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.h != colorStateList) {
            this.h = colorStateList;
            c(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f2025g != mode) {
            this.f2025g = mode;
            c(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(i.v(getContext(), i));
    }

    public void setInsetBottom(int i) {
        c cVar = this.d;
        cVar.d(cVar.f308e, i);
    }

    public void setInsetTop(int i) {
        c cVar = this.d;
        cVar.d(i, cVar.f309f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(a aVar) {
        this.f2024f = aVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z2) {
        a aVar = this.f2024f;
        if (aVar != null) {
            ((MaterialButtonToggleGroup) ((A0.c) aVar).f213b).invalidate();
        }
        super.setPressed(z2);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (a()) {
            c cVar = this.d;
            if (cVar.f313l != colorStateList) {
                cVar.f313l = colorStateList;
                MaterialButton materialButton = cVar.f305a;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(R0.a.b(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i) {
        if (a()) {
            setRippleColor(i.v(getContext(), i));
        }
    }

    @Override // T0.u
    public void setShapeAppearanceModel(k kVar) {
        if (!a()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.d.c(kVar);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z2) {
        if (a()) {
            c cVar = this.d;
            cVar.f315n = z2;
            cVar.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (a()) {
            c cVar = this.d;
            if (cVar.f312k != colorStateList) {
                cVar.f312k = colorStateList;
                cVar.f();
            }
        }
    }

    public void setStrokeColorResource(int i) {
        if (a()) {
            setStrokeColor(i.v(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (a()) {
            c cVar = this.d;
            if (cVar.h != i) {
                cVar.h = i;
                cVar.f();
            }
        }
    }

    public void setStrokeWidthResource(int i) {
        if (a()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // l.C0419q
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!a()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        c cVar = this.d;
        if (cVar.f311j != colorStateList) {
            cVar.f311j = colorStateList;
            if (cVar.b(false) != null) {
                E.a.h(cVar.b(false), cVar.f311j);
            }
        }
    }

    @Override // l.C0419q
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!a()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        c cVar = this.d;
        if (cVar.i != mode) {
            cVar.i = mode;
            if (cVar.b(false) == null || cVar.i == null) {
                return;
            }
            E.a.i(cVar.b(false), cVar.i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i) {
        super.setTextAlignment(i);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z2) {
        this.d.f319r = z2;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f2031o);
    }
}
