package h0;

import Y.AbstractComponentCallbacksC0222x;
import Y.C0200a;
import Y.DialogInterfaceOnCancelListenerC0215p;
import Y.S;
import Y.W;
import android.content.Context;
import android.util.Log;
import androidx.lifecycle.C0264v;
import f0.C0284A;
import f0.C0299i;
import f0.J;
import f0.K;
import f0.v;
import j1.z;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Set;
import o0.C0470a;

/* JADX INFO: renamed from: h0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@J("dialog")
public final class C0320d extends K {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f2765c;
    public final S d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f2766e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0470a f2767f = new C0470a(3, this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashMap f2768g = new LinkedHashMap();

    public C0320d(Context context, S s2) {
        this.f2765c = context;
        this.d = s2;
    }

    @Override // f0.K
    public final v a() {
        return new C0318b(this);
    }

    @Override // f0.K
    public final void d(List list, C0284A c0284a) {
        S s2 = this.d;
        if (s2.M()) {
            Log.i("DialogFragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0299i c0299i = (C0299i) it.next();
            DialogInterfaceOnCancelListenerC0215p dialogInterfaceOnCancelListenerC0215pK = k(c0299i);
            dialogInterfaceOnCancelListenerC0215pK.f1325j0 = false;
            dialogInterfaceOnCancelListenerC0215pK.f1326k0 = true;
            C0200a c0200a = new C0200a(s2);
            c0200a.f1254p = true;
            c0200a.e(0, dialogInterfaceOnCancelListenerC0215pK, c0299i.f2499f, 1);
            c0200a.d(false);
            C0299i c0299i2 = (C0299i) j1.j.s0((List) ((y1.c) ((y1.a) b().f2512e.f213b)).a());
            boolean zN0 = j1.j.n0((Iterable) ((y1.c) ((y1.a) b().f2513f.f213b)).a(), c0299i2);
            b().h(c0299i);
            if (c0299i2 != null && !zN0) {
                b().c(c0299i2);
            }
        }
    }

    @Override // f0.K
    public final void e(f0.n nVar) {
        C0264v c0264v;
        this.f2477a = nVar;
        this.f2478b = true;
        Iterator it = ((List) ((y1.c) ((y1.a) nVar.f2512e.f213b)).a()).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            S s2 = this.d;
            if (!zHasNext) {
                s2.f1196n.add(new W() { // from class: h0.a
                    @Override // Y.W
                    public final void a(S s3, AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
                        q1.d.e(s3, "<unused var>");
                        q1.d.e(abstractComponentCallbacksC0222x, "childFragment");
                        C0320d c0320d = this.f2762a;
                        LinkedHashSet linkedHashSet = c0320d.f2766e;
                        String str = abstractComponentCallbacksC0222x.f1385y;
                        if ((linkedHashSet instanceof r1.a) && !(linkedHashSet instanceof r1.b)) {
                            q1.k.b(linkedHashSet, "kotlin.collections.MutableCollection");
                            throw null;
                        }
                        if (linkedHashSet.remove(str)) {
                            abstractComponentCallbacksC0222x.f1356N.a(c0320d.f2767f);
                        }
                        LinkedHashMap linkedHashMap = c0320d.f2768g;
                        String str2 = abstractComponentCallbacksC0222x.f1385y;
                        q1.k.a(linkedHashMap);
                        linkedHashMap.remove(str2);
                    }
                });
                return;
            }
            C0299i c0299i = (C0299i) it.next();
            DialogInterfaceOnCancelListenerC0215p dialogInterfaceOnCancelListenerC0215p = (DialogInterfaceOnCancelListenerC0215p) s2.C(c0299i.f2499f);
            if (dialogInterfaceOnCancelListenerC0215p == null || (c0264v = dialogInterfaceOnCancelListenerC0215p.f1356N) == null) {
                this.f2766e.add(c0299i.f2499f);
            } else {
                c0264v.a(this.f2767f);
            }
        }
    }

    @Override // f0.K
    public final void f(C0299i c0299i) {
        S s2 = this.d;
        if (s2.M()) {
            Log.i("DialogFragmentNavigator", "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state");
            return;
        }
        LinkedHashMap linkedHashMap = this.f2768g;
        String str = c0299i.f2499f;
        DialogInterfaceOnCancelListenerC0215p dialogInterfaceOnCancelListenerC0215p = (DialogInterfaceOnCancelListenerC0215p) linkedHashMap.get(str);
        if (dialogInterfaceOnCancelListenerC0215p == null) {
            AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222xC = s2.C(str);
            dialogInterfaceOnCancelListenerC0215p = abstractComponentCallbacksC0222xC instanceof DialogInterfaceOnCancelListenerC0215p ? (DialogInterfaceOnCancelListenerC0215p) abstractComponentCallbacksC0222xC : null;
        }
        if (dialogInterfaceOnCancelListenerC0215p != null) {
            dialogInterfaceOnCancelListenerC0215p.f1356N.f(this.f2767f);
            dialogInterfaceOnCancelListenerC0215p.L(false, false);
        }
        DialogInterfaceOnCancelListenerC0215p dialogInterfaceOnCancelListenerC0215pK = k(c0299i);
        dialogInterfaceOnCancelListenerC0215pK.f1325j0 = false;
        dialogInterfaceOnCancelListenerC0215pK.f1326k0 = true;
        C0200a c0200a = new C0200a(s2);
        c0200a.f1254p = true;
        c0200a.e(0, dialogInterfaceOnCancelListenerC0215pK, str, 1);
        c0200a.d(false);
        f0.n nVarB = b();
        List list = (List) ((y1.c) ((y1.a) nVarB.f2512e.f213b)).a();
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            C0299i c0299i2 = (C0299i) listIterator.previous();
            if (q1.d.a(c0299i2.f2499f, str)) {
                y1.c cVar = nVarB.f2511c;
                cVar.b(z.h0(z.h0((Set) cVar.a(), c0299i2), c0299i));
                nVarB.d(c0299i);
                return;
            }
        }
        throw new NoSuchElementException("List contains no element matching the predicate.");
    }

    @Override // f0.K
    public final void i(C0299i c0299i, boolean z2) {
        S s2 = this.d;
        if (s2.M()) {
            Log.i("DialogFragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List list = (List) ((y1.c) ((y1.a) b().f2512e.f213b)).a();
        int iIndexOf = list.indexOf(c0299i);
        Iterator it = j1.j.v0(list.subList(iIndexOf, list.size())).iterator();
        while (it.hasNext()) {
            AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222xC = s2.C(((C0299i) it.next()).f2499f);
            if (abstractComponentCallbacksC0222xC != null) {
                ((DialogInterfaceOnCancelListenerC0215p) abstractComponentCallbacksC0222xC).L(false, false);
            }
        }
        l(iIndexOf, c0299i, z2);
    }

    public final DialogInterfaceOnCancelListenerC0215p k(C0299i c0299i) {
        v vVar = c0299i.f2496b;
        q1.d.c(vVar, "null cannot be cast to non-null type androidx.navigation.fragment.DialogFragmentNavigator.Destination");
        C0318b c0318b = (C0318b) vVar;
        String str = c0318b.f2763g;
        if (str == null) {
            throw new IllegalStateException("DialogFragment class was not set");
        }
        char cCharAt = str.charAt(0);
        Context context = this.f2765c;
        if (cCharAt == '.') {
            str = context.getPackageName() + str;
        }
        Y.K kE = this.d.E();
        context.getClassLoader();
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222xA = kE.a(str);
        q1.d.d(abstractComponentCallbacksC0222xA, "instantiate(...)");
        if (DialogInterfaceOnCancelListenerC0215p.class.isAssignableFrom(abstractComponentCallbacksC0222xA.getClass())) {
            DialogInterfaceOnCancelListenerC0215p dialogInterfaceOnCancelListenerC0215p = (DialogInterfaceOnCancelListenerC0215p) abstractComponentCallbacksC0222xA;
            dialogInterfaceOnCancelListenerC0215p.K(c0299i.h.a());
            dialogInterfaceOnCancelListenerC0215p.f1356N.a(this.f2767f);
            this.f2768g.put(c0299i.f2499f, dialogInterfaceOnCancelListenerC0215p);
            return dialogInterfaceOnCancelListenerC0215p;
        }
        StringBuilder sb = new StringBuilder("Dialog destination ");
        String str2 = c0318b.f2763g;
        if (str2 == null) {
            throw new IllegalStateException("DialogFragment class was not set");
        }
        sb.append(str2);
        sb.append(" is not an instance of DialogFragment");
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public final void l(int i, C0299i c0299i, boolean z2) {
        C0299i c0299i2 = (C0299i) j1.j.q0((List) ((y1.c) ((y1.a) b().f2512e.f213b)).a(), i - 1);
        boolean zN0 = j1.j.n0((Iterable) ((y1.c) ((y1.a) b().f2513f.f213b)).a(), c0299i2);
        b().f(c0299i, z2);
        if (c0299i2 == null || zN0) {
            return;
        }
        b().c(c0299i2);
    }
}
