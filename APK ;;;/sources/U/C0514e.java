package u;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import t.C0492d;
import t.C0493e;
import w.C0534f;

/* JADX INFO: renamed from: u.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0514e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0493e f4087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4089c;
    public C0493e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f4090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0534f f4091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0511b f4092g;
    public ArrayList h;

    public final void a(C0515f c0515f, int i, ArrayList arrayList, C0521l c0521l) {
        AbstractC0524o abstractC0524o = c0515f.d;
        if (abstractC0524o.f4116c == null) {
            C0493e c0493e = this.f4087a;
            if (abstractC0524o == c0493e.d || abstractC0524o == c0493e.f3910e) {
                return;
            }
            if (c0521l == null) {
                c0521l = new C0521l();
                c0521l.f4105a = null;
                c0521l.f4106b = new ArrayList();
                c0521l.f4105a = abstractC0524o;
                arrayList.add(c0521l);
            }
            abstractC0524o.f4116c = c0521l;
            c0521l.f4106b.add(abstractC0524o);
            C0515f c0515f2 = abstractC0524o.h;
            for (InterfaceC0513d interfaceC0513d : c0515f2.f4100k) {
                if (interfaceC0513d instanceof C0515f) {
                    a((C0515f) interfaceC0513d, i, arrayList, c0521l);
                }
            }
            C0515f c0515f3 = abstractC0524o.i;
            for (InterfaceC0513d interfaceC0513d2 : c0515f3.f4100k) {
                if (interfaceC0513d2 instanceof C0515f) {
                    a((C0515f) interfaceC0513d2, i, arrayList, c0521l);
                }
            }
            if (i == 1 && (abstractC0524o instanceof C0522m)) {
                for (InterfaceC0513d interfaceC0513d3 : ((C0522m) abstractC0524o).f4107k.f4100k) {
                    if (interfaceC0513d3 instanceof C0515f) {
                        a((C0515f) interfaceC0513d3, i, arrayList, c0521l);
                    }
                }
            }
            Iterator it = c0515f2.f4101l.iterator();
            while (it.hasNext()) {
                a((C0515f) it.next(), i, arrayList, c0521l);
            }
            Iterator it2 = c0515f3.f4101l.iterator();
            while (it2.hasNext()) {
                a((C0515f) it2.next(), i, arrayList, c0521l);
            }
            if (i == 1 && (abstractC0524o instanceof C0522m)) {
                Iterator it3 = ((C0522m) abstractC0524o).f4107k.f4101l.iterator();
                while (it3.hasNext()) {
                    a((C0515f) it3.next(), i, arrayList, c0521l);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x0270 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x026a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x018f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(t.C0493e r23) {
        /*
            Method dump skipped, instruction units count: 795
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u.C0514e.b(t.e):void");
    }

    public final void c() {
        ArrayList<AbstractC0524o> arrayList = this.f4090e;
        arrayList.clear();
        C0493e c0493e = this.d;
        c0493e.d.f();
        c0493e.f3910e.f();
        arrayList.add(c0493e.d);
        arrayList.add(c0493e.f3910e);
        HashSet hashSet = null;
        for (C0492d c0492d : c0493e.f3953q0) {
            if (c0492d instanceof t.h) {
                C0518i c0518i = new C0518i(c0492d);
                c0492d.d.f();
                c0492d.f3910e.f();
                c0518i.f4118f = ((t.h) c0492d).f4011u0;
                arrayList.add(c0518i);
            } else {
                if (c0492d.x()) {
                    if (c0492d.f3906b == null) {
                        c0492d.f3906b = new C0512c(c0492d, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c0492d.f3906b);
                } else {
                    arrayList.add(c0492d.d);
                }
                if (c0492d.y()) {
                    if (c0492d.f3907c == null) {
                        c0492d.f3907c = new C0512c(c0492d, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c0492d.f3907c);
                } else {
                    arrayList.add(c0492d.f3910e);
                }
                if (c0492d instanceof t.i) {
                    arrayList.add(new C0519j(c0492d));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC0524o) it.next()).f();
        }
        for (AbstractC0524o abstractC0524o : arrayList) {
            if (abstractC0524o.f4115b != c0493e) {
                abstractC0524o.d();
            }
        }
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        C0493e c0493e2 = this.f4087a;
        e(c0493e2.d, 0, arrayList2);
        e(c0493e2.f3910e, 1, arrayList2);
        this.f4088b = false;
    }

    public final int d(C0493e c0493e, int i) {
        ArrayList arrayList;
        int i2;
        long jMax;
        float f2;
        C0493e c0493e2 = c0493e;
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        long j2 = 0;
        int i3 = 0;
        long jMax2 = 0;
        while (i3 < size) {
            AbstractC0524o abstractC0524o = ((C0521l) arrayList2.get(i3)).f4105a;
            if (!(abstractC0524o instanceof C0512c) ? !(i != 0 ? (abstractC0524o instanceof C0522m) : (abstractC0524o instanceof C0520k)) : ((C0512c) abstractC0524o).f4118f != i) {
                C0515f c0515f = (i == 0 ? c0493e2.d : c0493e2.f3910e).h;
                C0515f c0515f2 = (i == 0 ? c0493e2.d : c0493e2.f3910e).i;
                boolean zContains = abstractC0524o.h.f4101l.contains(c0515f);
                C0515f c0515f3 = abstractC0524o.i;
                boolean zContains2 = c0515f3.f4101l.contains(c0515f2);
                long j3 = abstractC0524o.j();
                C0515f c0515f4 = abstractC0524o.h;
                if (zContains && zContains2) {
                    long jB = C0521l.b(c0515f4, j2);
                    arrayList = arrayList2;
                    long jA = C0521l.a(c0515f3, j2);
                    long j4 = jB - j3;
                    int i4 = c0515f3.f4097f;
                    i2 = i3;
                    if (j4 >= (-i4)) {
                        j4 += (long) i4;
                    }
                    long j5 = c0515f4.f4097f;
                    long j6 = ((-jA) - j3) - j5;
                    if (j6 >= j5) {
                        j6 -= j5;
                    }
                    C0492d c0492d = abstractC0524o.f4115b;
                    if (i == 0) {
                        f2 = c0492d.f3909d0;
                    } else if (i == 1) {
                        f2 = c0492d.f3911e0;
                    } else {
                        c0492d.getClass();
                        f2 = -1.0f;
                    }
                    float f3 = f2 > 0.0f ? (long) ((j4 / (1.0f - f2)) + (j6 / f2)) : 0L;
                    jMax = (((long) c0515f4.f4097f) + ((((long) ((f3 * f2) + 0.5f)) + j3) + ((long) (((1.0f - f2) * f3) + 0.5f)))) - ((long) c0515f3.f4097f);
                } else {
                    arrayList = arrayList2;
                    i2 = i3;
                    jMax = zContains ? Math.max(C0521l.b(c0515f4, c0515f4.f4097f), ((long) c0515f4.f4097f) + j3) : zContains2 ? Math.max(-C0521l.a(c0515f3, c0515f3.f4097f), ((long) (-c0515f3.f4097f)) + j3) : (abstractC0524o.j() + ((long) c0515f4.f4097f)) - ((long) c0515f3.f4097f);
                }
            } else {
                arrayList = arrayList2;
                jMax = j2;
                i2 = i3;
            }
            jMax2 = Math.max(jMax2, jMax);
            i3 = i2 + 1;
            arrayList2 = arrayList;
            c0493e2 = c0493e;
            j2 = 0;
        }
        return (int) jMax2;
    }

    public final void e(AbstractC0524o abstractC0524o, int i, ArrayList arrayList) {
        C0515f c0515f;
        Iterator it = abstractC0524o.h.f4100k.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            c0515f = abstractC0524o.i;
            if (!zHasNext) {
                break;
            }
            InterfaceC0513d interfaceC0513d = (InterfaceC0513d) it.next();
            if (interfaceC0513d instanceof C0515f) {
                a((C0515f) interfaceC0513d, i, arrayList, null);
            } else if (interfaceC0513d instanceof AbstractC0524o) {
                a(((AbstractC0524o) interfaceC0513d).h, i, arrayList, null);
            }
        }
        for (InterfaceC0513d interfaceC0513d2 : c0515f.f4100k) {
            if (interfaceC0513d2 instanceof C0515f) {
                a((C0515f) interfaceC0513d2, i, arrayList, null);
            } else if (interfaceC0513d2 instanceof AbstractC0524o) {
                a(((AbstractC0524o) interfaceC0513d2).i, i, arrayList, null);
            }
        }
        if (i == 1) {
            for (InterfaceC0513d interfaceC0513d3 : ((C0522m) abstractC0524o).f4107k.f4100k) {
                if (interfaceC0513d3 instanceof C0515f) {
                    a((C0515f) interfaceC0513d3, i, arrayList, null);
                }
            }
        }
    }

    public final void f(int i, int i2, int i3, int i4, C0492d c0492d) {
        C0511b c0511b = this.f4092g;
        c0511b.f4078a = i;
        c0511b.f4079b = i3;
        c0511b.f4080c = i2;
        c0511b.d = i4;
        this.f4091f.b(c0492d, c0511b);
        c0492d.O(c0511b.f4081e);
        c0492d.L(c0511b.f4082f);
        c0492d.f3883E = c0511b.h;
        c0492d.I(c0511b.f4083g);
    }

    public final void g() {
        C0514e c0514e;
        C0510a c0510a;
        for (C0492d c0492d : this.f4087a.f3953q0) {
            if (!c0492d.f3904a) {
                int[] iArr = c0492d.f3931p0;
                boolean z2 = false;
                int i = iArr[0];
                int i2 = iArr[1];
                int i3 = c0492d.f3933r;
                int i4 = c0492d.f3934s;
                boolean z3 = i == 2 || (i == 3 && i3 == 1);
                if (i2 == 2 || (i2 == 3 && i4 == 1)) {
                    z2 = true;
                }
                C0516g c0516g = c0492d.d.f4117e;
                boolean z4 = c0516g.f4099j;
                C0516g c0516g2 = c0492d.f3910e.f4117e;
                boolean z5 = c0516g2.f4099j;
                boolean z6 = z3;
                if (z4 && z5) {
                    c0514e = this;
                    c0514e.f(1, c0516g.f4098g, 1, c0516g2.f4098g, c0492d);
                    c0492d.f3904a = true;
                } else if (z4 && z2) {
                    c0514e = this;
                    c0514e.f(1, c0516g.f4098g, 2, c0516g2.f4098g, c0492d);
                    if (i2 == 3) {
                        c0492d.f3910e.f4117e.f4102m = c0492d.k();
                    } else {
                        c0492d.f3910e.f4117e.d(c0492d.k());
                        c0492d.f3904a = true;
                    }
                } else {
                    c0514e = this;
                    if (z5 && z6) {
                        c0514e.f(2, c0516g.f4098g, 1, c0516g2.f4098g, c0492d);
                        if (i == 3) {
                            c0492d.d.f4117e.f4102m = c0492d.q();
                        } else {
                            c0492d.d.f4117e.d(c0492d.q());
                            c0492d.f3904a = true;
                        }
                    }
                }
                if (c0492d.f3904a && (c0510a = c0492d.f3910e.f4108l) != null) {
                    c0510a.d(c0492d.f3905a0);
                }
                this = c0514e;
            }
        }
    }
}
