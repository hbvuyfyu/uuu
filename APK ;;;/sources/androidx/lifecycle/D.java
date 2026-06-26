package androidx.lifecycle;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: loaded from: classes2.dex */
public final class D extends AbstractC0251h {
    final /* synthetic */ E this$0;

    public static final class a extends AbstractC0251h {
        final /* synthetic */ E this$0;

        public a(E e2) {
            this.this$0 = e2;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            q1.d.e(activity, "activity");
            E e2 = this.this$0;
            int i = e2.f1737b + 1;
            e2.f1737b = i;
            if (i == 1) {
                if (e2.f1738c) {
                    e2.f1740f.d(EnumC0257n.ON_RESUME);
                    e2.f1738c = false;
                } else {
                    Handler handler = e2.f1739e;
                    q1.d.b(handler);
                    handler.removeCallbacks(e2.f1741g);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            q1.d.e(activity, "activity");
            E e2 = this.this$0;
            int i = e2.f1736a + 1;
            e2.f1736a = i;
            if (i == 1 && e2.d) {
                e2.f1740f.d(EnumC0257n.ON_START);
                e2.d = false;
            }
        }
    }

    public D(E e2) {
        this.this$0 = e2;
    }

    @Override // androidx.lifecycle.AbstractC0251h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        q1.d.e(activity, "activity");
    }

    @Override // androidx.lifecycle.AbstractC0251h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        q1.d.e(activity, "activity");
        E e2 = this.this$0;
        int i = e2.f1737b - 1;
        e2.f1737b = i;
        if (i == 0) {
            Handler handler = e2.f1739e;
            q1.d.b(handler);
            handler.postDelayed(e2.f1741g, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        q1.d.e(activity, "activity");
        activity.registerActivityLifecycleCallbacks(new a(this.this$0));
    }

    @Override // androidx.lifecycle.AbstractC0251h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        q1.d.e(activity, "activity");
        E e2 = this.this$0;
        int i = e2.f1736a - 1;
        e2.f1736a = i;
        if (i == 0 && e2.f1738c) {
            e2.f1740f.d(EnumC0257n.ON_STOP);
            e2.d = true;
        }
    }
}
