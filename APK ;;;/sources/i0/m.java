package i0;

import f0.v;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements Iterator, r1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2855a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f2857c;

    public m(e eVar) {
        this.f2857c = eVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2855a + 1 < ((o.k) this.f2857c.d).e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f2856b = true;
        o.k kVar = (o.k) this.f2857c.d;
        int i = this.f2855a + 1;
        this.f2855a = i;
        return (v) kVar.f(i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f2856b) {
            throw new IllegalStateException("You must call next() before you can remove an element");
        }
        o.k kVar = (o.k) this.f2857c.d;
        ((v) kVar.f(this.f2855a)).f2550c = null;
        int i = this.f2855a;
        Object[] objArr = kVar.f3691c;
        Object obj = objArr[i];
        Object obj2 = o.i.f3685b;
        if (obj != obj2) {
            objArr[i] = obj2;
            kVar.f3689a = true;
        }
        this.f2855a = i - 1;
        this.f2856b = false;
    }
}
