package t;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import r.AbstractC0485e;
import r.C0486f;
import u.AbstractC0517h;
import u.C0523n;

/* JADX INFO: renamed from: t.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0491c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3875c;
    public final C0492d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0491c f3877f;
    public C0486f i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashSet f3873a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3878g = 0;
    public int h = Integer.MIN_VALUE;

    public C0491c(C0492d c0492d, int i) {
        this.d = c0492d;
        this.f3876e = i;
    }

    public final void a(C0491c c0491c, int i) {
        b(c0491c, i, Integer.MIN_VALUE, false);
    }

    public final boolean b(C0491c c0491c, int i, int i2, boolean z2) {
        if (c0491c == null) {
            j();
            return true;
        }
        if (!z2 && !i(c0491c)) {
            return false;
        }
        this.f3877f = c0491c;
        if (c0491c.f3873a == null) {
            c0491c.f3873a = new HashSet();
        }
        HashSet hashSet = this.f3877f.f3873a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f3878g = i;
        this.h = i2;
        return true;
    }

    public final void c(int i, ArrayList arrayList, C0523n c0523n) {
        HashSet hashSet = this.f3873a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                AbstractC0517h.b(((C0491c) it.next()).d, i, arrayList, c0523n);
            }
        }
    }

    public final int d() {
        if (this.f3875c) {
            return this.f3874b;
        }
        return 0;
    }

    public final int e() {
        C0491c c0491c;
        if (this.d.f3915g0 == 8) {
            return 0;
        }
        int i = this.h;
        return (i == Integer.MIN_VALUE || (c0491c = this.f3877f) == null || c0491c.d.f3915g0 != 8) ? this.f3878g : i;
    }

    public final C0491c f() {
        int i = this.f3876e;
        int iA = AbstractC0485e.a(i);
        C0492d c0492d = this.d;
        switch (iA) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return c0492d.f3888K;
            case 2:
                return c0492d.f3889L;
            case 3:
                return c0492d.f3886I;
            case 4:
                return c0492d.f3887J;
            default:
                throw new AssertionError(D.f.g(i));
        }
    }

    public final boolean g() {
        HashSet hashSet = this.f3873a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((C0491c) it.next()).f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return this.f3877f != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0063 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean i(t.C0491c r10) {
        /*
            r9 = this;
            r0 = 0
            if (r10 != 0) goto L5
            goto L65
        L5:
            r1 = 6
            int r2 = r9.f3876e
            r3 = 1
            t.d r4 = r10.d
            int r10 = r10.f3876e
            if (r10 != r2) goto L1c
            if (r2 != r1) goto L63
            boolean r10 = r4.f3883E
            if (r10 == 0) goto L65
            t.d r9 = r9.d
            boolean r9 = r9.f3883E
            if (r9 != 0) goto L63
            goto L65
        L1c:
            int r9 = r.AbstractC0485e.a(r2)
            r5 = 4
            r6 = 2
            r7 = 9
            r8 = 8
            switch(r9) {
                case 0: goto L65;
                case 1: goto L53;
                case 2: goto L3f;
                case 3: goto L53;
                case 4: goto L3f;
                case 5: goto L3a;
                case 6: goto L33;
                case 7: goto L65;
                case 8: goto L65;
                default: goto L29;
            }
        L29:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            java.lang.String r10 = D.f.g(r2)
            r9.<init>(r10)
            throw r9
        L33:
            if (r10 == r1) goto L65
            if (r10 == r8) goto L65
            if (r10 == r7) goto L65
            goto L63
        L3a:
            if (r10 == r6) goto L65
            if (r10 != r5) goto L63
            goto L65
        L3f:
            r9 = 3
            if (r10 == r9) goto L48
            r9 = 5
            if (r10 != r9) goto L46
            goto L48
        L46:
            r9 = r0
            goto L49
        L48:
            r9 = r3
        L49:
            boolean r1 = r4 instanceof t.h
            if (r1 == 0) goto L52
            if (r9 != 0) goto L63
            if (r10 != r7) goto L65
            goto L63
        L52:
            return r9
        L53:
            if (r10 == r6) goto L5a
            if (r10 != r5) goto L58
            goto L5a
        L58:
            r9 = r0
            goto L5b
        L5a:
            r9 = r3
        L5b:
            boolean r1 = r4 instanceof t.h
            if (r1 == 0) goto L64
            if (r9 != 0) goto L63
            if (r10 != r8) goto L65
        L63:
            return r3
        L64:
            return r9
        L65:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: t.C0491c.i(t.c):boolean");
    }

    public final void j() {
        HashSet hashSet;
        C0491c c0491c = this.f3877f;
        if (c0491c != null && (hashSet = c0491c.f3873a) != null) {
            hashSet.remove(this);
            if (this.f3877f.f3873a.size() == 0) {
                this.f3877f.f3873a = null;
            }
        }
        this.f3873a = null;
        this.f3877f = null;
        this.f3878g = 0;
        this.h = Integer.MIN_VALUE;
        this.f3875c = false;
        this.f3874b = 0;
    }

    public final void k() {
        C0486f c0486f = this.i;
        if (c0486f == null) {
            this.i = new C0486f(1);
        } else {
            c0486f.c();
        }
    }

    public final void l(int i) {
        this.f3874b = i;
        this.f3875c = true;
    }

    public final String toString() {
        return this.d.f3916h0 + ":" + D.f.g(this.f3876e);
    }
}
