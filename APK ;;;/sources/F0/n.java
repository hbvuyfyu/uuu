package f0;

import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z0.f f2509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y1.c f2510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y1.c f2511c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A0.c f2512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final A0.c f2513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final K f2514g;
    public final /* synthetic */ y h;

    public n(y yVar, K k2) {
        q1.d.e(k2, "navigator");
        this.h = yVar;
        this.f2509a = new Z0.f();
        y1.c cVar = new y1.c(j1.s.f2945a);
        this.f2510b = cVar;
        y1.c cVar2 = new y1.c(j1.u.f2947a);
        this.f2511c = cVar2;
        this.f2512e = new A0.c(28, cVar);
        this.f2513f = new A0.c(28, cVar2);
        this.f2514g = k2;
    }

    public final void a(C0299i c0299i) {
        q1.d.e(c0299i, "backStackEntry");
        synchronized (this.f2509a) {
            y1.c cVar = this.f2510b;
            Collection collection = (Collection) cVar.a();
            q1.d.e(collection, "<this>");
            ArrayList arrayList = new ArrayList(collection.size() + 1);
            arrayList.addAll(collection);
            arrayList.add(c0299i);
            cVar.b(arrayList);
        }
    }

    public final C0299i b(v vVar, Bundle bundle) {
        i0.j jVar = this.h.f2555b;
        jVar.getClass();
        return I.b(jVar.f2826a.f2556c, vVar, bundle, jVar.h(), jVar.f2836n);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(f0.C0299i r12) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.n.c(f0.i):void");
    }

    public final void d(C0299i c0299i) {
        int iNextIndex;
        synchronized (this.f2509a) {
            try {
                ArrayList arrayListZ0 = j1.j.z0((Collection) ((y1.c) ((y1.a) this.f2512e.f213b)).a());
                ListIterator listIterator = arrayListZ0.listIterator(arrayListZ0.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                        break;
                    } else if (q1.d.a(((C0299i) listIterator.previous()).f2499f, c0299i.f2499f)) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                arrayListZ0.set(iNextIndex, c0299i);
                this.f2510b.b(arrayListZ0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(final C0299i c0299i, final boolean z2) {
        i0.j jVar = this.h.f2555b;
        p1.a aVar = new p1.a(c0299i, z2) { // from class: f0.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C0299i f2508b;

            @Override // p1.a
            public final Object a() {
                n nVar = this.f2507a;
                C0299i c0299i2 = this.f2508b;
                synchronized (nVar.f2509a) {
                    try {
                        y1.c cVar = nVar.f2510b;
                        Iterable iterable = (Iterable) cVar.a();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : iterable) {
                            if (q1.d.a((C0299i) obj, c0299i2)) {
                                break;
                            }
                            arrayList.add(obj);
                        }
                        cVar.b(arrayList);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return i1.g.f2869c;
            }
        };
        jVar.getClass();
        K kB = jVar.f2840r.b(c0299i.f2496b.f2548a);
        jVar.f2844v.put(c0299i, Boolean.valueOf(z2));
        if (!kB.equals(this.f2514g)) {
            Object obj = jVar.f2841s.get(kB);
            q1.d.b(obj);
            ((n) obj).e(c0299i, z2);
            return;
        }
        i0.g gVar = jVar.f2843u;
        if (gVar != null) {
            gVar.c(c0299i);
            aVar.a();
            return;
        }
        j1.h hVar = jVar.f2830f;
        int iIndexOf = hVar.indexOf(c0299i);
        if (iIndexOf < 0) {
            String str = "Ignoring pop of " + c0299i + " as it was not found on the current back stack";
            q1.d.e(str, "message");
            Log.i("NavController", str);
            return;
        }
        int i = iIndexOf + 1;
        if (i != hVar.f2941c) {
            jVar.k(((C0299i) hVar.get(i)).f2496b.f2549b.f2850a, true, false);
        }
        i0.j.m(jVar, c0299i);
        aVar.a();
        jVar.f2827b.a();
        jVar.b();
    }

    public final void f(C0299i c0299i, boolean z2) {
        Object objPrevious;
        y1.c cVar = this.f2511c;
        Iterable iterable = (Iterable) cVar.a();
        boolean z3 = iterable instanceof Collection;
        A0.c cVar2 = this.f2512e;
        if (!z3 || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((C0299i) it.next()) == c0299i) {
                    Iterable iterable2 = (Iterable) ((y1.c) ((y1.a) cVar2.f213b)).a();
                    if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                        return;
                    }
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        if (((C0299i) it2.next()) == c0299i) {
                        }
                    }
                    return;
                }
            }
        }
        cVar.b(j1.z.h0((Set) cVar.a(), c0299i));
        List list = (List) ((y1.c) ((y1.a) cVar2.f213b)).a();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            C0299i c0299i2 = (C0299i) objPrevious;
            if (!q1.d.a(c0299i2, c0299i)) {
                y1.a aVar = (y1.a) cVar2.f213b;
                if (((List) ((y1.c) aVar).a()).lastIndexOf(c0299i2) < ((List) ((y1.c) aVar).a()).lastIndexOf(c0299i)) {
                    break;
                }
            }
        }
        C0299i c0299i3 = (C0299i) objPrevious;
        if (c0299i3 != null) {
            cVar.b(j1.z.h0((Set) cVar.a(), c0299i3));
        }
        e(c0299i, z2);
    }

    public final void g(C0299i c0299i) {
        q1.d.e(c0299i, "backStackEntry");
        i0.j jVar = this.h.f2555b;
        jVar.getClass();
        K kB = jVar.f2840r.b(c0299i.f2496b.f2548a);
        if (!kB.equals(this.f2514g)) {
            Object obj = jVar.f2841s.get(kB);
            if (obj != null) {
                ((n) obj).g(c0299i);
                return;
            }
            throw new IllegalStateException(("NavigatorBackStack for " + c0299i.f2496b.f2548a + " should already be created").toString());
        }
        p1.l lVar = jVar.f2842t;
        if (lVar != null) {
            lVar.c(c0299i);
            a(c0299i);
            return;
        }
        String str = "Ignoring add of destination " + c0299i.f2496b + " outside of the call to navigate(). ";
        q1.d.e(str, "message");
        Log.i("NavController", str);
    }

    public final void h(C0299i c0299i) {
        y1.c cVar = this.f2511c;
        Iterable iterable = (Iterable) cVar.a();
        boolean z2 = iterable instanceof Collection;
        A0.c cVar2 = this.f2512e;
        if (!z2 || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((C0299i) it.next()) == c0299i) {
                    Iterable iterable2 = (Iterable) ((y1.c) ((y1.a) cVar2.f213b)).a();
                    if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                        Iterator it2 = iterable2.iterator();
                        while (it2.hasNext()) {
                            if (((C0299i) it2.next()) == c0299i) {
                                return;
                            }
                        }
                    }
                }
            }
        }
        C0299i c0299i2 = (C0299i) j1.j.s0((List) ((y1.c) ((y1.a) cVar2.f213b)).a());
        if (c0299i2 != null) {
            cVar.b(j1.z.h0((Set) cVar.a(), c0299i2));
        }
        cVar.b(j1.z.h0((Set) cVar.a(), c0299i));
        g(c0299i);
    }
}
