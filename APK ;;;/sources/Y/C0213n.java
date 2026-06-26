package Y;

import android.util.Log;
import android.view.View;
import androidx.lifecycle.InterfaceC0262t;

/* JADX INFO: renamed from: Y.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0213n implements androidx.lifecycle.B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0215p f1310a;

    public C0213n(DialogInterfaceOnCancelListenerC0215p dialogInterfaceOnCancelListenerC0215p) {
        this.f1310a = dialogInterfaceOnCancelListenerC0215p;
    }

    @Override // androidx.lifecycle.B
    public final void a(Object obj) {
        if (((InterfaceC0262t) obj) != null) {
            DialogInterfaceOnCancelListenerC0215p dialogInterfaceOnCancelListenerC0215p = this.f1310a;
            if (dialogInterfaceOnCancelListenerC0215p.f1319d0) {
                View viewI = dialogInterfaceOnCancelListenerC0215p.I();
                if (viewI.getParent() != null) {
                    throw new IllegalStateException("DialogFragment can not be attached to a container view");
                }
                if (dialogInterfaceOnCancelListenerC0215p.f1323h0 != null) {
                    if (S.H(3)) {
                        Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + dialogInterfaceOnCancelListenerC0215p.f1323h0);
                    }
                    dialogInterfaceOnCancelListenerC0215p.f1323h0.setContentView(viewI);
                }
            }
        }
    }
}
