package K;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f483c;

    public c(int i) {
        super(i);
        this.f483c = new Object();
    }

    @Override // K.b
    public final Object a() {
        Object objA;
        synchronized (this.f483c) {
            objA = super.a();
        }
        return objA;
    }

    @Override // K.b
    public final boolean c(Object obj) {
        boolean zC;
        synchronized (this.f483c) {
            zC = super.c(obj);
        }
        return zC;
    }
}
