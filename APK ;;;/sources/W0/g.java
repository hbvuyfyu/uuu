package W0;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends T0.f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final RectF f1036q;

    public g(T0.k kVar, RectF rectF) {
        super(kVar);
        this.f1036q = rectF;
    }

    @Override // T0.f, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        h hVar = new h(this);
        hVar.f1038v = this;
        hVar.invalidateSelf();
        return hVar;
    }

    public g(g gVar) {
        super(gVar);
        this.f1036q = gVar.f1036q;
    }
}
