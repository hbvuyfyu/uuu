package W0;

import android.view.View;

/* JADX INFO: renamed from: W0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnFocusChangeListenerC0198b implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f1023b;

    public /* synthetic */ ViewOnFocusChangeListenerC0198b(q qVar, int i) {
        this.f1022a = i;
        this.f1023b = qVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z2) {
        switch (this.f1022a) {
            case 0:
                e eVar = (e) this.f1023b;
                eVar.t(eVar.u());
                break;
            default:
                k kVar = (k) this.f1023b;
                kVar.f1046l = z2;
                kVar.q();
                if (!z2) {
                    kVar.t(false);
                    kVar.f1047m = false;
                }
                break;
        }
    }
}
