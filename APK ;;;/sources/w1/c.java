package w1;

import j1.q;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Iterator, r1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f4366b;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f4368e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4365a = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4367c = -1;

    public c(q qVar) {
        this.f4368e = qVar;
        this.f4366b = new i((h) qVar.f2943b);
    }

    public void a() {
        boolean z2;
        Object next;
        do {
            Iterator it = this.f4366b;
            z2 = false;
            if (!it.hasNext()) {
                this.f4367c = 0;
                return;
            }
            next = it.next();
            ((q) this.f4368e).getClass();
            if (next == null) {
                z2 = true;
            }
        } while (z2);
        this.d = next;
        this.f4367c = 1;
    }

    public void b() {
        Iterator it = this.f4366b;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((h) this.f4368e).f4374c.c(next)).booleanValue()) {
                this.f4367c = 1;
                this.d = next;
                return;
            }
        }
        this.f4367c = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f4365a) {
            case 0:
                if (this.f4367c == -1) {
                    a();
                }
                if (this.f4367c == 1) {
                }
                break;
            default:
                if (this.f4367c == -1) {
                    b();
                }
                if (this.f4367c == 1) {
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f4365a) {
            case 0:
                if (this.f4367c == -1) {
                    a();
                }
                if (this.f4367c == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.d;
                this.d = null;
                this.f4367c = -1;
                return obj;
            default:
                if (this.f4367c == -1) {
                    b();
                }
                if (this.f4367c == 0) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.d;
                this.d = null;
                this.f4367c = -1;
                return obj2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f4365a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public c(h hVar) {
        this.f4368e = hVar;
        this.f4366b = ((e) hVar.f4373b).iterator();
    }
}
