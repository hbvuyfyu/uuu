package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;
import q0.C0479a;
import q0.InterfaceC0480b;

/* JADX INFO: loaded from: classes2.dex */
public final class ProcessLifecycleInitializer implements InterfaceC0480b {
    @Override // q0.InterfaceC0480b
    public final List a() {
        return j1.s.f2945a;
    }

    @Override // q0.InterfaceC0480b
    public final Object b(Context context) {
        q1.d.e(context, "context");
        C0479a c0479aC = C0479a.c(context);
        q1.d.d(c0479aC, "getInstance(...)");
        if (!c0479aC.f3724b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!AbstractC0260q.f1785a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            q1.d.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new C0259p());
        }
        E e2 = E.h;
        e2.getClass();
        e2.f1739e = new Handler();
        e2.f1740f.d(EnumC0257n.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        q1.d.c(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new D(e2));
        return e2;
    }
}
