package u;

import java.util.ArrayList;

/* JADX INFO: renamed from: u.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0521l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC0524o f4105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f4106b;

    public static long a(C0515f c0515f, long j2) {
        AbstractC0524o abstractC0524o = c0515f.d;
        if (abstractC0524o instanceof C0519j) {
            return j2;
        }
        ArrayList arrayList = c0515f.f4100k;
        int size = arrayList.size();
        long jMin = j2;
        for (int i = 0; i < size; i++) {
            InterfaceC0513d interfaceC0513d = (InterfaceC0513d) arrayList.get(i);
            if (interfaceC0513d instanceof C0515f) {
                C0515f c0515f2 = (C0515f) interfaceC0513d;
                if (c0515f2.d != abstractC0524o) {
                    jMin = Math.min(jMin, a(c0515f2, ((long) c0515f2.f4097f) + j2));
                }
            }
        }
        if (c0515f != abstractC0524o.i) {
            return jMin;
        }
        long j3 = abstractC0524o.j();
        C0515f c0515f3 = abstractC0524o.h;
        long j4 = j2 - j3;
        return Math.min(Math.min(jMin, a(c0515f3, j4)), j4 - ((long) c0515f3.f4097f));
    }

    public static long b(C0515f c0515f, long j2) {
        AbstractC0524o abstractC0524o = c0515f.d;
        if (abstractC0524o instanceof C0519j) {
            return j2;
        }
        ArrayList arrayList = c0515f.f4100k;
        int size = arrayList.size();
        long jMax = j2;
        for (int i = 0; i < size; i++) {
            InterfaceC0513d interfaceC0513d = (InterfaceC0513d) arrayList.get(i);
            if (interfaceC0513d instanceof C0515f) {
                C0515f c0515f2 = (C0515f) interfaceC0513d;
                if (c0515f2.d != abstractC0524o) {
                    jMax = Math.max(jMax, b(c0515f2, ((long) c0515f2.f4097f) + j2));
                }
            }
        }
        if (c0515f != abstractC0524o.h) {
            return jMax;
        }
        long j3 = abstractC0524o.j();
        C0515f c0515f3 = abstractC0524o.i;
        long j4 = j2 + j3;
        return Math.max(Math.max(jMax, b(c0515f3, j4)), j4 - ((long) c0515f3.f4097f));
    }
}
