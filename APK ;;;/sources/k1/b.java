package k1;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Map.Entry, r1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f3100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3101b;

    public b(c cVar, int i) {
        q1.d.e(cVar, "map");
        this.f3100a = cVar;
        this.f3101b = i;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return q1.d.a(entry.getKey(), getKey()) && q1.d.a(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f3100a.f3103a[this.f3101b];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Object[] objArr = this.f3100a.f3104b;
        q1.d.b(objArr);
        return objArr[this.f3101b];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        c cVar = this.f3100a;
        cVar.b();
        Object[] objArr = cVar.f3104b;
        if (objArr == null) {
            int length = cVar.f3103a.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            cVar.f3104b = objArr;
        }
        int i = this.f3101b;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
