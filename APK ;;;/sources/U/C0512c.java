package u;

import java.util.ArrayList;
import java.util.Iterator;
import t.C0491c;
import t.C0492d;
import t.C0493e;

/* JADX INFO: renamed from: u.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0512c extends AbstractC0524o {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f4085k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4086l;

    public C0512c(C0492d c0492d, int i) {
        C0492d c0492d2;
        super(c0492d);
        this.f4085k = new ArrayList();
        this.f4118f = i;
        C0492d c0492d3 = this.f4115b;
        C0492d c0492dM = c0492d3.m(i);
        while (true) {
            C0492d c0492d4 = c0492dM;
            c0492d2 = c0492d3;
            c0492d3 = c0492d4;
            if (c0492d3 == null) {
                break;
            } else {
                c0492dM = c0492d3.m(this.f4118f);
            }
        }
        this.f4115b = c0492d2;
        int i2 = this.f4118f;
        AbstractC0524o abstractC0524o = i2 == 0 ? c0492d2.d : i2 == 1 ? c0492d2.f3910e : null;
        ArrayList<AbstractC0524o> arrayList = this.f4085k;
        arrayList.add(abstractC0524o);
        C0492d c0492dL = c0492d2.l(this.f4118f);
        while (c0492dL != null) {
            int i3 = this.f4118f;
            arrayList.add(i3 == 0 ? c0492dL.d : i3 == 1 ? c0492dL.f3910e : null);
            c0492dL = c0492dL.l(this.f4118f);
        }
        for (AbstractC0524o abstractC0524o2 : arrayList) {
            int i4 = this.f4118f;
            if (i4 == 0) {
                abstractC0524o2.f4115b.f3906b = this;
            } else if (i4 == 1) {
                abstractC0524o2.f4115b.f3907c = this;
            }
        }
        if (this.f4118f == 0 && ((C0493e) this.f4115b.f3897T).v0 && arrayList.size() > 1) {
            this.f4115b = ((AbstractC0524o) arrayList.get(arrayList.size() - 1)).f4115b;
        }
        this.f4086l = this.f4118f == 0 ? this.f4115b.f3917i0 : this.f4115b.f3919j0;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0152  */
    @Override // u.InterfaceC0513d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(u.InterfaceC0513d r28) {
        /*
            Method dump skipped, instruction units count: 950
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u.C0512c.a(u.d):void");
    }

    @Override // u.AbstractC0524o
    public final void d() {
        ArrayList arrayList = this.f4085k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC0524o) it.next()).d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        C0492d c0492d = ((AbstractC0524o) arrayList.get(0)).f4115b;
        C0492d c0492d2 = ((AbstractC0524o) arrayList.get(size - 1)).f4115b;
        int i = this.f4118f;
        C0515f c0515f = this.i;
        C0515f c0515f2 = this.h;
        if (i == 0) {
            C0491c c0491c = c0492d.f3886I;
            C0491c c0491c2 = c0492d2.f3888K;
            C0515f c0515fI = AbstractC0524o.i(c0491c, 0);
            int iE = c0491c.e();
            C0492d c0492dM = m();
            if (c0492dM != null) {
                iE = c0492dM.f3886I.e();
            }
            if (c0515fI != null) {
                AbstractC0524o.b(c0515f2, c0515fI, iE);
            }
            C0515f c0515fI2 = AbstractC0524o.i(c0491c2, 0);
            int iE2 = c0491c2.e();
            C0492d c0492dN = n();
            if (c0492dN != null) {
                iE2 = c0492dN.f3888K.e();
            }
            if (c0515fI2 != null) {
                AbstractC0524o.b(c0515f, c0515fI2, -iE2);
            }
        } else {
            C0491c c0491c3 = c0492d.f3887J;
            C0491c c0491c4 = c0492d2.f3889L;
            C0515f c0515fI3 = AbstractC0524o.i(c0491c3, 1);
            int iE3 = c0491c3.e();
            C0492d c0492dM2 = m();
            if (c0492dM2 != null) {
                iE3 = c0492dM2.f3887J.e();
            }
            if (c0515fI3 != null) {
                AbstractC0524o.b(c0515f2, c0515fI3, iE3);
            }
            C0515f c0515fI4 = AbstractC0524o.i(c0491c4, 1);
            int iE4 = c0491c4.e();
            C0492d c0492dN2 = n();
            if (c0492dN2 != null) {
                iE4 = c0492dN2.f3889L.e();
            }
            if (c0515fI4 != null) {
                AbstractC0524o.b(c0515f, c0515fI4, -iE4);
            }
        }
        c0515f2.f4093a = this;
        c0515f.f4093a = this;
    }

    @Override // u.AbstractC0524o
    public final void e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f4085k;
            if (i >= arrayList.size()) {
                return;
            }
            ((AbstractC0524o) arrayList.get(i)).e();
            i++;
        }
    }

    @Override // u.AbstractC0524o
    public final void f() {
        this.f4116c = null;
        Iterator it = this.f4085k.iterator();
        while (it.hasNext()) {
            ((AbstractC0524o) it.next()).f();
        }
    }

    @Override // u.AbstractC0524o
    public final long j() {
        ArrayList arrayList = this.f4085k;
        int size = arrayList.size();
        long j2 = 0;
        for (int i = 0; i < size; i++) {
            AbstractC0524o abstractC0524o = (AbstractC0524o) arrayList.get(i);
            j2 = ((long) abstractC0524o.i.f4097f) + abstractC0524o.j() + j2 + ((long) abstractC0524o.h.f4097f);
        }
        return j2;
    }

    @Override // u.AbstractC0524o
    public final boolean k() {
        ArrayList arrayList = this.f4085k;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((AbstractC0524o) arrayList.get(i)).k()) {
                return false;
            }
        }
        return true;
    }

    public final C0492d m() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f4085k;
            if (i >= arrayList.size()) {
                return null;
            }
            C0492d c0492d = ((AbstractC0524o) arrayList.get(i)).f4115b;
            if (c0492d.f3915g0 != 8) {
                return c0492d;
            }
            i++;
        }
    }

    public final C0492d n() {
        ArrayList arrayList = this.f4085k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0492d c0492d = ((AbstractC0524o) arrayList.get(size)).f4115b;
            if (c0492d.f3915g0 != 8) {
                return c0492d;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f4118f == 0 ? "horizontal : " : "vertical : ");
        for (AbstractC0524o abstractC0524o : this.f4085k) {
            sb.append("<");
            sb.append(abstractC0524o);
            sb.append("> ");
        }
        return sb.toString();
    }
}
