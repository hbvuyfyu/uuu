package A0;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f216c;

    public /* synthetic */ d(Object obj, int i, Object obj2) {
        this.f214a = i;
        this.f215b = obj;
        this.f216c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x012e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: A0.d.run():void");
    }

    public /* synthetic */ d(Object obj, Object obj2, int i, boolean z2) {
        this.f214a = i;
        this.f216c = obj;
        this.f215b = obj2;
    }

    public d(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z2) {
        this.f214a = 0;
        this.f216c = swipeDismissBehavior;
        this.f215b = view;
    }
}
