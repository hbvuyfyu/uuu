package androidx.lifecycle;

import android.os.Looper;
import android.support.v4.app.NotificationCompat;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import m.C0440a;
import n.C0443a;

/* JADX INFO: renamed from: androidx.lifecycle.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0264v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0443a f1789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EnumC0258o f1790c;
    public final WeakReference d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1792f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1793g;
    public final ArrayList h;
    public final y1.c i;

    public C0264v(InterfaceC0262t interfaceC0262t) {
        new AtomicReference(null);
        this.f1788a = true;
        this.f1789b = new C0443a();
        EnumC0258o enumC0258o = EnumC0258o.f1781b;
        this.f1790c = enumC0258o;
        this.h = new ArrayList();
        this.d = new WeakReference(interfaceC0262t);
        this.i = new y1.c(enumC0258o);
    }

    public final void a(InterfaceC0261s interfaceC0261s) {
        r c0250g;
        Object obj;
        InterfaceC0262t interfaceC0262t;
        ArrayList arrayList = this.h;
        q1.d.e(interfaceC0261s, "observer");
        c("addObserver");
        EnumC0258o enumC0258o = this.f1790c;
        EnumC0258o enumC0258o2 = EnumC0258o.f1780a;
        if (enumC0258o != enumC0258o2) {
            enumC0258o2 = EnumC0258o.f1781b;
        }
        C0263u c0263u = new C0263u();
        HashMap map = AbstractC0265w.f1794a;
        boolean z2 = interfaceC0261s instanceof r;
        boolean z3 = interfaceC0261s instanceof U.j;
        if (z2 && z3) {
            c0250g = new C0250g((U.j) interfaceC0261s, (r) interfaceC0261s);
        } else if (z3) {
            c0250g = new C0250g((U.j) interfaceC0261s, (r) null);
        } else if (z2) {
            c0250g = (r) interfaceC0261s;
        } else {
            Class<?> cls = interfaceC0261s.getClass();
            if (AbstractC0265w.b(cls) == 2) {
                Object obj2 = AbstractC0265w.f1795b.get(cls);
                q1.d.b(obj2);
                List list = (List) obj2;
                if (list.size() == 1) {
                    AbstractC0265w.a((Constructor) list.get(0), interfaceC0261s);
                    throw null;
                }
                int size = list.size();
                InterfaceC0252i[] interfaceC0252iArr = new InterfaceC0252i[size];
                if (size > 0) {
                    AbstractC0265w.a((Constructor) list.get(0), interfaceC0261s);
                    throw null;
                }
                c0250g = new C0248e(i, interfaceC0252iArr);
            } else {
                c0250g = new C0250g(interfaceC0261s);
            }
        }
        c0263u.f1787b = c0250g;
        c0263u.f1786a = enumC0258o2;
        C0443a c0443a = this.f1789b;
        n.c cVarA = c0443a.a(interfaceC0261s);
        if (cVarA != null) {
            obj = cVarA.f3418b;
        } else {
            HashMap map2 = c0443a.f3413e;
            n.c cVar = new n.c(interfaceC0261s, c0263u);
            c0443a.d++;
            n.c cVar2 = c0443a.f3424b;
            if (cVar2 == null) {
                c0443a.f3423a = cVar;
                c0443a.f3424b = cVar;
            } else {
                cVar2.f3419c = cVar;
                cVar.d = cVar2;
                c0443a.f3424b = cVar;
            }
            map2.put(interfaceC0261s, cVar);
            obj = null;
        }
        if (((C0263u) obj) == null && (interfaceC0262t = (InterfaceC0262t) this.d.get()) != null) {
            i = (this.f1791e != 0 || this.f1792f) ? 1 : 0;
            EnumC0258o enumC0258oB = b(interfaceC0261s);
            this.f1791e++;
            while (c0263u.f1786a.compareTo(enumC0258oB) < 0 && this.f1789b.f3413e.containsKey(interfaceC0261s)) {
                arrayList.add(c0263u.f1786a);
                C0255l c0255l = EnumC0257n.Companion;
                EnumC0258o enumC0258o3 = c0263u.f1786a;
                c0255l.getClass();
                q1.d.e(enumC0258o3, "state");
                int iOrdinal = enumC0258o3.ordinal();
                EnumC0257n enumC0257n = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? null : EnumC0257n.ON_RESUME : EnumC0257n.ON_START : EnumC0257n.ON_CREATE;
                if (enumC0257n == null) {
                    throw new IllegalStateException("no event up from " + c0263u.f1786a);
                }
                c0263u.a(interfaceC0262t, enumC0257n);
                arrayList.remove(arrayList.size() - 1);
                enumC0258oB = b(interfaceC0261s);
            }
            if (i == 0) {
                h();
            }
            this.f1791e--;
        }
    }

    public final EnumC0258o b(InterfaceC0261s interfaceC0261s) {
        HashMap map = this.f1789b.f3413e;
        n.c cVar = map.containsKey(interfaceC0261s) ? ((n.c) map.get(interfaceC0261s)).d : null;
        EnumC0258o enumC0258o = cVar != null ? ((C0263u) cVar.f3418b).f1786a : null;
        ArrayList arrayList = this.h;
        EnumC0258o enumC0258o2 = arrayList.isEmpty() ? null : (EnumC0258o) arrayList.get(arrayList.size() - 1);
        EnumC0258o enumC0258o3 = this.f1790c;
        q1.d.e(enumC0258o3, "state1");
        if (enumC0258o == null || enumC0258o.compareTo(enumC0258o3) >= 0) {
            enumC0258o = enumC0258o3;
        }
        return (enumC0258o2 == null || enumC0258o2.compareTo(enumC0258o) >= 0) ? enumC0258o : enumC0258o2;
    }

    public final void c(String str) {
        if (this.f1788a) {
            ((C0440a) C0440a.x().f3409c).getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(D.f.d("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void d(EnumC0257n enumC0257n) {
        q1.d.e(enumC0257n, NotificationCompat.CATEGORY_EVENT);
        c("handleLifecycleEvent");
        e(enumC0257n.a());
    }

    public final void e(EnumC0258o enumC0258o) {
        if (this.f1790c == enumC0258o) {
            return;
        }
        InterfaceC0262t interfaceC0262t = (InterfaceC0262t) this.d.get();
        EnumC0258o enumC0258o2 = this.f1790c;
        q1.d.e(enumC0258o2, "current");
        q1.d.e(enumC0258o, "next");
        EnumC0258o enumC0258o3 = EnumC0258o.f1781b;
        EnumC0258o enumC0258o4 = EnumC0258o.f1780a;
        if (enumC0258o2 == enumC0258o3 && enumC0258o == enumC0258o4) {
            throw new IllegalStateException(("State must be at least '" + EnumC0258o.f1782c + "' to be moved to '" + enumC0258o + "' in component " + interfaceC0262t).toString());
        }
        if (enumC0258o2 == enumC0258o4 && enumC0258o2 != enumC0258o) {
            throw new IllegalStateException(("State is '" + enumC0258o4 + "' and cannot be moved to `" + enumC0258o + "` in component " + interfaceC0262t).toString());
        }
        this.f1790c = enumC0258o;
        if (this.f1792f || this.f1791e != 0) {
            this.f1793g = true;
            return;
        }
        this.f1792f = true;
        h();
        this.f1792f = false;
        if (this.f1790c == enumC0258o4) {
            this.f1789b = new C0443a();
        }
    }

    public final void f(InterfaceC0261s interfaceC0261s) {
        q1.d.e(interfaceC0261s, "observer");
        c("removeObserver");
        this.f1789b.b(interfaceC0261s);
    }

    public final void g(EnumC0258o enumC0258o) {
        q1.d.e(enumC0258o, "state");
        c("setCurrentState");
        e(enumC0258o);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        r12.f1793g = false;
        r12.i.b(r12.f1790c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h() {
        /*
            Method dump skipped, instruction units count: 415
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.C0264v.h():void");
    }
}
