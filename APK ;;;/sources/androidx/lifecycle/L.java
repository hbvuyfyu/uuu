package androidx.lifecycle;

import android.os.Bundle;
import c0.AbstractC0278c;
import c0.C0276a;
import d0.C0280a;
import java.util.Arrays;
import java.util.LinkedHashMap;
import o0.InterfaceC0472c;
import o0.InterfaceC0473d;

/* JADX INFO: loaded from: classes2.dex */
public abstract class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Z0.f f1747a = new Z0.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T0.e f1748b = new T0.e(9);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Z0.f f1749c = new Z0.f();

    public static final void a(Q q2, C.j jVar, C0264v c0264v) {
        AutoCloseable autoCloseable;
        q1.d.e(jVar, "registry");
        q1.d.e(c0264v, "lifecycle");
        C0280a c0280a = q2.f1760a;
        if (c0280a != null) {
            synchronized (c0280a.f2358a) {
                autoCloseable = (AutoCloseable) c0280a.f2359b.get("androidx.lifecycle.savedstate.vm.tag");
            }
        } else {
            autoCloseable = null;
        }
        J j2 = (J) autoCloseable;
        if (j2 == null || j2.f1746c) {
            return;
        }
        j2.b(jVar, c0264v);
        EnumC0258o enumC0258o = c0264v.f1790c;
        if (enumC0258o == EnumC0258o.f1781b || enumC0258o.compareTo(EnumC0258o.d) >= 0) {
            jVar.L();
        } else {
            c0264v.a(new C0250g(jVar, c0264v));
        }
    }

    public static I b(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            bundle = bundle2;
        }
        if (bundle == null) {
            I i = new I();
            new LinkedHashMap();
            i.f1743a = new I.d(j1.t.f2946a);
            return i;
        }
        ClassLoader classLoader = I.class.getClassLoader();
        q1.d.b(classLoader);
        bundle.setClassLoader(classLoader);
        k1.c cVar = new k1.c(bundle.size());
        for (String str : bundle.keySet()) {
            q1.d.b(str);
            cVar.put(str, bundle.get(str));
        }
        cVar.b();
        cVar.f3112m = true;
        if (cVar.i <= 0) {
            cVar = k1.c.f3102n;
            q1.d.c(cVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        }
        I i2 = new I();
        new LinkedHashMap();
        i2.f1743a = new I.d(cVar);
        return i2;
    }

    public static final I c(AbstractC0278c abstractC0278c) {
        q1.d.e(abstractC0278c, "<this>");
        InterfaceC0473d interfaceC0473d = (InterfaceC0473d) abstractC0278c.a(f1747a);
        if (interfaceC0473d == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        W w2 = (W) abstractC0278c.a(f1748b);
        if (w2 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) abstractC0278c.a(f1749c);
        String str = (String) abstractC0278c.a(U.f1763b);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        InterfaceC0472c interfaceC0472cU = interfaceC0473d.b().u();
        Bundle bundle2 = null;
        M m2 = interfaceC0472cU instanceof M ? (M) interfaceC0472cU : null;
        if (m2 == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap = e(w2).f1753b;
        I i = (I) linkedHashMap.get(str);
        if (i != null) {
            return i;
        }
        m2.c();
        Bundle bundle3 = m2.f1752c;
        if (bundle3 != null && bundle3.containsKey(str)) {
            Bundle bundle4 = bundle3.getBundle(str);
            if (bundle4 == null) {
                bundle4 = Z0.i.f((i1.d[]) Arrays.copyOf(new i1.d[0], 0));
            }
            bundle3.remove(str);
            if (bundle3.isEmpty()) {
                m2.f1752c = null;
            }
            bundle2 = bundle4;
        }
        I iB = b(bundle2, bundle);
        linkedHashMap.put(str, iB);
        return iB;
    }

    public static final void d(InterfaceC0473d interfaceC0473d) {
        EnumC0258o enumC0258o = interfaceC0473d.d().f1790c;
        if (enumC0258o != EnumC0258o.f1781b && enumC0258o != EnumC0258o.f1782c) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (interfaceC0473d.b().u() == null) {
            M m2 = new M(interfaceC0473d.b(), (W) interfaceC0473d);
            interfaceC0473d.b().I("androidx.lifecycle.internal.SavedStateHandlesProvider", m2);
            interfaceC0473d.d().a(new C0248e(1, m2));
        }
    }

    public static final N e(W w2) {
        K k2 = new K();
        AbstractC0278c abstractC0278cA = w2 instanceof InterfaceC0253j ? ((InterfaceC0253j) w2).a() : C0276a.f1930b;
        q1.d.e(k2, "factory");
        q1.d.e(abstractC0278cA, "extras");
        return (N) new U(w2.c(), k2, abstractC0278cA).f1764a.i(q1.i.a(N.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
