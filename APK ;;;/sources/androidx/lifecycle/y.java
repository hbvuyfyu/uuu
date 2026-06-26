package androidx.lifecycle;

/* JADX INFO: loaded from: classes2.dex */
public final class y extends z implements r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ A f1797f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(A a2, InterfaceC0262t interfaceC0262t, B b2) {
        super(a2, b2);
        this.f1797f = a2;
        this.f1796e = interfaceC0262t;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.lifecycle.t, java.lang.Object] */
    @Override // androidx.lifecycle.r
    public final void a(InterfaceC0262t interfaceC0262t, EnumC0257n enumC0257n) {
        ?? r3 = this.f1796e;
        EnumC0258o enumC0258o = r3.d().f1790c;
        if (enumC0258o != EnumC0258o.f1780a) {
            EnumC0258o enumC0258o2 = null;
            while (enumC0258o2 != enumC0258o) {
                b(e());
                enumC0258o2 = enumC0258o;
                enumC0258o = r3.d().f1790c;
            }
            return;
        }
        A a2 = this.f1797f;
        a2.getClass();
        A.a("removeObserver");
        z zVar = (z) a2.f1731b.b(this.f1798a);
        if (zVar == null) {
            return;
        }
        zVar.c();
        zVar.b(false);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.lifecycle.t, java.lang.Object] */
    @Override // androidx.lifecycle.z
    public final void c() {
        this.f1796e.d().f(this);
    }

    @Override // androidx.lifecycle.z
    public final boolean d(InterfaceC0262t interfaceC0262t) {
        return this.f1796e == interfaceC0262t;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.lifecycle.t, java.lang.Object] */
    @Override // androidx.lifecycle.z
    public final boolean e() {
        return this.f1796e.d().f1790c.compareTo(EnumC0258o.d) >= 0;
    }
}
