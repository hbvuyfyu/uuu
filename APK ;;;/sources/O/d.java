package o;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements Iterator, Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3673b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3674c;
    public final /* synthetic */ f d;

    public d(f fVar) {
        this.d = fVar;
        this.f3672a = fVar.f3688c - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f3674c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i = this.f3673b;
        f fVar = this.d;
        return q1.d.a(key, fVar.f(i)) && q1.d.a(entry.getValue(), fVar.i(this.f3673b));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f3674c) {
            return this.d.f(this.f3673b);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f3674c) {
            return this.d.i(this.f3673b);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3673b < this.f3672a;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f3674c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i = this.f3673b;
        f fVar = this.d;
        Object objF = fVar.f(i);
        Object objI = fVar.i(this.f3673b);
        return (objF == null ? 0 : objF.hashCode()) ^ (objI != null ? objI.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f3673b++;
        this.f3674c = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f3674c) {
            throw new IllegalStateException();
        }
        this.d.g(this.f3673b);
        this.f3673b--;
        this.f3672a--;
        this.f3674c = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f3674c) {
            return this.d.h(this.f3673b, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
