package k1;

import L.D;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends D implements Iterator, r1.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3099e;

    public a(c cVar, int i) {
        this.f3099e = i;
        q1.d.e(cVar, "map");
        this.d = cVar;
        this.f487b = -1;
        this.f488c = cVar.h;
        e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f3099e) {
            case 0:
                b();
                int i = this.f486a;
                c cVar = (c) this.d;
                if (i >= cVar.f3107f) {
                    throw new NoSuchElementException();
                }
                this.f486a = i + 1;
                this.f487b = i;
                b bVar = new b(cVar, i);
                e();
                return bVar;
            case 1:
                b();
                int i2 = this.f486a;
                c cVar2 = (c) this.d;
                if (i2 >= cVar2.f3107f) {
                    throw new NoSuchElementException();
                }
                this.f486a = i2 + 1;
                this.f487b = i2;
                Object obj = cVar2.f3103a[i2];
                e();
                return obj;
            default:
                b();
                int i3 = this.f486a;
                c cVar3 = (c) this.d;
                if (i3 >= cVar3.f3107f) {
                    throw new NoSuchElementException();
                }
                this.f486a = i3 + 1;
                this.f487b = i3;
                Object[] objArr = cVar3.f3104b;
                q1.d.b(objArr);
                Object obj2 = objArr[this.f487b];
                e();
                return obj2;
        }
    }
}
