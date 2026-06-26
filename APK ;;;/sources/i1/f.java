package i1;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements b, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p1.a f2865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f2866b = g.f2868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2867c = this;

    public f(p1.a aVar) {
        this.f2865a = aVar;
    }

    @Override // i1.b
    public final Object getValue() {
        Object objA;
        Object obj = this.f2866b;
        g gVar = g.f2868b;
        if (obj != gVar) {
            return obj;
        }
        synchronized (this.f2867c) {
            objA = this.f2866b;
            if (objA == gVar) {
                p1.a aVar = this.f2865a;
                q1.d.b(aVar);
                objA = aVar.a();
                this.f2866b = objA;
                this.f2865a = null;
            }
        }
        return objA;
    }

    public final String toString() {
        return this.f2866b != g.f2868b ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
