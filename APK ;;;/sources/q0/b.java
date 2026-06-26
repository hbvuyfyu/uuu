package Q0;

import Z0.i;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends C.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f770f;

    public b(d dVar, i iVar) {
        this.f770f = dVar;
        this.f769e = iVar;
    }

    @Override // C.b
    public final void g(int i) {
        this.f770f.f782m = true;
        this.f769e.R(i);
    }

    @Override // C.b
    public final void h(Typeface typeface) {
        d dVar = this.f770f;
        dVar.f783n = Typeface.create(typeface, dVar.f775c);
        dVar.f782m = true;
        this.f769e.S(dVar.f783n, false);
    }
}
