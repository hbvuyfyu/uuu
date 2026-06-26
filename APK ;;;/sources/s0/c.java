package s0;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3777a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewGroup f3778b;

    public c(ViewGroup viewGroup) {
        this.f3778b = viewGroup;
    }

    @Override // s0.m, s0.j
    public final void a() {
        t.b(this.f3778b, false);
    }

    @Override // s0.m, s0.j
    public final void b(l lVar) {
        t.b(this.f3778b, false);
        this.f3777a = true;
    }

    @Override // s0.j
    public final void c(l lVar) {
        if (!this.f3777a) {
            t.b(this.f3778b, false);
        }
        lVar.x(this);
    }

    @Override // s0.m, s0.j
    public final void d() {
        t.b(this.f3778b, true);
    }
}
