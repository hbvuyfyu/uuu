package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0263u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EnumC0258o f1786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f1787b;

    public final void a(InterfaceC0262t interfaceC0262t, EnumC0257n enumC0257n) {
        EnumC0258o enumC0258oA = enumC0257n.a();
        EnumC0258o enumC0258o = this.f1786a;
        q1.d.e(enumC0258o, "state1");
        if (enumC0258oA.compareTo(enumC0258o) < 0) {
            enumC0258o = enumC0258oA;
        }
        this.f1786a = enumC0258o;
        this.f1787b.a(interfaceC0262t, enumC0257n);
        this.f1786a = enumC0258oA;
    }
}
