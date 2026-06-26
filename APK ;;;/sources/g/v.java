package g;

import a.C0239o;
import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public abstract class v {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, B b2) {
        Objects.requireNonNull(b2);
        C0239o c0239o = new C0239o(1, b2);
        M.e.e(obj).registerOnBackInvokedCallback(1000000, c0239o);
        return c0239o;
    }

    public static void c(Object obj, Object obj2) {
        M.e.e(obj).unregisterOnBackInvokedCallback(M.e.b(obj2));
    }
}
