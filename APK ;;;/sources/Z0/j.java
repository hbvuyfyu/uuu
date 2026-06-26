package Z0;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.xiaomi.vlive.App;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f1428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public App f1429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f1430c;

    public final void a() {
        this.f1430c = null;
        Activity activity = this.f1428a;
        if (activity == null) {
            return;
        }
        activity.unregisterActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.f1428a != activity) {
            return;
        }
        e eVar = this.f1430c;
        if (eVar != null) {
            eVar.b();
        }
        a();
        this.f1428a = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        e eVar;
        if (this.f1428a == activity && (eVar = this.f1430c) != null) {
            eVar.b();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
