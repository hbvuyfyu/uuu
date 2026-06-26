package n;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends e implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f3420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3421b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f3422c;

    public d(f fVar) {
        this.f3422c = fVar;
    }

    @Override // n.e
    public final void a(c cVar) {
        c cVar2 = this.f3420a;
        if (cVar == cVar2) {
            c cVar3 = cVar2.d;
            this.f3420a = cVar3;
            this.f3421b = cVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f3421b) {
            return this.f3422c.f3423a != null;
        }
        c cVar = this.f3420a;
        return (cVar == null || cVar.f3419c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f3421b) {
            this.f3421b = false;
            this.f3420a = this.f3422c.f3423a;
        } else {
            c cVar = this.f3420a;
            this.f3420a = cVar != null ? cVar.f3419c : null;
        }
        return this.f3420a;
    }
}
