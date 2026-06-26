package r;

import L.C0182l;
import java.util.ArrayList;

/* JADX INFO: renamed from: r.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0482b {
    public final C0481a d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0486f f3741a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f3742b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f3743c = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3744e = false;

    public C0482b(C0182l c0182l) {
        this.d = new C0481a(this, c0182l);
    }

    public final void a(C0483c c0483c, int i) {
        this.d.g(c0483c.j(i), 1.0f);
        this.d.g(c0483c.j(i), -1.0f);
    }

    public final void b(C0486f c0486f, C0486f c0486f2, C0486f c0486f3, int i) {
        boolean z2 = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z2 = true;
            }
            this.f3742b = i;
        }
        if (z2) {
            this.d.g(c0486f, 1.0f);
            this.d.g(c0486f2, -1.0f);
            this.d.g(c0486f3, -1.0f);
        } else {
            this.d.g(c0486f, -1.0f);
            this.d.g(c0486f2, 1.0f);
            this.d.g(c0486f3, 1.0f);
        }
    }

    public final void c(C0486f c0486f, C0486f c0486f2, C0486f c0486f3, int i) {
        boolean z2 = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z2 = true;
            }
            this.f3742b = i;
        }
        if (z2) {
            this.d.g(c0486f, 1.0f);
            this.d.g(c0486f2, -1.0f);
            this.d.g(c0486f3, 1.0f);
        } else {
            this.d.g(c0486f, -1.0f);
            this.d.g(c0486f2, 1.0f);
            this.d.g(c0486f3, -1.0f);
        }
    }

    public C0486f d(boolean[] zArr) {
        return f(zArr, null);
    }

    public boolean e() {
        return this.f3741a == null && this.f3742b == 0.0f && this.d.d() == 0;
    }

    public final C0486f f(boolean[] zArr, C0486f c0486f) {
        int i;
        int iD = this.d.d();
        C0486f c0486f2 = null;
        float f2 = 0.0f;
        for (int i2 = 0; i2 < iD; i2++) {
            float f3 = this.d.f(i2);
            if (f3 < 0.0f) {
                C0486f c0486fE = this.d.e(i2);
                if ((zArr == null || !zArr[c0486fE.f3763b]) && c0486fE != c0486f && (((i = c0486fE.f3770l) == 3 || i == 4) && f3 < f2)) {
                    f2 = f3;
                    c0486f2 = c0486fE;
                }
            }
        }
        return c0486f2;
    }

    public final void g(C0486f c0486f) {
        C0486f c0486f2 = this.f3741a;
        if (c0486f2 != null) {
            this.d.g(c0486f2, -1.0f);
            this.f3741a.f3764c = -1;
            this.f3741a = null;
        }
        float fH = this.d.h(c0486f, true) * (-1.0f);
        this.f3741a = c0486f;
        if (fH == 1.0f) {
            return;
        }
        this.f3742b /= fH;
        C0481a c0481a = this.d;
        int i = c0481a.h;
        for (int i2 = 0; i != -1 && i2 < c0481a.f3734a; i2++) {
            float[] fArr = c0481a.f3739g;
            fArr[i] = fArr[i] / fH;
            i = c0481a.f3738f[i];
        }
    }

    public final void h(C0483c c0483c, C0486f c0486f, boolean z2) {
        if (c0486f == null || !c0486f.f3766f) {
            return;
        }
        float fC = this.d.c(c0486f);
        this.f3742b = (c0486f.f3765e * fC) + this.f3742b;
        this.d.h(c0486f, z2);
        if (z2) {
            c0486f.b(this);
        }
        if (this.d.d() == 0) {
            this.f3744e = true;
            c0483c.f3747b = true;
        }
    }

    public void i(C0483c c0483c, C0482b c0482b, boolean z2) {
        C0481a c0481a = this.d;
        c0481a.getClass();
        float fC = c0481a.c(c0482b.f3741a);
        c0481a.h(c0482b.f3741a, z2);
        C0481a c0481a2 = c0482b.d;
        int iD = c0481a2.d();
        for (int i = 0; i < iD; i++) {
            C0486f c0486fE = c0481a2.e(i);
            c0481a.a(c0486fE, c0481a2.c(c0486fE) * fC, z2);
        }
        this.f3742b = (c0482b.f3742b * fC) + this.f3742b;
        if (z2) {
            c0482b.f3741a.b(this);
        }
        if (this.f3741a == null || this.d.d() != 0) {
            return;
        }
        this.f3744e = true;
        c0483c.f3747b = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            r10 = this;
            r.f r0 = r10.f3741a
            if (r0 != 0) goto L7
            java.lang.String r0 = "0"
            goto L17
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            r.f r1 = r10.f3741a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L17:
            java.lang.String r1 = " = "
            java.lang.String r0 = D.f.c(r0, r1)
            float r1 = r10.f3742b
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L39
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            float r0 = r10.f3742b
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = r3
            goto L3a
        L39:
            r1 = r4
        L3a:
            r.a r5 = r10.d
            int r5 = r5.d()
        L40:
            if (r4 >= r5) goto La0
            r.a r6 = r10.d
            r.f r6 = r6.e(r4)
            if (r6 != 0) goto L4b
            goto L9d
        L4b:
            r.a r7 = r10.d
            float r7 = r7.f(r4)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L56
            goto L9d
        L56:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L6a
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 >= 0) goto L7a
            java.lang.String r1 = "- "
            java.lang.String r0 = D.f.c(r0, r1)
        L68:
            float r7 = r7 * r9
            goto L7a
        L6a:
            if (r8 <= 0) goto L73
            java.lang.String r1 = " + "
            java.lang.String r0 = D.f.c(r0, r1)
            goto L7a
        L73:
            java.lang.String r1 = " - "
            java.lang.String r0 = D.f.c(r0, r1)
            goto L68
        L7a:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L85
            java.lang.String r0 = D.f.c(r0, r6)
            goto L9c
        L85:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
        L9c:
            r1 = r3
        L9d:
            int r4 = r4 + 1
            goto L40
        La0:
            if (r1 != 0) goto La9
            java.lang.String r10 = "0.0"
            java.lang.String r10 = D.f.c(r0, r10)
            return r10
        La9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r.C0482b.toString():java.lang.String");
    }
}
