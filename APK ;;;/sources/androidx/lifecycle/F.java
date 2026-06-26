package androidx.lifecycle;

import android.app.Activity;
import android.app.FragmentManager;
import android.support.v4.app.NotificationCompat;
import androidx.lifecycle.H;

/* JADX INFO: loaded from: classes2.dex */
public abstract class F {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, EnumC0257n enumC0257n) {
        C0264v c0264vD;
        q1.d.e(enumC0257n, NotificationCompat.CATEGORY_EVENT);
        if (!(activity instanceof InterfaceC0262t) || (c0264vD = ((InterfaceC0262t) activity).d()) == null) {
            return;
        }
        c0264vD.d(enumC0257n);
    }

    public static void b(Activity activity) {
        H.a.Companion.getClass();
        activity.registerActivityLifecycleCallbacks(new H.a());
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new H(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
