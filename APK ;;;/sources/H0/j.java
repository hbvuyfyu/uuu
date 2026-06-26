package h0;

import U.t;
import Y.AbstractComponentCallbacksC0222x;
import Y.C0200a;
import Y.C0220v;
import Y.P;
import Y.S;
import Y.W;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.B;
import androidx.lifecycle.Q;
import androidx.lifecycle.V;
import c0.C0276a;
import c0.C0279d;
import f0.C0284A;
import f0.C0291a;
import f0.C0299i;
import f0.J;
import f0.K;
import f0.r;
import f0.v;
import j1.p;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
@J("fragment")
public class j extends K {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f2781c;
    public final S d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashSet f2783f = new LinkedHashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f2784g = new ArrayList();
    public final C0321e h = new C0321e(0, this);
    public final r i = new r(2, this);

    public static final class a extends Q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WeakReference f2785b;

        @Override // androidx.lifecycle.Q
        public final void b() {
            WeakReference weakReference = this.f2785b;
            if (weakReference == null) {
                C0220v c0220v = new C0220v("lateinit property completeTransition has not been initialized");
                q1.d.f(c0220v, q1.d.class.getName());
                throw c0220v;
            }
            p1.a aVar = (p1.a) weakReference.get();
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    public j(Context context, S s2, int i) {
        this.f2781c = context;
        this.d = s2;
        this.f2782e = i;
    }

    public static void k(j jVar, String str, int i) {
        int iH0;
        int i2 = 0;
        boolean z2 = (i & 2) == 0;
        boolean z3 = (i & 4) != 0;
        ArrayList arrayList = jVar.f2784g;
        if (z3) {
            q1.d.e(arrayList, "<this>");
            int iH02 = j1.k.h0(arrayList);
            if (iH02 >= 0) {
                int i3 = 0;
                while (true) {
                    Object obj = arrayList.get(i2);
                    i1.d dVar = (i1.d) obj;
                    q1.d.e(dVar, "it");
                    if (!q1.d.a(dVar.f2860a, str)) {
                        if (i3 != i2) {
                            arrayList.set(i3, obj);
                        }
                        i3++;
                    }
                    if (i2 == iH02) {
                        break;
                    } else {
                        i2++;
                    }
                }
                i2 = i3;
            }
            if (i2 < arrayList.size() && i2 <= (iH0 = j1.k.h0(arrayList))) {
                while (true) {
                    arrayList.remove(iH0);
                    if (iH0 == i2) {
                        break;
                    } else {
                        iH0--;
                    }
                }
            }
        }
        arrayList.add(new i1.d(str, Boolean.valueOf(z2)));
    }

    public static boolean n() {
        return Log.isLoggable("FragmentManager", 2) || Log.isLoggable("FragmentNavigator", 2);
    }

    @Override // f0.K
    public final v a() {
        return new k(this);
    }

    @Override // f0.K
    public final void d(List list, C0284A c0284a) {
        S s2 = this.d;
        if (s2.M()) {
            Log.i("FragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0299i c0299i = (C0299i) it.next();
            boolean zIsEmpty = ((List) ((y1.c) ((y1.a) b().f2512e.f213b)).a()).isEmpty();
            if (c0284a == null || zIsEmpty || !c0284a.f2449b || !this.f2783f.remove(c0299i.f2499f)) {
                C0200a c0200aM = m(c0299i, c0284a);
                if (!zIsEmpty) {
                    C0299i c0299i2 = (C0299i) j1.j.s0((List) ((y1.c) ((y1.a) b().f2512e.f213b)).a());
                    if (c0299i2 != null) {
                        k(this, c0299i2.f2499f, 6);
                    }
                    String str = c0299i.f2499f;
                    k(this, str, 6);
                    if (!c0200aM.h) {
                        throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
                    }
                    c0200aM.f1247g = true;
                    c0200aM.i = str;
                }
                c0200aM.d(false);
                if (n()) {
                    Log.v("FragmentNavigator", "Calling pushWithTransition via navigate() on entry " + c0299i);
                }
                b().h(c0299i);
            } else {
                s2.w(new Y.Q(s2, c0299i.f2499f, 0), false);
                b().h(c0299i);
            }
        }
    }

    @Override // f0.K
    public final void e(final f0.n nVar) {
        this.f2477a = nVar;
        this.f2478b = true;
        if (n()) {
            Log.v("FragmentNavigator", "onAttach");
        }
        W w2 = new W() { // from class: h0.g
            @Override // Y.W
            public final void a(S s2, AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
                Object objPrevious;
                q1.d.e(s2, "<unused var>");
                q1.d.e(abstractComponentCallbacksC0222x, "fragment");
                f0.n nVar2 = nVar;
                List list = (List) ((y1.c) ((y1.a) nVar2.f2512e.f213b)).a();
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    } else {
                        objPrevious = listIterator.previous();
                        if (q1.d.a(((C0299i) objPrevious).f2499f, abstractComponentCallbacksC0222x.f1385y)) {
                            break;
                        }
                    }
                }
                C0299i c0299i = (C0299i) objPrevious;
                j jVar = this;
                jVar.getClass();
                if (j.n()) {
                    Log.v("FragmentNavigator", "Attaching fragment " + abstractComponentCallbacksC0222x + " associated with entry " + c0299i + " to FragmentManager " + jVar.d);
                }
                if (c0299i != null) {
                    final h hVar = new h(jVar, abstractComponentCallbacksC0222x, c0299i);
                    abstractComponentCallbacksC0222x.f1358P.d(abstractComponentCallbacksC0222x, new B() { // from class: h0.m
                        @Override // androidx.lifecycle.B
                        public final /* synthetic */ void a(Object obj) {
                            hVar.c(obj);
                        }

                        public final boolean equals(Object obj) {
                            if (!(obj instanceof B) || !(obj instanceof m)) {
                                return false;
                            }
                            return hVar.equals(hVar);
                        }

                        public final int hashCode() {
                            return hVar.hashCode();
                        }
                    });
                    abstractComponentCallbacksC0222x.f1356N.a(jVar.h);
                    jVar.l(abstractComponentCallbacksC0222x, c0299i, nVar2);
                }
            }
        };
        S s2 = this.d;
        s2.f1196n.add(w2);
        l lVar = new l(nVar, this);
        if (s2.f1194l == null) {
            s2.f1194l = new ArrayList();
        }
        s2.f1194l.add(lVar);
    }

    @Override // f0.K
    public final void f(C0299i c0299i) {
        S s2 = this.d;
        if (s2.M()) {
            Log.i("FragmentNavigator", "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state");
            return;
        }
        C0200a c0200aM = m(c0299i, null);
        List list = (List) ((y1.c) ((y1.a) b().f2512e.f213b)).a();
        if (list.size() > 1) {
            C0299i c0299i2 = (C0299i) j1.j.q0(list, j1.k.h0(list) - 1);
            if (c0299i2 != null) {
                k(this, c0299i2.f2499f, 6);
            }
            String str = c0299i.f2499f;
            k(this, str, 4);
            s2.w(new P(s2, str, -1), false);
            k(this, str, 2);
            if (!c0200aM.h) {
                throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
            }
            c0200aM.f1247g = true;
            c0200aM.i = str;
        }
        c0200aM.d(false);
        b().d(c0299i);
    }

    @Override // f0.K
    public final void g(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx-nav-fragment:navigator:savedIds");
        if (stringArrayList != null) {
            LinkedHashSet linkedHashSet = this.f2783f;
            linkedHashSet.clear();
            p.l0(stringArrayList, linkedHashSet);
        }
    }

    @Override // f0.K
    public final Bundle h() {
        LinkedHashSet linkedHashSet = this.f2783f;
        if (linkedHashSet.isEmpty()) {
            return null;
        }
        return Z0.i.f(new i1.d("androidx-nav-fragment:navigator:savedIds", new ArrayList(linkedHashSet)));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ad  */
    @Override // f0.K
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(f0.C0299i r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.j.i(f0.i, boolean):void");
    }

    public final void l(final AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x, final C0299i c0299i, final f0.n nVar) {
        q1.d.e(abstractComponentCallbacksC0222x, "fragment");
        V vC = abstractComponentCallbacksC0222x.c();
        C0279d c0279d = new C0279d(0);
        c0279d.a(q1.i.a(a.class), new C0291a(7));
        A0.c cVarB = c0279d.b();
        C0276a c0276a = C0276a.f1930b;
        q1.d.e(c0276a, "defaultCreationExtras");
        U.v vVar = new U.v(vC, cVarB, c0276a);
        q1.b bVarA = q1.i.a(a.class);
        String strS = t.s(bVarA);
        if (strS == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ((a) vVar.i(bVarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strS))).f2785b = new WeakReference(new p1.a(c0299i, nVar, this, abstractComponentCallbacksC0222x) { // from class: h0.i

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ f0.n f2778a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f2779b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ AbstractComponentCallbacksC0222x f2780c;

            {
                this.f2778a = nVar;
                this.f2779b = this;
                this.f2780c = abstractComponentCallbacksC0222x;
            }

            @Override // p1.a
            public final Object a() {
                f0.n nVar2 = this.f2778a;
                for (C0299i c0299i2 : (Iterable) ((y1.c) ((y1.a) nVar2.f2513f.f213b)).a()) {
                    this.f2779b.getClass();
                    if (j.n()) {
                        Log.v("FragmentNavigator", "Marking transition complete for entry " + c0299i2 + " due to fragment " + this.f2780c + " viewmodel being cleared");
                    }
                    nVar2.c(c0299i2);
                }
                return i1.g.f2869c;
            }
        });
    }

    public final C0200a m(C0299i c0299i, C0284A c0284a) {
        v vVar = c0299i.f2496b;
        q1.d.c(vVar, "null cannot be cast to non-null type androidx.navigation.fragment.FragmentNavigator.Destination");
        Bundle bundleA = c0299i.h.a();
        String str = ((k) vVar).f2786g;
        if (str == null) {
            throw new IllegalStateException("Fragment class was not set");
        }
        char cCharAt = str.charAt(0);
        Context context = this.f2781c;
        if (cCharAt == '.') {
            str = context.getPackageName() + str;
        }
        S s2 = this.d;
        Y.K kE = s2.E();
        context.getClassLoader();
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222xA = kE.a(str);
        q1.d.d(abstractComponentCallbacksC0222xA, "instantiate(...)");
        abstractComponentCallbacksC0222xA.K(bundleA);
        C0200a c0200a = new C0200a(s2);
        int i = c0284a != null ? c0284a.f2452f : -1;
        int i2 = c0284a != null ? c0284a.f2453g : -1;
        int i3 = c0284a != null ? c0284a.h : -1;
        int i4 = c0284a != null ? c0284a.i : -1;
        if (i != -1 || i2 != -1 || i3 != -1 || i4 != -1) {
            if (i == -1) {
                i = 0;
            }
            if (i2 == -1) {
                i2 = 0;
            }
            if (i3 == -1) {
                i3 = 0;
            }
            int i5 = i4 != -1 ? i4 : 0;
            c0200a.f1243b = i;
            c0200a.f1244c = i2;
            c0200a.d = i3;
            c0200a.f1245e = i5;
        }
        int i6 = this.f2782e;
        if (i6 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        c0200a.e(i6, abstractComponentCallbacksC0222xA, c0299i.f2499f, 2);
        c0200a.g(abstractComponentCallbacksC0222xA);
        c0200a.f1254p = true;
        return c0200a;
    }
}
