package u;

import java.util.ArrayList;
import java.util.HashSet;
import t.C0491c;
import t.C0492d;
import t.C0493e;
import w.C0534f;

/* JADX INFO: renamed from: u.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0517h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0511b f4103a = new C0511b();

    public static boolean a(C0492d c0492d) {
        int[] iArr = c0492d.f3931p0;
        int i = iArr[0];
        int i2 = iArr[1];
        C0492d c0492d2 = c0492d.f3897T;
        C0493e c0493e = c0492d2 != null ? (C0493e) c0492d2 : null;
        if (c0493e != null) {
            int i3 = c0493e.f3931p0[0];
        }
        if (c0493e != null) {
            int i4 = c0493e.f3931p0[1];
        }
        boolean z2 = i == 1 || c0492d.A() || i == 2 || (i == 3 && c0492d.f3933r == 0 && c0492d.f3900W == 0.0f && c0492d.t(0)) || (i == 3 && c0492d.f3933r == 1 && c0492d.u(0, c0492d.q()));
        boolean z3 = i2 == 1 || c0492d.B() || i2 == 2 || (i2 == 3 && c0492d.f3934s == 0 && c0492d.f3900W == 0.0f && c0492d.t(1)) || (i2 == 3 && c0492d.f3934s == 1 && c0492d.u(1, c0492d.k()));
        return (c0492d.f3900W > 0.0f && (z2 || z3)) || (z2 && z3);
    }

    public static C0523n b(C0492d c0492d, int i, ArrayList arrayList, C0523n c0523n) {
        int i2;
        int i3 = i == 0 ? c0492d.f3927n0 : c0492d.f3929o0;
        if (i3 != -1 && (c0523n == null || i3 != c0523n.f4111b)) {
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList.size()) {
                    break;
                }
                C0523n c0523n2 = (C0523n) arrayList.get(i4);
                if (c0523n2.f4111b == i3) {
                    if (c0523n != null) {
                        c0523n.c(i, c0523n2);
                        arrayList.remove(c0523n);
                    }
                    c0523n = c0523n2;
                } else {
                    i4++;
                }
            }
        } else if (i3 != -1) {
            return c0523n;
        }
        if (c0523n == null) {
            if (c0492d instanceof t.i) {
                t.i iVar = (t.i) c0492d;
                int i5 = 0;
                while (true) {
                    if (i5 >= iVar.r0) {
                        i2 = -1;
                        break;
                    }
                    C0492d c0492d2 = iVar.f4012q0[i5];
                    if ((i == 0 && (i2 = c0492d2.f3927n0) != -1) || (i == 1 && (i2 = c0492d2.f3929o0) != -1)) {
                        break;
                    }
                    i5++;
                }
                if (i2 != -1) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList.size()) {
                            break;
                        }
                        C0523n c0523n3 = (C0523n) arrayList.get(i6);
                        if (c0523n3.f4111b == i2) {
                            c0523n = c0523n3;
                            break;
                        }
                        i6++;
                    }
                }
            }
            if (c0523n == null) {
                c0523n = new C0523n();
                c0523n.f4110a = new ArrayList();
                c0523n.d = null;
                c0523n.f4113e = -1;
                int i7 = C0523n.f4109f;
                C0523n.f4109f = i7 + 1;
                c0523n.f4111b = i7;
                c0523n.f4112c = i;
            }
            arrayList.add(c0523n);
        }
        ArrayList arrayList2 = c0523n.f4110a;
        if (arrayList2.contains(c0492d)) {
            return c0523n;
        }
        arrayList2.add(c0492d);
        if (c0492d instanceof t.h) {
            t.h hVar = (t.h) c0492d;
            hVar.f4010t0.c(hVar.f4011u0 == 0 ? 1 : 0, arrayList, c0523n);
        }
        int i8 = c0523n.f4111b;
        if (i == 0) {
            c0492d.f3927n0 = i8;
            c0492d.f3886I.c(i, arrayList, c0523n);
            c0492d.f3888K.c(i, arrayList, c0523n);
        } else {
            c0492d.f3929o0 = i8;
            c0492d.f3887J.c(i, arrayList, c0523n);
            c0492d.f3890M.c(i, arrayList, c0523n);
            c0492d.f3889L.c(i, arrayList, c0523n);
        }
        c0492d.f3893P.c(i, arrayList, c0523n);
        return c0523n;
    }

    public static void c(int i, C0492d c0492d, C0534f c0534f, boolean z2) {
        C0491c c0491c;
        C0491c c0491c2;
        char c2;
        C0491c c0491c3;
        C0491c c0491c4;
        if (c0492d.f3924m) {
            return;
        }
        if (!(c0492d instanceof C0493e) && c0492d.z() && a(c0492d)) {
            C0493e.V(c0492d, c0534f, new C0511b());
        }
        C0491c c0491cI = c0492d.i(2);
        C0491c c0491cI2 = c0492d.i(4);
        int iD = c0491cI.d();
        int iD2 = c0491cI2.d();
        HashSet<C0491c> hashSet = c0491cI.f3873a;
        if (hashSet != null && c0491cI.f3875c) {
            for (C0491c c0491c5 : hashSet) {
                C0492d c0492d2 = c0491c5.d;
                int i2 = i + 1;
                boolean zA = a(c0492d2);
                if (c0492d2.z() && zA) {
                    c2 = 0;
                    C0493e.V(c0492d2, c0534f, new C0511b());
                } else {
                    c2 = 0;
                }
                C0491c c0491c6 = c0492d2.f3886I;
                C0491c c0491c7 = c0492d2.f3888K;
                char c3 = ((c0491c5 == c0491c6 && (c0491c4 = c0491c7.f3877f) != null && c0491c4.f3875c) || (c0491c5 == c0491c7 && (c0491c3 = c0491c6.f3877f) != null && c0491c3.f3875c)) ? (char) 1 : c2;
                int i3 = c0492d2.f3931p0[c2];
                if (i3 != 3 || zA) {
                    if (!c0492d2.z()) {
                        if (c0491c5 == c0491c6 && c0491c7.f3877f == null) {
                            int iE = c0491c6.e() + iD;
                            c0492d2.J(iE, c0492d2.q() + iE);
                            c(i2, c0492d2, c0534f, z2);
                        } else if (c0491c5 == c0491c7 && c0491c6.f3877f == null) {
                            int iE2 = iD - c0491c7.e();
                            c0492d2.J(iE2 - c0492d2.q(), iE2);
                            c(i2, c0492d2, c0534f, z2);
                        } else if (c3 != 0 && !c0492d2.x()) {
                            d(i2, c0492d2, c0534f, z2);
                        }
                    }
                } else if (i3 == 3 && c0492d2.f3937v >= 0 && c0492d2.f3936u >= 0 && (c0492d2.f3915g0 == 8 || (c0492d2.f3933r == 0 && c0492d2.f3900W == 0.0f))) {
                    if (!c0492d2.x() && !c0492d2.f3884F && c3 != 0 && !c0492d2.x()) {
                        e(i2, c0492d, c0534f, c0492d2, z2);
                    }
                }
            }
        }
        if (c0492d instanceof t.h) {
            return;
        }
        HashSet<C0491c> hashSet2 = c0491cI2.f3873a;
        if (hashSet2 != null && c0491cI2.f3875c) {
            for (C0491c c0491c8 : hashSet2) {
                C0492d c0492d3 = c0491c8.d;
                int i4 = i + 1;
                boolean zA2 = a(c0492d3);
                if (c0492d3.z() && zA2) {
                    C0493e.V(c0492d3, c0534f, new C0511b());
                }
                C0491c c0491c9 = c0492d3.f3886I;
                C0491c c0491c10 = c0492d3.f3888K;
                boolean z3 = (c0491c8 == c0491c9 && (c0491c2 = c0491c10.f3877f) != null && c0491c2.f3875c) || (c0491c8 == c0491c10 && (c0491c = c0491c9.f3877f) != null && c0491c.f3875c);
                int i5 = c0492d3.f3931p0[0];
                if (i5 != 3 || zA2) {
                    if (!c0492d3.z()) {
                        if (c0491c8 == c0491c9 && c0491c10.f3877f == null) {
                            int iE3 = c0491c9.e() + iD2;
                            c0492d3.J(iE3, c0492d3.q() + iE3);
                            c(i4, c0492d3, c0534f, z2);
                        } else if (c0491c8 == c0491c10 && c0491c9.f3877f == null) {
                            int iE4 = iD2 - c0491c10.e();
                            c0492d3.J(iE4 - c0492d3.q(), iE4);
                            c(i4, c0492d3, c0534f, z2);
                        } else if (z3 && !c0492d3.x()) {
                            d(i4, c0492d3, c0534f, z2);
                        }
                    }
                } else if (i5 == 3 && c0492d3.f3937v >= 0 && c0492d3.f3936u >= 0) {
                    if (c0492d3.f3915g0 == 8 || (c0492d3.f3933r == 0 && c0492d3.f3900W == 0.0f)) {
                        if (!c0492d3.x() && !c0492d3.f3884F && z3 && !c0492d3.x()) {
                            e(i4, c0492d, c0534f, c0492d3, z2);
                        }
                    }
                }
            }
        }
        c0492d.f3924m = true;
    }

    public static void d(int i, C0492d c0492d, C0534f c0534f, boolean z2) {
        float f2 = c0492d.f3909d0;
        C0491c c0491c = c0492d.f3886I;
        int iD = c0491c.f3877f.d();
        C0491c c0491c2 = c0492d.f3888K;
        int iD2 = c0491c2.f3877f.d();
        int iE = c0491c.e() + iD;
        int iE2 = iD2 - c0491c2.e();
        if (iD == iD2) {
            f2 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iQ = c0492d.q();
        int i2 = (iD2 - iD) - iQ;
        if (iD > iD2) {
            i2 = (iD - iD2) - iQ;
        }
        int i3 = ((int) (i2 > 0 ? (f2 * i2) + 0.5f : f2 * i2)) + iD;
        int i4 = i3 + iQ;
        if (iD > iD2) {
            i4 = i3 - iQ;
        }
        c0492d.J(i3, i4);
        c(i + 1, c0492d, c0534f, z2);
    }

    public static void e(int i, C0492d c0492d, C0534f c0534f, C0492d c0492d2, boolean z2) {
        float f2 = c0492d2.f3909d0;
        C0491c c0491c = c0492d2.f3886I;
        int iE = c0491c.e() + c0491c.f3877f.d();
        C0491c c0491c2 = c0492d2.f3888K;
        int iD = c0491c2.f3877f.d() - c0491c2.e();
        if (iD >= iE) {
            int iQ = c0492d2.q();
            if (c0492d2.f3915g0 != 8) {
                int i2 = c0492d2.f3933r;
                if (i2 == 2) {
                    iQ = (int) (c0492d2.f3909d0 * 0.5f * (c0492d instanceof C0493e ? c0492d.q() : c0492d.f3897T.q()));
                } else if (i2 == 0) {
                    iQ = iD - iE;
                }
                iQ = Math.max(c0492d2.f3936u, iQ);
                int i3 = c0492d2.f3937v;
                if (i3 > 0) {
                    iQ = Math.min(i3, iQ);
                }
            }
            int i4 = iE + ((int) ((f2 * ((iD - iE) - iQ)) + 0.5f));
            c0492d2.J(i4, iQ + i4);
            c(i + 1, c0492d2, c0534f, z2);
        }
    }

    public static void f(int i, C0492d c0492d, C0534f c0534f) {
        float f2 = c0492d.f3911e0;
        C0491c c0491c = c0492d.f3887J;
        int iD = c0491c.f3877f.d();
        C0491c c0491c2 = c0492d.f3889L;
        int iD2 = c0491c2.f3877f.d();
        int iE = c0491c.e() + iD;
        int iE2 = iD2 - c0491c2.e();
        if (iD == iD2) {
            f2 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iK = c0492d.k();
        int i2 = (iD2 - iD) - iK;
        if (iD > iD2) {
            i2 = (iD - iD2) - iK;
        }
        int i3 = (int) (i2 > 0 ? (f2 * i2) + 0.5f : f2 * i2);
        int i4 = iD + i3;
        int i5 = i4 + iK;
        if (iD > iD2) {
            i4 = iD - i3;
            i5 = i4 - iK;
        }
        c0492d.K(i4, i5);
        i(i + 1, c0492d, c0534f);
    }

    public static void g(int i, C0492d c0492d, C0534f c0534f, C0492d c0492d2) {
        float f2 = c0492d2.f3911e0;
        C0491c c0491c = c0492d2.f3887J;
        int iE = c0491c.e() + c0491c.f3877f.d();
        C0491c c0491c2 = c0492d2.f3889L;
        int iD = c0491c2.f3877f.d() - c0491c2.e();
        if (iD >= iE) {
            int iK = c0492d2.k();
            if (c0492d2.f3915g0 != 8) {
                int i2 = c0492d2.f3934s;
                if (i2 == 2) {
                    iK = (int) (f2 * 0.5f * (c0492d instanceof C0493e ? c0492d.k() : c0492d.f3897T.k()));
                } else if (i2 == 0) {
                    iK = iD - iE;
                }
                iK = Math.max(c0492d2.f3939x, iK);
                int i3 = c0492d2.f3940y;
                if (i3 > 0) {
                    iK = Math.min(i3, iK);
                }
            }
            int i4 = iE + ((int) ((f2 * ((iD - iE) - iK)) + 0.5f));
            c0492d2.K(i4, iK + i4);
            i(i + 1, c0492d2, c0534f);
        }
    }

    public static boolean h(int i, int i2, int i3, int i4) {
        return (i3 == 1 || i3 == 2 || (i3 == 4 && i != 2)) || (i4 == 1 || i4 == 2 || (i4 == 4 && i2 != 2));
    }

    public static void i(int i, C0492d c0492d, C0534f c0534f) {
        boolean z2;
        C0491c c0491c;
        C0491c c0491c2;
        C0491c c0491c3;
        C0491c c0491c4;
        if (c0492d.f3926n) {
            return;
        }
        if (!(c0492d instanceof C0493e) && c0492d.z() && a(c0492d)) {
            C0493e.V(c0492d, c0534f, new C0511b());
        }
        C0491c c0491cI = c0492d.i(3);
        C0491c c0491cI2 = c0492d.i(5);
        int iD = c0491cI.d();
        int iD2 = c0491cI2.d();
        HashSet<C0491c> hashSet = c0491cI.f3873a;
        if (hashSet != null && c0491cI.f3875c) {
            for (C0491c c0491c5 : hashSet) {
                C0492d c0492d2 = c0491c5.d;
                int i2 = i + 1;
                boolean zA = a(c0492d2);
                if (c0492d2.z() && zA) {
                    C0493e.V(c0492d2, c0534f, new C0511b());
                }
                C0491c c0491c6 = c0492d2.f3887J;
                C0491c c0491c7 = c0492d2.f3889L;
                boolean z3 = (c0491c5 == c0491c6 && (c0491c4 = c0491c7.f3877f) != null && c0491c4.f3875c) || (c0491c5 == c0491c7 && (c0491c3 = c0491c6.f3877f) != null && c0491c3.f3875c);
                int i3 = c0492d2.f3931p0[1];
                if (i3 != 3 || zA) {
                    if (!c0492d2.z()) {
                        if (c0491c5 == c0491c6 && c0491c7.f3877f == null) {
                            int iE = c0491c6.e() + iD;
                            c0492d2.K(iE, c0492d2.k() + iE);
                            i(i2, c0492d2, c0534f);
                        } else if (c0491c5 == c0491c7 && c0491c6.f3877f == null) {
                            int iE2 = iD - c0491c7.e();
                            c0492d2.K(iE2 - c0492d2.k(), iE2);
                            i(i2, c0492d2, c0534f);
                        } else if (z3 && !c0492d2.y()) {
                            f(i2, c0492d2, c0534f);
                        }
                    }
                } else if (i3 == 3 && c0492d2.f3940y >= 0 && c0492d2.f3939x >= 0 && (c0492d2.f3915g0 == 8 || (c0492d2.f3934s == 0 && c0492d2.f3900W == 0.0f))) {
                    if (!c0492d2.y() && !c0492d2.f3884F && z3 && !c0492d2.y()) {
                        g(i2, c0492d, c0534f, c0492d2);
                    }
                }
            }
        }
        boolean z4 = true;
        z4 = true;
        z4 = true;
        if (c0492d instanceof t.h) {
            return;
        }
        HashSet<C0491c> hashSet2 = c0491cI2.f3873a;
        if (hashSet2 != null && c0491cI2.f3875c) {
            for (C0491c c0491c8 : hashSet2) {
                C0492d c0492d3 = c0491c8.d;
                int i4 = i + 1;
                boolean zA2 = a(c0492d3);
                if (c0492d3.z() && zA2) {
                    C0493e.V(c0492d3, c0534f, new C0511b());
                }
                C0491c c0491c9 = c0492d3.f3887J;
                C0491c c0491c10 = c0492d3.f3889L;
                boolean z5 = (c0491c8 == c0491c9 && (c0491c2 = c0491c10.f3877f) != null && c0491c2.f3875c) || (c0491c8 == c0491c10 && (c0491c = c0491c9.f3877f) != null && c0491c.f3875c);
                int i5 = c0492d3.f3931p0[1];
                if (i5 != 3 || zA2) {
                    if (!c0492d3.z()) {
                        if (c0491c8 == c0491c9 && c0491c10.f3877f == null) {
                            int iE3 = c0491c9.e() + iD2;
                            c0492d3.K(iE3, c0492d3.k() + iE3);
                            i(i4, c0492d3, c0534f);
                        } else if (c0491c8 == c0491c10 && c0491c9.f3877f == null) {
                            int iE4 = iD2 - c0491c10.e();
                            c0492d3.K(iE4 - c0492d3.k(), iE4);
                            i(i4, c0492d3, c0534f);
                        } else if (z5 && !c0492d3.y()) {
                            f(i4, c0492d3, c0534f);
                        }
                    }
                } else if (i5 == 3 && c0492d3.f3940y >= 0 && c0492d3.f3939x >= 0 && (c0492d3.f3915g0 == 8 || (c0492d3.f3934s == 0 && c0492d3.f3900W == 0.0f))) {
                    if (!c0492d3.y() && !c0492d3.f3884F && z5 && !c0492d3.y()) {
                        g(i4, c0492d, c0534f, c0492d3);
                    }
                }
            }
        }
        C0491c c0491cI3 = c0492d.i(6);
        if (c0491cI3.f3873a != null && c0491cI3.f3875c) {
            int iD3 = c0491cI3.d();
            for (C0491c c0491c11 : c0491cI3.f3873a) {
                C0492d c0492d4 = c0491c11.d;
                int i6 = i + 1;
                boolean zA3 = a(c0492d4);
                if (c0492d4.z() && zA3) {
                    C0493e.V(c0492d4, c0534f, new C0511b());
                }
                if (c0492d4.f3931p0[z4 ? 1 : 0] != 3 || zA3) {
                    if (!c0492d4.z()) {
                        C0491c c0491c12 = c0492d4.f3890M;
                        if (c0491c11 == c0491c12) {
                            int iE5 = c0491c11.e() + iD3;
                            if (c0492d4.f3883E) {
                                int i7 = iE5 - c0492d4.f3905a0;
                                int i8 = c0492d4.f3899V + i7;
                                c0492d4.f3903Z = i7;
                                c0492d4.f3887J.l(i7);
                                c0492d4.f3889L.l(i8);
                                c0491c12.l(iE5);
                                z2 = z4 ? 1 : 0;
                                c0492d4.f3922l = z2;
                            } else {
                                z2 = z4 ? 1 : 0;
                            }
                            i(i6, c0492d4, c0534f);
                        }
                        z4 = z2;
                    }
                }
                z2 = z4 ? 1 : 0;
                z4 = z2;
            }
        }
        c0492d.f3926n = z4;
    }
}
