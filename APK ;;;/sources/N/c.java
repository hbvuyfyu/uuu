package n;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f3419c;
    public c d;

    public c(Object obj, Object obj2) {
        this.f3417a = obj;
        this.f3418b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f3417a.equals(cVar.f3417a) && this.f3418b.equals(cVar.f3418b);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f3417a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f3418b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f3418b.hashCode() ^ this.f3417a.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f3417a + "=" + this.f3418b;
    }
}
