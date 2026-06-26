package I;

import L.e0;
import L.i0;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f460a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f462c;
    public Object d;

    public /* synthetic */ l() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        switch (this.f460a) {
            case 0:
                try {
                    objCall = ((e) this.f461b).call();
                } catch (Exception unused) {
                    objCall = null;
                }
                ((Handler) this.d).post(new A0.d((f) this.f462c, 2, objCall));
                break;
            default:
                e0.h((View) this.f461b, (C.j) this.f462c);
                ((ValueAnimator) this.d).start();
                break;
        }
    }

    public l(View view, i0 i0Var, C.j jVar, ValueAnimator valueAnimator) {
        this.f461b = view;
        this.f462c = jVar;
        this.d = valueAnimator;
    }
}
