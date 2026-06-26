package u;

import t.C0492d;

/* JADX INFO: renamed from: u.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0518i extends AbstractC0524o {
    @Override // u.InterfaceC0513d
    public final void a(InterfaceC0513d interfaceC0513d) {
        C0515f c0515f = this.h;
        if (c0515f.f4095c && !c0515f.f4099j) {
            c0515f.d((int) ((((C0515f) c0515f.f4101l.get(0)).f4098g * ((t.h) this.f4115b).f4008q0) + 0.5f));
        }
    }

    @Override // u.AbstractC0524o
    public final void d() {
        C0492d c0492d = this.f4115b;
        t.h hVar = (t.h) c0492d;
        int i = hVar.r0;
        int i2 = hVar.f4009s0;
        int i3 = hVar.f4011u0;
        C0515f c0515f = this.h;
        if (i3 == 1) {
            if (i != -1) {
                c0515f.f4101l.add(c0492d.f3897T.d.h);
                this.f4115b.f3897T.d.h.f4100k.add(c0515f);
                c0515f.f4097f = i;
            } else if (i2 != -1) {
                c0515f.f4101l.add(c0492d.f3897T.d.i);
                this.f4115b.f3897T.d.i.f4100k.add(c0515f);
                c0515f.f4097f = -i2;
            } else {
                c0515f.f4094b = true;
                c0515f.f4101l.add(c0492d.f3897T.d.i);
                this.f4115b.f3897T.d.i.f4100k.add(c0515f);
            }
            m(this.f4115b.d.h);
            m(this.f4115b.d.i);
            return;
        }
        if (i != -1) {
            c0515f.f4101l.add(c0492d.f3897T.f3910e.h);
            this.f4115b.f3897T.f3910e.h.f4100k.add(c0515f);
            c0515f.f4097f = i;
        } else if (i2 != -1) {
            c0515f.f4101l.add(c0492d.f3897T.f3910e.i);
            this.f4115b.f3897T.f3910e.i.f4100k.add(c0515f);
            c0515f.f4097f = -i2;
        } else {
            c0515f.f4094b = true;
            c0515f.f4101l.add(c0492d.f3897T.f3910e.i);
            this.f4115b.f3897T.f3910e.i.f4100k.add(c0515f);
        }
        m(this.f4115b.f3910e.h);
        m(this.f4115b.f3910e.i);
    }

    @Override // u.AbstractC0524o
    public final void e() {
        C0492d c0492d = this.f4115b;
        int i = ((t.h) c0492d).f4011u0;
        C0515f c0515f = this.h;
        if (i == 1) {
            c0492d.f3902Y = c0515f.f4098g;
        } else {
            c0492d.f3903Z = c0515f.f4098g;
        }
    }

    @Override // u.AbstractC0524o
    public final void f() {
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
