package o0;

import C.j;
import D.f;
import Y.AbstractComponentCallbacksC0222x;
import Y.DialogInterfaceOnCancelListenerC0215p;
import a.AbstractActivityC0234j;
import a.AbstractC0231g;
import a.v;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.EnumC0257n;
import androidx.lifecycle.InterfaceC0262t;
import androidx.lifecycle.L;
import androidx.lifecycle.Q;
import androidx.lifecycle.V;
import androidx.lifecycle.W;
import androidx.lifecycle.r;
import f0.C0299i;
import h0.AbstractC0319c;
import h0.C0320d;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: o0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0470a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3695b;

    public /* synthetic */ C0470a(int i, Object obj) {
        this.f3694a = i;
        this.f3695b = obj;
    }

    @Override // androidx.lifecycle.r
    public final void a(InterfaceC0262t interfaceC0262t, EnumC0257n enumC0257n) {
        View view;
        int iNextIndex;
        switch (this.f3694a) {
            case 0:
                if (enumC0257n != EnumC0257n.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                interfaceC0262t.d().f(this);
                InterfaceC0473d interfaceC0473d = (InterfaceC0473d) this.f3695b;
                Bundle bundleB = interfaceC0473d.b().b("androidx.savedstate.Restarter");
                if (bundleB == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleB.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                for (String str : stringArrayList) {
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str, false, C0470a.class.getClassLoader()).asSubclass(InterfaceC0471b.class);
                        q1.d.b(clsAsSubclass);
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(new Class[0]);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
                                q1.d.b(objNewInstance);
                                if (!(interfaceC0473d instanceof W)) {
                                    throw new IllegalStateException(("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: " + interfaceC0473d).toString());
                                }
                                V vC = ((W) interfaceC0473d).c();
                                j jVarB = interfaceC0473d.b();
                                vC.getClass();
                                LinkedHashMap linkedHashMap = vC.f1765a;
                                for (String str2 : new HashSet(linkedHashMap.keySet())) {
                                    q1.d.e(str2, "key");
                                    Q q2 = (Q) linkedHashMap.get(str2);
                                    if (q2 != null) {
                                        L.a(q2, jVarB, interfaceC0473d.d());
                                    }
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    jVarB.L();
                                }
                            } catch (Exception e2) {
                                throw new RuntimeException("Failed to instantiate " + str, e2);
                            }
                        } catch (NoSuchMethodException e3) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e3);
                        }
                    } catch (ClassNotFoundException e4) {
                        throw new RuntimeException(f.d("Class ", str, " wasn't found"), e4);
                    }
                }
                return;
            case 1:
                if (enumC0257n != EnumC0257n.ON_STOP || (view = ((AbstractComponentCallbacksC0222x) this.f3695b).f1349F) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
                return;
            case 2:
                if (enumC0257n != EnumC0257n.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                    return;
                }
                v vVar = ((AbstractActivityC0234j) this.f3695b).f1454g;
                OnBackInvokedDispatcher onBackInvokedDispatcherA = AbstractC0231g.a((AbstractActivityC0234j) interfaceC0262t);
                vVar.getClass();
                q1.d.e(onBackInvokedDispatcherA, "invoker");
                vVar.f1492e = onBackInvokedDispatcherA;
                vVar.b(vVar.f1494g);
                return;
            default:
                int i = AbstractC0319c.f2764a[enumC0257n.ordinal()];
                C0320d c0320d = (C0320d) this.f3695b;
                if (i == 1) {
                    DialogInterfaceOnCancelListenerC0215p dialogInterfaceOnCancelListenerC0215p = (DialogInterfaceOnCancelListenerC0215p) interfaceC0262t;
                    Iterable iterable = (Iterable) ((y1.c) ((y1.a) c0320d.b().f2512e.f213b)).a();
                    if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                        Iterator it = iterable.iterator();
                        while (it.hasNext()) {
                            if (q1.d.a(((C0299i) it.next()).f2499f, dialogInterfaceOnCancelListenerC0215p.f1385y)) {
                                return;
                            }
                        }
                    }
                    dialogInterfaceOnCancelListenerC0215p.L(false, false);
                    return;
                }
                Object obj = null;
                if (i == 2) {
                    DialogInterfaceOnCancelListenerC0215p dialogInterfaceOnCancelListenerC0215p2 = (DialogInterfaceOnCancelListenerC0215p) interfaceC0262t;
                    for (Object obj2 : (Iterable) ((y1.c) ((y1.a) c0320d.b().f2513f.f213b)).a()) {
                        if (q1.d.a(((C0299i) obj2).f2499f, dialogInterfaceOnCancelListenerC0215p2.f1385y)) {
                            obj = obj2;
                        }
                    }
                    C0299i c0299i = (C0299i) obj;
                    if (c0299i != null) {
                        c0320d.b().c(c0299i);
                        return;
                    }
                    return;
                }
                if (i != 3) {
                    if (i != 4) {
                        return;
                    }
                    DialogInterfaceOnCancelListenerC0215p dialogInterfaceOnCancelListenerC0215p3 = (DialogInterfaceOnCancelListenerC0215p) interfaceC0262t;
                    for (Object obj3 : (Iterable) ((y1.c) ((y1.a) c0320d.b().f2513f.f213b)).a()) {
                        if (q1.d.a(((C0299i) obj3).f2499f, dialogInterfaceOnCancelListenerC0215p3.f1385y)) {
                            obj = obj3;
                        }
                    }
                    C0299i c0299i2 = (C0299i) obj;
                    if (c0299i2 != null) {
                        c0320d.b().c(c0299i2);
                    }
                    dialogInterfaceOnCancelListenerC0215p3.f1356N.f(this);
                    return;
                }
                DialogInterfaceOnCancelListenerC0215p dialogInterfaceOnCancelListenerC0215p4 = (DialogInterfaceOnCancelListenerC0215p) interfaceC0262t;
                if (dialogInterfaceOnCancelListenerC0215p4.N().isShowing()) {
                    return;
                }
                List list = (List) ((y1.c) ((y1.a) c0320d.b().f2512e.f213b)).a();
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                    } else if (q1.d.a(((C0299i) listIterator.previous()).f2499f, dialogInterfaceOnCancelListenerC0215p4.f1385y)) {
                        iNextIndex = listIterator.nextIndex();
                    }
                }
                C0299i c0299i3 = (C0299i) j1.j.q0(list, iNextIndex);
                if (!q1.d.a(j1.j.s0(list), c0299i3)) {
                    Log.i("DialogFragmentNavigator", "Dialog " + dialogInterfaceOnCancelListenerC0215p4 + " was dismissed while it was not the top of the back stack, popping all dialogs above this dismissed dialog");
                }
                if (c0299i3 != null) {
                    c0320d.l(iNextIndex, c0299i3, false);
                    return;
                }
                return;
        }
    }
}
