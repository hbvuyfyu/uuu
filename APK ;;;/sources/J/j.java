package j;

import L.Y;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BaseInterpolator f2926c;
    public Z0.i d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2927e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2925b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f2928f = new i(this);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2924a = new ArrayList();

    public final void a() {
        if (this.f2927e) {
            Iterator it = this.f2924a.iterator();
            while (it.hasNext()) {
                ((Y) it.next()).b();
            }
            this.f2927e = false;
        }
    }

    public final void b() {
        View view;
        if (this.f2927e) {
            return;
        }
        for (Y y2 : this.f2924a) {
            long j2 = this.f2925b;
            if (j2 >= 0) {
                y2.c(j2);
            }
            BaseInterpolator baseInterpolator = this.f2926c;
            if (baseInterpolator != null && (view = (View) y2.f498a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (this.d != null) {
                y2.d(this.f2928f);
            }
            View view2 = (View) y2.f498a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f2927e = true;
    }
}
