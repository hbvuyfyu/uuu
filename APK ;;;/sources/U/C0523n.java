package u;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import r.C0483c;
import t.C0492d;
import t.C0493e;

/* JADX INFO: renamed from: u.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0523n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f4109f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f4110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4112c;
    public ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4113e;

    public final void a(ArrayList arrayList) {
        int size = this.f4110a.size();
        if (this.f4113e != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                C0523n c0523n = (C0523n) arrayList.get(i);
                if (this.f4113e == c0523n.f4111b) {
                    c(this.f4112c, c0523n);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(C0483c c0483c, int i) {
        int iN;
        int iN2;
        ArrayList arrayList = this.f4110a;
        if (arrayList.size() == 0) {
            return 0;
        }
        C0493e c0493e = (C0493e) ((C0492d) arrayList.get(0)).f3897T;
        c0483c.t();
        c0493e.b(c0483c, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((C0492d) arrayList.get(i2)).b(c0483c, false);
        }
        if (i == 0 && c0493e.f3960z0 > 0) {
            t.j.a(c0493e, c0483c, arrayList, 0);
        }
        if (i == 1 && c0493e.f3942A0 > 0) {
            t.j.a(c0493e, c0483c, arrayList, 1);
        }
        try {
            c0483c.p();
        } catch (Exception e2) {
            System.err.println(e2.toString() + "\n" + Arrays.toString(e2.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.d = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            C0492d c0492d = (C0492d) arrayList.get(i3);
            T0.e eVar = new T0.e(19);
            new WeakReference(c0492d);
            C0483c.n(c0492d.f3886I);
            C0483c.n(c0492d.f3887J);
            C0483c.n(c0492d.f3888K);
            C0483c.n(c0492d.f3889L);
            C0483c.n(c0492d.f3890M);
            this.d.add(eVar);
        }
        if (i == 0) {
            iN = C0483c.n(c0493e.f3886I);
            iN2 = C0483c.n(c0493e.f3888K);
            c0483c.t();
        } else {
            iN = C0483c.n(c0493e.f3887J);
            iN2 = C0483c.n(c0493e.f3889L);
            c0483c.t();
        }
        return iN2 - iN;
    }

    public final void c(int i, C0523n c0523n) {
        for (C0492d c0492d : this.f4110a) {
            ArrayList arrayList = c0523n.f4110a;
            if (!arrayList.contains(c0492d)) {
                arrayList.add(c0492d);
            }
            int i2 = c0523n.f4111b;
            if (i == 0) {
                c0492d.f3927n0 = i2;
            } else {
                c0492d.f3929o0 = i2;
            }
        }
        this.f4113e = c0523n.f4111b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = this.f4112c;
        sb.append(i == 0 ? "Horizontal" : i == 1 ? "Vertical" : i == 2 ? "Both" : "Unknown");
        sb.append(" [");
        sb.append(this.f4111b);
        sb.append("] <");
        String string = sb.toString();
        Iterator it = this.f4110a.iterator();
        while (it.hasNext()) {
            string = string + " " + ((C0492d) it.next()).f3916h0;
        }
        return D.f.c(string, " >");
    }
}
