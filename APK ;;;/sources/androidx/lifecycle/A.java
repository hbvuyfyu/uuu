package androidx.lifecycle;

import android.os.Looper;
import java.util.Map;
import m.C0440a;

/* JADX INFO: loaded from: classes2.dex */
public class A {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f1729j = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1730a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n.f f1731b = new n.f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1732c = 0;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f1733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Object f1734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1735g;
    public boolean h;
    public boolean i;

    public A() {
        Object obj = f1729j;
        this.f1734f = obj;
        this.f1733e = obj;
        this.f1735g = -1;
    }

    public static void a(String str) {
        ((C0440a) C0440a.x().f3409c).getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(D.f.d("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(z zVar) {
        if (zVar.f1799b) {
            if (!zVar.e()) {
                zVar.b(false);
                return;
            }
            int i = zVar.f1800c;
            int i2 = this.f1735g;
            if (i >= i2) {
                return;
            }
            zVar.f1800c = i2;
            zVar.f1798a.a(this.f1733e);
        }
    }

    public final void c(z zVar) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (zVar != null) {
                b(zVar);
                zVar = null;
            } else {
                n.f fVar = this.f1731b;
                fVar.getClass();
                n.d dVar = new n.d(fVar);
                fVar.f3425c.put(dVar, Boolean.FALSE);
                while (dVar.hasNext()) {
                    b((z) ((Map.Entry) dVar.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(InterfaceC0262t interfaceC0262t, B b2) {
        Object obj;
        a("observe");
        if (interfaceC0262t.d().f1790c == EnumC0258o.f1780a) {
            return;
        }
        y yVar = new y(this, interfaceC0262t, b2);
        n.f fVar = this.f1731b;
        n.c cVarA = fVar.a(b2);
        if (cVarA != null) {
            obj = cVarA.f3418b;
        } else {
            n.c cVar = new n.c(b2, yVar);
            fVar.d++;
            n.c cVar2 = fVar.f3424b;
            if (cVar2 == null) {
                fVar.f3423a = cVar;
                fVar.f3424b = cVar;
            } else {
                cVar2.f3419c = cVar;
                cVar.d = cVar2;
                fVar.f3424b = cVar;
            }
            obj = null;
        }
        z zVar = (z) obj;
        if (zVar != null && !zVar.d(interfaceC0262t)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (zVar != null) {
            return;
        }
        interfaceC0262t.d().a(yVar);
    }

    public final void e(Object obj) {
        a("setValue");
        this.f1735g++;
        this.f1733e = obj;
        c(null);
    }
}
