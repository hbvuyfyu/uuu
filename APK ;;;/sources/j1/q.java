package j1;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements w1.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2943b;

    public /* synthetic */ q(int i, Object obj) {
        this.f2942a = i;
        this.f2943b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Iterator] */
    private final Iterator a() {
        return this.f2943b;
    }

    @Override // w1.e
    public final Iterator iterator() {
        switch (this.f2942a) {
            case 0:
                return ((Iterable) this.f2943b).iterator();
            case 1:
                return new w1.c(this);
            default:
                return a();
        }
    }
}
