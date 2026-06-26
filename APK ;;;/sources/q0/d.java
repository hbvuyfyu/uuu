package Q0;

import C.r;
import Z0.i;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.support.v4.view.ViewCompat;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import w0.AbstractC0539a;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f775c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f778g;
    public final boolean h;
    public final float i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ColorStateList f779j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f780k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f781l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f782m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Typeface f783n;

    public d(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, AbstractC0539a.f4336C);
        this.f780k = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f779j = i.x(context, typedArrayObtainStyledAttributes, 3);
        i.x(context, typedArrayObtainStyledAttributes, 4);
        i.x(context, typedArrayObtainStyledAttributes, 5);
        this.f775c = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.d = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i2 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.f781l = typedArrayObtainStyledAttributes.getResourceId(i2, 0);
        this.f774b = typedArrayObtainStyledAttributes.getString(i2);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f773a = i.x(context, typedArrayObtainStyledAttributes, 6);
        this.f776e = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.f777f = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.f778g = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i, AbstractC0539a.f4355s);
        this.h = typedArrayObtainStyledAttributes2.hasValue(0);
        this.i = typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void a() {
        String str;
        Typeface typeface = this.f783n;
        int i = this.f775c;
        if (typeface == null && (str = this.f774b) != null) {
            this.f783n = Typeface.create(str, i);
        }
        if (this.f783n == null) {
            int i2 = this.d;
            if (i2 == 1) {
                this.f783n = Typeface.SANS_SERIF;
            } else if (i2 == 2) {
                this.f783n = Typeface.SERIF;
            } else if (i2 != 3) {
                this.f783n = Typeface.DEFAULT;
            } else {
                this.f783n = Typeface.MONOSPACE;
            }
            this.f783n = Typeface.create(this.f783n, i);
        }
    }

    public final Typeface b(Context context) {
        if (this.f782m) {
            return this.f783n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceA = r.a(context, this.f781l);
                this.f783n = typefaceA;
                if (typefaceA != null) {
                    this.f783n = Typeface.create(typefaceA, this.f775c);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e2) {
                Log.d("TextAppearance", "Error loading font " + this.f774b, e2);
            }
        }
        a();
        this.f782m = true;
        return this.f783n;
    }

    public final void c(Context context, i iVar) {
        if (d(context)) {
            b(context);
        } else {
            a();
        }
        int i = this.f781l;
        if (i == 0) {
            this.f782m = true;
        }
        if (this.f782m) {
            iVar.S(this.f783n, true);
            return;
        }
        try {
            b bVar = new b(this, iVar);
            ThreadLocal threadLocal = r.f254a;
            if (context.isRestricted()) {
                bVar.a(-4);
            } else {
                r.b(context, i, new TypedValue(), 0, bVar, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f782m = true;
            iVar.R(1);
        } catch (Exception e2) {
            Log.d("TextAppearance", "Error loading font " + this.f774b, e2);
            this.f782m = true;
            iVar.R(-3);
        }
    }

    public final boolean d(Context context) {
        Typeface typefaceB = null;
        int i = this.f781l;
        if (i != 0) {
            ThreadLocal threadLocal = r.f254a;
            if (!context.isRestricted()) {
                typefaceB = r.b(context, i, new TypedValue(), 0, null, false, true);
            }
        }
        return typefaceB != null;
    }

    public final void e(Context context, TextPaint textPaint, i iVar) {
        f(context, textPaint, iVar);
        ColorStateList colorStateList = this.f779j;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : ViewCompat.MEASURED_STATE_MASK);
        ColorStateList colorStateList2 = this.f773a;
        textPaint.setShadowLayer(this.f778g, this.f776e, this.f777f, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public final void f(Context context, TextPaint textPaint, i iVar) {
        if (d(context)) {
            g(context, textPaint, b(context));
            return;
        }
        a();
        g(context, textPaint, this.f783n);
        c(context, new c(this, context, textPaint, iVar));
    }

    public final void g(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceN = i.N(context.getResources().getConfiguration(), typeface);
        if (typefaceN != null) {
            typeface = typefaceN;
        }
        textPaint.setTypeface(typeface);
        int i = (~typeface.getStyle()) & this.f775c;
        textPaint.setFakeBoldText((i & 1) != 0);
        textPaint.setTextSkewX((i & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f780k);
        if (this.h) {
            textPaint.setLetterSpacing(this.i);
        }
    }
}
