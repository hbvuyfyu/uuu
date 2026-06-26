package s0;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3834a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f3835b;

    public /* synthetic */ q() {
    }

    @Override // s0.j
    public final void c(l lVar) {
        switch (this.f3834a) {
            case 0:
                this.f3835b.z();
                lVar.x(this);
                break;
            default:
                C0488a c0488a = (C0488a) this.f3835b;
                int i = c0488a.f3774C - 1;
                c0488a.f3774C = i;
                if (i == 0) {
                    c0488a.f3775D = false;
                    c0488a.m();
                }
                lVar.x(this);
                break;
        }
    }

    @Override // s0.m, s0.j
    public void f(l lVar) {
        switch (this.f3834a) {
            case 1:
                C0488a c0488a = (C0488a) this.f3835b;
                if (!c0488a.f3775D) {
                    c0488a.G();
                    c0488a.f3775D = true;
                }
                break;
        }
    }

    public q(l lVar) {
        this.f3835b = lVar;
    }
}
