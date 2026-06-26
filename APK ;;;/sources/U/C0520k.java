package u;

import t.C0491c;
import t.C0492d;

/* JADX INFO: renamed from: u.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0520k extends AbstractC0524o {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f4104k = new int[2];

    public static void m(int[] iArr, int i, int i2, int i3, int i4, float f2, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f2) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f2) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f2) + 0.5f);
        int i9 = (int) ((i6 / f2) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    @Override // u.InterfaceC0513d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(u.InterfaceC0513d r24) {
        /*
            Method dump skipped, instruction units count: 913
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u.C0520k.a(u.d):void");
    }

    @Override // u.AbstractC0524o
    public final void d() {
        C0492d c0492d;
        C0492d c0492d2;
        int i;
        C0492d c0492d3;
        C0492d c0492d4;
        int i2;
        C0492d c0492d5 = this.f4115b;
        boolean z2 = c0492d5.f3904a;
        C0516g c0516g = this.f4117e;
        if (z2) {
            c0516g.d(c0492d5.q());
        }
        boolean z3 = c0516g.f4099j;
        C0515f c0515f = this.i;
        C0515f c0515f2 = this.h;
        if (!z3) {
            C0492d c0492d6 = this.f4115b;
            int i3 = c0492d6.f3931p0[0];
            this.d = i3;
            if (i3 != 3) {
                if (i3 == 4 && (c0492d4 = c0492d6.f3897T) != null && ((i2 = c0492d4.f3931p0[0]) == 1 || i2 == 4)) {
                    int iQ = (c0492d4.q() - this.f4115b.f3886I.e()) - this.f4115b.f3888K.e();
                    AbstractC0524o.b(c0515f2, c0492d4.d.h, this.f4115b.f3886I.e());
                    AbstractC0524o.b(c0515f, c0492d4.d.i, -this.f4115b.f3888K.e());
                    c0516g.d(iQ);
                    return;
                }
                if (i3 == 1) {
                    c0516g.d(c0492d6.q());
                }
            }
        } else if (this.d == 4 && (c0492d2 = (c0492d = this.f4115b).f3897T) != null && ((i = c0492d2.f3931p0[0]) == 1 || i == 4)) {
            AbstractC0524o.b(c0515f2, c0492d2.d.h, c0492d.f3886I.e());
            AbstractC0524o.b(c0515f, c0492d2.d.i, -this.f4115b.f3888K.e());
            return;
        }
        if (c0516g.f4099j) {
            C0492d c0492d7 = this.f4115b;
            if (c0492d7.f3904a) {
                C0491c[] c0491cArr = c0492d7.f3894Q;
                C0491c c0491c = c0491cArr[0];
                C0491c c0491c2 = c0491c.f3877f;
                if (c0491c2 != null && c0491cArr[1].f3877f != null) {
                    if (c0492d7.x()) {
                        c0515f2.f4097f = this.f4115b.f3894Q[0].e();
                        c0515f.f4097f = -this.f4115b.f3894Q[1].e();
                        return;
                    }
                    C0515f c0515fH = AbstractC0524o.h(this.f4115b.f3894Q[0]);
                    if (c0515fH != null) {
                        AbstractC0524o.b(c0515f2, c0515fH, this.f4115b.f3894Q[0].e());
                    }
                    C0515f c0515fH2 = AbstractC0524o.h(this.f4115b.f3894Q[1]);
                    if (c0515fH2 != null) {
                        AbstractC0524o.b(c0515f, c0515fH2, -this.f4115b.f3894Q[1].e());
                    }
                    c0515f2.f4094b = true;
                    c0515f.f4094b = true;
                    return;
                }
                if (c0491c2 != null) {
                    C0515f c0515fH3 = AbstractC0524o.h(c0491c);
                    if (c0515fH3 != null) {
                        AbstractC0524o.b(c0515f2, c0515fH3, this.f4115b.f3894Q[0].e());
                        AbstractC0524o.b(c0515f, c0515f2, c0516g.f4098g);
                        return;
                    }
                    return;
                }
                C0491c c0491c3 = c0491cArr[1];
                if (c0491c3.f3877f != null) {
                    C0515f c0515fH4 = AbstractC0524o.h(c0491c3);
                    if (c0515fH4 != null) {
                        AbstractC0524o.b(c0515f, c0515fH4, -this.f4115b.f3894Q[1].e());
                        AbstractC0524o.b(c0515f2, c0515f, -c0516g.f4098g);
                        return;
                    }
                    return;
                }
                if ((c0492d7 instanceof t.i) || c0492d7.f3897T == null || c0492d7.i(7).f3877f != null) {
                    return;
                }
                C0492d c0492d8 = this.f4115b;
                AbstractC0524o.b(c0515f2, c0492d8.f3897T.d.h, c0492d8.r());
                AbstractC0524o.b(c0515f, c0515f2, c0516g.f4098g);
                return;
            }
        }
        if (this.d == 3) {
            C0492d c0492d9 = this.f4115b;
            int i4 = c0492d9.f3933r;
            if (i4 == 2) {
                C0492d c0492d10 = c0492d9.f3897T;
                if (c0492d10 != null) {
                    C0516g c0516g2 = c0492d10.f3910e.f4117e;
                    c0516g.f4101l.add(c0516g2);
                    c0516g2.f4100k.add(c0516g);
                    c0516g.f4094b = true;
                    c0516g.f4100k.add(c0515f2);
                    c0516g.f4100k.add(c0515f);
                }
            } else if (i4 == 3) {
                if (c0492d9.f3934s == 3) {
                    c0515f2.f4093a = this;
                    c0515f.f4093a = this;
                    C0522m c0522m = c0492d9.f3910e;
                    c0522m.h.f4093a = this;
                    c0522m.i.f4093a = this;
                    c0516g.f4093a = this;
                    if (c0492d9.y()) {
                        c0516g.f4101l.add(this.f4115b.f3910e.f4117e);
                        this.f4115b.f3910e.f4117e.f4100k.add(c0516g);
                        C0522m c0522m2 = this.f4115b.f3910e;
                        c0522m2.f4117e.f4093a = this;
                        c0516g.f4101l.add(c0522m2.h);
                        c0516g.f4101l.add(this.f4115b.f3910e.i);
                        this.f4115b.f3910e.h.f4100k.add(c0516g);
                        this.f4115b.f3910e.i.f4100k.add(c0516g);
                    } else if (this.f4115b.x()) {
                        this.f4115b.f3910e.f4117e.f4101l.add(c0516g);
                        c0516g.f4100k.add(this.f4115b.f3910e.f4117e);
                    } else {
                        this.f4115b.f3910e.f4117e.f4101l.add(c0516g);
                    }
                } else {
                    C0516g c0516g3 = c0492d9.f3910e.f4117e;
                    c0516g.f4101l.add(c0516g3);
                    c0516g3.f4100k.add(c0516g);
                    this.f4115b.f3910e.h.f4100k.add(c0516g);
                    this.f4115b.f3910e.i.f4100k.add(c0516g);
                    c0516g.f4094b = true;
                    c0516g.f4100k.add(c0515f2);
                    c0516g.f4100k.add(c0515f);
                    c0515f2.f4101l.add(c0516g);
                    c0515f.f4101l.add(c0516g);
                }
            }
        }
        C0492d c0492d11 = this.f4115b;
        C0491c[] c0491cArr2 = c0492d11.f3894Q;
        C0491c c0491c4 = c0491cArr2[0];
        C0491c c0491c5 = c0491c4.f3877f;
        if (c0491c5 != null && c0491cArr2[1].f3877f != null) {
            if (c0492d11.x()) {
                c0515f2.f4097f = this.f4115b.f3894Q[0].e();
                c0515f.f4097f = -this.f4115b.f3894Q[1].e();
                return;
            }
            C0515f c0515fH5 = AbstractC0524o.h(this.f4115b.f3894Q[0]);
            C0515f c0515fH6 = AbstractC0524o.h(this.f4115b.f3894Q[1]);
            if (c0515fH5 != null) {
                c0515fH5.b(this);
            }
            if (c0515fH6 != null) {
                c0515fH6.b(this);
            }
            this.f4120j = 4;
            return;
        }
        if (c0491c5 != null) {
            C0515f c0515fH7 = AbstractC0524o.h(c0491c4);
            if (c0515fH7 != null) {
                AbstractC0524o.b(c0515f2, c0515fH7, this.f4115b.f3894Q[0].e());
                c(c0515f, c0515f2, 1, c0516g);
                return;
            }
            return;
        }
        C0491c c0491c6 = c0491cArr2[1];
        if (c0491c6.f3877f != null) {
            C0515f c0515fH8 = AbstractC0524o.h(c0491c6);
            if (c0515fH8 != null) {
                AbstractC0524o.b(c0515f, c0515fH8, -this.f4115b.f3894Q[1].e());
                c(c0515f2, c0515f, -1, c0516g);
                return;
            }
            return;
        }
        if ((c0492d11 instanceof t.i) || (c0492d3 = c0492d11.f3897T) == null) {
            return;
        }
        AbstractC0524o.b(c0515f2, c0492d3.d.h, c0492d11.r());
        c(c0515f, c0515f2, 1, c0516g);
    }

    @Override // u.AbstractC0524o
    public final void e() {
        C0515f c0515f = this.h;
        if (c0515f.f4099j) {
            this.f4115b.f3902Y = c0515f.f4098g;
        }
    }

    @Override // u.AbstractC0524o
    public final void f() {
        this.f4116c = null;
        this.h.c();
        this.i.c();
        this.f4117e.c();
        this.f4119g = false;
    }

    @Override // u.AbstractC0524o
    public final boolean k() {
        return this.d != 3 || this.f4115b.f3933r == 0;
    }

    public final void n() {
        this.f4119g = false;
        C0515f c0515f = this.h;
        c0515f.c();
        c0515f.f4099j = false;
        C0515f c0515f2 = this.i;
        c0515f2.c();
        c0515f2.f4099j = false;
        this.f4117e.f4099j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f4115b.f3916h0;
    }
}
