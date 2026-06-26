package w1;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements Iterator, r1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f4375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f4376b;

    public i(h hVar) {
        this.f4376b = hVar;
        this.f4375a = ((e) hVar.f4373b).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4375a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f4376b.f4374c.c(this.f4375a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
