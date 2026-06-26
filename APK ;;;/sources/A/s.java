package a;

import Y.I;
import androidx.lifecycle.C0264v;
import androidx.lifecycle.EnumC0257n;
import androidx.lifecycle.InterfaceC0262t;

/* JADX INFO: loaded from: classes2.dex */
public final class s implements androidx.lifecycle.r, InterfaceC0227c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0264v f1480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I f1481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t f1482c;
    public final /* synthetic */ v d;

    public s(v vVar, C0264v c0264v, I i) {
        q1.d.e(c0264v, "lifecycle");
        q1.d.e(i, "onBackPressedCallback");
        this.d = vVar;
        this.f1480a = c0264v;
        this.f1481b = i;
        c0264v.a(this);
    }

    @Override // androidx.lifecycle.r
    public final void a(InterfaceC0262t interfaceC0262t, EnumC0257n enumC0257n) {
        if (enumC0257n == EnumC0257n.ON_START) {
            v vVar = this.d;
            I i = this.f1481b;
            q1.d.e(i, "onBackPressedCallback");
            vVar.f1490b.addLast(i);
            t tVar = new t(vVar, i);
            i.f1157b.add(tVar);
            vVar.c();
            i.f1158c = new u(1, vVar);
            this.f1482c = tVar;
            return;
        }
        if (enumC0257n != EnumC0257n.ON_STOP) {
            if (enumC0257n == EnumC0257n.ON_DESTROY) {
                cancel();
            }
        } else {
            t tVar2 = this.f1482c;
            if (tVar2 != null) {
                tVar2.cancel();
            }
        }
    }

    @Override // a.InterfaceC0227c
    public final void cancel() {
        this.f1480a.f(this);
        this.f1481b.f1157b.remove(this);
        t tVar = this.f1482c;
        if (tVar != null) {
            tVar.cancel();
        }
        this.f1482c = null;
    }
}
