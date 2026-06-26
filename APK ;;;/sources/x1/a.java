package x1;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u1.c f4389b;

    public a(String str, u1.c cVar) {
        this.f4388a = str;
        this.f4389b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return q1.d.a(this.f4388a, aVar.f4388a) && q1.d.a(this.f4389b, aVar.f4389b);
    }

    public final int hashCode() {
        return this.f4389b.hashCode() + (this.f4388a.hashCode() * 31);
    }

    public final String toString() {
        return "MatchGroup(value=" + this.f4388a + ", range=" + this.f4389b + ')';
    }
}
