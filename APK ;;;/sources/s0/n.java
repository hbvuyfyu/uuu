package s0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o.f f3827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f3828b;

    public n(o oVar, o.f fVar) {
        this.f3828b = oVar;
        this.f3827a = fVar;
    }

    @Override // s0.j
    public final void c(l lVar) {
        ((ArrayList) this.f3827a.get(this.f3828b.f3830b)).remove(lVar);
        lVar.x(this);
    }
}
