package o;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Iterator, r1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3669c;
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3670e;

    public b(int i) {
        this.f3667a = i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3668b < this.f3667a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objF;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f3668b;
        switch (this.d) {
            case 0:
                objF = ((f) this.f3670e).f(i);
                break;
            case 1:
                objF = ((f) this.f3670e).i(i);
                break;
            default:
                objF = ((g) this.f3670e).f3679b[i];
                break;
        }
        this.f3668b++;
        this.f3669c = true;
        return objF;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f3669c) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i = this.f3668b - 1;
        this.f3668b = i;
        switch (this.d) {
            case 0:
                ((f) this.f3670e).g(i);
                break;
            case 1:
                ((f) this.f3670e).g(i);
                break;
            default:
                ((g) this.f3670e).a(i);
                break;
        }
        this.f3667a--;
        this.f3669c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(g gVar) {
        this(gVar.f3680c);
        this.d = 2;
        this.f3670e = gVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(f fVar, int i) {
        this(fVar.f3688c);
        this.d = i;
        switch (i) {
            case 1:
                this.f3670e = fVar;
                this(fVar.f3688c);
                break;
            default:
                this.f3670e = fVar;
                break;
        }
    }
}
