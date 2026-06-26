package U;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I.d f962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z0.f f963c;
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ThreadPoolExecutor f965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ThreadPoolExecutor f966g;
    public Z0.i h;

    public r(Context context, I.d dVar) {
        Z0.f fVar = s.d;
        this.d = new Object();
        Z0.i.i(context, "Context cannot be null");
        this.f961a = context.getApplicationContext();
        this.f962b = dVar;
        this.f963c = fVar;
    }

    @Override // U.h
    public final void a(Z0.i iVar) {
        synchronized (this.d) {
            this.h = iVar;
        }
        synchronized (this.d) {
            try {
                if (this.h == null) {
                    return;
                }
                if (this.f965f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC0196a("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f966g = threadPoolExecutor;
                    this.f965f = threadPoolExecutor;
                }
                this.f965f.execute(new F0.b(2, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.d) {
            try {
                this.h = null;
                Handler handler = this.f964e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f964e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f966g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f965f = null;
                this.f966g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final I.i c() {
        try {
            Z0.f fVar = this.f963c;
            Context context = this.f961a;
            I.d dVar = this.f962b;
            fVar.getClass();
            D0.f fVarA = I.c.a(context, dVar);
            int i = fVarA.f291a;
            if (i != 0) {
                throw new RuntimeException("fetchFonts failed (" + i + ")");
            }
            I.i[] iVarArr = (I.i[]) fVarA.f292b;
            if (iVarArr == null || iVarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return iVarArr[0];
        } catch (PackageManager.NameNotFoundException e2) {
            throw new RuntimeException("provider not found", e2);
        }
    }
}
