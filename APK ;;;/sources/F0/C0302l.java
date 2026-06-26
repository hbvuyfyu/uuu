package f0;

import L.C0187q;
import java.util.Iterator;

/* JADX INFO: renamed from: f0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0302l implements p1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2506c;

    public /* synthetic */ C0302l(Object obj, int i, Object obj2) {
        this.f2504a = i;
        this.f2505b = obj;
        this.f2506c = obj2;
    }

    @Override // p1.l
    public final Object c(Object obj) {
        Object obj2 = this.f2505b;
        Object obj3 = this.f2506c;
        switch (this.f2504a) {
            case 0:
                C0285B c0285b = (C0285B) obj;
                q1.d.e(c0285b, "$this$navOptions");
                C0187q c0187q = c0285b.f2454a;
                c0187q.f559a = 0;
                c0187q.f560b = 0;
                v vVar = (v) obj2;
                if (vVar instanceof w) {
                    int i = v.f2547f;
                    Iterator it = w1.f.y(vVar, new C0291a(3)).iterator();
                    while (true) {
                        y yVar = (y) obj3;
                        if (it.hasNext()) {
                            v vVar2 = (v) it.next();
                            v vVarF = yVar.f2555b.f();
                            if (q1.d.a(vVar2, vVarF != null ? vVarF.f2550c : null)) {
                            }
                        } else {
                            int i2 = w.h;
                            c0285b.d = U.t.r(yVar.f2555b.g()).f2549b.f2850a;
                            c0285b.f2457e = true;
                        }
                    }
                }
                return i1.g.f2869c;
            default:
                C0299i c0299i = (C0299i) obj;
                q1.d.e(c0299i, "backStackEntry");
                v vVar3 = c0299i.f2496b;
                if (vVar3 == null) {
                    vVar3 = null;
                }
                if (vVar3 == null) {
                    return null;
                }
                i0.d dVar = c0299i.h;
                K k2 = (K) obj2;
                v vVarC = k2.c(vVar3, dVar.a(), (C0284A) obj3);
                if (vVarC == null) {
                    return null;
                }
                return vVarC.equals(vVar3) ? c0299i : k2.b().b(vVarC, vVarC.a(dVar.a()));
        }
    }
}
