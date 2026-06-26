package M0;

import L.S;
import a0.C0242a;
import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.support.design.R;
import android.support.v4.view.GravityCompat;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.animation.LinearInterpolator;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;
import x0.AbstractC0541a;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public CharSequence f603A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public CharSequence f604B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f605C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Bitmap f607E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public float f608F;
    public float G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public float f609H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public float f610I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public float f611J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f612K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int[] f613L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f614M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final TextPaint f615N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final TextPaint f616O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public LinearInterpolator f617P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public LinearInterpolator f618Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public float f619R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public float f620S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f621T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public ColorStateList f622U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float f623V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f624W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public float f625X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public StaticLayout f626Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public float f627Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f628a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f629a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f630b;
    public float b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f631c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public CharSequence f632c0;
    public final Rect d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f634e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f639j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f640k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f641l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f642m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f643n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f644o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f645p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f646q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Typeface f647r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Typeface f648s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Typeface f649t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Typeface f650u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Typeface f651v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Typeface f652w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Typeface f653x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Q0.a f654y;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f636f = 16;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f638g = 16;
    public float h = 15.0f;
    public float i = 15.0f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextUtils.TruncateAt f655z = TextUtils.TruncateAt.END;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final boolean f606D = true;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f633d0 = 1;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final float f635e0 = 1.0f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final int f637f0 = 1;

    public b(TextInputLayout textInputLayout) {
        this.f628a = textInputLayout;
        TextPaint textPaint = new TextPaint(129);
        this.f615N = textPaint;
        this.f616O = new TextPaint(textPaint);
        this.d = new Rect();
        this.f631c = new Rect();
        this.f634e = new RectF();
        g(textInputLayout.getContext().getResources().getConfiguration());
    }

    public static int a(int i, int i2, float f2) {
        float f3 = 1.0f - f2;
        return Color.argb(Math.round((Color.alpha(i2) * f2) + (Color.alpha(i) * f3)), Math.round((Color.red(i2) * f2) + (Color.red(i) * f3)), Math.round((Color.green(i2) * f2) + (Color.green(i) * f3)), Math.round((Color.blue(i2) * f2) + (Color.blue(i) * f3)));
    }

    public static float f(float f2, float f3, float f4, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f4 = timeInterpolator.getInterpolation(f4);
        }
        return AbstractC0541a.a(f2, f3, f4);
    }

    public final boolean b(CharSequence charSequence) {
        WeakHashMap weakHashMap = S.f493a;
        boolean z2 = this.f628a.getLayoutDirection() == 1;
        if (this.f606D) {
            return (z2 ? J.g.d : J.g.f477c).c(charSequence, charSequence.length());
        }
        return z2;
    }

    public final void c(float f2, boolean z2) {
        float f3;
        float f4;
        Typeface typeface;
        boolean z3;
        Layout.Alignment alignment;
        if (this.f603A == null) {
            return;
        }
        float fWidth = this.d.width();
        float fWidth2 = this.f631c.width();
        if (Math.abs(f2 - 1.0f) < 1.0E-5f) {
            f3 = this.i;
            f4 = this.f623V;
            this.f608F = 1.0f;
            typeface = this.f647r;
        } else {
            float f5 = this.h;
            float f6 = this.f624W;
            Typeface typeface2 = this.f650u;
            if (Math.abs(f2 - 0.0f) < 1.0E-5f) {
                this.f608F = 1.0f;
            } else {
                this.f608F = f(this.h, this.i, f2, this.f618Q) / this.h;
            }
            float f7 = this.i / this.h;
            fWidth = (z2 || fWidth2 * f7 <= fWidth) ? fWidth2 : Math.min(fWidth / f7, fWidth2);
            f3 = f5;
            f4 = f6;
            typeface = typeface2;
        }
        TextPaint textPaint = this.f615N;
        if (fWidth > 0.0f) {
            boolean z4 = this.G != f3;
            boolean z5 = this.f625X != f4;
            boolean z6 = this.f653x != typeface;
            StaticLayout staticLayout = this.f626Y;
            boolean z7 = z4 || z5 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z6 || this.f614M;
            this.G = f3;
            this.f625X = f4;
            this.f653x = typeface;
            this.f614M = false;
            textPaint.setLinearText(this.f608F != 1.0f);
            z3 = z7;
        } else {
            z3 = false;
        }
        if (this.f604B == null || z3) {
            textPaint.setTextSize(this.G);
            textPaint.setTypeface(this.f653x);
            textPaint.setLetterSpacing(this.f625X);
            boolean zB = b(this.f603A);
            this.f605C = zB;
            int i = this.f633d0;
            if (i <= 1 || zB) {
                i = 1;
            }
            if (i == 1) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                int absoluteGravity = Gravity.getAbsoluteGravity(this.f636f, zB ? 1 : 0) & 7;
                alignment = absoluteGravity != 1 ? absoluteGravity != 5 ? this.f605C ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : this.f605C ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
            }
            h hVar = new h(this.f603A, textPaint, (int) fWidth);
            hVar.f671k = this.f655z;
            hVar.f670j = zB;
            hVar.f667e = alignment;
            hVar.i = false;
            hVar.f668f = i;
            hVar.f669g = this.f635e0;
            hVar.h = this.f637f0;
            StaticLayout staticLayoutA = hVar.a();
            staticLayoutA.getClass();
            this.f626Y = staticLayoutA;
            this.f604B = staticLayoutA.getText();
        }
    }

    public final float d() {
        TextPaint textPaint = this.f616O;
        textPaint.setTextSize(this.i);
        textPaint.setTypeface(this.f647r);
        textPaint.setLetterSpacing(this.f623V);
        return -textPaint.ascent();
    }

    public final int e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f613L;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public final void g(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f649t;
            if (typeface != null) {
                this.f648s = Z0.i.N(configuration, typeface);
            }
            Typeface typeface2 = this.f652w;
            if (typeface2 != null) {
                this.f651v = Z0.i.N(configuration, typeface2);
            }
            Typeface typeface3 = this.f648s;
            if (typeface3 == null) {
                typeface3 = this.f649t;
            }
            this.f647r = typeface3;
            Typeface typeface4 = this.f651v;
            if (typeface4 == null) {
                typeface4 = this.f652w;
            }
            this.f650u = typeface4;
            h(true);
        }
    }

    public final void h(boolean z2) {
        float fMeasureText;
        StaticLayout staticLayout;
        TextInputLayout textInputLayout = this.f628a;
        if ((textInputLayout.getHeight() <= 0 || textInputLayout.getWidth() <= 0) && !z2) {
            return;
        }
        c(1.0f, z2);
        CharSequence charSequence = this.f604B;
        TextPaint textPaint = this.f615N;
        if (charSequence != null && (staticLayout = this.f626Y) != null) {
            this.f632c0 = TextUtils.ellipsize(charSequence, textPaint, staticLayout.getWidth(), this.f655z);
        }
        CharSequence charSequence2 = this.f632c0;
        if (charSequence2 != null) {
            this.f627Z = textPaint.measureText(charSequence2, 0, charSequence2.length());
        } else {
            this.f627Z = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f638g, this.f605C ? 1 : 0);
        int i = absoluteGravity & R.styleable.AppCompatTheme_windowActionBarOverlay;
        Rect rect = this.d;
        if (i == 48) {
            this.f642m = rect.top;
        } else if (i != 80) {
            this.f642m = rect.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
        } else {
            this.f642m = textPaint.ascent() + rect.bottom;
        }
        int i2 = absoluteGravity & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
        if (i2 == 1) {
            this.f644o = rect.centerX() - (this.f627Z / 2.0f);
        } else if (i2 != 5) {
            this.f644o = rect.left;
        } else {
            this.f644o = rect.right - this.f627Z;
        }
        c(0.0f, z2);
        float height = this.f626Y != null ? r1.getHeight() : 0.0f;
        StaticLayout staticLayout2 = this.f626Y;
        if (staticLayout2 == null || this.f633d0 <= 1) {
            CharSequence charSequence3 = this.f604B;
            fMeasureText = charSequence3 != null ? textPaint.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        } else {
            fMeasureText = staticLayout2.getWidth();
        }
        StaticLayout staticLayout3 = this.f626Y;
        if (staticLayout3 != null) {
            staticLayout3.getLineCount();
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f636f, this.f605C ? 1 : 0);
        int i3 = absoluteGravity2 & R.styleable.AppCompatTheme_windowActionBarOverlay;
        Rect rect2 = this.f631c;
        if (i3 == 48) {
            this.f641l = rect2.top;
        } else if (i3 != 80) {
            this.f641l = rect2.centerY() - (height / 2.0f);
        } else {
            this.f641l = textPaint.descent() + (rect2.bottom - height);
        }
        int i4 = absoluteGravity2 & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
        if (i4 == 1) {
            this.f643n = rect2.centerX() - (fMeasureText / 2.0f);
        } else if (i4 != 5) {
            this.f643n = rect2.left;
        } else {
            this.f643n = rect2.right - fMeasureText;
        }
        Bitmap bitmap = this.f607E;
        if (bitmap != null) {
            bitmap.recycle();
            this.f607E = null;
        }
        l(this.f630b);
        float f2 = this.f630b;
        float f3 = f(rect2.left, rect.left, f2, this.f617P);
        RectF rectF = this.f634e;
        rectF.left = f3;
        rectF.top = f(this.f641l, this.f642m, f2, this.f617P);
        rectF.right = f(rect2.right, rect.right, f2, this.f617P);
        rectF.bottom = f(rect2.bottom, rect.bottom, f2, this.f617P);
        this.f645p = f(this.f643n, this.f644o, f2, this.f617P);
        this.f646q = f(this.f641l, this.f642m, f2, this.f617P);
        l(f2);
        C0242a c0242a = AbstractC0541a.f4380b;
        this.f629a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f2, c0242a);
        WeakHashMap weakHashMap = S.f493a;
        textInputLayout.postInvalidateOnAnimation();
        this.b0 = f(1.0f, 0.0f, f2, c0242a);
        textInputLayout.postInvalidateOnAnimation();
        ColorStateList colorStateList = this.f640k;
        ColorStateList colorStateList2 = this.f639j;
        if (colorStateList != colorStateList2) {
            textPaint.setColor(a(e(colorStateList2), e(this.f640k), f2));
        } else {
            textPaint.setColor(e(colorStateList));
        }
        float f4 = this.f623V;
        float f5 = this.f624W;
        if (f4 != f5) {
            textPaint.setLetterSpacing(f(f5, f4, f2, c0242a));
        } else {
            textPaint.setLetterSpacing(f4);
        }
        this.f609H = AbstractC0541a.a(0.0f, this.f619R, f2);
        this.f610I = AbstractC0541a.a(0.0f, this.f620S, f2);
        this.f611J = AbstractC0541a.a(0.0f, this.f621T, f2);
        int iA = a(0, e(this.f622U), f2);
        this.f612K = iA;
        textPaint.setShadowLayer(this.f609H, this.f610I, this.f611J, iA);
        textInputLayout.postInvalidateOnAnimation();
    }

    public final void i(ColorStateList colorStateList) {
        if (this.f640k == colorStateList && this.f639j == colorStateList) {
            return;
        }
        this.f640k = colorStateList;
        this.f639j = colorStateList;
        h(false);
    }

    public final boolean j(Typeface typeface) {
        Q0.a aVar = this.f654y;
        if (aVar != null) {
            aVar.h = true;
        }
        if (this.f649t == typeface) {
            return false;
        }
        this.f649t = typeface;
        Typeface typefaceN = Z0.i.N(this.f628a.getContext().getResources().getConfiguration(), typeface);
        this.f648s = typefaceN;
        if (typefaceN == null) {
            typefaceN = this.f649t;
        }
        this.f647r = typefaceN;
        return true;
    }

    public final void k(float f2) {
        if (f2 < 0.0f) {
            f2 = 0.0f;
        } else if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (f2 != this.f630b) {
            this.f630b = f2;
            float f3 = this.f631c.left;
            Rect rect = this.d;
            float f4 = f(f3, rect.left, f2, this.f617P);
            RectF rectF = this.f634e;
            rectF.left = f4;
            rectF.top = f(this.f641l, this.f642m, f2, this.f617P);
            rectF.right = f(r1.right, rect.right, f2, this.f617P);
            rectF.bottom = f(r1.bottom, rect.bottom, f2, this.f617P);
            this.f645p = f(this.f643n, this.f644o, f2, this.f617P);
            this.f646q = f(this.f641l, this.f642m, f2, this.f617P);
            l(f2);
            C0242a c0242a = AbstractC0541a.f4380b;
            this.f629a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f2, c0242a);
            WeakHashMap weakHashMap = S.f493a;
            TextInputLayout textInputLayout = this.f628a;
            textInputLayout.postInvalidateOnAnimation();
            this.b0 = f(1.0f, 0.0f, f2, c0242a);
            textInputLayout.postInvalidateOnAnimation();
            ColorStateList colorStateList = this.f640k;
            ColorStateList colorStateList2 = this.f639j;
            TextPaint textPaint = this.f615N;
            if (colorStateList != colorStateList2) {
                textPaint.setColor(a(e(colorStateList2), e(this.f640k), f2));
            } else {
                textPaint.setColor(e(colorStateList));
            }
            float f5 = this.f623V;
            float f6 = this.f624W;
            if (f5 != f6) {
                textPaint.setLetterSpacing(f(f6, f5, f2, c0242a));
            } else {
                textPaint.setLetterSpacing(f5);
            }
            this.f609H = AbstractC0541a.a(0.0f, this.f619R, f2);
            this.f610I = AbstractC0541a.a(0.0f, this.f620S, f2);
            this.f611J = AbstractC0541a.a(0.0f, this.f621T, f2);
            int iA = a(0, e(this.f622U), f2);
            this.f612K = iA;
            textPaint.setShadowLayer(this.f609H, this.f610I, this.f611J, iA);
            textInputLayout.postInvalidateOnAnimation();
        }
    }

    public final void l(float f2) {
        c(f2, false);
        WeakHashMap weakHashMap = S.f493a;
        this.f628a.postInvalidateOnAnimation();
    }

    public final void m(Typeface typeface) {
        boolean z2;
        boolean zJ = j(typeface);
        if (this.f652w != typeface) {
            this.f652w = typeface;
            Typeface typefaceN = Z0.i.N(this.f628a.getContext().getResources().getConfiguration(), typeface);
            this.f651v = typefaceN;
            if (typefaceN == null) {
                typefaceN = this.f652w;
            }
            this.f650u = typefaceN;
            z2 = true;
        } else {
            z2 = false;
        }
        if (zJ || z2) {
            h(false);
        }
    }
}
