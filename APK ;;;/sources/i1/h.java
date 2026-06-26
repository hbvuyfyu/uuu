package i1;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements b, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p1.a f2871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2872b;

    @Override // i1.b
    public final Object getValue() {
        if (this.f2872b == g.f2868b) {
            p1.a aVar = this.f2871a;
            q1.d.b(aVar);
            this.f2872b = aVar.a();
            this.f2871a = null;
        }
        return this.f2872b;
    }

    public final String toString() {
        return this.f2872b != g.f2868b ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
