package Y;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: renamed from: Y.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogInterfaceOnCancelListenerC0211l implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0215p f1308a;

    public DialogInterfaceOnCancelListenerC0211l(DialogInterfaceOnCancelListenerC0215p dialogInterfaceOnCancelListenerC0215p) {
        this.f1308a = dialogInterfaceOnCancelListenerC0215p;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterfaceOnCancelListenerC0215p dialogInterfaceOnCancelListenerC0215p = this.f1308a;
        Dialog dialog = dialogInterfaceOnCancelListenerC0215p.f1323h0;
        if (dialog != null) {
            dialogInterfaceOnCancelListenerC0215p.onCancel(dialog);
        }
    }
}
