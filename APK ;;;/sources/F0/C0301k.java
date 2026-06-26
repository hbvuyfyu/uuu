package f0;

import java.util.Iterator;

/* JADX INFO: renamed from: f0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0301k implements p1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f2503b;

    public /* synthetic */ C0301k(y yVar, int i) {
        this.f2502a = i;
        this.f2503b = yVar;
    }

    @Override // p1.a
    public final Object a() {
        int i;
        switch (this.f2502a) {
            case 0:
                y yVar = this.f2503b;
                Y.I i2 = yVar.f2558f;
                boolean z2 = false;
                if (yVar.f2559g) {
                    j1.h hVar = yVar.f2555b.f2830f;
                    if (hVar == null || !hVar.isEmpty()) {
                        Iterator it = hVar.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            if (!(((C0299i) it.next()).f2496b instanceof w) && (i = i + 1) < 0) {
                                throw new ArithmeticException("Count overflow has happened.");
                            }
                        }
                    } else {
                        i = 0;
                    }
                    if (i > 1) {
                        z2 = true;
                    }
                }
                i2.a(z2);
                return i1.g.f2869c;
            default:
                y yVar2 = this.f2503b;
                yVar2.getClass();
                return new z(yVar2.f2554a, yVar2.f2555b.f2840r);
        }
    }
}
