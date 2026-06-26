package f0;

import android.os.Bundle;
import androidx.lifecycle.C0264v;
import androidx.lifecycle.EnumC0258o;
import androidx.lifecycle.InterfaceC0253j;
import androidx.lifecycle.InterfaceC0262t;
import androidx.lifecycle.V;
import androidx.lifecycle.W;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import o0.InterfaceC0473d;

/* JADX INFO: renamed from: f0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0299i implements InterfaceC0262t, W, InterfaceC0253j, InterfaceC0473d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U.m f2495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v f2496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f2497c;
    public final EnumC0258o d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f2498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f2499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f2500g;
    public final i0.d h = new i0.d(this);

    public C0299i(U.m mVar, v vVar, Bundle bundle, EnumC0258o enumC0258o, o oVar, String str, Bundle bundle2) {
        this.f2495a = mVar;
        this.f2496b = vVar;
        this.f2497c = bundle;
        this.d = enumC0258o;
        this.f2498e = oVar;
        this.f2499f = str;
        this.f2500g = bundle2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    @Override // androidx.lifecycle.InterfaceC0253j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final c0.e a() {
        /*
            r5 = this;
            i0.d r0 = r5.h
            r0.getClass()
            c0.e r1 = new c0.e
            r2 = 0
            r1.<init>(r2)
            Z0.f r2 = androidx.lifecycle.L.f1747a
            f0.i r3 = r0.f2802a
            java.util.LinkedHashMap r4 = r1.f1931a
            r4.put(r2, r3)
            T0.e r2 = androidx.lifecycle.L.f1748b
            r4.put(r2, r3)
            android.os.Bundle r0 = r0.a()
            if (r0 == 0) goto L24
            Z0.f r2 = androidx.lifecycle.L.f1749c
            r4.put(r2, r0)
        L24:
            r0 = 0
            U.m r5 = r5.f2495a
            if (r5 == 0) goto L36
            android.content.Context r5 = r5.f955a
            android.content.Context r5 = r5.getApplicationContext()
            boolean r2 = r5 instanceof android.app.Application
            if (r2 == 0) goto L36
            android.app.Application r5 = (android.app.Application) r5
            goto L37
        L36:
            r5 = r0
        L37:
            if (r5 == 0) goto L3a
            r0 = r5
        L3a:
            if (r0 == 0) goto L41
            T0.e r5 = androidx.lifecycle.S.f1762f
            r4.put(r5, r0)
        L41:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.C0299i.a():c0.e");
    }

    @Override // o0.InterfaceC0473d
    public final C.j b() {
        return (C.j) this.h.h.f242c;
    }

    @Override // androidx.lifecycle.W
    public final V c() {
        i0.d dVar = this.h;
        if (!dVar.i) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if (dVar.f2808j.f1790c == EnumC0258o.f1780a) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
        }
        o oVar = dVar.f2805e;
        if (oVar == null) {
            throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
        }
        String str = dVar.f2806f;
        q1.d.e(str, "backStackEntryId");
        LinkedHashMap linkedHashMap = oVar.f2515b;
        V v2 = (V) linkedHashMap.get(str);
        if (v2 != null) {
            return v2;
        }
        V v3 = new V();
        linkedHashMap.put(str, v3);
        return v3;
    }

    @Override // androidx.lifecycle.InterfaceC0262t
    public final C0264v d() {
        return this.h.f2808j;
    }

    public final void e(EnumC0258o enumC0258o) {
        i0.d dVar = this.h;
        dVar.getClass();
        dVar.f2809k = enumC0258o;
        dVar.b();
    }

    public final boolean equals(Object obj) {
        Set<String> setKeySet;
        if (obj != null && (obj instanceof C0299i)) {
            C0299i c0299i = (C0299i) obj;
            if (q1.d.a(this.f2499f, c0299i.f2499f) && q1.d.a(this.f2496b, c0299i.f2496b) && q1.d.a(this.h.f2808j, c0299i.h.f2808j) && q1.d.a(b(), c0299i.b())) {
                Bundle bundle = this.f2497c;
                Bundle bundle2 = c0299i.f2497c;
                if (q1.d.a(bundle, bundle2)) {
                    return true;
                }
                if (bundle != null && (setKeySet = bundle.keySet()) != null) {
                    if (setKeySet.isEmpty()) {
                        return true;
                    }
                    for (String str : setKeySet) {
                        if (!q1.d.a(bundle.get(str), bundle2 != null ? bundle2.get(str) : null)) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Set<String> setKeySet;
        int iHashCode = this.f2496b.hashCode() + (this.f2499f.hashCode() * 31);
        Bundle bundle = this.f2497c;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                int i = iHashCode * 31;
                Object obj = bundle.get((String) it.next());
                iHashCode = i + (obj != null ? obj.hashCode() : 0);
            }
        }
        return b().hashCode() + ((this.h.f2808j.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return this.h.toString();
    }
}
