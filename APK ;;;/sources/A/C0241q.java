package a;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: renamed from: a.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0241q implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p1.l f1476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p1.l f1477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p1.a f1478c;
    public final /* synthetic */ p1.a d;

    public C0241q(p1.l lVar, p1.l lVar2, p1.a aVar, p1.a aVar2) {
        this.f1476a = lVar;
        this.f1477b = lVar2;
        this.f1478c = aVar;
        this.d = aVar2;
    }

    public final void onBackCancelled() {
        this.d.a();
    }

    public final void onBackInvoked() {
        this.f1478c.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        q1.d.e(backEvent, "backEvent");
        this.f1477b.c(new C0226b(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        q1.d.e(backEvent, "backEvent");
        this.f1476a.c(new C0226b(backEvent));
    }
}
