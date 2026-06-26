package Y;

import a.C0228d;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.C0264v;
import androidx.lifecycle.EnumC0257n;
import androidx.lifecycle.InterfaceC0253j;
import java.util.LinkedHashMap;
import o0.InterfaceC0473d;
import p0.C0475a;

/* JADX INFO: loaded from: classes2.dex */
public final class a0 implements InterfaceC0253j, InterfaceC0473d, androidx.lifecycle.W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractComponentCallbacksC0222x f1259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.V f1260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F0.b f1261c;
    public C0264v d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C.j f1262e = null;

    public a0(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x, androidx.lifecycle.V v2, F0.b bVar) {
        this.f1259a = abstractComponentCallbacksC0222x;
        this.f1260b = v2;
        this.f1261c = bVar;
    }

    @Override // androidx.lifecycle.InterfaceC0253j
    public final c0.e a() {
        Application application;
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1259a;
        Context applicationContext = abstractComponentCallbacksC0222x.H().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        c0.e eVar = new c0.e(0);
        LinkedHashMap linkedHashMap = eVar.f1931a;
        if (application != null) {
            linkedHashMap.put(androidx.lifecycle.S.f1762f, application);
        }
        linkedHashMap.put(androidx.lifecycle.L.f1747a, abstractComponentCallbacksC0222x);
        linkedHashMap.put(androidx.lifecycle.L.f1748b, this);
        Bundle bundle = abstractComponentCallbacksC0222x.f1368f;
        if (bundle != null) {
            linkedHashMap.put(androidx.lifecycle.L.f1749c, bundle);
        }
        return eVar;
    }

    @Override // o0.InterfaceC0473d
    public final C.j b() {
        f();
        return (C.j) this.f1262e.f242c;
    }

    @Override // androidx.lifecycle.W
    public final androidx.lifecycle.V c() {
        f();
        return this.f1260b;
    }

    @Override // androidx.lifecycle.InterfaceC0262t
    public final C0264v d() {
        f();
        return this.d;
    }

    public final void e(EnumC0257n enumC0257n) {
        this.d.d(enumC0257n);
    }

    public final void f() {
        if (this.d == null) {
            this.d = new C0264v(this);
            C0475a c0475a = new C0475a(this, new C0228d(4, this));
            this.f1262e = new C.j(c0475a, 15);
            c0475a.a();
            this.f1261c.run();
        }
    }
}
