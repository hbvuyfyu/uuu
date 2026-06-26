package i0;

import L.C0182l;
import L.G;
import L.M;
import L.S;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import f.AbstractC0283a;
import f0.v;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import l.AbstractC0408k0;
import l.C0373R0;
import l.C0429v;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2852c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f2854f;

    public l(v vVar) {
        q1.d.e(vVar, "destination");
        this.f2851b = vVar;
        this.f2853e = new ArrayList();
        this.f2854f = new LinkedHashMap();
    }

    public void a() {
        View view = (View) this.f2851b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((C0373R0) this.d) != null) {
                if (((C0373R0) this.f2854f) == null) {
                    this.f2854f = new C0373R0();
                }
                C0373R0 c0373r0 = (C0373R0) this.f2854f;
                c0373r0.f3202a = null;
                c0373r0.d = false;
                c0373r0.f3203b = null;
                c0373r0.f3204c = false;
                WeakHashMap weakHashMap = S.f493a;
                ColorStateList colorStateListG = G.g(view);
                if (colorStateListG != null) {
                    c0373r0.d = true;
                    c0373r0.f3202a = colorStateListG;
                }
                PorterDuff.Mode modeH = G.h(view);
                if (modeH != null) {
                    c0373r0.f3204c = true;
                    c0373r0.f3203b = modeH;
                }
                if (c0373r0.d || c0373r0.f3204c) {
                    C0429v.e(background, c0373r0, view.getDrawableState());
                    return;
                }
            }
            C0373R0 c0373r02 = (C0373R0) this.f2853e;
            if (c0373r02 != null) {
                C0429v.e(background, c0373r02, view.getDrawableState());
                return;
            }
            C0373R0 c0373r03 = (C0373R0) this.d;
            if (c0373r03 != null) {
                C0429v.e(background, c0373r03, view.getDrawableState());
            }
        }
    }

    public ColorStateList b() {
        C0373R0 c0373r0 = (C0373R0) this.f2853e;
        if (c0373r0 != null) {
            return c0373r0.f3202a;
        }
        return null;
    }

    public PorterDuff.Mode c() {
        C0373R0 c0373r0 = (C0373R0) this.f2853e;
        if (c0373r0 != null) {
            return c0373r0.f3203b;
        }
        return null;
    }

    public void d(AttributeSet attributeSet, int i) {
        ColorStateList colorStateListF;
        View view = (View) this.f2851b;
        Context context = view.getContext();
        int[] iArr = AbstractC0283a.f2446y;
        C0182l c0182lS = C0182l.s(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) c0182lS.f544c;
        View view2 = (View) this.f2851b;
        Context context2 = view2.getContext();
        WeakHashMap weakHashMap = S.f493a;
        M.d(view2, context2, iArr, attributeSet, (TypedArray) c0182lS.f544c, i, 0);
        try {
            if (typedArray.hasValue(0)) {
                this.f2850a = typedArray.getResourceId(0, -1);
                C0429v c0429v = (C0429v) this.f2852c;
                Context context3 = view.getContext();
                int i2 = this.f2850a;
                synchronized (c0429v) {
                    colorStateListF = c0429v.f3351a.f(context3, i2);
                }
                if (colorStateListF != null) {
                    g(colorStateListF);
                }
            }
            if (typedArray.hasValue(1)) {
                G.q(view, c0182lS.g(1));
            }
            if (typedArray.hasValue(2)) {
                G.r(view, AbstractC0408k0.b(typedArray.getInt(2, -1), null));
            }
            c0182lS.u();
        } catch (Throwable th) {
            c0182lS.u();
            throw th;
        }
    }

    public void e() {
        this.f2850a = -1;
        g(null);
        a();
    }

    public void f(int i) {
        ColorStateList colorStateListF;
        this.f2850a = i;
        C0429v c0429v = (C0429v) this.f2852c;
        if (c0429v != null) {
            Context context = ((View) this.f2851b).getContext();
            synchronized (c0429v) {
                colorStateListF = c0429v.f3351a.f(context, i);
            }
        } else {
            colorStateListF = null;
        }
        g(colorStateListF);
        a();
    }

    public void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((C0373R0) this.d) == null) {
                this.d = new C0373R0();
            }
            C0373R0 c0373r0 = (C0373R0) this.d;
            c0373r0.f3202a = colorStateList;
            c0373r0.d = true;
        } else {
            this.d = null;
        }
        a();
    }

    public void h(ColorStateList colorStateList) {
        if (((C0373R0) this.f2853e) == null) {
            this.f2853e = new C0373R0();
        }
        C0373R0 c0373r0 = (C0373R0) this.f2853e;
        c0373r0.f3202a = colorStateList;
        c0373r0.d = true;
        a();
    }

    public void i(PorterDuff.Mode mode) {
        if (((C0373R0) this.f2853e) == null) {
            this.f2853e = new C0373R0();
        }
        C0373R0 c0373r0 = (C0373R0) this.f2853e;
        c0373r0.f3203b = mode;
        c0373r0.f3204c = true;
        a();
    }

    public l(View view) {
        this.f2850a = -1;
        this.f2851b = view;
        this.f2852c = C0429v.a();
    }
}
