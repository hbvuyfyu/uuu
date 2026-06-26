package n0;

import L.C0182l;
import L.C0187q;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0467y f3426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f3427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f3428c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f3429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f3430f;

    public static void b(W w2) {
        RecyclerView recyclerView;
        int i = w2.f3493j;
        if (w2.f() || (i & 4) != 0 || (recyclerView = w2.f3501r) == null) {
            return;
        }
        recyclerView.F(w2);
    }

    public abstract boolean a(W w2, W w3, C0187q c0187q, C0187q c0187q2);

    public final void c(W w2) {
        C0467y c0467y = this.f3426a;
        if (c0467y != null) {
            boolean z2 = true;
            w2.n(true);
            if (w2.h != null && w2.i == null) {
                w2.h = null;
            }
            w2.i = null;
            if ((w2.f3493j & 16) != 0) {
                return;
            }
            RecyclerView recyclerView = c0467y.f3662a;
            recyclerView.a0();
            C0182l c0182l = recyclerView.f1858e;
            C0467y c0467y2 = (C0467y) c0182l.f543b;
            RecyclerView recyclerView2 = c0467y2.f3662a;
            View view = w2.f3487a;
            int iIndexOfChild = recyclerView2.indexOfChild(view);
            if (iIndexOfChild == -1) {
                c0182l.w(view);
            } else {
                C0445b c0445b = (C0445b) c0182l.f544c;
                if (c0445b.d(iIndexOfChild)) {
                    c0445b.f(iIndexOfChild);
                    c0182l.w(view);
                    c0467y2.h(iIndexOfChild);
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                W wI = RecyclerView.I(view);
                N n2 = recyclerView.f1854b;
                n2.j(wI);
                n2.g(wI);
            }
            recyclerView.b0(!z2);
            if (z2 || !w2.j()) {
                return;
            }
            recyclerView.removeDetachedView(view, false);
        }
    }

    public abstract void d(W w2);

    public abstract void e();

    public abstract boolean f();
}
