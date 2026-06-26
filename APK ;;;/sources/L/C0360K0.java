package l;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.camera.com.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import p.AbstractC0474a;
import t0.C0509p;

/* JADX INFO: renamed from: l.K0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0360K0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static C0360K0 f3171g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakHashMap f3172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakHashMap f3173b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f3174c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0427u f3175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final PorterDuff.Mode f3170f = PorterDuff.Mode.SRC_IN;
    public static final C0358J0 h = new C0358J0(6);

    public static synchronized C0360K0 b() {
        try {
            if (f3171g == null) {
                f3171g = new C0360K0();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3171g;
    }

    public static synchronized PorterDuffColorFilter e(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        C0358J0 c0358j0 = h;
        c0358j0.getClass();
        int i2 = (31 + i) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) c0358j0.f(Integer.valueOf(mode.hashCode() + i2));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        }
        return porterDuffColorFilter;
    }

    public final Drawable a(Context context, int i) {
        Drawable drawableNewDrawable;
        WeakReference weakReference;
        if (this.f3174c == null) {
            this.f3174c = new TypedValue();
        }
        TypedValue typedValue = this.f3174c;
        context.getResources().getValue(i, typedValue, true);
        long j2 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            o.h hVar = (o.h) this.f3173b.get(context);
            drawableNewDrawable = null;
            if (hVar != null && (weakReference = (WeakReference) hVar.b(j2)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    int iB = AbstractC0474a.b(hVar.f3682b, hVar.d, j2);
                    if (iB >= 0) {
                        Object[] objArr = hVar.f3683c;
                        Object obj = objArr[iB];
                        Object obj2 = o.i.f3684a;
                        if (obj != obj2) {
                            objArr[iB] = obj2;
                            hVar.f3681a = true;
                        }
                    }
                }
            }
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        LayerDrawable layerDrawableC = null;
        if (this.f3175e != null) {
            if (i == R.drawable.abc_cab_background_top_material) {
                layerDrawableC = new LayerDrawable(new Drawable[]{c(context, R.drawable.abc_cab_background_internal_bg), c(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i == R.drawable.abc_ratingbar_material) {
                layerDrawableC = C0427u.c(this, context, R.dimen.abc_star_big);
            } else if (i == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableC = C0427u.c(this, context, R.dimen.abc_star_medium);
            } else if (i == R.drawable.abc_ratingbar_small_material) {
                layerDrawableC = C0427u.c(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawableC == null) {
            return layerDrawableC;
        }
        layerDrawableC.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawableC.getConstantState();
                if (constantState2 != null) {
                    o.h hVar2 = (o.h) this.f3173b.get(context);
                    if (hVar2 == null) {
                        hVar2 = new o.h();
                        this.f3173b.put(context, hVar2);
                    }
                    hVar2.d(j2, new WeakReference(constantState2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return layerDrawableC;
    }

    public final synchronized Drawable c(Context context, int i) {
        return d(context, i, false);
    }

    public final synchronized Drawable d(Context context, int i, boolean z2) {
        Drawable drawableA;
        try {
            if (!this.d) {
                this.d = true;
                Drawable drawableC = c(context, R.drawable.abc_vector_test);
                if (drawableC == null || (!(drawableC instanceof C0509p) && !"android.graphics.drawable.VectorDrawable".equals(drawableC.getClass().getName()))) {
                    this.d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableA = a(context, i);
            if (drawableA == null) {
                drawableA = B.a.b(context, i);
            }
            if (drawableA != null) {
                drawableA = g(context, i, z2, drawableA);
            }
            if (drawableA != null) {
                AbstractC0408k0.a(drawableA);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableA;
    }

    public final synchronized ColorStateList f(Context context, int i) {
        ColorStateList colorStateList;
        o.k kVar;
        WeakHashMap weakHashMap = this.f3172a;
        ColorStateList colorStateListD = null;
        colorStateList = (weakHashMap == null || (kVar = (o.k) weakHashMap.get(context)) == null) ? null : (ColorStateList) kVar.b(i);
        if (colorStateList == null) {
            C0427u c0427u = this.f3175e;
            if (c0427u != null) {
                colorStateListD = c0427u.d(context, i);
            }
            if (colorStateListD != null) {
                if (this.f3172a == null) {
                    this.f3172a = new WeakHashMap();
                }
                o.k kVar2 = (o.k) this.f3172a.get(context);
                if (kVar2 == null) {
                    kVar2 = new o.k(0);
                    this.f3172a.put(context, kVar2);
                }
                kVar2.a(i, colorStateListD);
            }
            colorStateList = colorStateListD;
        }
        return colorStateList;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.drawable.Drawable g(android.content.Context r8, int r9, boolean r10, android.graphics.drawable.Drawable r11) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l.C0360K0.g(android.content.Context, int, boolean, android.graphics.drawable.Drawable):android.graphics.drawable.Drawable");
    }
}
