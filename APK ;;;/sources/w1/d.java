package w1;

import a.C0238n;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p1.l;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements Iterator, r1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4370b = -2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f4371c;

    public d(h hVar) {
        this.f4371c = hVar;
    }

    public final void a() {
        Object objC;
        int i = this.f4370b;
        h hVar = this.f4371c;
        if (i == -2) {
            objC = ((C0238n) hVar.f4373b).f1472c;
        } else {
            l lVar = hVar.f4374c;
            Object obj = this.f4369a;
            q1.d.b(obj);
            objC = lVar.c(obj);
        }
        this.f4369a = objC;
        this.f4370b = objC == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f4370b < 0) {
            a();
        }
        return this.f4370b == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f4370b < 0) {
            a();
        }
        if (this.f4370b == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f4369a;
        q1.d.c(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
        this.f4370b = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
