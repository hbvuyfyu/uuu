package l;

import android.content.Context;

/* JADX INFO: renamed from: l.I0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0356I0 extends C0346D0 implements InterfaceC0348E0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public A0.c f3163A;

    @Override // l.InterfaceC0348E0
    public final void f(k.m mVar, k.o oVar) {
        A0.c cVar = this.f3163A;
        if (cVar != null) {
            cVar.f(mVar, oVar);
        }
    }

    @Override // l.C0346D0
    public final C0420q0 o(Context context, boolean z2) {
        C0354H0 c0354h0 = new C0354H0(context, z2);
        c0354h0.setHoverListener(this);
        return c0354h0;
    }

    @Override // l.InterfaceC0348E0
    public final void u(k.m mVar, k.o oVar) {
        A0.c cVar = this.f3163A;
        if (cVar != null) {
            cVar.u(mVar, oVar);
        }
    }
}
