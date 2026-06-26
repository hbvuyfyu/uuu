package j;

import l.b1;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends Z0.i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2923g;
    public int h;
    public final /* synthetic */ Object i;

    public i(j jVar) {
        this.f2922f = 0;
        this.i = jVar;
        this.f2923g = false;
        this.h = 0;
    }

    @Override // L.Z
    public final void a() {
        switch (this.f2922f) {
            case 0:
                int i = this.h + 1;
                this.h = i;
                j jVar = (j) this.i;
                if (i == jVar.f2924a.size()) {
                    Z0.i iVar = jVar.d;
                    if (iVar != null) {
                        iVar.a();
                    }
                    this.h = 0;
                    this.f2923g = false;
                    jVar.f2927e = false;
                }
                break;
            default:
                if (!this.f2923g) {
                    ((b1) this.i).f3245a.setVisibility(this.h);
                }
                break;
        }
    }

    @Override // Z0.i, L.Z
    public void b() {
        switch (this.f2922f) {
            case 1:
                this.f2923g = true;
                break;
        }
    }

    @Override // Z0.i, L.Z
    public final void c() {
        switch (this.f2922f) {
            case 0:
                if (!this.f2923g) {
                    this.f2923g = true;
                    Z0.i iVar = ((j) this.i).d;
                    if (iVar != null) {
                        iVar.c();
                    }
                    break;
                }
                break;
            default:
                ((b1) this.i).f3245a.setVisibility(0);
                break;
        }
    }

    public i(b1 b1Var, int i) {
        this.f2922f = 1;
        this.i = b1Var;
        this.h = i;
        this.f2923g = false;
    }
}
