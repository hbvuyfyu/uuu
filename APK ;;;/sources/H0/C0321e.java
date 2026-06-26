package h0;

import Y.AbstractComponentCallbacksC0222x;
import android.util.Log;
import androidx.lifecycle.EnumC0257n;
import androidx.lifecycle.EnumC0258o;
import androidx.lifecycle.InterfaceC0262t;
import androidx.lifecycle.r;
import f0.C0299i;
import p0.C0475a;

/* JADX INFO: renamed from: h0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0321e implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2770b;

    public /* synthetic */ C0321e(int i, Object obj) {
        this.f2769a = i;
        this.f2770b = obj;
    }

    @Override // androidx.lifecycle.r
    public final void a(InterfaceC0262t interfaceC0262t, EnumC0257n enumC0257n) {
        switch (this.f2769a) {
            case 0:
                if (enumC0257n == EnumC0257n.ON_DESTROY) {
                    AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = (AbstractComponentCallbacksC0222x) interfaceC0262t;
                    j jVar = (j) this.f2770b;
                    Object obj = null;
                    for (Object obj2 : (Iterable) ((y1.c) ((y1.a) jVar.b().f2513f.f213b)).a()) {
                        if (q1.d.a(((C0299i) obj2).f2499f, abstractComponentCallbacksC0222x.f1385y)) {
                            obj = obj2;
                        }
                    }
                    C0299i c0299i = (C0299i) obj;
                    if (c0299i != null) {
                        if (j.n()) {
                            Log.v("FragmentNavigator", "Marking transition complete for entry " + c0299i + " due to fragment " + interfaceC0262t + " lifecycle reaching DESTROYED");
                        }
                        jVar.b().c(c0299i);
                    }
                }
                break;
            case 1:
                EnumC0258o enumC0258oA = enumC0257n.a();
                i0.j jVar2 = (i0.j) this.f2770b;
                jVar2.f2838p = enumC0258oA;
                if (jVar2.f2828c != null) {
                    for (C0299i c0299i2 : j1.j.z0(jVar2.f2830f)) {
                        c0299i2.getClass();
                        i0.d dVar = c0299i2.h;
                        dVar.getClass();
                        dVar.d = enumC0257n.a();
                        dVar.b();
                    }
                }
                break;
            default:
                EnumC0257n enumC0257n2 = EnumC0257n.ON_START;
                C0475a c0475a = (C0475a) this.f2770b;
                if (enumC0257n == enumC0257n2) {
                    c0475a.h = true;
                } else if (enumC0257n == EnumC0257n.ON_STOP) {
                    c0475a.h = false;
                }
                break;
        }
    }
}
