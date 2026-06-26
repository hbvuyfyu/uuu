package l;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;

/* JADX INFO: renamed from: l.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0429v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f3349b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C0429v f3350c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0360K0 f3351a;

    public static synchronized C0429v a() {
        try {
            if (f3350c == null) {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3350c;
    }

    public static synchronized PorterDuffColorFilter c(int i, PorterDuff.Mode mode) {
        return C0360K0.e(i, mode);
    }

    public static synchronized void d() {
        if (f3350c == null) {
            C0429v c0429v = new C0429v();
            f3350c = c0429v;
            c0429v.f3351a = C0360K0.b();
            C0360K0 c0360k0 = f3350c.f3351a;
            C0427u c0427u = new C0427u();
            synchronized (c0360k0) {
                c0360k0.f3175e = c0427u;
            }
        }
    }

    public static void e(Drawable drawable, C0373R0 c0373r0, int[] iArr) {
        PorterDuff.Mode mode = C0360K0.f3170f;
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z2 = c0373r0.d;
        if (!z2 && !c0373r0.f3204c) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterE = null;
        ColorStateList colorStateList = z2 ? c0373r0.f3202a : null;
        PorterDuff.Mode mode2 = c0373r0.f3204c ? c0373r0.f3203b : C0360K0.f3170f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilterE = C0360K0.e(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilterE);
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.f3351a.c(context, i);
    }
}
