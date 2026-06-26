package k;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import g.DialogInterfaceC0309f;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E f3049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DialogInterfaceC0309f f3050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f3051c;

    @Override // k.x
    public final void b(m mVar, boolean z2) {
        DialogInterfaceC0309f dialogInterfaceC0309f;
        if ((z2 || mVar == this.f3049a) && (dialogInterfaceC0309f = this.f3050b) != null) {
            dialogInterfaceC0309f.dismiss();
        }
    }

    @Override // k.x
    public final boolean g(m mVar) {
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        i iVar = this.f3051c;
        if (iVar.f3021f == null) {
            iVar.f3021f = new h(iVar);
        }
        this.f3049a.q(iVar.f3021f.getItem(i), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f3051c.b(this.f3049a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        E e2 = this.f3049a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f3050b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f3050b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                e2.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return e2.performShortcut(i, keyEvent, 0);
    }
}
