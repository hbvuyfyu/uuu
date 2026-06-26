package Y;

import android.os.Bundle;
import p0.C0475a;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends AbstractC0221w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractComponentCallbacksC0222x f1329a;

    public r(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        this.f1329a = abstractComponentCallbacksC0222x;
    }

    @Override // Y.AbstractC0221w
    public final void a() {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1329a;
        ((C0475a) abstractComponentCallbacksC0222x.f1360R.f241b).a();
        androidx.lifecycle.L.d(abstractComponentCallbacksC0222x);
        Bundle bundle = abstractComponentCallbacksC0222x.f1365b;
        abstractComponentCallbacksC0222x.f1360R.F(bundle != null ? bundle.getBundle("registryState") : null);
    }
}
