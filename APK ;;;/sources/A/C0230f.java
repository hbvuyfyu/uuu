package a;

import android.view.View;
import android.view.Window;
import androidx.lifecycle.EnumC0257n;
import androidx.lifecycle.InterfaceC0262t;
import androidx.lifecycle.V;
import g.AbstractActivityC0312i;

/* JADX INFO: renamed from: a.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0230f implements androidx.lifecycle.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0312i f1444b;

    public /* synthetic */ C0230f(AbstractActivityC0312i abstractActivityC0312i, int i) {
        this.f1443a = i;
        this.f1444b = abstractActivityC0312i;
    }

    @Override // androidx.lifecycle.r
    public final void a(InterfaceC0262t interfaceC0262t, EnumC0257n enumC0257n) {
        switch (this.f1443a) {
            case 0:
                if (enumC0257n == EnumC0257n.ON_STOP) {
                    Window window = this.f1444b.getWindow();
                    View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                    if (viewPeekDecorView != null) {
                        viewPeekDecorView.cancelPendingInputEvents();
                    }
                }
                break;
            case 1:
                if (enumC0257n == EnumC0257n.ON_DESTROY) {
                    this.f1444b.f1450b.f1914b = null;
                    if (!this.f1444b.isChangingConfigurations()) {
                        this.f1444b.c().a();
                    }
                    ExecutorC0233i executorC0233i = this.f1444b.h;
                    AbstractActivityC0312i abstractActivityC0312i = executorC0233i.d;
                    abstractActivityC0312i.getWindow().getDecorView().removeCallbacks(executorC0233i);
                    abstractActivityC0312i.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(executorC0233i);
                }
                break;
            default:
                AbstractActivityC0312i abstractActivityC0312i2 = this.f1444b;
                if (abstractActivityC0312i2.f1453f == null) {
                    C0232h c0232h = (C0232h) abstractActivityC0312i2.getLastNonConfigurationInstance();
                    if (c0232h != null) {
                        abstractActivityC0312i2.f1453f = c0232h.f1445a;
                    }
                    if (abstractActivityC0312i2.f1453f == null) {
                        abstractActivityC0312i2.f1453f = new V();
                    }
                }
                abstractActivityC0312i2.d.f(this);
                break;
        }
    }
}
