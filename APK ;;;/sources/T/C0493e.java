package t;

import L.C0182l;
import android.support.v4.view.InputDeviceCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import r.C0483c;
import u.AbstractC0524o;
import u.C0511b;
import u.C0512c;
import u.C0514e;
import w.C0534f;

/* JADX INFO: renamed from: t.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0493e extends C0492d {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public int f3942A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public C0490b[] f3943B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public C0490b[] f3944C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public int f3945D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public boolean f3946E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public boolean f3947F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public WeakReference f3948G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public WeakReference f3949H0;
    public WeakReference I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public WeakReference f3950J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public final HashSet f3951K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public final C0511b f3952L0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public ArrayList f3953q0 = new ArrayList();
    public final C0182l r0 = new C0182l(this);

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final C0514e f3954s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f3955t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public C0534f f3956u0;
    public boolean v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final C0483c f3957w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f3958x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f3959y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f3960z0;

    public C0493e() {
        C0514e c0514e = new C0514e();
        c0514e.f4088b = true;
        c0514e.f4089c = true;
        c0514e.f4090e = new ArrayList();
        new ArrayList();
        c0514e.f4091f = null;
        c0514e.f4092g = new C0511b();
        c0514e.h = new ArrayList();
        c0514e.f4087a = this;
        c0514e.d = this;
        this.f3954s0 = c0514e;
        this.f3956u0 = null;
        this.v0 = false;
        this.f3957w0 = new C0483c();
        this.f3960z0 = 0;
        this.f3942A0 = 0;
        this.f3943B0 = new C0490b[4];
        this.f3944C0 = new C0490b[4];
        this.f3945D0 = InputDeviceCompat.SOURCE_KEYBOARD;
        this.f3946E0 = false;
        this.f3947F0 = false;
        this.f3948G0 = null;
        this.f3949H0 = null;
        this.I0 = null;
        this.f3950J0 = null;
        this.f3951K0 = new HashSet();
        this.f3952L0 = new C0511b();
    }

    public static void V(C0492d c0492d, C0534f c0534f, C0511b c0511b) {
        int i;
        int i2;
        if (c0534f == null) {
            return;
        }
        if (c0492d.f3915g0 == 8 || (c0492d instanceof h) || (c0492d instanceof C0489a)) {
            c0511b.f4081e = 0;
            c0511b.f4082f = 0;
            return;
        }
        int[] iArr = c0492d.f3931p0;
        c0511b.f4078a = iArr[0];
        c0511b.f4079b = iArr[1];
        c0511b.f4080c = c0492d.q();
        c0511b.d = c0492d.k();
        c0511b.i = false;
        c0511b.f4084j = 0;
        boolean z2 = c0511b.f4078a == 3;
        boolean z3 = c0511b.f4079b == 3;
        boolean z4 = z2 && c0492d.f3900W > 0.0f;
        boolean z5 = z3 && c0492d.f3900W > 0.0f;
        if (z2 && c0492d.t(0) && c0492d.f3933r == 0 && !z4) {
            c0511b.f4078a = 2;
            if (z3 && c0492d.f3934s == 0) {
                c0511b.f4078a = 1;
            }
            z2 = false;
        }
        if (z3 && c0492d.t(1) && c0492d.f3934s == 0 && !z5) {
            c0511b.f4079b = 2;
            if (z2 && c0492d.f3933r == 0) {
                c0511b.f4079b = 1;
            }
            z3 = false;
        }
        if (c0492d.A()) {
            c0511b.f4078a = 1;
            z2 = false;
        }
        if (c0492d.B()) {
            c0511b.f4079b = 1;
            z3 = false;
        }
        int[] iArr2 = c0492d.f3935t;
        if (z4) {
            if (iArr2[0] == 4) {
                c0511b.f4078a = 1;
            } else if (!z3) {
                if (c0511b.f4079b == 1) {
                    i2 = c0511b.d;
                } else {
                    c0511b.f4078a = 2;
                    c0534f.b(c0492d, c0511b);
                    i2 = c0511b.f4082f;
                }
                c0511b.f4078a = 1;
                c0511b.f4080c = (int) (c0492d.f3900W * i2);
            }
        }
        if (z5) {
            if (iArr2[1] == 4) {
                c0511b.f4079b = 1;
            } else if (!z2) {
                if (c0511b.f4078a == 1) {
                    i = c0511b.f4080c;
                } else {
                    c0511b.f4079b = 2;
                    c0534f.b(c0492d, c0511b);
                    i = c0511b.f4081e;
                }
                c0511b.f4079b = 1;
                if (c0492d.f3901X == -1) {
                    c0511b.d = (int) (i / c0492d.f3900W);
                } else {
                    c0511b.d = (int) (c0492d.f3900W * i);
                }
            }
        }
        c0534f.b(c0492d, c0511b);
        c0492d.O(c0511b.f4081e);
        c0492d.L(c0511b.f4082f);
        c0492d.f3883E = c0511b.h;
        c0492d.I(c0511b.f4083g);
        c0511b.f4084j = 0;
    }

    @Override // t.C0492d
    public final void C() {
        this.f3957w0.t();
        this.f3958x0 = 0;
        this.f3959y0 = 0;
        this.f3953q0.clear();
        super.C();
    }

    @Override // t.C0492d
    public final void F(C0182l c0182l) {
        super.F(c0182l);
        int size = this.f3953q0.size();
        for (int i = 0; i < size; i++) {
            ((C0492d) this.f3953q0.get(i)).F(c0182l);
        }
    }

    @Override // t.C0492d
    public final void P(boolean z2, boolean z3) {
        super.P(z2, z3);
        int size = this.f3953q0.size();
        for (int i = 0; i < size; i++) {
            ((C0492d) this.f3953q0.get(i)).P(z2, z3);
        }
    }

    public final void R(C0492d c0492d, int i) {
        if (i == 0) {
            int i2 = this.f3960z0 + 1;
            C0490b[] c0490bArr = this.f3944C0;
            if (i2 >= c0490bArr.length) {
                this.f3944C0 = (C0490b[]) Arrays.copyOf(c0490bArr, c0490bArr.length * 2);
            }
            C0490b[] c0490bArr2 = this.f3944C0;
            int i3 = this.f3960z0;
            c0490bArr2[i3] = new C0490b(c0492d, 0, this.v0);
            this.f3960z0 = i3 + 1;
            return;
        }
        if (i == 1) {
            int i4 = this.f3942A0 + 1;
            C0490b[] c0490bArr3 = this.f3943B0;
            if (i4 >= c0490bArr3.length) {
                this.f3943B0 = (C0490b[]) Arrays.copyOf(c0490bArr3, c0490bArr3.length * 2);
            }
            C0490b[] c0490bArr4 = this.f3943B0;
            int i5 = this.f3942A0;
            c0490bArr4[i5] = new C0490b(c0492d, 1, this.v0);
            this.f3942A0 = i5 + 1;
        }
    }

    public final void S(C0483c c0483c) {
        C0493e c0493e;
        C0483c c0483c2;
        boolean zW = W(64);
        b(c0483c, zW);
        int size = this.f3953q0.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            C0492d c0492d = (C0492d) this.f3953q0.get(i);
            boolean[] zArr = c0492d.f3896S;
            zArr[0] = false;
            zArr[1] = false;
            if (c0492d instanceof C0489a) {
                z2 = true;
            }
        }
        if (z2) {
            for (int i2 = 0; i2 < size; i2++) {
                C0492d c0492d2 = (C0492d) this.f3953q0.get(i2);
                if (c0492d2 instanceof C0489a) {
                    C0489a c0489a = (C0489a) c0492d2;
                    for (int i3 = 0; i3 < c0489a.r0; i3++) {
                        C0492d c0492d3 = c0489a.f4012q0[i3];
                        if (c0489a.f3857t0 || c0492d3.c()) {
                            int i4 = c0489a.f3856s0;
                            if (i4 == 0 || i4 == 1) {
                                c0492d3.f3896S[0] = true;
                            } else if (i4 == 2 || i4 == 3) {
                                c0492d3.f3896S[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.f3951K0;
        hashSet.clear();
        for (int i5 = 0; i5 < size; i5++) {
            C0492d c0492d4 = (C0492d) this.f3953q0.get(i5);
            c0492d4.getClass();
            boolean z3 = c0492d4 instanceof g;
            if (z3 || (c0492d4 instanceof h)) {
                if (z3) {
                    hashSet.add(c0492d4);
                } else {
                    c0492d4.b(c0483c, zW);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                g gVar = (g) ((C0492d) it.next());
                for (int i6 = 0; i6 < gVar.r0; i6++) {
                    if (hashSet.contains(gVar.f4012q0[i6])) {
                        gVar.b(c0483c, zW);
                        hashSet.remove(gVar);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((C0492d) it2.next()).b(c0483c, zW);
                }
                hashSet.clear();
            }
        }
        if (C0483c.f3745q) {
            HashSet<C0492d> hashSet2 = new HashSet();
            for (int i7 = 0; i7 < size; i7++) {
                C0492d c0492d5 = (C0492d) this.f3953q0.get(i7);
                c0492d5.getClass();
                if (!(c0492d5 instanceof g) && !(c0492d5 instanceof h)) {
                    hashSet2.add(c0492d5);
                }
            }
            c0493e = this;
            c0483c2 = c0483c;
            c0493e.a(this, c0483c2, hashSet2, this.f3931p0[0] == 2 ? 0 : 1, false);
            for (C0492d c0492d6 : hashSet2) {
                j.b(c0493e, c0483c2, c0492d6);
                c0492d6.b(c0483c2, zW);
            }
        } else {
            c0493e = this;
            c0483c2 = c0483c;
            for (int i8 = 0; i8 < size; i8++) {
                C0492d c0492d7 = (C0492d) c0493e.f3953q0.get(i8);
                if (c0492d7 instanceof C0493e) {
                    int[] iArr = c0492d7.f3931p0;
                    int i9 = iArr[0];
                    int i10 = iArr[1];
                    if (i9 == 2) {
                        c0492d7.M(1);
                    }
                    if (i10 == 2) {
                        c0492d7.N(1);
                    }
                    c0492d7.b(c0483c2, zW);
                    if (i9 == 2) {
                        c0492d7.M(i9);
                    }
                    if (i10 == 2) {
                        c0492d7.N(i10);
                    }
                } else {
                    j.b(c0493e, c0483c2, c0492d7);
                    if (!(c0492d7 instanceof g) && !(c0492d7 instanceof h)) {
                        c0492d7.b(c0483c2, zW);
                    }
                }
            }
        }
        if (c0493e.f3960z0 > 0) {
            j.a(c0493e, c0483c2, null, 0);
        }
        if (c0493e.f3942A0 > 0) {
            j.a(c0493e, c0483c2, null, 1);
        }
    }

    public final boolean T(int i, boolean z2) {
        boolean z3;
        C0514e c0514e = this.f3954s0;
        C0493e c0493e = c0514e.f4087a;
        boolean z4 = false;
        int iJ = c0493e.j(0);
        int iJ2 = c0493e.j(1);
        int iR = c0493e.r();
        int iS = c0493e.s();
        ArrayList<AbstractC0524o> arrayList = c0514e.f4090e;
        if (z2 && (iJ == 2 || iJ2 == 2)) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AbstractC0524o abstractC0524o = (AbstractC0524o) it.next();
                if (abstractC0524o.f4118f == i && !abstractC0524o.k()) {
                    z2 = false;
                    break;
                }
            }
            if (i == 0) {
                if (z2 && iJ == 2) {
                    c0493e.M(1);
                    c0493e.O(c0514e.d(c0493e, 0));
                    c0493e.d.f4117e.d(c0493e.q());
                }
            } else if (z2 && iJ2 == 2) {
                c0493e.N(1);
                c0493e.L(c0514e.d(c0493e, 1));
                c0493e.f3910e.f4117e.d(c0493e.k());
            }
        }
        int[] iArr = c0493e.f3931p0;
        if (i == 0) {
            int i2 = iArr[0];
            if (i2 == 1 || i2 == 4) {
                int iQ = c0493e.q() + iR;
                c0493e.d.i.d(iQ);
                c0493e.d.f4117e.d(iQ - iR);
                z3 = true;
            }
            z3 = false;
        } else {
            int i3 = iArr[1];
            if (i3 == 1 || i3 == 4) {
                int iK = c0493e.k() + iS;
                c0493e.f3910e.i.d(iK);
                c0493e.f3910e.f4117e.d(iK - iS);
                z3 = true;
            }
            z3 = false;
        }
        c0514e.g();
        for (AbstractC0524o abstractC0524o2 : arrayList) {
            if (abstractC0524o2.f4118f == i && (abstractC0524o2.f4115b != c0493e || abstractC0524o2.f4119g)) {
                abstractC0524o2.e();
            }
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z4 = true;
                break;
            }
            AbstractC0524o abstractC0524o3 = (AbstractC0524o) it2.next();
            if (abstractC0524o3.f4118f == i && (z3 || abstractC0524o3.f4115b != c0493e)) {
                if (!abstractC0524o3.h.f4099j || !abstractC0524o3.i.f4099j || (!(abstractC0524o3 instanceof C0512c) && !abstractC0524o3.f4117e.f4099j)) {
                    break;
                }
            }
        }
        c0493e.M(iJ);
        c0493e.N(iJ2);
        return z4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x064a  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x06da  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x07c3  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x07e4  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x0825  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0842 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:501:0x084f A[LOOP:14: B:500:0x084d->B:501:0x084f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0883  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x08b5  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x08c2  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x08d5  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x08de  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x08e2  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x091a  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x091e  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x0920  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x092e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0127  */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v81 */
    /* JADX WARN: Type inference failed for: r0v82 */
    /* JADX WARN: Type inference failed for: r0v83 */
    /* JADX WARN: Type inference failed for: r0v84 */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r0v87 */
    /* JADX WARN: Type inference failed for: r0v88 */
    /* JADX WARN: Type inference failed for: r0v89 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r32v0, types: [t.d, t.e] */
    /* JADX WARN: Type inference failed for: r5v13, types: [int] */
    /* JADX WARN: Type inference failed for: r6v124, types: [int] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v67 */
    /* JADX WARN: Type inference failed for: r6v68 */
    /* JADX WARN: Type inference failed for: r6v92, types: [int] */
    /* JADX WARN: Type inference failed for: r9v69, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void U() {
        /*
            Method dump skipped, instruction units count: 2364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t.C0493e.U():void");
    }

    public final boolean W(int i) {
        return (this.f3945D0 & i) == i;
    }

    @Override // t.C0492d
    public final void n(StringBuilder sb) {
        sb.append(this.f3918j + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.f3898U);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.f3899V);
        sb.append("\n");
        Iterator it = this.f3953q0.iterator();
        while (it.hasNext()) {
            ((C0492d) it.next()).n(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }
}
