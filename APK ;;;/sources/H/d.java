package H;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f368c;

    public final void a(c cVar) {
        synchronized (this) {
            while (this.f368c) {
                try {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } finally {
                }
            }
            if (this.f367b == cVar) {
                return;
            }
            this.f367b = cVar;
            if (this.f366a) {
                cVar.a();
            }
        }
    }
}
