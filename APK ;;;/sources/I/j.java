package I;

import android.os.Process;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f459a;

    public j(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.f459a = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f459a);
        super.run();
    }
}
