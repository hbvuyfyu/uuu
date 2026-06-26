package a;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: renamed from: a.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0240p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0240p f1475a = new C0240p();

    public final OnBackInvokedCallback a(p1.a aVar) {
        q1.d.e(aVar, "onBackInvoked");
        return new C0239o(0, aVar);
    }

    public final void b(Object obj, int i, Object obj2) {
        q1.d.e(obj, "dispatcher");
        q1.d.e(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i, (OnBackInvokedCallback) obj2);
    }

    public final void c(Object obj, Object obj2) {
        q1.d.e(obj, "dispatcher");
        q1.d.e(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
