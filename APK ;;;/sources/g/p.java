package g;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f2736a = new n(new o());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f2737b = -100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static H.g f2738c = null;
    public static H.g d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Boolean f2739e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f2740f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final o.g f2741g = new o.g(0);
    public static final Object h = new Object();
    public static final Object i = new Object();

    public static boolean b(Context context) {
        if (f2739e == null) {
            try {
                int i2 = G.f2654a;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) G.class), F.a() | 128).metaData;
                if (bundle != null) {
                    f2739e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f2739e = Boolean.FALSE;
            }
        }
        return f2739e.booleanValue();
    }

    public static void e(B b2) {
        synchronized (h) {
            try {
                o.g gVar = f2741g;
                gVar.getClass();
                o.b bVar = new o.b(gVar);
                while (bVar.hasNext()) {
                    p pVar = (p) ((WeakReference) bVar.next()).get();
                    if (pVar == b2 || pVar == null) {
                        bVar.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void a();

    public abstract void c();

    public abstract void d();

    public abstract boolean f(int i2);

    public abstract void g(int i2);

    public abstract void h(View view);

    public abstract void i(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void j(CharSequence charSequence);
}
