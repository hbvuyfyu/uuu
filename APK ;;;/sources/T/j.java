package t;

import r.C0483c;
import r.C0486f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean[] f4013a = new boolean[3];

    /* JADX WARN: Removed duplicated region for block: B:189:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0685 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:410:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x06cc  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x06d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:437:0x06ec A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(t.C0493e r39, r.C0483c r40, java.util.ArrayList r41, int r42) {
        /*
            Method dump skipped, instruction units count: 1787
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t.j.a(t.e, r.c, java.util.ArrayList, int):void");
    }

    public static void b(C0493e c0493e, C0483c c0483c, C0492d c0492d) {
        c0492d.f3928o = -1;
        c0492d.f3930p = -1;
        int i = c0493e.f3931p0[0];
        int[] iArr = c0492d.f3931p0;
        if (i != 2 && iArr[0] == 4) {
            C0491c c0491c = c0492d.f3886I;
            int i2 = c0491c.f3878g;
            int iQ = c0493e.q();
            C0491c c0491c2 = c0492d.f3888K;
            int i3 = iQ - c0491c2.f3878g;
            c0491c.i = c0483c.k(c0491c);
            c0491c2.i = c0483c.k(c0491c2);
            c0483c.d(c0491c.i, i2);
            c0483c.d(c0491c2.i, i3);
            c0492d.f3928o = 2;
            c0492d.f3902Y = i2;
            int i4 = i3 - i2;
            c0492d.f3898U = i4;
            int i5 = c0492d.b0;
            if (i4 < i5) {
                c0492d.f3898U = i5;
            }
        }
        if (c0493e.f3931p0[1] == 2 || iArr[1] != 4) {
            return;
        }
        C0491c c0491c3 = c0492d.f3887J;
        int i6 = c0491c3.f3878g;
        int iK = c0493e.k();
        C0491c c0491c4 = c0492d.f3889L;
        int i7 = iK - c0491c4.f3878g;
        c0491c3.i = c0483c.k(c0491c3);
        c0491c4.i = c0483c.k(c0491c4);
        c0483c.d(c0491c3.i, i6);
        c0483c.d(c0491c4.i, i7);
        if (c0492d.f3905a0 > 0 || c0492d.f3915g0 == 8) {
            C0491c c0491c5 = c0492d.f3890M;
            C0486f c0486fK = c0483c.k(c0491c5);
            c0491c5.i = c0486fK;
            c0483c.d(c0486fK, c0492d.f3905a0 + i6);
        }
        c0492d.f3930p = 2;
        c0492d.f3903Z = i6;
        int i8 = i7 - i6;
        c0492d.f3899V = i8;
        int i9 = c0492d.f3908c0;
        if (i8 < i9) {
            c0492d.f3899V = i9;
        }
    }

    public static final boolean c(int i, int i2) {
        return (i & i2) == i2;
    }
}
