package j1;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public class c implements Iterator, r1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2933c;

    public /* synthetic */ c(int i, Object obj) {
        this.f2931a = i;
        this.f2933c = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f2931a) {
            case 0:
                if (this.f2932b < ((f) this.f2933c).a()) {
                }
                break;
            case 1:
                if (this.f2932b < ((o.k) this.f2933c).e()) {
                }
                break;
            default:
                if (this.f2932b < ((Object[]) this.f2933c).length) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f2931a) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i = this.f2932b;
                this.f2932b = i + 1;
                return ((f) this.f2933c).get(i);
            case 1:
                int i2 = this.f2932b;
                this.f2932b = i2 + 1;
                return ((o.k) this.f2933c).f(i2);
            default:
                try {
                    Object[] objArr = (Object[]) this.f2933c;
                    int i3 = this.f2932b;
                    this.f2932b = i3 + 1;
                    return objArr[i3];
                } catch (ArrayIndexOutOfBoundsException e2) {
                    this.f2932b--;
                    throw new NoSuchElementException(e2.getMessage());
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f2931a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public c(Object[] objArr) {
        this.f2931a = 2;
        q1.d.e(objArr, "array");
        this.f2933c = objArr;
    }
}
