package U;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends Z0.i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Z0.i f953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f954g;

    public l(Z0.i iVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f953f = iVar;
        this.f954g = threadPoolExecutor;
    }

    @Override // Z0.i
    public final void Q(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f954g;
        try {
            this.f953f.Q(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // Z0.i
    public final void T(v vVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f954g;
        try {
            this.f953f.T(vVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
