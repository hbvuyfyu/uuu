package k;

/* JADX INFO: renamed from: k.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC0337e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f2987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f2988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f2989c;
    public final /* synthetic */ A0.c d;

    public RunnableC0337e(A0.c cVar, f fVar, o oVar, m mVar) {
        this.d = cVar;
        this.f2987a = fVar;
        this.f2988b = oVar;
        this.f2989c = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.f2987a;
        if (fVar != null) {
            A0.c cVar = this.d;
            ((g) cVar.f213b).f3014z = true;
            fVar.f2991b.c(false);
            ((g) cVar.f213b).f3014z = false;
        }
        o oVar = this.f2988b;
        if (oVar.isEnabled() && oVar.hasSubMenu()) {
            this.f2989c.q(oVar, null, 4);
        }
    }
}
