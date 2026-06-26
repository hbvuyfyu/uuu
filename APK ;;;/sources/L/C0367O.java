package l;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import k.ViewTreeObserverOnGlobalLayoutListenerC0336d;

/* JADX INFO: renamed from: l.O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0367O implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC0336d f3187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0369P f3188b;

    public C0367O(C0369P c0369p, ViewTreeObserverOnGlobalLayoutListenerC0336d viewTreeObserverOnGlobalLayoutListenerC0336d) {
        this.f3188b = c0369p;
        this.f3187a = viewTreeObserverOnGlobalLayoutListenerC0336d;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ViewTreeObserver viewTreeObserver = this.f3188b.f3193E.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f3187a);
        }
    }
}
