package k;

import android.view.ActionProvider;

/* JADX INFO: loaded from: classes2.dex */
public final class p implements ActionProvider.VisibilityListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public A0.c f3078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ActionProvider f3079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f3080c;

    public p(t tVar, ActionProvider actionProvider) {
        this.f3080c = tVar;
        this.f3079b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z2) {
        A0.c cVar = this.f3078a;
        if (cVar != null) {
            m mVar = ((o) cVar.f213b).f3065n;
            mVar.h = true;
            mVar.p(true);
        }
    }
}
