package n0;

import android.support.v7.widget.ActivityChooserView;
import android.view.View;
import java.util.List;

/* JADX INFO: renamed from: n0.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0462t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3636c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3639g;
    public int h;
    public int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3640j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f3641k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3642l;

    public final void a(View view) {
        int iB;
        int size = this.f3641k.size();
        View view2 = null;
        int i = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = ((W) this.f3641k.get(i2)).f3487a;
            I i3 = (I) view3.getLayoutParams();
            if (view3 != view && !i3.f3448a.h() && (iB = (i3.f3448a.b() - this.d) * this.f3637e) >= 0 && iB < i) {
                view2 = view3;
                if (iB == 0) {
                    break;
                } else {
                    i = iB;
                }
            }
        }
        if (view2 == null) {
            this.d = -1;
        } else {
            this.d = ((I) view2.getLayoutParams()).f3448a.b();
        }
    }

    public final View b(N n2) {
        List list = this.f3641k;
        if (list == null) {
            View view = n2.i(this.d, Long.MAX_VALUE).f3487a;
            this.d += this.f3637e;
            return view;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view2 = ((W) this.f3641k.get(i)).f3487a;
            I i2 = (I) view2.getLayoutParams();
            if (!i2.f3448a.h() && this.d == i2.f3448a.b()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
