package u;

import java.util.Iterator;
import t.C0489a;
import t.C0492d;

/* JADX INFO: renamed from: u.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0519j extends AbstractC0524o {
    @Override // u.InterfaceC0513d
    public final void a(InterfaceC0513d interfaceC0513d) {
        C0489a c0489a = (C0489a) this.f4115b;
        int i = c0489a.f3856s0;
        C0515f c0515f = this.h;
        Iterator it = c0515f.f4101l.iterator();
        int i2 = 0;
        int i3 = -1;
        while (it.hasNext()) {
            int i4 = ((C0515f) it.next()).f4098g;
            if (i3 == -1 || i4 < i3) {
                i3 = i4;
            }
            if (i2 < i4) {
                i2 = i4;
            }
        }
        if (i == 0 || i == 2) {
            c0515f.d(i3 + c0489a.f3858u0);
        } else {
            c0515f.d(i2 + c0489a.f3858u0);
        }
    }

    @Override // u.AbstractC0524o
    public final void d() {
        C0492d c0492d = this.f4115b;
        if (c0492d instanceof C0489a) {
            C0515f c0515f = this.h;
            c0515f.f4094b = true;
            C0489a c0489a = (C0489a) c0492d;
            int i = c0489a.f3856s0;
            boolean z2 = c0489a.f3857t0;
            int i2 = 0;
            if (i == 0) {
                c0515f.f4096e = 4;
                while (i2 < c0489a.r0) {
                    C0492d c0492d2 = c0489a.f4012q0[i2];
                    if (z2 || c0492d2.f3915g0 != 8) {
                        C0515f c0515f2 = c0492d2.d.h;
                        c0515f2.f4100k.add(c0515f);
                        c0515f.f4101l.add(c0515f2);
                    }
                    i2++;
                }
                m(this.f4115b.d.h);
                m(this.f4115b.d.i);
                return;
            }
            if (i == 1) {
                c0515f.f4096e = 5;
                while (i2 < c0489a.r0) {
                    C0492d c0492d3 = c0489a.f4012q0[i2];
                    if (z2 || c0492d3.f3915g0 != 8) {
                        C0515f c0515f3 = c0492d3.d.i;
                        c0515f3.f4100k.add(c0515f);
                        c0515f.f4101l.add(c0515f3);
                    }
                    i2++;
                }
                m(this.f4115b.d.h);
                m(this.f4115b.d.i);
                return;
            }
            if (i == 2) {
                c0515f.f4096e = 6;
                while (i2 < c0489a.r0) {
                    C0492d c0492d4 = c0489a.f4012q0[i2];
                    if (z2 || c0492d4.f3915g0 != 8) {
                        C0515f c0515f4 = c0492d4.f3910e.h;
                        c0515f4.f4100k.add(c0515f);
                        c0515f.f4101l.add(c0515f4);
                    }
                    i2++;
                }
                m(this.f4115b.f3910e.h);
                m(this.f4115b.f3910e.i);
                return;
            }
            if (i != 3) {
                return;
            }
            c0515f.f4096e = 7;
            while (i2 < c0489a.r0) {
                C0492d c0492d5 = c0489a.f4012q0[i2];
                if (z2 || c0492d5.f3915g0 != 8) {
                    C0515f c0515f5 = c0492d5.f3910e.i;
                    c0515f5.f4100k.add(c0515f);
                    c0515f.f4101l.add(c0515f5);
                }
                i2++;
            }
            m(this.f4115b.f3910e.h);
            m(this.f4115b.f3910e.i);
        }
    }

    @Override // u.AbstractC0524o
    public final void e() {
        C0492d c0492d = this.f4115b;
        if (c0492d instanceof C0489a) {
            int i = ((C0489a) c0492d).f3856s0;
            C0515f c0515f = this.h;
            if (i == 0 || i == 1) {
                c0492d.f3902Y = c0515f.f4098g;
            } else {
                c0492d.f3903Z = c0515f.f4098g;
            }
        }
    }

    @Override // u.AbstractC0524o
    public final void f() {
        this.f4116c = null;
        this.h.c();
    }

    @Override // u.AbstractC0524o
    public final boolean k() {
        return false;
    }

    public final void m(C0515f c0515f) {
        C0515f c0515f2 = this.h;
        c0515f2.f4100k.add(c0515f);
        c0515f.f4101l.add(c0515f2);
    }
}
