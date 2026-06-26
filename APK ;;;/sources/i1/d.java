package i1;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2861b;

    public d(Object obj, Object obj2) {
        this.f2860a = obj;
        this.f2861b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return q1.d.a(this.f2860a, dVar.f2860a) && q1.d.a(this.f2861b, dVar.f2861b);
    }

    public final int hashCode() {
        Object obj = this.f2860a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f2861b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f2860a + ", " + this.f2861b + ')';
    }
}
