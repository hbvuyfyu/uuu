package u;

import r.AbstractC0485e;
import t.C0491c;
import t.C0492d;

/* JADX INFO: renamed from: u.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0522m extends AbstractC0524o {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C0515f f4107k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0510a f4108l;

    @Override // u.InterfaceC0513d
    public final void a(InterfaceC0513d interfaceC0513d) {
        float f2;
        float f3;
        float f4;
        int i;
        if (AbstractC0485e.a(this.f4120j) == 3) {
            C0492d c0492d = this.f4115b;
            l(c0492d.f3887J, c0492d.f3889L, 1);
            return;
        }
        C0516g c0516g = this.f4117e;
        if (c0516g.f4095c && !c0516g.f4099j && this.d == 3) {
            C0492d c0492d2 = this.f4115b;
            int i2 = c0492d2.f3934s;
            if (i2 == 2) {
                C0492d c0492d3 = c0492d2.f3897T;
                if (c0492d3 != null) {
                    if (c0492d3.f3910e.f4117e.f4099j) {
                        c0516g.d((int) ((r5.f4098g * c0492d2.f3941z) + 0.5f));
                    }
                }
            } else if (i2 == 3) {
                C0516g c0516g2 = c0492d2.d.f4117e;
                if (c0516g2.f4099j) {
                    int i3 = c0492d2.f3901X;
                    if (i3 == -1) {
                        f2 = c0516g2.f4098g;
                        f3 = c0492d2.f3900W;
                    } else if (i3 == 0) {
                        f4 = c0516g2.f4098g * c0492d2.f3900W;
                        i = (int) (f4 + 0.5f);
                        c0516g.d(i);
                    } else if (i3 != 1) {
                        i = 0;
                        c0516g.d(i);
                    } else {
                        f2 = c0516g2.f4098g;
                        f3 = c0492d2.f3900W;
                    }
                    f4 = f2 / f3;
                    i = (int) (f4 + 0.5f);
                    c0516g.d(i);
                }
            }
        }
        C0515f c0515f = this.h;
        if (c0515f.f4095c) {
            C0515f c0515f2 = this.i;
            if (c0515f2.f4095c) {
                if (c0515f.f4099j && c0515f2.f4099j && c0516g.f4099j) {
                    return;
                }
                if (!c0516g.f4099j && this.d == 3) {
                    C0492d c0492d4 = this.f4115b;
                    if (c0492d4.f3933r == 0 && !c0492d4.y()) {
                        C0515f c0515f3 = (C0515f) c0515f.f4101l.get(0);
                        C0515f c0515f4 = (C0515f) c0515f2.f4101l.get(0);
                        int i4 = c0515f3.f4098g + c0515f.f4097f;
                        int i5 = c0515f4.f4098g + c0515f2.f4097f;
                        c0515f.d(i4);
                        c0515f2.d(i5);
                        c0516g.d(i5 - i4);
                        return;
                    }
                }
                if (!c0516g.f4099j && this.d == 3 && this.f4114a == 1 && c0515f.f4101l.size() > 0 && c0515f2.f4101l.size() > 0) {
                    C0515f c0515f5 = (C0515f) c0515f.f4101l.get(0);
                    int i6 = (((C0515f) c0515f2.f4101l.get(0)).f4098g + c0515f2.f4097f) - (c0515f5.f4098g + c0515f.f4097f);
                    int i7 = c0516g.f4102m;
                    if (i6 < i7) {
                        c0516g.d(i6);
                    } else {
                        c0516g.d(i7);
                    }
                }
                if (c0516g.f4099j && c0515f.f4101l.size() > 0 && c0515f2.f4101l.size() > 0) {
                    C0515f c0515f6 = (C0515f) c0515f.f4101l.get(0);
                    C0515f c0515f7 = (C0515f) c0515f2.f4101l.get(0);
                    int i8 = c0515f6.f4098g;
                    int i9 = c0515f.f4097f + i8;
                    int i10 = c0515f7.f4098g;
                    int i11 = c0515f2.f4097f + i10;
                    float f5 = this.f4115b.f3911e0;
                    if (c0515f6 == c0515f7) {
                        f5 = 0.5f;
                    } else {
                        i8 = i9;
                        i10 = i11;
                    }
                    c0515f.d((int) ((((i10 - i8) - c0516g.f4098g) * f5) + i8 + 0.5f));
                    c0515f2.d(c0515f.f4098g + c0516g.f4098g);
                }
            }
        }
    }

    @Override // u.AbstractC0524o
    public final void d() {
        C0492d c0492d;
        C0492d c0492d2;
        C0492d c0492d3;
        C0492d c0492d4;
        C0492d c0492d5 = this.f4115b;
        boolean z2 = c0492d5.f3904a;
        C0516g c0516g = this.f4117e;
        if (z2) {
            c0516g.d(c0492d5.k());
        }
        boolean z3 = c0516g.f4099j;
        C0515f c0515f = this.i;
        C0515f c0515f2 = this.h;
        if (!z3) {
            C0492d c0492d6 = this.f4115b;
            this.d = c0492d6.f3931p0[1];
            if (c0492d6.f3883E) {
                this.f4108l = new C0510a(this);
            }
            int i = this.d;
            if (i != 3) {
                if (i == 4 && (c0492d4 = this.f4115b.f3897T) != null && c0492d4.f3931p0[1] == 1) {
                    int iK = (c0492d4.k() - this.f4115b.f3887J.e()) - this.f4115b.f3889L.e();
                    AbstractC0524o.b(c0515f2, c0492d4.f3910e.h, this.f4115b.f3887J.e());
                    AbstractC0524o.b(c0515f, c0492d4.f3910e.i, -this.f4115b.f3889L.e());
                    c0516g.d(iK);
                    return;
                }
                if (i == 1) {
                    c0516g.d(this.f4115b.k());
                }
            }
        } else if (this.d == 4 && (c0492d2 = (c0492d = this.f4115b).f3897T) != null && c0492d2.f3931p0[1] == 1) {
            AbstractC0524o.b(c0515f2, c0492d2.f3910e.h, c0492d.f3887J.e());
            AbstractC0524o.b(c0515f, c0492d2.f3910e.i, -this.f4115b.f3889L.e());
            return;
        }
        boolean z4 = c0516g.f4099j;
        C0515f c0515f3 = this.f4107k;
        if (z4) {
            C0492d c0492d7 = this.f4115b;
            if (c0492d7.f3904a) {
                C0491c[] c0491cArr = c0492d7.f3894Q;
                C0491c c0491c = c0491cArr[2];
                C0491c c0491c2 = c0491c.f3877f;
                if (c0491c2 != null && c0491cArr[3].f3877f != null) {
                    if (c0492d7.y()) {
                        c0515f2.f4097f = this.f4115b.f3894Q[2].e();
                        c0515f.f4097f = -this.f4115b.f3894Q[3].e();
                    } else {
                        C0515f c0515fH = AbstractC0524o.h(this.f4115b.f3894Q[2]);
                        if (c0515fH != null) {
                            AbstractC0524o.b(c0515f2, c0515fH, this.f4115b.f3894Q[2].e());
                        }
                        C0515f c0515fH2 = AbstractC0524o.h(this.f4115b.f3894Q[3]);
                        if (c0515fH2 != null) {
                            AbstractC0524o.b(c0515f, c0515fH2, -this.f4115b.f3894Q[3].e());
                        }
                        c0515f2.f4094b = true;
                        c0515f.f4094b = true;
                    }
                    C0492d c0492d8 = this.f4115b;
                    if (c0492d8.f3883E) {
                        AbstractC0524o.b(c0515f3, c0515f2, c0492d8.f3905a0);
                        return;
                    }
                    return;
                }
                if (c0491c2 != null) {
                    C0515f c0515fH3 = AbstractC0524o.h(c0491c);
                    if (c0515fH3 != null) {
                        AbstractC0524o.b(c0515f2, c0515fH3, this.f4115b.f3894Q[2].e());
                        AbstractC0524o.b(c0515f, c0515f2, c0516g.f4098g);
                        C0492d c0492d9 = this.f4115b;
                        if (c0492d9.f3883E) {
                            AbstractC0524o.b(c0515f3, c0515f2, c0492d9.f3905a0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C0491c c0491c3 = c0491cArr[3];
                if (c0491c3.f3877f != null) {
                    C0515f c0515fH4 = AbstractC0524o.h(c0491c3);
                    if (c0515fH4 != null) {
                        AbstractC0524o.b(c0515f, c0515fH4, -this.f4115b.f3894Q[3].e());
                        AbstractC0524o.b(c0515f2, c0515f, -c0516g.f4098g);
                    }
                    C0492d c0492d10 = this.f4115b;
                    if (c0492d10.f3883E) {
                        AbstractC0524o.b(c0515f3, c0515f2, c0492d10.f3905a0);
                        return;
                    }
                    return;
                }
                C0491c c0491c4 = c0491cArr[4];
                if (c0491c4.f3877f != null) {
                    C0515f c0515fH5 = AbstractC0524o.h(c0491c4);
                    if (c0515fH5 != null) {
                        AbstractC0524o.b(c0515f3, c0515fH5, 0);
                        AbstractC0524o.b(c0515f2, c0515f3, -this.f4115b.f3905a0);
                        AbstractC0524o.b(c0515f, c0515f2, c0516g.f4098g);
                        return;
                    }
                    return;
                }
                if ((c0492d7 instanceof t.i) || c0492d7.f3897T == null || c0492d7.i(7).f3877f != null) {
                    return;
                }
                C0492d c0492d11 = this.f4115b;
                AbstractC0524o.b(c0515f2, c0492d11.f3897T.f3910e.h, c0492d11.s());
                AbstractC0524o.b(c0515f, c0515f2, c0516g.f4098g);
                C0492d c0492d12 = this.f4115b;
                if (c0492d12.f3883E) {
                    AbstractC0524o.b(c0515f3, c0515f2, c0492d12.f3905a0);
                    return;
                }
                return;
            }
        }
        if (z4 || this.d != 3) {
            c0516g.b(this);
        } else {
            C0492d c0492d13 = this.f4115b;
            int i2 = c0492d13.f3934s;
            if (i2 == 2) {
                C0492d c0492d14 = c0492d13.f3897T;
                if (c0492d14 != null) {
                    C0516g c0516g2 = c0492d14.f3910e.f4117e;
                    c0516g.f4101l.add(c0516g2);
                    c0516g2.f4100k.add(c0516g);
                    c0516g.f4094b = true;
                    c0516g.f4100k.add(c0515f2);
                    c0516g.f4100k.add(c0515f);
                }
            } else if (i2 == 3 && !c0492d13.y()) {
                C0492d c0492d15 = this.f4115b;
                if (c0492d15.f3933r != 3) {
                    C0516g c0516g3 = c0492d15.d.f4117e;
                    c0516g.f4101l.add(c0516g3);
                    c0516g3.f4100k.add(c0516g);
                    c0516g.f4094b = true;
                    c0516g.f4100k.add(c0515f2);
                    c0516g.f4100k.add(c0515f);
                }
            }
        }
        C0492d c0492d16 = this.f4115b;
        C0491c[] c0491cArr2 = c0492d16.f3894Q;
        C0491c c0491c5 = c0491cArr2[2];
        C0491c c0491c6 = c0491c5.f3877f;
        if (c0491c6 != null && c0491cArr2[3].f3877f != null) {
            if (c0492d16.y()) {
                c0515f2.f4097f = this.f4115b.f3894Q[2].e();
                c0515f.f4097f = -this.f4115b.f3894Q[3].e();
            } else {
                C0515f c0515fH6 = AbstractC0524o.h(this.f4115b.f3894Q[2]);
                C0515f c0515fH7 = AbstractC0524o.h(this.f4115b.f3894Q[3]);
                if (c0515fH6 != null) {
                    c0515fH6.b(this);
                }
                if (c0515fH7 != null) {
                    c0515fH7.b(this);
                }
                this.f4120j = 4;
            }
            if (this.f4115b.f3883E) {
                c(c0515f3, c0515f2, 1, this.f4108l);
            }
        } else if (c0491c6 != null) {
            C0515f c0515fH8 = AbstractC0524o.h(c0491c5);
            if (c0515fH8 != null) {
                AbstractC0524o.b(c0515f2, c0515fH8, this.f4115b.f3894Q[2].e());
                c(c0515f, c0515f2, 1, c0516g);
                if (this.f4115b.f3883E) {
                    c(c0515f3, c0515f2, 1, this.f4108l);
                }
                if (this.d == 3) {
                    C0492d c0492d17 = this.f4115b;
                    if (c0492d17.f3900W > 0.0f) {
                        C0520k c0520k = c0492d17.d;
                        if (c0520k.d == 3) {
                            c0520k.f4117e.f4100k.add(c0516g);
                            c0516g.f4101l.add(this.f4115b.d.f4117e);
                            c0516g.f4093a = this;
                        }
                    }
                }
            }
        } else {
            C0491c c0491c7 = c0491cArr2[3];
            if (c0491c7.f3877f != null) {
                C0515f c0515fH9 = AbstractC0524o.h(c0491c7);
                if (c0515fH9 != null) {
                    AbstractC0524o.b(c0515f, c0515fH9, -this.f4115b.f3894Q[3].e());
                    c(c0515f2, c0515f, -1, c0516g);
                    if (this.f4115b.f3883E) {
                        c(c0515f3, c0515f2, 1, this.f4108l);
                    }
                }
            } else {
                C0491c c0491c8 = c0491cArr2[4];
                if (c0491c8.f3877f != null) {
                    C0515f c0515fH10 = AbstractC0524o.h(c0491c8);
                    if (c0515fH10 != null) {
                        AbstractC0524o.b(c0515f3, c0515fH10, 0);
                        c(c0515f2, c0515f3, -1, this.f4108l);
                        c(c0515f, c0515f2, 1, c0516g);
                    }
                } else if (!(c0492d16 instanceof t.i) && (c0492d3 = c0492d16.f3897T) != null) {
                    AbstractC0524o.b(c0515f2, c0492d3.f3910e.h, c0492d16.s());
                    c(c0515f, c0515f2, 1, c0516g);
                    if (this.f4115b.f3883E) {
                        c(c0515f3, c0515f2, 1, this.f4108l);
                    }
                    if (this.d == 3) {
                        C0492d c0492d18 = this.f4115b;
                        if (c0492d18.f3900W > 0.0f) {
                            C0520k c0520k2 = c0492d18.d;
                            if (c0520k2.d == 3) {
                                c0520k2.f4117e.f4100k.add(c0516g);
                                c0516g.f4101l.add(this.f4115b.d.f4117e);
                                c0516g.f4093a = this;
                            }
                        }
                    }
                }
            }
        }
        if (c0516g.f4101l.size() == 0) {
            c0516g.f4095c = true;
        }
    }

    @Override // u.AbstractC0524o
    public final void e() {
        C0515f c0515f = this.h;
        if (c0515f.f4099j) {
            this.f4115b.f3903Z = c0515f.f4098g;
        }
    }

    @Override // u.AbstractC0524o
    public final void f() {
        this.f4116c = null;
        this.h.c();
        this.i.c();
        this.f4107k.c();
        this.f4117e.c();
        this.f4119g = false;
    }

    @Override // u.AbstractC0524o
    public final boolean k() {
        return this.d != 3 || this.f4115b.f3934s == 0;
    }

    public final void m() {
        this.f4119g = false;
        C0515f c0515f = this.h;
        c0515f.c();
        c0515f.f4099j = false;
        C0515f c0515f2 = this.i;
        c0515f2.c();
        c0515f2.f4099j = false;
        C0515f c0515f3 = this.f4107k;
        c0515f3.c();
        c0515f3.f4099j = false;
        this.f4117e.f4099j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f4115b.f3916h0;
    }
}
