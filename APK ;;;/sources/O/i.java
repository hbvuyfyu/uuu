package o;

import java.util.ConcurrentModificationException;
import p.AbstractC0474a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f3684a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f3685b = new Object();

    public static final void a(k kVar) {
        int i = kVar.d;
        int[] iArr = kVar.f3690b;
        Object[] objArr = kVar.f3691c;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f3685b) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        kVar.f3689a = false;
        kVar.d = i2;
    }

    public static final void b(g gVar, int i) {
        q1.d.e(gVar, "<this>");
        gVar.f3678a = new int[i];
        gVar.f3679b = new Object[i];
    }

    public static final int c(g gVar, Object obj, int i) {
        q1.d.e(gVar, "<this>");
        int i2 = gVar.f3680c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int iA = AbstractC0474a.a(gVar.f3680c, i, gVar.f3678a);
            if (iA < 0 || q1.d.a(obj, gVar.f3679b[iA])) {
                return iA;
            }
            int i3 = iA + 1;
            while (i3 < i2 && gVar.f3678a[i3] == i) {
                if (q1.d.a(obj, gVar.f3679b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = iA - 1; i4 >= 0 && gVar.f3678a[i4] == i; i4--) {
                if (q1.d.a(obj, gVar.f3679b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
