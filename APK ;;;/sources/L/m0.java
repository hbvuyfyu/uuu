package L;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u0 f545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public D.c[] f546b;

    public m0() {
        this(new u0());
    }

    public final void a() {
        D.c[] cVarArr = this.f546b;
        if (cVarArr != null) {
            D.c cVarF = cVarArr[0];
            D.c cVarF2 = cVarArr[1];
            u0 u0Var = this.f545a;
            if (cVarF2 == null) {
                cVarF2 = u0Var.f571a.f(2);
            }
            if (cVarF == null) {
                cVarF = u0Var.f571a.f(1);
            }
            f(D.c.a(cVarF, cVarF2));
            D.c cVar = this.f546b[Z0.i.G(16)];
            if (cVar != null) {
                e(cVar);
            }
            D.c cVar2 = this.f546b[Z0.i.G(32)];
            if (cVar2 != null) {
                d(cVar2);
            }
            D.c cVar3 = this.f546b[Z0.i.G(64)];
            if (cVar3 != null) {
                g(cVar3);
            }
        }
    }

    public abstract u0 b();

    public void c(int i, D.c cVar) {
        if (this.f546b == null) {
            this.f546b = new D.c[9];
        }
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.f546b[Z0.i.G(i2)] = cVar;
            }
        }
    }

    public abstract void d(D.c cVar);

    public abstract void e(D.c cVar);

    public abstract void f(D.c cVar);

    public abstract void g(D.c cVar);

    public m0(u0 u0Var) {
        this.f545a = u0Var;
    }
}
