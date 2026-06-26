package Y;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public final class D implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Y f1147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E f1148b;

    public D(E e2, Y y2) {
        this.f1148b = e2;
        this.f1147a = y2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Y y2 = this.f1147a;
        y2.k();
        C0210k.f((ViewGroup) y2.f1234c.f1349F.getParent(), this.f1148b.f1149a).e();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
