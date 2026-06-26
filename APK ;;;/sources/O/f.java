package o;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends j implements Map {
    public C0469a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f3676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f3677f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(j jVar) {
        super(0);
        int i = jVar.f3688c;
        b(this.f3688c + i);
        if (this.f3688c != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(jVar.f(i2), jVar.i(i2));
            }
        } else if (i > 0) {
            j1.i.i0(0, 0, i, jVar.f3686a, this.f3686a);
            j1.i.j0(jVar.f3687b, this.f3687b, 0, 0, i << 1);
            this.f3688c = i;
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C0469a c0469a = this.d;
        if (c0469a != null) {
            return c0469a;
        }
        C0469a c0469a2 = new C0469a(this);
        this.d = c0469a2;
        return c0469a2;
    }

    public final boolean j(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean k(Collection collection) {
        int i = this.f3688c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.f3688c;
    }

    @Override // java.util.Map
    public final Set keySet() {
        c cVar = this.f3676e;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c(this);
        this.f3676e = cVar2;
        return cVar2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.f3688c);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        e eVar = this.f3677f;
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e(this);
        this.f3677f = eVar2;
        return eVar2;
    }
}
