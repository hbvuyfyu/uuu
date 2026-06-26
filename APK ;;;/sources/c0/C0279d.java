package c0;

import U.t;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import p1.l;

/* JADX INFO: renamed from: c0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0279d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f1932a;

    public C0279d(int i) {
        switch (i) {
            case 1:
                this.f1932a = new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                this.f1932a = new LinkedHashMap();
                break;
        }
    }

    public void a(q1.b bVar, l lVar) {
        LinkedHashMap linkedHashMap = this.f1932a;
        if (!linkedHashMap.containsKey(bVar)) {
            linkedHashMap.put(bVar, new f(bVar, lVar));
            return;
        }
        throw new IllegalArgumentException(("A `initializer` with the same `clazz` has already been added: " + t.s(bVar) + '.').toString());
    }

    public A0.c b() {
        Collection collectionValues = this.f1932a.values();
        q1.d.e(collectionValues, "initializers");
        f[] fVarArr = (f[]) collectionValues.toArray(new f[0]);
        return new A0.c((f[]) Arrays.copyOf(fVarArr, fVarArr.length));
    }
}
