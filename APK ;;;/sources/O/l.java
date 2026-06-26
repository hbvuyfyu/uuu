package o;

import j1.v;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f3693b;

    public l(k kVar) {
        this.f3693b = kVar;
    }

    @Override // j1.v
    public final int a() {
        int i = this.f3692a;
        this.f3692a = i + 1;
        return this.f3693b.c(i);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3692a < this.f3693b.e();
    }
}
