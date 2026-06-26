package com.google.android.material.chip;

import H0.a;
import H0.c;
import H0.d;
import H0.e;
import J.g;
import L.G;
import L.S;
import M0.j;
import M0.m;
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
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.support.v4.view.PointerIconCompat;
import android.support.v7.widget.ActivityChooserView;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import l.C0421r;
import w0.AbstractC0539a;
import x0.b;

/* JADX INFO: loaded from: classes2.dex */
public class Chip extends C0421r implements d, u, Checkable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Rect f2045w = new Rect();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f2046x = {R.attr.state_selected};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f2047y = {R.attr.state_checkable};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f2048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InsetDrawable f2049f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RippleDrawable f2050g;
    public View.OnClickListener h;
    public CompoundButton.OnCheckedChangeListener i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2051j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2052k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2053l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2054m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2055n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2056o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2057p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f2058q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final c f2059r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2060s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Rect f2061t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final RectF f2062u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final a f2063v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Chip(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        int resourceId3;
        super(Y0.a.a(context, attributeSet, com.camera.com.R.attr.chipStyle, com.camera.com.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, com.camera.com.R.attr.chipStyle);
        int i = 4;
        this.f2061t = new Rect();
        this.f2062u = new RectF();
        this.f2063v = new a(0, this);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        e eVar = new e(context2, attributeSet);
        int[] iArr = AbstractC0539a.f4343e;
        TypedArray typedArrayG = m.g(eVar.f408c0, attributeSet, iArr, com.camera.com.R.attr.chipStyle, com.camera.com.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        eVar.f384C0 = typedArrayG.hasValue(37);
        Context context3 = eVar.f408c0;
        ColorStateList colorStateListX = i.x(context3, typedArrayG, 24);
        if (eVar.f426v != colorStateListX) {
            eVar.f426v = colorStateListX;
            eVar.onStateChange(eVar.getState());
        }
        ColorStateList colorStateListX2 = i.x(context3, typedArrayG, 11);
        if (eVar.f427w != colorStateListX2) {
            eVar.f427w = colorStateListX2;
            eVar.onStateChange(eVar.getState());
        }
        float dimension = typedArrayG.getDimension(19, 0.0f);
        if (eVar.f429x != dimension) {
            eVar.f429x = dimension;
            eVar.invalidateSelf();
            eVar.u();
        }
        if (typedArrayG.hasValue(12)) {
            eVar.A(typedArrayG.getDimension(12, 0.0f));
        }
        eVar.F(i.x(context3, typedArrayG, 22));
        eVar.G(typedArrayG.getDimension(23, 0.0f));
        eVar.P(i.x(context3, typedArrayG, 36));
        String text = typedArrayG.getText(5);
        text = text == null ? "" : text;
        boolean zEquals = TextUtils.equals(eVar.f383C, text);
        j jVar = eVar.f414i0;
        if (!zEquals) {
            eVar.f383C = text;
            jVar.f675e = true;
            eVar.invalidateSelf();
            eVar.u();
        }
        Q0.d dVar = (!typedArrayG.hasValue(0) || (resourceId3 = typedArrayG.getResourceId(0, 0)) == 0) ? null : new Q0.d(context3, resourceId3);
        dVar.f780k = typedArrayG.getDimension(1, dVar.f780k);
        jVar.b(dVar, context3);
        int i2 = typedArrayG.getInt(3, 0);
        if (i2 == 1) {
            eVar.f434z0 = TextUtils.TruncateAt.START;
        } else if (i2 == 2) {
            eVar.f434z0 = TextUtils.TruncateAt.MIDDLE;
        } else if (i2 == 3) {
            eVar.f434z0 = TextUtils.TruncateAt.END;
        }
        eVar.E(typedArrayG.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            eVar.E(typedArrayG.getBoolean(15, false));
        }
        eVar.B(i.B(context3, typedArrayG, 14));
        if (typedArrayG.hasValue(17)) {
            eVar.D(i.x(context3, typedArrayG, 17));
        }
        eVar.C(typedArrayG.getDimension(16, -1.0f));
        eVar.M(typedArrayG.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            eVar.M(typedArrayG.getBoolean(26, false));
        }
        eVar.H(i.B(context3, typedArrayG, 25));
        eVar.L(i.x(context3, typedArrayG, 30));
        eVar.J(typedArrayG.getDimension(28, 0.0f));
        eVar.w(typedArrayG.getBoolean(6, false));
        eVar.z(typedArrayG.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            eVar.z(typedArrayG.getBoolean(8, false));
        }
        eVar.x(i.B(context3, typedArrayG, 7));
        if (typedArrayG.hasValue(9)) {
            eVar.y(i.x(context3, typedArrayG, 9));
        }
        eVar.f399S = (!typedArrayG.hasValue(39) || (resourceId2 = typedArrayG.getResourceId(39, 0)) == 0) ? null : b.a(context3, resourceId2);
        eVar.f400T = (!typedArrayG.hasValue(33) || (resourceId = typedArrayG.getResourceId(33, 0)) == 0) ? null : b.a(context3, resourceId);
        float dimension2 = typedArrayG.getDimension(21, 0.0f);
        if (eVar.f401U != dimension2) {
            eVar.f401U = dimension2;
            eVar.invalidateSelf();
            eVar.u();
        }
        eVar.O(typedArrayG.getDimension(35, 0.0f));
        eVar.N(typedArrayG.getDimension(34, 0.0f));
        float dimension3 = typedArrayG.getDimension(41, 0.0f);
        if (eVar.f404X != dimension3) {
            eVar.f404X = dimension3;
            eVar.invalidateSelf();
            eVar.u();
        }
        float dimension4 = typedArrayG.getDimension(40, 0.0f);
        if (eVar.f405Y != dimension4) {
            eVar.f405Y = dimension4;
            eVar.invalidateSelf();
            eVar.u();
        }
        eVar.K(typedArrayG.getDimension(29, 0.0f));
        eVar.I(typedArrayG.getDimension(27, 0.0f));
        float dimension5 = typedArrayG.getDimension(13, 0.0f);
        if (eVar.b0 != dimension5) {
            eVar.b0 = dimension5;
            eVar.invalidateSelf();
            eVar.u();
        }
        eVar.f382B0 = typedArrayG.getDimensionPixelSize(4, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
        typedArrayG.recycle();
        m.a(context2, attributeSet, com.camera.com.R.attr.chipStyle, com.camera.com.R.style.Widget_MaterialComponents_Chip_Action);
        m.b(context2, attributeSet, iArr, com.camera.com.R.attr.chipStyle, com.camera.com.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.camera.com.R.attr.chipStyle, com.camera.com.R.style.Widget_MaterialComponents_Chip_Action);
        this.f2055n = typedArrayObtainStyledAttributes.getBoolean(32, false);
        this.f2057p = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(20, (float) Math.ceil(TypedValue.applyDimension(1, 48, getContext().getResources().getDisplayMetrics()))));
        typedArrayObtainStyledAttributes.recycle();
        setChipDrawable(eVar);
        WeakHashMap weakHashMap = S.f493a;
        eVar.i(G.i(this));
        m.a(context2, attributeSet, com.camera.com.R.attr.chipStyle, com.camera.com.R.style.Widget_MaterialComponents_Chip_Action);
        m.b(context2, attributeSet, iArr, com.camera.com.R.attr.chipStyle, com.camera.com.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, com.camera.com.R.attr.chipStyle, com.camera.com.R.style.Widget_MaterialComponents_Chip_Action);
        boolean zHasValue = typedArrayObtainStyledAttributes2.hasValue(37);
        typedArrayObtainStyledAttributes2.recycle();
        this.f2059r = new c(this, this);
        d();
        if (!zHasValue) {
            setOutlineProvider(new H0.b(this));
        }
        setChecked(this.f2051j);
        setText(eVar.f383C);
        setEllipsize(eVar.f434z0);
        g();
        if (!this.f2048e.f380A0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        f();
        if (this.f2055n) {
            setMinHeight(this.f2057p);
        }
        this.f2056o = getLayoutDirection();
        super.setOnCheckedChangeListener(new f1.d(i, this));
    }

    private RectF getCloseIconTouchBounds() {
        RectF rectF = this.f2062u;
        rectF.setEmpty();
        if (c() && this.h != null) {
            e eVar = this.f2048e;
            Rect bounds = eVar.getBounds();
            rectF.setEmpty();
            if (eVar.S()) {
                float f2 = eVar.b0 + eVar.f407a0 + eVar.f393M + eVar.f406Z + eVar.f405Y;
                if (E.b.a(eVar) == 0) {
                    float f3 = bounds.right;
                    rectF.right = f3;
                    rectF.left = f3 - f2;
                } else {
                    float f4 = bounds.left;
                    rectF.left = f4;
                    rectF.right = f4 + f2;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i = (int) closeIconTouchBounds.left;
        int i2 = (int) closeIconTouchBounds.top;
        int i3 = (int) closeIconTouchBounds.right;
        int i4 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.f2061t;
        rect.set(i, i2, i3, i4);
        return rect;
    }

    private Q0.d getTextAppearance() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.f414i0.f677g;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z2) {
        if (this.f2053l != z2) {
            this.f2053l = z2;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z2) {
        if (this.f2052k != z2) {
            this.f2052k = z2;
            refreshDrawableState();
        }
    }

    public final void b(int i) {
        this.f2057p = i;
        if (!this.f2055n) {
            InsetDrawable insetDrawable = this.f2049f;
            if (insetDrawable == null) {
                e();
                return;
            } else {
                if (insetDrawable != null) {
                    this.f2049f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    e();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i - ((int) this.f2048e.f429x));
        int iMax2 = Math.max(0, i - this.f2048e.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.f2049f;
            if (insetDrawable2 == null) {
                e();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.f2049f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    e();
                    return;
                }
                return;
            }
        }
        int i2 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i3 = iMax > 0 ? iMax / 2 : 0;
        if (this.f2049f != null) {
            Rect rect = new Rect();
            this.f2049f.getPadding(rect);
            if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                e();
                return;
            }
        }
        if (getMinHeight() != i) {
            setMinHeight(i);
        }
        if (getMinWidth() != i) {
            setMinWidth(i);
        }
        this.f2049f = new InsetDrawable((Drawable) this.f2048e, i2, i3, i2, i3);
        e();
    }

    public final boolean c() {
        e eVar = this.f2048e;
        if (eVar == null) {
            return false;
        }
        Object obj = eVar.f390J;
        if (obj == null) {
            obj = null;
        } else if (obj instanceof E.d) {
            obj = null;
        }
        return obj != null;
    }

    public final void d() {
        e eVar;
        if (!c() || (eVar = this.f2048e) == null || !eVar.f389I || this.h == null) {
            S.h(this, null);
            this.f2060s = false;
        } else {
            S.h(this, this.f2059r);
            this.f2060s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchHoverEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            boolean r0 = r9.f2060s
            if (r0 != 0) goto L9
            boolean r9 = super.dispatchHoverEvent(r10)
            return r9
        L9:
            H0.c r0 = r9.f2059r
            android.view.accessibility.AccessibilityManager r1 = r0.h
            boolean r2 = r1.isEnabled()
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L6c
            boolean r1 = r1.isTouchExplorationEnabled()
            if (r1 != 0) goto L1c
            goto L6c
        L1c:
            int r1 = r10.getAction()
            r2 = 256(0x100, float:3.59E-43)
            r5 = 7
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == r5) goto L3d
            r5 = 9
            if (r1 == r5) goto L3d
            r5 = 10
            if (r1 == r5) goto L30
            goto L6c
        L30:
            int r1 = r0.f821m
            if (r1 == r6) goto L6c
            if (r1 != r6) goto L37
            goto L72
        L37:
            r0.f821m = r6
            r0.q(r1, r2)
            return r3
        L3d:
            float r1 = r10.getX()
            float r5 = r10.getY()
            com.google.android.material.chip.Chip r7 = r0.f376q
            boolean r8 = r7.c()
            if (r8 == 0) goto L59
            android.graphics.RectF r7 = r7.getCloseIconTouchBounds()
            boolean r1 = r7.contains(r1, r5)
            if (r1 == 0) goto L59
            r1 = r3
            goto L5a
        L59:
            r1 = r4
        L5a:
            int r5 = r0.f821m
            if (r5 != r1) goto L5f
            goto L69
        L5f:
            r0.f821m = r1
            r7 = 128(0x80, float:1.8E-43)
            r0.q(r1, r7)
            r0.q(r5, r2)
        L69:
            if (r1 == r6) goto L6c
            goto L72
        L6c:
            boolean r9 = super.dispatchHoverEvent(r10)
            if (r9 == 0) goto L73
        L72:
            return r3
        L73:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r10) {
        /*
            r9 = this;
            boolean r0 = r9.f2060s
            if (r0 != 0) goto L9
            boolean r9 = super.dispatchKeyEvent(r10)
            return r9
        L9:
            H0.c r0 = r9.f2059r
            r0.getClass()
            int r1 = r10.getAction()
            r2 = 0
            r3 = 1
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == r3) goto L9d
            int r1 = r10.getKeyCode()
            r5 = 61
            r6 = 0
            if (r1 == r5) goto L87
            r5 = 66
            if (r1 == r5) goto L58
            switch(r1) {
                case 19: goto L2a;
                case 20: goto L2a;
                case 21: goto L2a;
                case 22: goto L2a;
                case 23: goto L58;
                default: goto L28;
            }
        L28:
            goto L9d
        L2a:
            boolean r7 = r10.hasNoModifiers()
            if (r7 == 0) goto L9d
            r7 = 19
            if (r1 == r7) goto L42
            r7 = 21
            if (r1 == r7) goto L3f
            r7 = 22
            if (r1 == r7) goto L44
            r5 = 130(0x82, float:1.82E-43)
            goto L44
        L3f:
            r5 = 17
            goto L44
        L42:
            r5 = 33
        L44:
            int r1 = r10.getRepeatCount()
            int r1 = r1 + r3
            r7 = r2
        L4a:
            if (r2 >= r1) goto L56
            boolean r8 = r0.m(r5, r6)
            if (r8 == 0) goto L56
            int r2 = r2 + 1
            r7 = r3
            goto L4a
        L56:
            r2 = r7
            goto L9d
        L58:
            boolean r1 = r10.hasNoModifiers()
            if (r1 == 0) goto L9d
            int r1 = r10.getRepeatCount()
            if (r1 != 0) goto L9d
            int r1 = r0.f820l
            if (r1 == r4) goto L85
            com.google.android.material.chip.Chip r5 = r0.f376q
            if (r1 != 0) goto L70
            r5.performClick()
            goto L85
        L70:
            if (r1 != r3) goto L85
            r5.playSoundEffect(r2)
            android.view.View$OnClickListener r1 = r5.h
            if (r1 == 0) goto L7c
            r1.onClick(r5)
        L7c:
            boolean r1 = r5.f2060s
            if (r1 == 0) goto L85
            H0.c r1 = r5.f2059r
            r1.q(r3, r3)
        L85:
            r2 = r3
            goto L9d
        L87:
            boolean r1 = r10.hasNoModifiers()
            if (r1 == 0) goto L93
            r1 = 2
            boolean r2 = r0.m(r1, r6)
            goto L9d
        L93:
            boolean r1 = r10.hasModifiers(r3)
            if (r1 == 0) goto L9d
            boolean r2 = r0.m(r3, r6)
        L9d:
            if (r2 == 0) goto La4
            int r0 = r0.f820l
            if (r0 == r4) goto La4
            return r3
        La4:
            boolean r9 = super.dispatchKeyEvent(r10)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // l.C0421r, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i;
        super.drawableStateChanged();
        e eVar = this.f2048e;
        boolean zV = false;
        if (eVar != null && e.t(eVar.f390J)) {
            e eVar2 = this.f2048e;
            ?? IsEnabled = isEnabled();
            int i2 = IsEnabled;
            if (this.f2054m) {
                i2 = IsEnabled + 1;
            }
            int i3 = i2;
            if (this.f2053l) {
                i3 = i2 + 1;
            }
            int i4 = i3;
            if (this.f2052k) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (isChecked()) {
                i5 = i4 + 1;
            }
            int[] iArr = new int[i5];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i = 1;
            } else {
                i = 0;
            }
            if (this.f2054m) {
                iArr[i] = 16842908;
                i++;
            }
            if (this.f2053l) {
                iArr[i] = 16843623;
                i++;
            }
            if (this.f2052k) {
                iArr[i] = 16842919;
                i++;
            }
            if (isChecked()) {
                iArr[i] = 16842913;
            }
            if (!Arrays.equals(eVar2.f428w0, iArr)) {
                eVar2.f428w0 = iArr;
                if (eVar2.S()) {
                    zV = eVar2.v(eVar2.getState(), iArr);
                }
            }
        }
        if (zV) {
            invalidate();
        }
    }

    public final void e() {
        this.f2050g = new RippleDrawable(R0.a.b(this.f2048e.f381B), getBackgroundDrawable(), null);
        this.f2048e.getClass();
        RippleDrawable rippleDrawable = this.f2050g;
        WeakHashMap weakHashMap = S.f493a;
        setBackground(rippleDrawable);
        f();
    }

    public final void f() {
        e eVar;
        if (TextUtils.isEmpty(getText()) || (eVar = this.f2048e) == null) {
            return;
        }
        int iQ = (int) (eVar.q() + eVar.b0 + eVar.f405Y);
        e eVar2 = this.f2048e;
        int iP = (int) (eVar2.p() + eVar2.f401U + eVar2.f404X);
        if (this.f2049f != null) {
            Rect rect = new Rect();
            this.f2049f.getPadding(rect);
            iP += rect.left;
            iQ += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = S.f493a;
        setPaddingRelative(iP, paddingTop, iQ, paddingBottom);
    }

    public final void g() {
        TextPaint paint = getPaint();
        e eVar = this.f2048e;
        if (eVar != null) {
            paint.drawableState = eVar.getState();
        }
        Q0.d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.f2063v);
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f2058q)) {
            return this.f2058q;
        }
        e eVar = this.f2048e;
        if (!(eVar != null && eVar.f395O)) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        getParent();
        return "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f2049f;
        return insetDrawable == null ? this.f2048e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.f397Q;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.f398R;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.f427w;
        }
        return null;
    }

    public float getChipCornerRadius() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return Math.max(0.0f, eVar.r());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f2048e;
    }

    public float getChipEndPadding() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.b0;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getChipIcon() {
        Drawable drawable;
        e eVar = this.f2048e;
        if (eVar == null || (drawable = eVar.f386E) == 0) {
            return null;
        }
        if (!(drawable instanceof E.d)) {
            return drawable;
        }
        return null;
    }

    public float getChipIconSize() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.G;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.f387F;
        }
        return null;
    }

    public float getChipMinHeight() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.f429x;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.f401U;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.f433z;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.f379A;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getCloseIcon() {
        Drawable drawable;
        e eVar = this.f2048e;
        if (eVar == null || (drawable = eVar.f390J) == 0) {
            return null;
        }
        if (!(drawable instanceof E.d)) {
            return drawable;
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.f394N;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.f407a0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.f393M;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.f406Z;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.f392L;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.f434z0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.f2060s) {
            c cVar = this.f2059r;
            if (cVar.f820l == 1 || cVar.f819k == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public b getHideMotionSpec() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.f400T;
        }
        return null;
    }

    public float getIconEndPadding() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.f403W;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.f402V;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.f381B;
        }
        return null;
    }

    public k getShapeAppearanceModel() {
        return this.f2048e.f865a.f851a;
    }

    public b getShowMotionSpec() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.f399S;
        }
        return null;
    }

    public float getTextEndPadding() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.f405Y;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        e eVar = this.f2048e;
        if (eVar != null) {
            return eVar.f404X;
        }
        return 0.0f;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        i.h0(this, this.f2048e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f2046x);
        }
        e eVar = this.f2048e;
        if (eVar != null && eVar.f395O) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f2047y);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z2, int i, Rect rect) {
        super.onFocusChanged(z2, i, rect);
        if (this.f2060s) {
            c cVar = this.f2059r;
            int i2 = cVar.f820l;
            if (i2 != Integer.MIN_VALUE) {
                cVar.j(i2);
            }
            if (z2) {
                cVar.m(i, rect);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        e eVar = this.f2048e;
        accessibilityNodeInfo.setCheckable(eVar != null && eVar.f395O);
        accessibilityNodeInfo.setClickable(isClickable());
        getParent();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), PointerIconCompat.TYPE_HAND) : super.onResolvePointerIcon(motionEvent, i);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.f2056o != i) {
            this.f2056o = i;
            f();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r0 != 3) goto L28;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L4a
            if (r0 == r3) goto L2c
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L45
            goto L50
        L21:
            boolean r0 = r5.f2052k
            if (r0 == 0) goto L50
            if (r1 != 0) goto L2a
            r5.setCloseIconPressed(r2)
        L2a:
            r0 = r3
            goto L51
        L2c:
            boolean r0 = r5.f2052k
            if (r0 == 0) goto L45
            r5.playSoundEffect(r2)
            android.view.View$OnClickListener r0 = r5.h
            if (r0 == 0) goto L3a
            r0.onClick(r5)
        L3a:
            boolean r0 = r5.f2060s
            if (r0 == 0) goto L43
            H0.c r0 = r5.f2059r
            r0.q(r3, r3)
        L43:
            r0 = r3
            goto L46
        L45:
            r0 = r2
        L46:
            r5.setCloseIconPressed(r2)
            goto L51
        L4a:
            if (r1 == 0) goto L50
            r5.setCloseIconPressed(r3)
            goto L2a
        L50:
            r0 = r2
        L51:
            if (r0 != 0) goto L5b
            boolean r5 = super.onTouchEvent(r6)
            if (r5 == 0) goto L5a
            goto L5b
        L5a:
            return r2
        L5b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f2058q = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f2050g) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // l.C0421r, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f2050g) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // l.C0421r, android.view.View
    public void setBackgroundResource(int i) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z2) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.w(z2);
        }
    }

    public void setCheckableResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.w(eVar.f408c0.getResources().getBoolean(i));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z2) {
        e eVar = this.f2048e;
        if (eVar == null) {
            this.f2051j = z2;
        } else if (eVar.f395O) {
            super.setChecked(z2);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.x(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z2) {
        setCheckedIconVisible(z2);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.x(t.u(eVar.f408c0, i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.y(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.y(i.v(eVar.f408c0, i));
        }
    }

    public void setCheckedIconVisible(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.z(eVar.f408c0.getResources().getBoolean(i));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        e eVar = this.f2048e;
        if (eVar == null || eVar.f427w == colorStateList) {
            return;
        }
        eVar.f427w = colorStateList;
        eVar.onStateChange(eVar.getState());
    }

    public void setChipBackgroundColorResource(int i) {
        ColorStateList colorStateListV;
        e eVar = this.f2048e;
        if (eVar == null || eVar.f427w == (colorStateListV = i.v(eVar.f408c0, i))) {
            return;
        }
        eVar.f427w = colorStateListV;
        eVar.onStateChange(eVar.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f2) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.A(f2);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.A(eVar.f408c0.getResources().getDimension(i));
        }
    }

    public void setChipDrawable(e eVar) {
        e eVar2 = this.f2048e;
        if (eVar2 != eVar) {
            if (eVar2 != null) {
                eVar2.f432y0 = new WeakReference(null);
            }
            this.f2048e = eVar;
            eVar.f380A0 = false;
            eVar.f432y0 = new WeakReference(this);
            b(this.f2057p);
        }
    }

    public void setChipEndPadding(float f2) {
        e eVar = this.f2048e;
        if (eVar == null || eVar.b0 == f2) {
            return;
        }
        eVar.b0 = f2;
        eVar.invalidateSelf();
        eVar.u();
    }

    public void setChipEndPaddingResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            float dimension = eVar.f408c0.getResources().getDimension(i);
            if (eVar.b0 != dimension) {
                eVar.b0 = dimension;
                eVar.invalidateSelf();
                eVar.u();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.B(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z2) {
        setChipIconVisible(z2);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.B(t.u(eVar.f408c0, i));
        }
    }

    public void setChipIconSize(float f2) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.C(f2);
        }
    }

    public void setChipIconSizeResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.C(eVar.f408c0.getResources().getDimension(i));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.D(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.D(i.v(eVar.f408c0, i));
        }
    }

    public void setChipIconVisible(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.E(eVar.f408c0.getResources().getBoolean(i));
        }
    }

    public void setChipMinHeight(float f2) {
        e eVar = this.f2048e;
        if (eVar == null || eVar.f429x == f2) {
            return;
        }
        eVar.f429x = f2;
        eVar.invalidateSelf();
        eVar.u();
    }

    public void setChipMinHeightResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            float dimension = eVar.f408c0.getResources().getDimension(i);
            if (eVar.f429x != dimension) {
                eVar.f429x = dimension;
                eVar.invalidateSelf();
                eVar.u();
            }
        }
    }

    public void setChipStartPadding(float f2) {
        e eVar = this.f2048e;
        if (eVar == null || eVar.f401U == f2) {
            return;
        }
        eVar.f401U = f2;
        eVar.invalidateSelf();
        eVar.u();
    }

    public void setChipStartPaddingResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            float dimension = eVar.f408c0.getResources().getDimension(i);
            if (eVar.f401U != dimension) {
                eVar.f401U = dimension;
                eVar.invalidateSelf();
                eVar.u();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.F(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.F(i.v(eVar.f408c0, i));
        }
    }

    public void setChipStrokeWidth(float f2) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.G(f2);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.G(eVar.f408c0.getResources().getDimension(i));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(Drawable drawable) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.H(drawable);
        }
        d();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        e eVar = this.f2048e;
        if (eVar == null || eVar.f394N == charSequence) {
            return;
        }
        String str = J.b.f467b;
        J.b bVar = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? J.b.f469e : J.b.d;
        bVar.getClass();
        D0.d dVar = g.f475a;
        eVar.f394N = bVar.c(charSequence);
        eVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z2) {
        setCloseIconVisible(z2);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f2) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.I(f2);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.I(eVar.f408c0.getResources().getDimension(i));
        }
    }

    public void setCloseIconResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.H(t.u(eVar.f408c0, i));
        }
        d();
    }

    public void setCloseIconSize(float f2) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.J(f2);
        }
    }

    public void setCloseIconSizeResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.J(eVar.f408c0.getResources().getDimension(i));
        }
    }

    public void setCloseIconStartPadding(float f2) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.K(f2);
        }
    }

    public void setCloseIconStartPaddingResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.K(eVar.f408c0.getResources().getDimension(i));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.L(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.L(i.v(eVar.f408c0, i));
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    @Override // l.C0421r, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // l.C0421r, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        super.setElevation(f2);
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.i(f2);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f2048e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.f434z0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z2) {
        this.f2055n = z2;
        b(this.f2057p);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(b bVar) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.f400T = bVar;
        }
    }

    public void setHideMotionSpecResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.f400T = b.a(eVar.f408c0, i);
        }
    }

    public void setIconEndPadding(float f2) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.N(f2);
        }
    }

    public void setIconEndPaddingResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.N(eVar.f408c0.getResources().getDimension(i));
        }
    }

    public void setIconStartPadding(float f2) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.O(f2);
        }
    }

    public void setIconStartPaddingResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.O(eVar.f408c0.getResources().getDimension(i));
        }
    }

    public void setInternalOnCheckedChangeListener(M0.e eVar) {
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.f2048e == null) {
            return;
        }
        super.setLayoutDirection(i);
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.f382B0 = i;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.h = onClickListener;
        d();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.P(colorStateList);
        }
        this.f2048e.getClass();
        e();
    }

    public void setRippleColorResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.P(i.v(eVar.f408c0, i));
            this.f2048e.getClass();
            e();
        }
    }

    @Override // T0.u
    public void setShapeAppearanceModel(k kVar) {
        this.f2048e.setShapeAppearanceModel(kVar);
    }

    public void setShowMotionSpec(b bVar) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.f399S = bVar;
        }
    }

    public void setShowMotionSpecResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.f399S = b.a(eVar.f408c0, i);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z2) {
        if (!z2) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z2);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        e eVar = this.f2048e;
        if (eVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(eVar.f380A0 ? null : charSequence, bufferType);
        e eVar2 = this.f2048e;
        if (eVar2 == null || TextUtils.equals(eVar2.f383C, charSequence)) {
            return;
        }
        eVar2.f383C = charSequence;
        eVar2.f414i0.f675e = true;
        eVar2.invalidateSelf();
        eVar2.u();
    }

    public void setTextAppearance(Q0.d dVar) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.f414i0.b(dVar, eVar.f408c0);
        }
        g();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f2) {
        e eVar = this.f2048e;
        if (eVar == null || eVar.f405Y == f2) {
            return;
        }
        eVar.f405Y = f2;
        eVar.invalidateSelf();
        eVar.u();
    }

    public void setTextEndPaddingResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            float dimension = eVar.f408c0.getResources().getDimension(i);
            if (eVar.f405Y != dimension) {
                eVar.f405Y = dimension;
                eVar.invalidateSelf();
                eVar.u();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f2) {
        super.setTextSize(i, f2);
        e eVar = this.f2048e;
        if (eVar != null) {
            float fApplyDimension = TypedValue.applyDimension(i, f2, getResources().getDisplayMetrics());
            j jVar = eVar.f414i0;
            Q0.d dVar = jVar.f677g;
            if (dVar != null) {
                dVar.f780k = fApplyDimension;
                jVar.f672a.setTextSize(fApplyDimension);
                eVar.a();
            }
        }
        g();
    }

    public void setTextStartPadding(float f2) {
        e eVar = this.f2048e;
        if (eVar == null || eVar.f404X == f2) {
            return;
        }
        eVar.f404X = f2;
        eVar.invalidateSelf();
        eVar.u();
    }

    public void setTextStartPaddingResource(int i) {
        e eVar = this.f2048e;
        if (eVar != null) {
            float dimension = eVar.f408c0.getResources().getDimension(i);
            if (eVar.f404X != dimension) {
                eVar.f404X = dimension;
                eVar.invalidateSelf();
                eVar.u();
            }
        }
    }

    public void setCloseIconVisible(boolean z2) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.M(z2);
        }
        d();
    }

    public void setCheckedIconVisible(boolean z2) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.z(z2);
        }
    }

    public void setChipIconVisible(boolean z2) {
        e eVar = this.f2048e;
        if (eVar != null) {
            eVar.E(z2);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        e eVar = this.f2048e;
        if (eVar != null) {
            Context context2 = eVar.f408c0;
            eVar.f414i0.b(new Q0.d(context2, i), context2);
        }
        g();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        e eVar = this.f2048e;
        if (eVar != null) {
            Context context = eVar.f408c0;
            eVar.f414i0.b(new Q0.d(context, i), context);
        }
        g();
    }
}
