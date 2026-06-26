package I;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements K.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f449b;

    public /* synthetic */ f(int i, Object obj) {
        this.f448a = i;
        this.f449b = obj;
    }

    @Override // K.a
    public final void a(Object obj) {
        switch (this.f448a) {
            case 0:
                g gVar = (g) obj;
                if (gVar == null) {
                    gVar = new g(-3);
                }
                ((C.j) this.f449b).D(gVar);
                return;
            default:
                g gVar2 = (g) obj;
                synchronized (h.f454c) {
                    try {
                        o.j jVar = h.d;
                        ArrayList arrayList = (ArrayList) jVar.get((String) this.f449b);
                        if (arrayList == null) {
                            return;
                        }
                        jVar.remove((String) this.f449b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((K.a) arrayList.get(i)).a(gVar2);
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
