package Y;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: renamed from: Y.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0214o extends U.t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0217s f1311e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0215p f1312f;

    public C0214o(DialogInterfaceOnCancelListenerC0215p dialogInterfaceOnCancelListenerC0215p, C0217s c0217s) {
        this.f1312f = dialogInterfaceOnCancelListenerC0215p;
        this.f1311e = c0217s;
    }

    @Override // U.t
    public final View P(int i) {
        C0217s c0217s = this.f1311e;
        if (c0217s.Q()) {
            return c0217s.P(i);
        }
        Dialog dialog = this.f1312f.f1323h0;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    @Override // U.t
    public final boolean Q() {
        return this.f1311e.Q() || this.f1312f.f1327l0;
    }
}
