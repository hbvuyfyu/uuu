package x0;

import a0.C0242a;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: renamed from: x0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0541a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f4379a = new LinearInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0242a f4380b = new C0242a(C0242a.d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0242a f4381c = new C0242a();
    public static final C0242a d = new C0242a(C0242a.f1496e);

    static {
        new DecelerateInterpolator();
    }

    public static float a(float f2, float f3, float f4) {
        return ((f3 - f2) * f4) + f2;
    }

    public static float b(float f2, float f3, float f4, float f5, float f6) {
        return f6 <= f4 ? f2 : f6 >= f5 ? f3 : a(f2, f3, (f6 - f4) / (f5 - f4));
    }

    public static int c(int i, int i2, float f2) {
        return Math.round(f2 * (i2 - i)) + i;
    }
}
