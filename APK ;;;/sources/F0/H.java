package f0;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public abstract class H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0295e f2463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0295e f2464c;
    public static final C0294d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0294d f2465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0295e f2466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0294d f2467g;
    public static final C0294d h;
    public static final C0295e i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0294d f2468j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0294d f2469k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0295e f2470l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0294d f2471m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C0294d f2472n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C0295e f2473o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C0294d f2474p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C0294d f2475q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2476a;

    static {
        boolean z2 = false;
        f2463b = new C0295e(2, z2);
        f2464c = new C0295e(4, z2);
        boolean z3 = true;
        d = new C0294d(4, z3);
        f2465e = new C0294d(5, z3);
        f2466f = new C0295e(3, z2);
        f2467g = new C0294d(6, z3);
        h = new C0294d(7, z3);
        i = new C0295e(1, z2);
        f2468j = new C0294d(2, z3);
        f2469k = new C0294d(3, z3);
        f2470l = new C0295e(0, z2);
        f2471m = new C0294d(0, z3);
        f2472n = new C0294d(1, z3);
        f2473o = new C0295e(5, z3);
        f2474p = new C0294d(8, z3);
        f2475q = new C0294d(9, z3);
    }

    public H(boolean z2) {
        this.f2476a = z2;
    }

    public abstract Object a(Bundle bundle, String str);

    public abstract String b();

    public Object c(Object obj, String str) {
        return d(str);
    }

    public abstract Object d(String str);

    public abstract void e(Bundle bundle, String str, Object obj);

    public String f(Object obj) {
        return String.valueOf(obj);
    }

    public final String toString() {
        return b();
    }
}
