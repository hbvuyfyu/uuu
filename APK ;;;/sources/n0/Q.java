package n0;

import android.util.Log;
import android.view.animation.BaseInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3465c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BaseInterpolator f3466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3468g;

    public final void a(RecyclerView recyclerView) {
        int i = this.d;
        if (i >= 0) {
            this.d = -1;
            recyclerView.M(i);
            this.f3467f = false;
            return;
        }
        if (!this.f3467f) {
            this.f3468g = 0;
            return;
        }
        BaseInterpolator baseInterpolator = this.f3466e;
        if (baseInterpolator != null && this.f3465c < 1) {
            throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
        }
        int i2 = this.f3465c;
        if (i2 < 1) {
            throw new IllegalStateException("Scroll duration must be a positive number");
        }
        recyclerView.f1851W.b(this.f3463a, this.f3464b, i2, baseInterpolator);
        int i3 = this.f3468g + 1;
        this.f3468g = i3;
        if (i3 > 10) {
            Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
        }
        this.f3467f = false;
    }
}
