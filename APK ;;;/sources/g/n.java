package g;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2733a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f2734b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f2735c;
    public Runnable d;

    public n(o oVar) {
        this.f2735c = oVar;
    }

    public final void a() {
        synchronized (this.f2733a) {
            try {
                Runnable runnable = (Runnable) this.f2734b.poll();
                this.d = runnable;
                if (runnable != null) {
                    this.f2735c.execute(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.f2733a) {
            try {
                this.f2734b.add(new C.o(this, 2, runnable));
                if (this.d == null) {
                    a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
