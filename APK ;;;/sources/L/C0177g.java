package L;

import c.InterfaceC0269b;

/* JADX INFO: renamed from: L.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0177g implements W0.B, InterfaceC0269b, s0.k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f524f;

    public /* synthetic */ C0177g(int i) {
        this.f524f = i;
    }

    @Override // s0.k
    public void a(s0.j jVar, s0.l lVar) {
        switch (this.f524f) {
            case 4:
                jVar.e(lVar);
                break;
            case 5:
                jVar.c(lVar);
                break;
            case 6:
                jVar.b(lVar);
                break;
            case 7:
                jVar.a();
                break;
            default:
                jVar.d();
                break;
        }
    }

    @Override // c.InterfaceC0269b
    public void b(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            U.t.g("已获取权限");
        } else {
            U.t.g("权限被拒绝");
        }
    }
}
