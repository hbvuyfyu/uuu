package f0;

/* JADX INFO: renamed from: f0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0298h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f2492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2494c;
    public final Object d;

    public C0298h(H h, boolean z2, Object obj, boolean z3) {
        if (!h.f2476a && z2) {
            throw new IllegalArgumentException(h.b().concat(" does not allow nullable values").toString());
        }
        if (!z2 && z3 && obj == null) {
            throw new IllegalArgumentException(("Argument with type " + h.b() + " has null value but is not nullable.").toString());
        }
        this.f2492a = h;
        this.f2493b = z2;
        this.d = obj;
        this.f2494c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0298h.class == obj.getClass()) {
            C0298h c0298h = (C0298h) obj;
            if (this.f2493b != c0298h.f2493b || this.f2494c != c0298h.f2494c || !q1.d.a(this.f2492a, c0298h.f2492a)) {
                return false;
            }
            Object obj2 = c0298h.d;
            Object obj3 = this.d;
            if (obj3 != null) {
                return q1.d.a(obj3, obj2);
            }
            if (obj2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((this.f2492a.hashCode() * 31) + (this.f2493b ? 1 : 0)) * 31) + (this.f2494c ? 1 : 0)) * 31;
        Object obj = this.d;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(q1.i.a(C0298h.class).b());
        sb.append(" Type: " + this.f2492a);
        sb.append(" Nullable: " + this.f2493b);
        if (this.f2494c) {
            sb.append(" DefaultValue: " + this.d);
        }
        String string = sb.toString();
        q1.d.d(string, "toString(...)");
        return string;
    }
}
