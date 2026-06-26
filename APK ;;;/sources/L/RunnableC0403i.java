package l;

import android.view.View;

/* JADX INFO: renamed from: l.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC0403i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0399g f3272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0409l f3273b;

    public RunnableC0403i(C0409l c0409l, C0399g c0399g) {
        this.f3273b = c0409l;
        this.f3272a = c0399g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k.k kVar;
        C0409l c0409l = this.f3273b;
        k.m mVar = c0409l.f3279c;
        if (mVar != null && (kVar = mVar.f3031e) != null) {
            kVar.p(mVar);
        }
        View view = (View) c0409l.h;
        if (view != null && view.getWindowToken() != null) {
            C0399g c0399g = this.f3272a;
            if (c0399g.b()) {
                c0409l.f3293t = c0399g;
            } else if (c0399g.f3092e != null) {
                c0399g.d(0, 0, false, false);
                c0409l.f3293t = c0399g;
            }
        }
        c0409l.f3295v = null;
    }
}
