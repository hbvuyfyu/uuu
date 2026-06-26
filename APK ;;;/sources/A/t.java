package a;

import Y.I;

/* JADX INFO: loaded from: classes2.dex */
public final class t implements InterfaceC0227c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f1483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f1484b;

    public t(v vVar, I i) {
        q1.d.e(i, "onBackPressedCallback");
        this.f1484b = vVar;
        this.f1483a = i;
    }

    @Override // a.InterfaceC0227c
    public final void cancel() {
        v vVar = this.f1484b;
        j1.h hVar = vVar.f1490b;
        I i = this.f1483a;
        hVar.remove(i);
        if (q1.d.a(vVar.f1491c, i)) {
            i.getClass();
            vVar.f1491c = null;
        }
        i.f1157b.remove(this);
        u uVar = i.f1158c;
        if (uVar != null) {
            uVar.a();
        }
        i.f1158c = null;
    }
}
