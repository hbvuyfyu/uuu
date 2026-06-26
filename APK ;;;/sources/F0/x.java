package f0;

import android.os.Bundle;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@J("navigation")
public class x extends K {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final L f2553c;

    public x(L l2) {
        q1.d.e(l2, "navigatorProvider");
        this.f2553c = l2;
    }

    @Override // f0.K
    public final v a() {
        return new w(this);
    }

    @Override // f0.K
    public final void d(List list, C0284A c0284a) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0299i c0299i = (C0299i) it.next();
            v vVar = c0299i.f2496b;
            q1.d.c(vVar, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            w wVar = (w) vVar;
            Bundle bundleA = c0299i.h.a();
            i0.e eVar = wVar.f2552g;
            int i = eVar.f2810a;
            if (i == 0) {
                i0.l lVar = wVar.f2549b;
                String strValueOf = (String) lVar.f2852c;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(lVar.f2850a);
                }
                q1.d.e(strValueOf, "superName");
                if (((w) eVar.f2812c).f2549b.f2850a == 0) {
                    strValueOf = "the root navigation";
                }
                throw new IllegalStateException("no start destination defined via app:startDestination for ".concat(strValueOf).toString());
            }
            v vVar2 = (v) ((o.k) eVar.d).b(i);
            if (vVar2 == null) {
                if (eVar.f2811b == null) {
                    eVar.f2811b = String.valueOf(eVar.f2810a);
                }
                String str = eVar.f2811b;
                q1.d.b(str);
                throw new IllegalArgumentException(D.f.d("navigation destination ", str, " is not a direct child of this NavGraph"));
            }
            this.f2553c.b(vVar2.f2548a).d(U.t.M(b().b(vVar2, vVar2.a(bundleA))), c0284a);
        }
    }
}
