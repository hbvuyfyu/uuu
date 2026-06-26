package l;

import androidx.appcompat.widget.Toolbar;

/* JADX INFO: renamed from: l.T0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC0377T0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Toolbar f3212b;

    public /* synthetic */ RunnableC0377T0(Toolbar toolbar, int i) {
        this.f3211a = i;
        this.f3212b = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3211a) {
            case 0:
                C0383W0 c0383w0 = this.f3212b.f1619L;
                k.o oVar = c0383w0 == null ? null : c0383w0.f3218b;
                if (oVar != null) {
                    oVar.collapseActionView();
                }
                break;
            default:
                this.f3212b.n();
                break;
        }
    }
}
