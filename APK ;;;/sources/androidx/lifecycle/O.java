package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import d0.C0280a;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import l.AbstractC0437z;
import o0.InterfaceC0473d;

/* JADX INFO: loaded from: classes2.dex */
public final class O implements T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f1754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f1755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f1756c;
    public final C0264v d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C.j f1757e;

    public O() {
        this.f1755b = new S(null);
    }

    public final Q a(String str, Class cls) {
        AutoCloseable autoCloseable;
        Application application;
        C0264v c0264v = this.d;
        if (c0264v == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = AbstractC0244a.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || this.f1754a == null) ? P.a(cls, P.f1759b) : P.a(cls, P.f1758a);
        if (constructorA == null) {
            if (this.f1754a != null) {
                return this.f1755b.e(cls);
            }
            if (T0.e.f849c == null) {
                T0.e.f849c = new T0.e(11);
            }
            q1.d.b(T0.e.f849c);
            return U.t.p(cls);
        }
        C.j jVar = this.f1757e;
        q1.d.b(jVar);
        I iB = L.b(jVar.b(str), this.f1756c);
        J j2 = new J(str, iB);
        j2.b(jVar, c0264v);
        EnumC0258o enumC0258o = c0264v.f1790c;
        if (enumC0258o == EnumC0258o.f1781b || enumC0258o.compareTo(EnumC0258o.d) >= 0) {
            jVar.L();
        } else {
            c0264v.a(new C0250g(jVar, c0264v));
        }
        Q qB = (!zIsAssignableFrom || (application = this.f1754a) == null) ? P.b(cls, constructorA, iB) : P.b(cls, constructorA, application, iB);
        qB.getClass();
        C0280a c0280a = qB.f1760a;
        if (c0280a == null) {
            return qB;
        }
        if (c0280a.d) {
            C0280a.a(j2);
            return qB;
        }
        synchronized (c0280a.f2358a) {
            autoCloseable = (AutoCloseable) c0280a.f2359b.put("androidx.lifecycle.savedstate.vm.tag", j2);
        }
        C0280a.a(autoCloseable);
        return qB;
    }

    @Override // androidx.lifecycle.T
    public final Q e(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return a(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.T
    public final Q m(q1.b bVar, c0.e eVar) {
        return r(AbstractC0437z.k(bVar), eVar);
    }

    @Override // androidx.lifecycle.T
    public final Q r(Class cls, c0.e eVar) {
        Z0.f fVar = U.f1763b;
        LinkedHashMap linkedHashMap = eVar.f1931a;
        String str = (String) linkedHashMap.get(fVar);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(L.f1747a) == null || linkedHashMap.get(L.f1748b) == null) {
            if (this.d != null) {
                return a(str, cls);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(S.f1762f);
        boolean zIsAssignableFrom = AbstractC0244a.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? P.a(cls, P.f1759b) : P.a(cls, P.f1758a);
        return constructorA == null ? this.f1755b.r(cls, eVar) : (!zIsAssignableFrom || application == null) ? P.b(cls, constructorA, L.c(eVar)) : P.b(cls, constructorA, application, L.c(eVar));
    }

    public O(Application application, InterfaceC0473d interfaceC0473d, Bundle bundle) {
        S s2;
        this.f1757e = interfaceC0473d.b();
        this.d = interfaceC0473d.d();
        this.f1756c = bundle;
        this.f1754a = application;
        if (application != null) {
            if (S.f1761e == null) {
                S.f1761e = new S(application);
            }
            s2 = S.f1761e;
            q1.d.b(s2);
        } else {
            s2 = new S(null);
        }
        this.f1755b = s2;
    }
}
