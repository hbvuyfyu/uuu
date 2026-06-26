package u;

import r.AbstractC0485e;
import t.C0491c;
import t.C0492d;

/* JADX INFO: renamed from: u.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0524o implements InterfaceC0513d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0492d f4115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0521l f4116c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0516g f4117e = new C0516g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4118f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4119g = false;
    public final C0515f h = new C0515f(this);
    public final C0515f i = new C0515f(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4120j = 1;

    public AbstractC0524o(C0492d c0492d) {
        this.f4115b = c0492d;
    }

    public static void b(C0515f c0515f, C0515f c0515f2, int i) {
        c0515f.f4101l.add(c0515f2);
        c0515f.f4097f = i;
        c0515f2.f4100k.add(c0515f);
    }

    public static C0515f h(C0491c c0491c) {
        C0491c c0491c2 = c0491c.f3877f;
        if (c0491c2 == null) {
            return null;
        }
        int iA = AbstractC0485e.a(c0491c2.f3876e);
        C0492d c0492d = c0491c2.d;
        if (iA == 1) {
            return c0492d.d.h;
        }
        if (iA == 2) {
            return c0492d.f3910e.h;
        }
        if (iA == 3) {
            return c0492d.d.i;
        }
        if (iA == 4) {
            return c0492d.f3910e.i;
        }
        if (iA != 5) {
            return null;
        }
        return c0492d.f3910e.f4107k;
    }

    public static C0515f i(C0491c c0491c, int i) {
        C0491c c0491c2 = c0491c.f3877f;
        if (c0491c2 == null) {
            return null;
        }
        C0492d c0492d = c0491c2.d;
        AbstractC0524o abstractC0524o = i == 0 ? c0492d.d : c0492d.f3910e;
        int iA = AbstractC0485e.a(c0491c2.f3876e);
        if (iA == 1 || iA == 2) {
            return abstractC0524o.h;
        }
        if (iA == 3 || iA == 4) {
            return abstractC0524o.i;
        }
        return null;
    }

    public final void c(C0515f c0515f, C0515f c0515f2, int i, C0516g c0516g) {
        c0515f.f4101l.add(c0515f2);
        c0515f.f4101l.add(this.f4117e);
        c0515f.h = i;
        c0515f.i = c0516g;
        c0515f2.f4100k.add(c0515f);
        c0516g.f4100k.add(c0515f);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i, int i2) {
        if (i2 == 0) {
            C0492d c0492d = this.f4115b;
            int i3 = c0492d.f3937v;
            int iMax = Math.max(c0492d.f3936u, i);
            if (i3 > 0) {
                iMax = Math.min(i3, i);
            }
            if (iMax != i) {
                return iMax;
            }
        } else {
            C0492d c0492d2 = this.f4115b;
            int i4 = c0492d2.f3940y;
            int iMax2 = Math.max(c0492d2.f3939x, i);
            if (i4 > 0) {
                iMax2 = Math.min(i4, i);
            }
            if (iMax2 != i) {
                return iMax2;
            }
        }
        return i;
    }

    public long j() {
        if (this.f4117e.f4099j) {
            return r2.f4098g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(t.C0491c r12, t.C0491c r13, int r14) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u.AbstractC0524o.l(t.c, t.c, int):void");
    }
}
