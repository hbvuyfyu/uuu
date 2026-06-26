package n0;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public final class Z extends K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3504a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0466x f3505b;

    public Z(C0466x c0466x) {
        this.f3505b = c0466x;
    }

    @Override // n0.K
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0 && this.f3504a) {
            this.f3504a = false;
            this.f3505b.f();
        }
    }

    @Override // n0.K
    public final void b(RecyclerView recyclerView, int i, int i2) {
        if (i == 0 && i2 == 0) {
            return;
        }
        this.f3504a = true;
    }
}
