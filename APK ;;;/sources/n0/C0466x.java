package n0;

import android.support.v7.widget.ActivityChooserView;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: n0.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0466x extends J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f3659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z f3660b = new Z(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0465w f3661c;
    public C0465w d;

    public static int b(View view, U.f fVar) {
        return ((fVar.c(view) / 2) + fVar.e(view)) - ((fVar.l() / 2) + fVar.k());
    }

    public static View c(H h, U.f fVar) {
        int iV = h.v();
        View view = null;
        if (iV == 0) {
            return null;
        }
        int iL = (fVar.l() / 2) + fVar.k();
        int i = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        for (int i2 = 0; i2 < iV; i2++) {
            View viewU = h.u(i2);
            int iAbs = Math.abs(((fVar.c(viewU) / 2) + fVar.e(viewU)) - iL);
            if (iAbs < i) {
                view = viewU;
                i = iAbs;
            }
        }
        return view;
    }

    public final int[] a(H h, View view) {
        int[] iArr = new int[2];
        if (h.d()) {
            iArr[0] = b(view, d(h));
        } else {
            iArr[0] = 0;
        }
        if (h.e()) {
            iArr[1] = b(view, e(h));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    public final U.f d(H h) {
        C0465w c0465w = this.d;
        if (c0465w == null || ((H) c0465w.f938b) != h) {
            this.d = new C0465w(h, 0);
        }
        return this.d;
    }

    public final U.f e(H h) {
        C0465w c0465w = this.f3661c;
        if (c0465w == null || ((H) c0465w.f938b) != h) {
            this.f3661c = new C0465w(h, 1);
        }
        return this.f3661c;
    }

    public final void f() {
        H layoutManager;
        RecyclerView recyclerView = this.f3659a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        View viewC = layoutManager.e() ? c(layoutManager, e(layoutManager)) : layoutManager.d() ? c(layoutManager, d(layoutManager)) : null;
        if (viewC == null) {
            return;
        }
        int[] iArrA = a(layoutManager, viewC);
        int i = iArrA[0];
        if (i == 0 && iArrA[1] == 0) {
            return;
        }
        this.f3659a.Z(i, iArrA[1], false);
    }
}
