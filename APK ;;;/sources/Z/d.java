package Z;

import Y.AbstractComponentCallbacksC0222x;
import Y.S;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f1399a = c.f1398a;

    public static c a(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        while (abstractComponentCallbacksC0222x != null) {
            if (abstractComponentCallbacksC0222x.f1380t != null && abstractComponentCallbacksC0222x.f1371k) {
                abstractComponentCallbacksC0222x.k();
            }
            abstractComponentCallbacksC0222x = abstractComponentCallbacksC0222x.f1382v;
        }
        return f1399a;
    }

    public static void b(a aVar) {
        if (S.H(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(aVar.f1393a.getClass().getName()), aVar);
        }
    }

    public static final void c(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x, String str) {
        q1.d.e(str, "previousFragmentId");
        b(new a(abstractComponentCallbacksC0222x, "Attempting to reuse fragment " + abstractComponentCallbacksC0222x + " with previous ID " + str));
        a(abstractComponentCallbacksC0222x).getClass();
    }
}
