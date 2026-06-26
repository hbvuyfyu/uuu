package U;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f956a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u f958c;
    public u d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f960f;

    public q(u uVar) {
        this.f957b = uVar;
        this.f958c = uVar;
    }

    public final void a() {
        this.f956a = 1;
        this.f958c = this.f957b;
        this.f960f = 0;
    }

    public final boolean b() {
        V.a aVarB = this.f958c.f971b.b();
        int iA = aVarB.a(6);
        return !(iA == 0 || ((ByteBuffer) aVarB.d).get(iA + aVarB.f486a) == 0) || this.f959e == 65039;
    }
}
