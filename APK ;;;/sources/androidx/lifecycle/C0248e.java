package androidx.lifecycle;

import java.util.HashMap;

/* JADX INFO: renamed from: androidx.lifecycle.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0248e implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1774b;

    public /* synthetic */ C0248e(int i, Object obj) {
        this.f1773a = i;
        this.f1774b = obj;
    }

    @Override // androidx.lifecycle.r
    public final void a(InterfaceC0262t interfaceC0262t, EnumC0257n enumC0257n) {
        switch (this.f1773a) {
            case 0:
                new HashMap();
                InterfaceC0252i[] interfaceC0252iArr = (InterfaceC0252i[]) this.f1774b;
                if (interfaceC0252iArr.length > 0) {
                    InterfaceC0252i interfaceC0252i = interfaceC0252iArr[0];
                    throw null;
                }
                if (interfaceC0252iArr.length <= 0) {
                    return;
                }
                InterfaceC0252i interfaceC0252i2 = interfaceC0252iArr[0];
                throw null;
            default:
                if (enumC0257n == EnumC0257n.ON_CREATE) {
                    interfaceC0262t.d().f(this);
                    ((M) this.f1774b).c();
                    return;
                } else {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + enumC0257n).toString());
                }
        }
    }
}
