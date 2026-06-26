package i0;

import f0.t;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements p1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f2849b;

    public /* synthetic */ k(t tVar, int i) {
        this.f2848a = i;
        this.f2849b = tVar;
    }

    @Override // p1.l
    public final Object c(Object obj) {
        String str = (String) obj;
        switch (this.f2848a) {
            case 0:
                q1.d.e(str, "key");
                break;
            default:
                q1.d.e(str, "key");
                break;
        }
        return Boolean.valueOf(!this.f2849b.b().contains(str));
    }
}
