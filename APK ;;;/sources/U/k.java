package U;

import Y.C0205f;
import Y.C0210k;
import Y.d0;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f952c;
    public final /* synthetic */ Object d;

    public /* synthetic */ k(Object obj, Object obj2, Object obj3, int i) {
        this.f950a = i;
        this.f951b = obj;
        this.f952c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f950a) {
            case 0:
                m mVar = (m) this.f951b;
                Z0.i iVar = (Z0.i) this.f952c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                mVar.getClass();
                try {
                    s sVarP = Z0.i.p(mVar.f955a);
                    if (sVarP == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    r rVar = (r) ((h) sVarP.f938b);
                    synchronized (rVar.d) {
                        rVar.f965f = threadPoolExecutor;
                        break;
                    }
                    ((h) sVarP.f938b).a(new l(iVar, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    iVar.Q(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 1:
                ArrayList arrayList = (ArrayList) this.f951b;
                d0 d0Var = (d0) this.f952c;
                q1.d.e((C0210k) this.d, "this$0");
                if (arrayList.contains(d0Var)) {
                    arrayList.remove(d0Var);
                    View view = d0Var.f1285c.f1349F;
                    int i = d0Var.f1283a;
                    q1.d.d(view, "view");
                    D.f.a(view, i);
                    return;
                }
                return;
            default:
                C0210k c0210k = (C0210k) this.f951b;
                q1.d.e(c0210k, "this$0");
                C0205f c0205f = (C0205f) this.d;
                q1.d.e(c0205f, "$animationInfo");
                c0210k.f1304a.endViewTransition((View) this.f952c);
                c0205f.d();
                return;
        }
    }
}
