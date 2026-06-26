package H0;

import M0.i;
import M0.j;
import T0.f;
import T0.g;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.google.android.material.chip.Chip;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends g implements Drawable.Callback, i {

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public static final int[] f377D0 = {R.attr.state_enabled};

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public static final ShapeDrawable f378E0 = new ShapeDrawable(new OvalShape());

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f379A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public boolean f380A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public ColorStateList f381B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public int f382B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public CharSequence f383C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public boolean f384C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f385D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Drawable f386E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public ColorStateList f387F;
    public float G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f388H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f389I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public Drawable f390J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public RippleDrawable f391K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public ColorStateList f392L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f393M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public SpannableStringBuilder f394N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f395O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f396P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Drawable f397Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public ColorStateList f398R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public x0.b f399S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public x0.b f400T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public float f401U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float f402V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f403W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public float f404X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public float f405Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public float f406Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f407a0;
    public float b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final Context f408c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final Paint f409d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final Paint.FontMetrics f410e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final RectF f411f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final PointF f412g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Path f413h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final j f414i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f415j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f416k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f417l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f418m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f419n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f420o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f421p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f422q0;
    public int r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public ColorFilter f423s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public PorterDuffColorFilter f424t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public ColorStateList f425u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ColorStateList f426v;
    public PorterDuff.Mode v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ColorStateList f427w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int[] f428w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f429x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public ColorStateList f430x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f431y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public WeakReference f432y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ColorStateList f433z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public TextUtils.TruncateAt f434z0;

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.camera.com.R.attr.chipStyle, com.camera.com.R.style.Widget_MaterialComponents_Chip_Action);
        this.f431y = -1.0f;
        this.f409d0 = new Paint(1);
        this.f410e0 = new Paint.FontMetrics();
        this.f411f0 = new RectF();
        this.f412g0 = new PointF();
        this.f413h0 = new Path();
        this.r0 = 255;
        this.v0 = PorterDuff.Mode.SRC_IN;
        this.f432y0 = new WeakReference(null);
        h(context);
        this.f408c0 = context;
        j jVar = new j(this);
        this.f414i0 = jVar;
        this.f383C = "";
        jVar.f672a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = f377D0;
        setState(iArr);
        if (!Arrays.equals(this.f428w0, iArr)) {
            this.f428w0 = iArr;
            if (S()) {
                v(getState(), iArr);
            }
        }
        this.f380A0 = true;
        f378E0.setTint(-1);
    }

    public static void T(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public static boolean s(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean t(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public final void A(float f2) {
        if (this.f431y != f2) {
            this.f431y = f2;
            T0.j jVarE = this.f865a.f851a.e();
            jVarE.f886e = new T0.a(f2);
            jVarE.f887f = new T0.a(f2);
            jVarE.f888g = new T0.a(f2);
            jVarE.h = new T0.a(f2);
            setShapeAppearanceModel(jVarE.a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final void B(Drawable drawable) {
        ?? r0;
        Object obj = this.f386E;
        if (obj != null) {
            boolean z2 = obj instanceof E.d;
            r0 = obj;
            if (z2) {
                r0 = 0;
            }
        } else {
            r0 = 0;
        }
        if (r0 != drawable) {
            float fP = p();
            this.f386E = drawable != null ? drawable.mutate() : null;
            float fP2 = p();
            T(r0);
            if (R()) {
                n(this.f386E);
            }
            invalidateSelf();
            if (fP != fP2) {
                u();
            }
        }
    }

    public final void C(float f2) {
        if (this.G != f2) {
            float fP = p();
            this.G = f2;
            float fP2 = p();
            invalidateSelf();
            if (fP != fP2) {
                u();
            }
        }
    }

    public final void D(ColorStateList colorStateList) {
        this.f388H = true;
        if (this.f387F != colorStateList) {
            this.f387F = colorStateList;
            if (R()) {
                E.a.h(this.f386E, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void E(boolean z2) {
        if (this.f385D != z2) {
            boolean zR = R();
            this.f385D = z2;
            boolean zR2 = R();
            if (zR != zR2) {
                if (zR2) {
                    n(this.f386E);
                } else {
                    T(this.f386E);
                }
                invalidateSelf();
                u();
            }
        }
    }

    public final void F(ColorStateList colorStateList) {
        if (this.f433z != colorStateList) {
            this.f433z = colorStateList;
            if (this.f384C0) {
                f fVar = this.f865a;
                if (fVar.d != colorStateList) {
                    fVar.d = colorStateList;
                    onStateChange(getState());
                }
            }
            onStateChange(getState());
        }
    }

    public final void G(float f2) {
        if (this.f379A != f2) {
            this.f379A = f2;
            this.f409d0.setStrokeWidth(f2);
            if (this.f384C0) {
                this.f865a.f857j = f2;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final void H(Drawable drawable) {
        ?? r0;
        Object obj = this.f390J;
        if (obj != null) {
            boolean z2 = obj instanceof E.d;
            r0 = obj;
            if (z2) {
                r0 = 0;
            }
        } else {
            r0 = 0;
        }
        if (r0 != drawable) {
            float fQ = q();
            this.f390J = drawable != null ? drawable.mutate() : null;
            this.f391K = new RippleDrawable(R0.a.b(this.f381B), this.f390J, f378E0);
            float fQ2 = q();
            T(r0);
            if (S()) {
                n(this.f390J);
            }
            invalidateSelf();
            if (fQ != fQ2) {
                u();
            }
        }
    }

    public final void I(float f2) {
        if (this.f407a0 != f2) {
            this.f407a0 = f2;
            invalidateSelf();
            if (S()) {
                u();
            }
        }
    }

    public final void J(float f2) {
        if (this.f393M != f2) {
            this.f393M = f2;
            invalidateSelf();
            if (S()) {
                u();
            }
        }
    }

    public final void K(float f2) {
        if (this.f406Z != f2) {
            this.f406Z = f2;
            invalidateSelf();
            if (S()) {
                u();
            }
        }
    }

    public final void L(ColorStateList colorStateList) {
        if (this.f392L != colorStateList) {
            this.f392L = colorStateList;
            if (S()) {
                E.a.h(this.f390J, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void M(boolean z2) {
        if (this.f389I != z2) {
            boolean zS = S();
            this.f389I = z2;
            boolean zS2 = S();
            if (zS != zS2) {
                if (zS2) {
                    n(this.f390J);
                } else {
                    T(this.f390J);
                }
                invalidateSelf();
                u();
            }
        }
    }

    public final void N(float f2) {
        if (this.f403W != f2) {
            float fP = p();
            this.f403W = f2;
            float fP2 = p();
            invalidateSelf();
            if (fP != fP2) {
                u();
            }
        }
    }

    public final void O(float f2) {
        if (this.f402V != f2) {
            float fP = p();
            this.f402V = f2;
            float fP2 = p();
            invalidateSelf();
            if (fP != fP2) {
                u();
            }
        }
    }

    public final void P(ColorStateList colorStateList) {
        if (this.f381B != colorStateList) {
            this.f381B = colorStateList;
            this.f430x0 = null;
            onStateChange(getState());
        }
    }

    public final boolean Q() {
        return this.f396P && this.f397Q != null && this.f421p0;
    }

    public final boolean R() {
        return this.f385D && this.f386E != null;
    }

    public final boolean S() {
        return this.f389I && this.f390J != null;
    }

    @Override // M0.i
    public final void a() {
        u();
        invalidateSelf();
    }

    @Override // T0.g, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        Canvas canvas2;
        int iSaveLayerAlpha;
        float f2;
        int i2;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i = this.r0) == 0) {
            return;
        }
        if (i < 255) {
            canvas2 = canvas;
            iSaveLayerAlpha = canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i);
        } else {
            canvas2 = canvas;
            iSaveLayerAlpha = 0;
        }
        boolean z2 = this.f384C0;
        Paint paint = this.f409d0;
        RectF rectF = this.f411f0;
        if (!z2) {
            paint.setColor(this.f415j0);
            paint.setStyle(Paint.Style.FILL);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, r(), r(), paint);
        }
        if (!this.f384C0) {
            paint.setColor(this.f416k0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.f423s0;
            if (colorFilter == null) {
                colorFilter = this.f424t0;
            }
            paint.setColorFilter(colorFilter);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, r(), r(), paint);
        }
        if (this.f384C0) {
            super.draw(canvas);
        }
        if (this.f379A > 0.0f && !this.f384C0) {
            paint.setColor(this.f418m0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.f384C0) {
                ColorFilter colorFilter2 = this.f423s0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.f424t0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f3 = bounds.left;
            float f4 = this.f379A / 2.0f;
            rectF.set(f3 + f4, bounds.top + f4, bounds.right - f4, bounds.bottom - f4);
            float f5 = this.f431y - (this.f379A / 2.0f);
            canvas2.drawRoundRect(rectF, f5, f5, paint);
        }
        paint.setColor(this.f419n0);
        paint.setStyle(Paint.Style.FILL);
        rectF.set(bounds);
        if (this.f384C0) {
            RectF rectF2 = new RectF(bounds);
            Path path = this.f413h0;
            f fVar = this.f865a;
            this.f878q.a(fVar.f851a, fVar.i, rectF2, this.f877p, path);
            d(canvas2, paint, path, this.f865a.f851a, f());
        } else {
            canvas2.drawRoundRect(rectF, r(), r(), paint);
        }
        if (R()) {
            o(bounds, rectF);
            float f6 = rectF.left;
            float f7 = rectF.top;
            canvas2.translate(f6, f7);
            this.f386E.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f386E.draw(canvas2);
            canvas2.translate(-f6, -f7);
        }
        if (Q()) {
            o(bounds, rectF);
            float f8 = rectF.left;
            float f9 = rectF.top;
            canvas2.translate(f8, f9);
            this.f397Q.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f397Q.draw(canvas2);
            canvas2.translate(-f8, -f9);
        }
        if (this.f380A0 && this.f383C != null) {
            PointF pointF = this.f412g0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.f383C;
            j jVar = this.f414i0;
            if (charSequence != null) {
                float fP = p() + this.f401U + this.f404X;
                if (E.b.a(this) == 0) {
                    pointF.x = bounds.left + fP;
                } else {
                    pointF.x = bounds.right - fP;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = jVar.f672a;
                Paint.FontMetrics fontMetrics = this.f410e0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF.setEmpty();
            if (this.f383C != null) {
                float fP2 = p() + this.f401U + this.f404X;
                float fQ = q() + this.b0 + this.f405Y;
                if (E.b.a(this) == 0) {
                    rectF.left = bounds.left + fP2;
                    rectF.right = bounds.right - fQ;
                } else {
                    rectF.left = bounds.left + fQ;
                    rectF.right = bounds.right - fP2;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
            Q0.d dVar = jVar.f677g;
            TextPaint textPaint2 = jVar.f672a;
            if (dVar != null) {
                textPaint2.drawableState = getState();
                jVar.f677g.e(this.f408c0, textPaint2, jVar.f673b);
            }
            textPaint2.setTextAlign(align);
            String string = this.f383C.toString();
            if (jVar.f675e) {
                jVar.a(string);
                f2 = jVar.f674c;
            } else {
                f2 = jVar.f674c;
            }
            boolean z3 = Math.round(f2) > Math.round(rectF.width());
            if (z3) {
                int iSave = canvas2.save();
                canvas2.clipRect(rectF);
                i2 = iSave;
            } else {
                i2 = 0;
            }
            CharSequence charSequenceEllipsize = this.f383C;
            if (z3 && this.f434z0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF.width(), this.f434z0);
            }
            canvas.drawText(charSequenceEllipsize, 0, charSequenceEllipsize.length(), pointF.x, pointF.y, textPaint2);
            canvas2 = canvas;
            if (z3) {
                canvas2.restoreToCount(i2);
            }
        }
        if (S()) {
            rectF.setEmpty();
            if (S()) {
                float f10 = this.b0 + this.f407a0;
                if (E.b.a(this) == 0) {
                    float f11 = bounds.right - f10;
                    rectF.right = f11;
                    rectF.left = f11 - this.f393M;
                } else {
                    float f12 = bounds.left + f10;
                    rectF.left = f12;
                    rectF.right = f12 + this.f393M;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f13 = this.f393M;
                float f14 = fExactCenterY - (f13 / 2.0f);
                rectF.top = f14;
                rectF.bottom = f14 + f13;
            }
            float f15 = rectF.left;
            float f16 = rectF.top;
            canvas2.translate(f15, f16);
            this.f390J.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f391K.setBounds(this.f390J.getBounds());
            this.f391K.jumpToCurrentState();
            this.f391K.draw(canvas2);
            canvas2.translate(-f15, -f16);
        }
        if (this.r0 < 255) {
            canvas2.restoreToCount(iSaveLayerAlpha);
        }
    }

    @Override // T0.g, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.r0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f423s0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.f429x;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float f2;
        float fP = p() + this.f401U + this.f404X;
        String string = this.f383C.toString();
        j jVar = this.f414i0;
        if (jVar.f675e) {
            jVar.a(string);
            f2 = jVar.f674c;
        } else {
            f2 = jVar.f674c;
        }
        return Math.min(Math.round(q() + f2 + fP + this.f405Y + this.b0), this.f382B0);
    }

    @Override // T0.g, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // T0.g, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Outline outline2;
        if (this.f384C0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.f429x, this.f431y);
        } else {
            outline.setRoundRect(bounds, this.f431y);
            outline2 = outline;
        }
        outline2.setAlpha(this.r0 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // T0.g, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (s(this.f426v) || s(this.f427w) || s(this.f433z)) {
            return true;
        }
        Q0.d dVar = this.f414i0.f677g;
        if (dVar == null || (colorStateList = dVar.f779j) == null || !colorStateList.isStateful()) {
            return (this.f396P && this.f397Q != null && this.f395O) || t(this.f386E) || t(this.f397Q) || s(this.f425u0);
        }
        return true;
    }

    public final void n(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        E.b.b(drawable, E.b.a(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f390J) {
            if (drawable.isStateful()) {
                drawable.setState(this.f428w0);
            }
            E.a.h(drawable, this.f392L);
            return;
        }
        Drawable drawable2 = this.f386E;
        if (drawable == drawable2 && this.f388H) {
            E.a.h(drawable2, this.f387F);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    public final void o(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (R() || Q()) {
            float f2 = this.f401U + this.f402V;
            Drawable drawable = this.f421p0 ? this.f397Q : this.f386E;
            float intrinsicWidth = this.G;
            if (intrinsicWidth <= 0.0f && drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (E.b.a(this) == 0) {
                float f3 = rect.left + f2;
                rectF.left = f3;
                rectF.right = f3 + intrinsicWidth;
            } else {
                float f4 = rect.right - f2;
                rectF.right = f4;
                rectF.left = f4 - intrinsicWidth;
            }
            Drawable drawable2 = this.f421p0 ? this.f397Q : this.f386E;
            float fCeil = this.G;
            if (fCeil <= 0.0f && drawable2 != null) {
                fCeil = (float) Math.ceil(TypedValue.applyDimension(1, 24, this.f408c0.getResources().getDisplayMetrics()));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable2.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fCeil;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (R()) {
            zOnLayoutDirectionChanged |= E.b.b(this.f386E, i);
        }
        if (Q()) {
            zOnLayoutDirectionChanged |= E.b.b(this.f397Q, i);
        }
        if (S()) {
            zOnLayoutDirectionChanged |= E.b.b(this.f390J, i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        if (R()) {
            zOnLevelChange |= this.f386E.setLevel(i);
        }
        if (Q()) {
            zOnLevelChange |= this.f397Q.setLevel(i);
        }
        if (S()) {
            zOnLevelChange |= this.f390J.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // T0.g, android.graphics.drawable.Drawable, M0.i
    public final boolean onStateChange(int[] iArr) {
        if (this.f384C0) {
            super.onStateChange(iArr);
        }
        return v(iArr, this.f428w0);
    }

    public final float p() {
        if (!R() && !Q()) {
            return 0.0f;
        }
        float f2 = this.f402V;
        Drawable drawable = this.f421p0 ? this.f397Q : this.f386E;
        float intrinsicWidth = this.G;
        if (intrinsicWidth <= 0.0f && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f2 + this.f403W;
    }

    public final float q() {
        if (S()) {
            return this.f406Z + this.f393M + this.f407a0;
        }
        return 0.0f;
    }

    public final float r() {
        return this.f384C0 ? this.f865a.f851a.f895e.a(f()) : this.f431y;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j2);
        }
    }

    @Override // T0.g, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.r0 != i) {
            this.r0 = i;
            invalidateSelf();
        }
    }

    @Override // T0.g, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f423s0 != colorFilter) {
            this.f423s0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // T0.g, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.f425u0 != colorStateList) {
            this.f425u0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // T0.g, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.v0 != mode) {
            this.v0 = mode;
            ColorStateList colorStateList = this.f425u0;
            this.f424t0 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z2, boolean z3) {
        boolean visible = super.setVisible(z2, z3);
        if (R()) {
            visible |= this.f386E.setVisible(z2, z3);
        }
        if (Q()) {
            visible |= this.f397Q.setVisible(z2, z3);
        }
        if (S()) {
            visible |= this.f390J.setVisible(z2, z3);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public final void u() {
        d dVar = (d) this.f432y0.get();
        if (dVar != null) {
            Chip chip = (Chip) dVar;
            chip.b(chip.f2057p);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean v(int[] r12, int[] r13) {
        /*
            Method dump skipped, instruction units count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.e.v(int[], int[]):boolean");
    }

    public final void w(boolean z2) {
        if (this.f395O != z2) {
            this.f395O = z2;
            float fP = p();
            if (!z2 && this.f421p0) {
                this.f421p0 = false;
            }
            float fP2 = p();
            invalidateSelf();
            if (fP != fP2) {
                u();
            }
        }
    }

    public final void x(Drawable drawable) {
        if (this.f397Q != drawable) {
            float fP = p();
            this.f397Q = drawable;
            float fP2 = p();
            T(this.f397Q);
            n(this.f397Q);
            invalidateSelf();
            if (fP != fP2) {
                u();
            }
        }
    }

    public final void y(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.f398R != colorStateList) {
            this.f398R = colorStateList;
            if (this.f396P && (drawable = this.f397Q) != null && this.f395O) {
                E.a.h(drawable, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void z(boolean z2) {
        if (this.f396P != z2) {
            boolean zQ = Q();
            this.f396P = z2;
            boolean zQ2 = Q();
            if (zQ != zQ2) {
                if (zQ2) {
                    n(this.f397Q);
                } else {
                    T(this.f397Q);
                }
                invalidateSelf();
                u();
            }
        }
    }
}
