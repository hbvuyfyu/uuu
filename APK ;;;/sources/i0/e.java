package i0;

import L.C0182l;
import android.os.Bundle;
import f0.C0299i;
import f0.u;
import f0.v;
import f0.w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import l.AbstractC0437z;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2812c;
    public final Cloneable d;

    public e(C0299i c0299i, int i) {
        this.f2811b = c0299i.f2499f;
        this.f2810a = i;
        d dVar = c0299i.h;
        this.f2812c = dVar.a();
        Bundle bundleF = Z0.i.f((i1.d[]) Arrays.copyOf(new i1.d[0], 0));
        this.d = bundleF;
        dVar.h.G(bundleF);
    }

    public v a(int i, v vVar, v vVar2, boolean z2) {
        o.k kVar = (o.k) this.d;
        v vVarA = (v) kVar.b(i);
        if (vVar2 != null) {
            if (q1.d.a(vVarA, vVar2) && q1.d.a(vVarA.f2550c, vVar2.f2550c)) {
                return vVarA;
            }
            vVarA = null;
        } else if (vVarA != null) {
            return vVarA;
        }
        w wVar = (w) this.f2812c;
        if (z2) {
            Iterator it = w1.f.x(new j1.c(1, kVar)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    vVarA = null;
                    break;
                }
                v vVar3 = (v) it.next();
                vVarA = (!(vVar3 instanceof w) || q1.d.a(vVar3, vVar)) ? null : ((w) vVar3).f2552g.a(i, wVar, vVar2, true);
                if (vVarA != null) {
                    break;
                }
            }
        }
        if (vVarA != null) {
            return vVarA;
        }
        w wVar2 = wVar.f2550c;
        if (wVar2 == null || wVar2.equals(vVar)) {
            return null;
        }
        w wVar3 = wVar.f2550c;
        q1.d.b(wVar3);
        return wVar3.f2552g.a(i, wVar, vVar2, z2);
    }

    public u b(u uVar, C0182l c0182l, boolean z2, v vVar) {
        u uVarH;
        q1.d.e(vVar, "lastVisited");
        ArrayList arrayList = new ArrayList();
        w wVar = (w) this.f2812c;
        Iterator it = wVar.iterator();
        while (true) {
            m mVar = (m) it;
            if (!mVar.hasNext()) {
                break;
            }
            v vVar2 = (v) mVar.next();
            uVarH = q1.d.a(vVar2, vVar) ? null : vVar2.d(c0182l);
            if (uVarH != null) {
                arrayList.add(uVarH);
            }
        }
        u uVar2 = (u) j1.j.t0(arrayList);
        w wVar2 = wVar.f2550c;
        if (wVar2 != null && z2 && !wVar2.equals(vVar)) {
            uVarH = wVar2.h(c0182l, wVar);
        }
        u[] uVarArr = {uVar, uVar2, uVarH};
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < 3; i++) {
            u uVar3 = uVarArr[i];
            if (uVar3 != null) {
                arrayList2.add(uVar3);
            }
        }
        return (u) j1.j.t0(arrayList2);
    }

    public e(w wVar) {
        q1.d.e(wVar, "graph");
        this.f2812c = wVar;
        this.d = new o.k(0);
    }

    public e(Bundle bundle) {
        q1.d.e(bundle, "state");
        String string = bundle.getString("nav-entry-state:id");
        if (string != null) {
            this.f2811b = string;
            this.f2810a = AbstractC0437z.j(bundle, "nav-entry-state:destination-id");
            Bundle bundle2 = bundle.getBundle("nav-entry-state:args");
            if (bundle2 != null) {
                this.f2812c = bundle2;
                Bundle bundle3 = bundle.getBundle("nav-entry-state:saved-state");
                if (bundle3 != null) {
                    this.d = bundle3;
                    return;
                } else {
                    AbstractC0437z.p("nav-entry-state:saved-state");
                    throw null;
                }
            }
            AbstractC0437z.p("nav-entry-state:args");
            throw null;
        }
        AbstractC0437z.p("nav-entry-state:id");
        throw null;
    }
}
