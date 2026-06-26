package Q0;

import Z0.i;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Typeface f767f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final A0.c f768g;
    public boolean h;

    public a(A0.c cVar, Typeface typeface) {
        this.f767f = typeface;
        this.f768g = cVar;
    }

    @Override // Z0.i
    public final void R(int i) {
        if (this.h) {
            return;
        }
        M0.b bVar = (M0.b) this.f768g.f213b;
        if (bVar.j(this.f767f)) {
            bVar.h(false);
        }
    }

    @Override // Z0.i
    public final void S(Typeface typeface, boolean z2) {
        if (this.h) {
            return;
        }
        M0.b bVar = (M0.b) this.f768g.f213b;
        if (bVar.j(typeface)) {
            bVar.h(false);
        }
    }
}
