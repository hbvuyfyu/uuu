package j1;

import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends f implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f2934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2936c;

    public e(f fVar, int i, int i2) {
        this.f2934a = fVar;
        this.f2935b = i;
        U.t.m(i, i2, fVar.a());
        this.f2936c = i2 - i;
    }

    @Override // j1.b
    public final int a() {
        return this.f2936c;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.f2936c;
        if (i >= 0 && i < i2) {
            return this.f2934a.get(this.f2935b + i);
        }
        throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
    }
}
