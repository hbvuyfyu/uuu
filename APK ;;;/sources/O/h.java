package o;

import java.util.Arrays;
import p.AbstractC0474a;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f3681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long[] f3682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object[] f3683c;
    public /* synthetic */ int d;

    public h() {
        int i;
        int i2 = 4;
        while (true) {
            i = 80;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (80 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 8;
        this.f3682b = new long[i4];
        this.f3683c = new Object[i4];
    }

    public final void a() {
        int i = this.d;
        Object[] objArr = this.f3683c;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.d = 0;
        this.f3681a = false;
    }

    public final Object b(long j2) {
        Object obj;
        int iB = AbstractC0474a.b(this.f3682b, this.d, j2);
        if (iB < 0 || (obj = this.f3683c[iB]) == i.f3684a) {
            return null;
        }
        return obj;
    }

    public final long c(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.d)) {
            throw new IllegalArgumentException(D.f.b("Expected index to be within 0..size()-1, but was ", i).toString());
        }
        if (this.f3681a) {
            long[] jArr = this.f3682b;
            Object[] objArr = this.f3683c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != i.f3684a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.f3681a = false;
            this.d = i3;
        }
        return this.f3682b[i];
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        q1.d.c(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        h hVar = (h) objClone;
        hVar.f3682b = (long[]) this.f3682b.clone();
        hVar.f3683c = (Object[]) this.f3683c.clone();
        return hVar;
    }

    public final void d(long j2, Object obj) {
        int iB = AbstractC0474a.b(this.f3682b, this.d, j2);
        if (iB >= 0) {
            this.f3683c[iB] = obj;
            return;
        }
        int i = ~iB;
        int i2 = this.d;
        Object obj2 = i.f3684a;
        if (i < i2) {
            Object[] objArr = this.f3683c;
            if (objArr[i] == obj2) {
                this.f3682b[i] = j2;
                objArr[i] = obj;
                return;
            }
        }
        if (this.f3681a) {
            long[] jArr = this.f3682b;
            if (i2 >= jArr.length) {
                Object[] objArr2 = this.f3683c;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj3 = objArr2[i4];
                    if (obj3 != obj2) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr2[i3] = obj3;
                            objArr2[i4] = null;
                        }
                        i3++;
                    }
                }
                this.f3681a = false;
                this.d = i3;
                i = ~AbstractC0474a.b(this.f3682b, i3, j2);
            }
        }
        int i5 = this.d;
        if (i5 >= this.f3682b.length) {
            int i6 = (i5 + 1) * 8;
            int i7 = 4;
            while (true) {
                if (i7 >= 32) {
                    break;
                }
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
                i7++;
            }
            int i9 = i6 / 8;
            long[] jArrCopyOf = Arrays.copyOf(this.f3682b, i9);
            q1.d.d(jArrCopyOf, "copyOf(this, newSize)");
            this.f3682b = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f3683c, i9);
            q1.d.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f3683c = objArrCopyOf;
        }
        int i10 = this.d - i;
        if (i10 != 0) {
            long[] jArr2 = this.f3682b;
            int i11 = i + 1;
            q1.d.e(jArr2, "<this>");
            System.arraycopy(jArr2, i, jArr2, i11, i10);
            Object[] objArr3 = this.f3683c;
            j1.i.j0(objArr3, objArr3, i11, i, this.d);
        }
        this.f3682b[i] = j2;
        this.f3683c[i] = obj;
        this.d++;
    }

    public final int e() {
        if (this.f3681a) {
            int i = this.d;
            long[] jArr = this.f3682b;
            Object[] objArr = this.f3683c;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != i.f3684a) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.f3681a = false;
            this.d = i2;
        }
        return this.d;
    }

    public final Object f(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.d)) {
            throw new IllegalArgumentException(D.f.b("Expected index to be within 0..size()-1, but was ", i).toString());
        }
        if (this.f3681a) {
            long[] jArr = this.f3682b;
            Object[] objArr = this.f3683c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != i.f3684a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.f3681a = false;
            this.d = i3;
        }
        return this.f3683c[i];
    }

    public final String toString() {
        if (e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.d * 28);
        sb.append('{');
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(c(i2));
            sb.append('=');
            Object objF = f(i2);
            if (objF != sb) {
                sb.append(objF);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        q1.d.d(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }
}
