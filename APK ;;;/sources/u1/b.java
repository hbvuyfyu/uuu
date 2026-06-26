package u1;

import j1.v;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4134c;
    public int d;

    public b(int i, int i2, int i3) {
        this.f4132a = i3;
        this.f4133b = i2;
        boolean z2 = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z2 = true;
        }
        this.f4134c = z2;
        this.d = z2 ? i : i2;
    }

    @Override // j1.v
    public final int a() {
        int i = this.d;
        if (i != this.f4133b) {
            this.d = this.f4132a + i;
            return i;
        }
        if (!this.f4134c) {
            throw new NoSuchElementException();
        }
        this.f4134c = false;
        return i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4134c;
    }
}
