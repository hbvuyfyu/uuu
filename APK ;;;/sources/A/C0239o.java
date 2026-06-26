package a;

import android.window.OnBackInvokedCallback;
import g.B;

/* JADX INFO: renamed from: a.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0239o implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1474b;

    public /* synthetic */ C0239o(int i, Object obj) {
        this.f1473a = i;
        this.f1474b = obj;
    }

    public final void onBackInvoked() {
        int i = this.f1473a;
        Object obj = this.f1474b;
        switch (i) {
            case 0:
                ((p1.a) obj).a();
                break;
            case 1:
                ((B) obj).C();
                break;
            default:
                ((Runnable) obj).run();
                break;
        }
    }
}
