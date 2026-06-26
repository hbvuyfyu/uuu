package a;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import g.AbstractActivityC0312i;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: a.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorC0233i implements Executor, ViewTreeObserver.OnDrawListener, Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Runnable f1447b;
    public final /* synthetic */ AbstractActivityC0312i d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1446a = SystemClock.uptimeMillis() + 10000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1448c = false;

    public ExecutorC0233i(AbstractActivityC0312i abstractActivityC0312i) {
        this.d = abstractActivityC0312i;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f1447b = runnable;
        View decorView = this.d.getWindow().getDecorView();
        if (!this.f1448c) {
            decorView.postOnAnimation(new F0.b(10, this));
        } else if (Looper.myLooper() == Looper.getMainLooper()) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z2;
        Runnable runnable = this.f1447b;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f1446a) {
                this.f1448c = false;
                this.d.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f1447b = null;
        C0236l c0236l = this.d.i;
        synchronized (c0236l.f1466a) {
            z2 = c0236l.f1467b;
        }
        if (z2) {
            this.f1448c = false;
            this.d.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
