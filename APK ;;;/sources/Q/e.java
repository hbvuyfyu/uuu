package q;

import l.AbstractC0437z;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends AbstractC0437z {
    @Override // l.AbstractC0437z
    public final boolean a(g gVar, C0478c c0478c) {
        C0478c c0478c2 = C0478c.f3707b;
        synchronized (gVar) {
            try {
                if (gVar.f3720b != c0478c) {
                    return false;
                }
                gVar.f3720b = c0478c2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // l.AbstractC0437z
    public final boolean b(g gVar, Object obj, Object obj2) {
        synchronized (gVar) {
            try {
                if (gVar.f3719a != obj) {
                    return false;
                }
                gVar.f3719a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // l.AbstractC0437z
    public final boolean c(g gVar, f fVar, f fVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f3721c != fVar) {
                    return false;
                }
                gVar.f3721c = fVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // l.AbstractC0437z
    public final void r(f fVar, f fVar2) {
        fVar.f3715b = fVar2;
    }

    @Override // l.AbstractC0437z
    public final void v(f fVar, Thread thread) {
        fVar.f3714a = thread;
    }
}
