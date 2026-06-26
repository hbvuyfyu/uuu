package K;

import q1.d;
import r.C0482b;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f482b;

    public b(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f481a = new Object[i];
    }

    public Object a() {
        int i = this.f482b;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.f481a;
        Object obj = objArr[i2];
        d.c(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        objArr[i2] = null;
        this.f482b--;
        return obj;
    }

    public void b(C0482b c0482b) {
        int i = this.f482b;
        Object[] objArr = this.f481a;
        if (i < objArr.length) {
            objArr[i] = c0482b;
            this.f482b = i + 1;
        }
    }

    public boolean c(Object obj) {
        Object[] objArr;
        boolean z2;
        d.e(obj, "instance");
        int i = this.f482b;
        int i2 = 0;
        while (true) {
            objArr = this.f481a;
            if (i2 >= i) {
                z2 = false;
                break;
            }
            if (objArr[i2] == obj) {
                z2 = true;
                break;
            }
            i2++;
        }
        if (z2) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i3 = this.f482b;
        if (i3 >= objArr.length) {
            return false;
        }
        objArr[i3] = obj;
        this.f482b = i3 + 1;
        return true;
    }

    public b() {
        this.f481a = new Object[256];
    }
}
