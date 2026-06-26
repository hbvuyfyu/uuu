package f0;

import L.C0187q;
import android.os.Bundle;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f2477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2478b;

    public abstract v a();

    public final n b() {
        n nVar = this.f2477a;
        if (nVar != null) {
            return nVar;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached");
    }

    public v c(v vVar, Bundle bundle, C0284A c0284a) {
        return vVar;
    }

    public void d(List list, C0284A c0284a) {
        w1.c cVar = new w1.c(new j1.q(1, new w1.h(new j1.q(0, list), new C0302l(this, 1, c0284a), 1)));
        while (cVar.hasNext()) {
            b().g((C0299i) cVar.next());
        }
    }

    public void e(n nVar) {
        this.f2477a = nVar;
        this.f2478b = true;
    }

    public void f(C0299i c0299i) {
        v vVar = c0299i.f2496b;
        if (vVar == null) {
            vVar = null;
        }
        if (vVar == null) {
            return;
        }
        C0285B c0285b = new C0285B();
        c0285b.f2455b = true;
        boolean z2 = c0285b.f2455b;
        C0187q c0187q = c0285b.f2454a;
        c(vVar, null, new C0284A(z2, c0285b.f2456c, c0285b.d, false, c0285b.f2457e, c0187q.f559a, c0187q.f560b, -1, -1));
        b().d(c0299i);
    }

    public void g(Bundle bundle) {
    }

    public Bundle h() {
        return null;
    }

    public void i(C0299i c0299i, boolean z2) {
        List list = (List) ((y1.c) ((y1.a) b().f2512e.f213b)).a();
        if (!list.contains(c0299i)) {
            throw new IllegalStateException(("popBackStack was called with " + c0299i + " which does not exist in back stack " + list).toString());
        }
        ListIterator listIterator = list.listIterator(list.size());
        C0299i c0299i2 = null;
        while (j()) {
            c0299i2 = (C0299i) listIterator.previous();
            if (q1.d.a(c0299i2, c0299i)) {
                break;
            }
        }
        if (c0299i2 != null) {
            b().e(c0299i2, z2);
        }
    }

    public boolean j() {
        return true;
    }
}
