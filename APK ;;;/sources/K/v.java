package k;

import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f3088a;

    public v(w wVar) {
        this.f3088a = wVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f3088a.c();
    }
}
