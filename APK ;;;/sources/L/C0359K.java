package l;

import k.InterfaceC0332C;

/* JADX INFO: renamed from: l.K, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0359K extends AbstractViewOnTouchListenerC0426t0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0369P f3168j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0376T f3169k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0359K(C0376T c0376t, C0376T c0376t2, C0369P c0369p) {
        super(c0376t2);
        this.f3169k = c0376t;
        this.f3168j = c0369p;
    }

    @Override // l.AbstractViewOnTouchListenerC0426t0
    public final InterfaceC0332C b() {
        return this.f3168j;
    }

    @Override // l.AbstractViewOnTouchListenerC0426t0
    public final boolean c() {
        C0376T c0376t = this.f3169k;
        if (c0376t.getInternalPopup().a()) {
            return true;
        }
        c0376t.f3209f.g(c0376t.getTextDirection(), c0376t.getTextAlignment());
        return true;
    }
}
