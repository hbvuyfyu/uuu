package Y;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: renamed from: Y.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogInterfaceOnDismissListenerC0212m implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0215p f1309a;

    public DialogInterfaceOnDismissListenerC0212m(DialogInterfaceOnCancelListenerC0215p dialogInterfaceOnCancelListenerC0215p) {
        this.f1309a = dialogInterfaceOnCancelListenerC0215p;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        DialogInterfaceOnCancelListenerC0215p dialogInterfaceOnCancelListenerC0215p = this.f1309a;
        Dialog dialog = dialogInterfaceOnCancelListenerC0215p.f1323h0;
        if (dialog != null) {
            dialogInterfaceOnCancelListenerC0215p.onDismiss(dialog);
        }
    }
}
