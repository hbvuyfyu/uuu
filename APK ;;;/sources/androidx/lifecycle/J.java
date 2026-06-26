package androidx.lifecycle;

/* JADX INFO: loaded from: classes2.dex */
public final class J implements r, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I f1745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1746c;

    public J(String str, I i) {
        this.f1744a = str;
        this.f1745b = i;
    }

    @Override // androidx.lifecycle.r
    public final void a(InterfaceC0262t interfaceC0262t, EnumC0257n enumC0257n) {
        if (enumC0257n == EnumC0257n.ON_DESTROY) {
            this.f1746c = false;
            interfaceC0262t.d().f(this);
        }
    }

    public final void b(C.j jVar, C0264v c0264v) {
        q1.d.e(jVar, "registry");
        q1.d.e(c0264v, "lifecycle");
        if (this.f1746c) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f1746c = true;
        c0264v.a(this);
        jVar.I(this.f1744a, (Y.G) this.f1745b.f1743a.f443f);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
