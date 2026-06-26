package i0;

import U.t;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.EnumC0258o;
import androidx.lifecycle.InterfaceC0262t;
import androidx.lifecycle.V;
import f0.C0284A;
import f0.C0291a;
import f0.C0299i;
import f0.C0300j;
import f0.C0301k;
import f0.I;
import f0.InterfaceC0296f;
import f0.K;
import f0.L;
import f0.n;
import f0.o;
import f0.v;
import f0.w;
import f0.y;
import h0.C0321e;
import j1.p;
import j1.s;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Set;
import k0.C0338a;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f2826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0301k f2827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public w f2828c;
    public Bundle d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bundle[] f2829e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j1.h f2830f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y1.c f2831g;
    public final y1.c h;
    public final LinkedHashMap i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f2832j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f2833k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f2834l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public InterfaceC0262t f2835m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public o f2836n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f2837o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public EnumC0258o f2838p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0321e f2839q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final L f2840r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final LinkedHashMap f2841s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public p1.l f2842t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public g f2843u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final LinkedHashMap f2844v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2845w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ArrayList f2846x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final y1.b f2847y;

    public j(y yVar, C0301k c0301k) {
        q1.d.e(yVar, "navController");
        this.f2826a = yVar;
        this.f2827b = c0301k;
        this.f2830f = new j1.h();
        s sVar = s.f2945a;
        this.f2831g = new y1.c(sVar);
        this.h = new y1.c(sVar);
        this.i = new LinkedHashMap();
        this.f2832j = new LinkedHashMap();
        this.f2833k = new LinkedHashMap();
        this.f2834l = new LinkedHashMap();
        this.f2837o = new ArrayList();
        this.f2838p = EnumC0258o.f1781b;
        this.f2839q = new C0321e(1, this);
        this.f2840r = new L();
        this.f2841s = new LinkedHashMap();
        this.f2844v = new LinkedHashMap();
        this.f2846x = new ArrayList();
        this.f2847y = new y1.b();
    }

    public static v d(int i, v vVar, v vVar2, boolean z2) {
        if (vVar.f2549b.f2850a == i && (vVar2 == null || (vVar.equals(vVar2) && q1.d.a(vVar.f2550c, vVar2.f2550c)))) {
            return vVar;
        }
        w wVar = vVar instanceof w ? (w) vVar : null;
        if (wVar == null) {
            wVar = vVar.f2550c;
            q1.d.b(wVar);
        }
        return wVar.f2552g.a(i, wVar, vVar2, z2);
    }

    public static /* synthetic */ void m(j jVar, C0299i c0299i) {
        jVar.l(c0299i, false, new j1.h());
    }

    public final void a(v vVar, Bundle bundle, C0299i c0299i, List list) {
        Object objPrevious;
        Object objPrevious2;
        v vVar2 = c0299i.f2496b;
        boolean z2 = vVar2 instanceof InterfaceC0296f;
        j1.h hVar = this.f2830f;
        if (!z2) {
            while (!hVar.isEmpty() && (((C0299i) hVar.e()).f2496b instanceof InterfaceC0296f) && k(((C0299i) hVar.e()).f2496b.f2549b.f2850a, true, false)) {
            }
        }
        j1.h<C0299i> hVar2 = new j1.h();
        boolean z3 = vVar instanceof w;
        Object obj = null;
        y yVar = this.f2826a;
        if (z3) {
            v vVar3 = vVar2;
            do {
                q1.d.b(vVar3);
                vVar3 = vVar3.f2550c;
                if (vVar3 != null) {
                    ListIterator listIterator = list.listIterator(list.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            objPrevious2 = listIterator.previous();
                            if (q1.d.a(((C0299i) objPrevious2).f2496b, vVar3)) {
                                break;
                            }
                        } else {
                            objPrevious2 = null;
                            break;
                        }
                    }
                    C0299i c0299iB = (C0299i) objPrevious2;
                    if (c0299iB == null) {
                        c0299iB = I.b(yVar.f2556c, vVar3, bundle, h(), this.f2836n);
                    }
                    hVar2.addFirst(c0299iB);
                    if (!hVar.isEmpty() && ((C0299i) hVar.e()).f2496b == vVar3) {
                        m(this, (C0299i) hVar.e());
                    }
                }
                if (vVar3 == null) {
                    break;
                }
            } while (vVar3 != vVar);
        }
        v vVar4 = hVar2.isEmpty() ? vVar2 : ((C0299i) hVar2.c()).f2496b;
        while (vVar4 != null && c(vVar4.f2549b.f2850a, vVar4) != vVar4) {
            vVar4 = vVar4.f2550c;
            if (vVar4 != null) {
                Bundle bundle2 = (bundle == null || !bundle.isEmpty()) ? bundle : null;
                ListIterator listIterator2 = list.listIterator(list.size());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        objPrevious = listIterator2.previous();
                        if (q1.d.a(((C0299i) objPrevious).f2496b, vVar4)) {
                            break;
                        }
                    } else {
                        objPrevious = null;
                        break;
                    }
                }
                C0299i c0299iB2 = (C0299i) objPrevious;
                if (c0299iB2 == null) {
                    c0299iB2 = I.b(yVar.f2556c, vVar4, vVar4.a(bundle2), h(), this.f2836n);
                }
                hVar2.addFirst(c0299iB2);
            }
        }
        if (!hVar2.isEmpty()) {
            vVar2 = ((C0299i) hVar2.c()).f2496b;
        }
        while (!hVar.isEmpty() && (((C0299i) hVar.e()).f2496b instanceof w)) {
            v vVar5 = ((C0299i) hVar.e()).f2496b;
            q1.d.c(vVar5, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            if (((o.k) ((w) vVar5).f2552g.d).b(vVar2.f2549b.f2850a) != null) {
                break;
            } else {
                m(this, (C0299i) hVar.e());
            }
        }
        C0299i c0299i2 = (C0299i) (hVar.isEmpty() ? null : hVar.f2940b[hVar.f2939a]);
        if (c0299i2 == null) {
            c0299i2 = (C0299i) (hVar2.isEmpty() ? null : hVar2.f2940b[hVar2.f2939a]);
        }
        if (!q1.d.a(c0299i2 != null ? c0299i2.f2496b : null, this.f2828c)) {
            ListIterator listIterator3 = list.listIterator(list.size());
            while (true) {
                if (!listIterator3.hasPrevious()) {
                    break;
                }
                Object objPrevious3 = listIterator3.previous();
                v vVar6 = ((C0299i) objPrevious3).f2496b;
                w wVar = this.f2828c;
                q1.d.b(wVar);
                if (q1.d.a(vVar6, wVar)) {
                    obj = objPrevious3;
                    break;
                }
            }
            C0299i c0299iB3 = (C0299i) obj;
            if (c0299iB3 == null) {
                U.m mVar = yVar.f2556c;
                w wVar2 = this.f2828c;
                q1.d.b(wVar2);
                w wVar3 = this.f2828c;
                q1.d.b(wVar3);
                c0299iB3 = I.b(mVar, wVar2, wVar3.a(bundle), h(), this.f2836n);
            }
            hVar2.addFirst(c0299iB3);
        }
        for (C0299i c0299i3 : hVar2) {
            Object obj2 = this.f2841s.get(this.f2840r.b(c0299i3.f2496b.f2548a));
            if (obj2 == null) {
                throw new IllegalStateException(("NavigatorBackStack for " + vVar.f2548a + " should already be created").toString());
            }
            ((n) obj2).a(c0299i3);
        }
        hVar.addAll(hVar2);
        hVar.addLast(c0299i);
        ArrayList<C0299i> arrayList = new ArrayList(hVar2.size() + 1);
        arrayList.addAll(hVar2);
        arrayList.add(c0299i);
        for (C0299i c0299i4 : arrayList) {
            w wVar4 = c0299i4.f2496b.f2550c;
            if (wVar4 != null) {
                i(c0299i4, e(wVar4.f2549b.f2850a));
            }
        }
    }

    public final boolean b() {
        j1.h hVar;
        l1.a[] aVarArr;
        while (true) {
            hVar = this.f2830f;
            if (hVar.isEmpty() || !(((C0299i) hVar.e()).f2496b instanceof w)) {
                break;
            }
            m(this, (C0299i) hVar.e());
        }
        C0299i c0299i = (C0299i) hVar.f();
        ArrayList arrayList = this.f2846x;
        if (c0299i != null) {
            arrayList.add(c0299i);
        }
        this.f2845w++;
        r();
        int i = this.f2845w - 1;
        this.f2845w = i;
        if (i == 0) {
            ArrayList<C0299i> arrayListZ0 = j1.j.z0(arrayList);
            arrayList.clear();
            for (C0299i c0299i2 : arrayListZ0) {
                for (C0338a c0338a : this.f2837o) {
                    v vVar = c0299i2.f2496b;
                    c0299i2.h.a();
                    c0338a.a(this.f2826a, vVar);
                }
                y1.b bVar = this.f2847y;
                l1.a[] aVarArr2 = z1.a.f4464a;
                synchronized (bVar) {
                    try {
                        int i2 = bVar.f4413f;
                        Object[] objArrB = bVar.f4411c;
                        if (objArrB == null) {
                            objArrB = bVar.b(null, 0, 2);
                        } else if (i2 >= objArrB.length) {
                            objArrB = bVar.b(objArrB, i2, objArrB.length * 2);
                        }
                        objArrB[((int) (bVar.a() + ((long) i2))) & (objArrB.length - 1)] = c0299i2;
                        int i3 = bVar.f4413f + 1;
                        bVar.f4413f = i3;
                        if (i3 > 1) {
                            Object[] objArr = bVar.f4411c;
                            q1.d.b(objArr);
                            objArr[((int) bVar.a()) & (objArr.length - 1)] = null;
                            bVar.f4413f--;
                            long jA = bVar.a() + 1;
                            if (bVar.d < jA) {
                                bVar.d = jA;
                            }
                            if (bVar.f4412e < jA) {
                                bVar.f4412e = jA;
                            }
                        }
                        bVar.f4412e = bVar.a() + ((long) bVar.f4413f);
                        aVarArr = aVarArr2;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                for (l1.a aVar : aVarArr) {
                }
            }
            this.f2831g.b(j1.j.z0(hVar));
            this.h.b(n());
        }
        return c0299i != null;
    }

    public final v c(int i, v vVar) {
        v vVar2;
        w wVar = this.f2828c;
        if (wVar == null) {
            return null;
        }
        if (wVar.f2549b.f2850a == i) {
            if (vVar == null) {
                return wVar;
            }
            if (q1.d.a(wVar, vVar) && vVar.f2550c == null) {
                return this.f2828c;
            }
        }
        C0299i c0299i = (C0299i) this.f2830f.f();
        if (c0299i == null || (vVar2 = c0299i.f2496b) == null) {
            vVar2 = this.f2828c;
            q1.d.b(vVar2);
        }
        return d(i, vVar2, vVar, false);
    }

    public final C0299i e(int i) {
        Object objPrevious;
        j1.h hVar = this.f2830f;
        ListIterator<E> listIterator = hVar.listIterator(hVar.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            if (((C0299i) objPrevious).f2496b.f2549b.f2850a == i) {
                break;
            }
        }
        C0299i c0299i = (C0299i) objPrevious;
        if (c0299i != null) {
            return c0299i;
        }
        throw new IllegalArgumentException(("No destination with ID " + i + " is on the NavController's back stack. The current destination is " + f()).toString());
    }

    public final v f() {
        C0299i c0299i = (C0299i) this.f2830f.f();
        if (c0299i != null) {
            return c0299i.f2496b;
        }
        return null;
    }

    public final w g() {
        w wVar = this.f2828c;
        if (wVar == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()");
        }
        q1.d.c(wVar, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        return wVar;
    }

    public final EnumC0258o h() {
        return this.f2835m == null ? EnumC0258o.f1782c : this.f2838p;
    }

    public final void i(C0299i c0299i, C0299i c0299i2) {
        this.i.put(c0299i, c0299i2);
        LinkedHashMap linkedHashMap = this.f2832j;
        if (linkedHashMap.get(c0299i2) == null) {
            linkedHashMap.put(c0299i2, new a());
        }
        Object obj = linkedHashMap.get(c0299i2);
        q1.d.b(obj);
        ((a) obj).f2800a.incrementAndGet();
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(final f0.v r24, android.os.Bundle r25, f0.C0284A r26) {
        /*
            Method dump skipped, instruction units count: 523
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i0.j.j(f0.v, android.os.Bundle, f0.A):void");
    }

    public final boolean k(int i, boolean z2, boolean z3) {
        v vVar;
        final j jVar;
        boolean z4;
        e eVar;
        j1.h hVar = this.f2830f;
        final int i2 = 0;
        if (hVar.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = j1.j.v0(hVar).iterator();
        while (true) {
            if (!it.hasNext()) {
                vVar = null;
                break;
            }
            vVar = ((C0299i) it.next()).f2496b;
            K kB = this.f2840r.b(vVar.f2548a);
            l lVar = vVar.f2549b;
            if (z2 || lVar.f2850a != i) {
                arrayList.add(kB);
            }
            if (lVar.f2850a == i) {
                break;
            }
        }
        if (vVar == null) {
            int i3 = v.f2547f;
            String str = "Ignoring popBackStack to destination " + t.t(this.f2826a.f2556c, i) + " as it was not found on the current back stack";
            q1.d.e(str, "message");
            Log.i("NavController", str);
            return false;
        }
        q1.g gVar = new q1.g();
        j1.h hVar2 = new j1.h();
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                jVar = this;
                z4 = z3;
                break;
            }
            K k2 = (K) it2.next();
            q1.g gVar2 = new q1.g();
            C0299i c0299i = (C0299i) hVar.e();
            jVar = this;
            z4 = z3;
            g gVar3 = new g(gVar2, gVar, jVar, z4, hVar2);
            q1.d.e(k2, "navigator");
            q1.d.e(c0299i, "popUpTo");
            jVar.f2843u = gVar3;
            k2.i(c0299i, z4);
            jVar.f2843u = null;
            if (!gVar2.f3731a) {
                break;
            }
            this = jVar;
            z3 = z4;
        }
        if (z4) {
            LinkedHashMap linkedHashMap = jVar.f2833k;
            if (!z2) {
                w1.c cVar = new w1.c(new w1.h(w1.f.y(vVar, new C0291a(9)), new p1.l(jVar) { // from class: i0.h

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ j f2821b;

                    {
                        this.f2821b = jVar;
                    }

                    @Override // p1.l
                    public final Object c(Object obj) {
                        v vVar2 = (v) obj;
                        switch (i2) {
                            case 0:
                                q1.d.e(vVar2, "destination");
                                break;
                            default:
                                q1.d.e(vVar2, "destination");
                                break;
                        }
                        return Boolean.valueOf(!this.f2821b.f2833k.containsKey(Integer.valueOf(vVar2.f2549b.f2850a)));
                    }
                }, i2));
                while (cVar.hasNext()) {
                    Integer numValueOf = Integer.valueOf(((v) cVar.next()).f2549b.f2850a);
                    C0300j c0300j = (C0300j) (hVar2.isEmpty() ? null : hVar2.f2940b[hVar2.f2939a]);
                    linkedHashMap.put(numValueOf, c0300j != null ? c0300j.f2501a.f2811b : null);
                }
            }
            if (!hVar2.isEmpty()) {
                C0300j c0300j2 = (C0300j) hVar2.c();
                final int i4 = 1;
                w1.c cVar2 = new w1.c(new w1.h(w1.f.y(jVar.c(c0300j2.f2501a.f2810a, null), new C0291a(10)), new p1.l(jVar) { // from class: i0.h

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ j f2821b;

                    {
                        this.f2821b = jVar;
                    }

                    @Override // p1.l
                    public final Object c(Object obj) {
                        v vVar2 = (v) obj;
                        switch (i4) {
                            case 0:
                                q1.d.e(vVar2, "destination");
                                break;
                            default:
                                q1.d.e(vVar2, "destination");
                                break;
                        }
                        return Boolean.valueOf(!this.f2821b.f2833k.containsKey(Integer.valueOf(vVar2.f2549b.f2850a)));
                    }
                }, i2));
                while (true) {
                    boolean zHasNext = cVar2.hasNext();
                    eVar = c0300j2.f2501a;
                    if (!zHasNext) {
                        break;
                    }
                    linkedHashMap.put(Integer.valueOf(((v) cVar2.next()).f2549b.f2850a), eVar.f2811b);
                }
                if (linkedHashMap.values().contains(eVar.f2811b)) {
                    jVar.f2834l.put(eVar.f2811b, hVar2);
                }
            }
        }
        jVar.f2827b.a();
        return gVar.f3731a;
    }

    public final void l(C0299i c0299i, boolean z2, j1.h hVar) {
        o oVar;
        A0.c cVar;
        Set set;
        q1.d.e(c0299i, "popUpTo");
        j1.h hVar2 = this.f2830f;
        C0299i c0299i2 = (C0299i) hVar2.e();
        if (!q1.d.a(c0299i2, c0299i)) {
            throw new IllegalStateException(("Attempted to pop " + c0299i.f2496b + ", which is not the top of the back stack (" + c0299i2.f2496b + ')').toString());
        }
        if (hVar2.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        hVar2.remove(j1.k.h0(hVar2));
        n nVar = (n) this.f2841s.get(this.f2840r.b(c0299i2.f2496b.f2548a));
        boolean z3 = true;
        if ((nVar == null || (cVar = nVar.f2513f) == null || (set = (Set) ((y1.c) ((y1.a) cVar.f213b)).a()) == null || !set.contains(c0299i2)) && !this.f2832j.containsKey(c0299i2)) {
            z3 = false;
        }
        EnumC0258o enumC0258o = c0299i2.h.f2808j.f1790c;
        EnumC0258o enumC0258o2 = EnumC0258o.f1782c;
        if (enumC0258o.compareTo(enumC0258o2) >= 0) {
            if (z2) {
                c0299i2.e(enumC0258o2);
                hVar.addFirst(new C0300j(c0299i2));
            }
            if (z3) {
                c0299i2.e(enumC0258o2);
            } else {
                c0299i2.e(EnumC0258o.f1780a);
                q(c0299i2);
            }
        }
        if (z2 || z3 || (oVar = this.f2836n) == null) {
            return;
        }
        String str = c0299i2.f2499f;
        q1.d.e(str, "backStackEntryId");
        V v2 = (V) oVar.f2515b.remove(str);
        if (v2 != null) {
            v2.a();
        }
    }

    public final ArrayList n() {
        EnumC0258o enumC0258o;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f2841s.values().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            enumC0258o = EnumC0258o.d;
            if (!zHasNext) {
                break;
            }
            Iterable iterable = (Iterable) ((y1.c) ((y1.a) ((n) it.next()).f2513f.f213b)).a();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                C0299i c0299i = (C0299i) obj;
                if (!arrayList.contains(c0299i) && c0299i.h.f2809k.compareTo(enumC0258o) < 0) {
                    arrayList2.add(obj);
                }
            }
            p.l0(arrayList2, arrayList);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : this.f2830f) {
            C0299i c0299i2 = (C0299i) obj2;
            if (!arrayList.contains(c0299i2) && c0299i2.h.f2809k.compareTo(enumC0258o) >= 0) {
                arrayList3.add(obj2);
            }
        }
        p.l0(arrayList3, arrayList);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (!(((C0299i) obj3).f2496b instanceof w)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    public final boolean o(int i, final Bundle bundle, C0284A c0284a) {
        v vVarG;
        C0299i c0299i;
        v vVar;
        Bundle bundle2;
        LinkedHashMap linkedHashMap = this.f2833k;
        if (!linkedHashMap.containsKey(Integer.valueOf(i))) {
            return false;
        }
        String str = (String) linkedHashMap.get(Integer.valueOf(i));
        Collection collectionValues = linkedHashMap.values();
        q1.d.e(collectionValues, "<this>");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            if (q1.d.a((String) it.next(), str)) {
                it.remove();
            }
        }
        LinkedHashMap linkedHashMap2 = this.f2834l;
        q1.k.a(linkedHashMap2);
        j1.h<C0300j> hVar = (j1.h) linkedHashMap2.remove(str);
        final ArrayList arrayList = new ArrayList();
        C0299i c0299i2 = (C0299i) this.f2830f.f();
        if (c0299i2 == null || (vVarG = c0299i2.f2496b) == null) {
            vVarG = g();
        }
        if (hVar != null) {
            for (C0300j c0300j : hVar) {
                v vVarD = d(c0300j.f2501a.f2810a, vVarG, null, true);
                e eVar = c0300j.f2501a;
                y yVar = this.f2826a;
                if (vVarD == null) {
                    int i2 = v.f2547f;
                    throw new IllegalStateException(("Restore State failed: destination " + t.t(yVar.f2556c, eVar.f2810a) + " cannot be found from the current destination " + vVarG).toString());
                }
                U.m mVar = yVar.f2556c;
                EnumC0258o enumC0258oH = h();
                o oVar = this.f2836n;
                q1.d.e(mVar, "context");
                q1.d.e(enumC0258oH, "hostLifecycleState");
                Bundle bundle3 = (Bundle) eVar.f2812c;
                if (bundle3 != null) {
                    bundle3.setClassLoader(mVar.f955a.getClassLoader());
                    bundle2 = bundle3;
                } else {
                    bundle2 = null;
                }
                arrayList.add(I.a(mVar, vVarD, bundle2, enumC0258oH, oVar, eVar.f2811b, (Bundle) eVar.d));
                vVarG = vVarD;
            }
        }
        ArrayList<List> arrayList2 = new ArrayList();
        ArrayList<C0299i> arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            if (!(((C0299i) obj).f2496b instanceof w)) {
                arrayList3.add(obj);
            }
        }
        for (C0299i c0299i3 : arrayList3) {
            List list = (List) j1.j.s0(arrayList2);
            if (q1.d.a((list == null || (c0299i = (C0299i) j1.j.r0(list)) == null || (vVar = c0299i.f2496b) == null) ? null : vVar.f2548a, c0299i3.f2496b.f2548a)) {
                list.add(c0299i3);
            } else {
                arrayList2.add(new ArrayList(new j1.g(new C0299i[]{c0299i3}, true)));
            }
        }
        final q1.g gVar = new q1.g();
        for (List list2 : arrayList2) {
            K kB = this.f2840r.b(((C0299i) j1.j.o0(list2)).f2496b.f2548a);
            final q1.h hVar2 = new q1.h();
            this.f2842t = new p1.l() { // from class: i0.i
                @Override // p1.l
                public final Object c(Object obj2) {
                    List listSubList;
                    C0299i c0299i4 = (C0299i) obj2;
                    q1.d.e(c0299i4, "entry");
                    gVar.f3731a = true;
                    ArrayList arrayList4 = arrayList;
                    int iIndexOf = arrayList4.indexOf(c0299i4);
                    if (iIndexOf != -1) {
                        q1.h hVar3 = hVar2;
                        int i3 = iIndexOf + 1;
                        listSubList = arrayList4.subList(hVar3.f3732a, i3);
                        hVar3.f3732a = i3;
                    } else {
                        listSubList = s.f2945a;
                    }
                    this.a(c0299i4.f2496b, bundle, c0299i4, listSubList);
                    return i1.g.f2869c;
                }
            };
            kB.d(list2, c0284a);
            this.f2842t = null;
        }
        return gVar.f3731a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0383 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v3, types: [f0.v, f0.w] */
    /* JADX WARN: Type inference failed for: r12v5, types: [f0.w, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p(f0.w r33, android.os.Bundle r34) {
        /*
            Method dump skipped, instruction units count: 1537
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i0.j.p(f0.w, android.os.Bundle):void");
    }

    public final void q(C0299i c0299i) {
        q1.d.e(c0299i, "child");
        C0299i c0299i2 = (C0299i) this.i.remove(c0299i);
        if (c0299i2 == null) {
            return;
        }
        LinkedHashMap linkedHashMap = this.f2832j;
        a aVar = (a) linkedHashMap.get(c0299i2);
        Integer numValueOf = aVar != null ? Integer.valueOf(aVar.f2800a.decrementAndGet()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            n nVar = (n) this.f2841s.get(this.f2840r.b(c0299i2.f2496b.f2548a));
            if (nVar != null) {
                nVar.c(c0299i2);
            }
            linkedHashMap.remove(c0299i2);
        }
    }

    public final void r() {
        a aVar;
        A0.c cVar;
        Set set;
        ArrayList<C0299i> arrayListZ0 = j1.j.z0(this.f2830f);
        if (arrayListZ0.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(new j1.g(new v[]{((C0299i) j1.j.r0(arrayListZ0)).f2496b}, true));
        ArrayList arrayList2 = new ArrayList();
        if (j1.j.r0(arrayList) instanceof InterfaceC0296f) {
            Iterator it = j1.j.v0(arrayListZ0).iterator();
            while (it.hasNext()) {
                v vVar = ((C0299i) it.next()).f2496b;
                arrayList2.add(vVar);
                if (!(vVar instanceof InterfaceC0296f) && !(vVar instanceof w)) {
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        for (C0299i c0299i : j1.j.v0(arrayListZ0)) {
            EnumC0258o enumC0258o = c0299i.h.f2809k;
            v vVar2 = c0299i.f2496b;
            v vVar3 = (v) j1.j.p0(arrayList);
            EnumC0258o enumC0258o2 = EnumC0258o.f1783e;
            EnumC0258o enumC0258o3 = EnumC0258o.d;
            if (vVar3 != null && vVar3.f2549b.f2850a == vVar2.f2549b.f2850a) {
                if (enumC0258o != enumC0258o2) {
                    n nVar = (n) this.f2841s.get(this.f2840r.b(c0299i.f2496b.f2548a));
                    if (q1.d.a((nVar == null || (cVar = nVar.f2513f) == null || (set = (Set) ((y1.c) ((y1.a) cVar.f213b)).a()) == null) ? null : Boolean.valueOf(set.contains(c0299i)), Boolean.TRUE) || ((aVar = (a) this.f2832j.get(c0299i)) != null && aVar.f2800a.get() == 0)) {
                        map.put(c0299i, enumC0258o3);
                    } else {
                        map.put(c0299i, enumC0258o2);
                    }
                }
                v vVar4 = (v) j1.j.p0(arrayList2);
                if (vVar4 != null && vVar4.f2549b.f2850a == vVar2.f2549b.f2850a) {
                    p.m0(arrayList2);
                }
                p.m0(arrayList);
                w wVar = vVar2.f2550c;
                if (wVar != null) {
                    arrayList.add(wVar);
                }
            } else if (arrayList2.isEmpty() || vVar2.f2549b.f2850a != ((v) j1.j.o0(arrayList2)).f2549b.f2850a) {
                c0299i.e(EnumC0258o.f1782c);
            } else {
                v vVar5 = (v) p.m0(arrayList2);
                if (enumC0258o == enumC0258o2) {
                    c0299i.e(enumC0258o3);
                } else if (enumC0258o != enumC0258o3) {
                    map.put(c0299i, enumC0258o3);
                }
                w wVar2 = vVar5.f2550c;
                if (wVar2 != null && !arrayList2.contains(wVar2)) {
                    arrayList2.add(wVar2);
                }
            }
        }
        for (C0299i c0299i2 : arrayListZ0) {
            EnumC0258o enumC0258o4 = (EnumC0258o) map.get(c0299i2);
            if (enumC0258o4 != null) {
                c0299i2.e(enumC0258o4);
            } else {
                c0299i2.h.b();
            }
        }
    }
}
