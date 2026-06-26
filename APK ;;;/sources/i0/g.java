package i0;

import f0.C0299i;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements p1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q1.g f2816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q1.g f2817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f2818c;
    public final /* synthetic */ boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j1.h f2819e;

    public /* synthetic */ g(q1.g gVar, q1.g gVar2, j jVar, boolean z2, j1.h hVar) {
        this.f2816a = gVar;
        this.f2817b = gVar2;
        this.f2818c = jVar;
        this.d = z2;
        this.f2819e = hVar;
    }

    @Override // p1.l
    public final Object c(Object obj) {
        C0299i c0299i = (C0299i) obj;
        q1.d.e(c0299i, "entry");
        this.f2816a.f3731a = true;
        this.f2817b.f3731a = true;
        this.f2818c.l(c0299i, this.d, this.f2819e);
        return i1.g.f2869c;
    }
}
