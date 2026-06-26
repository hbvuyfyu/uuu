package Y;

import android.os.Handler;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.C0264v;
import androidx.lifecycle.InterfaceC0262t;
import g.AbstractActivityC0312i;
import o0.InterfaceC0473d;

/* JADX INFO: loaded from: classes2.dex */
public final class B extends U.t implements androidx.lifecycle.W, InterfaceC0262t, InterfaceC0473d, W {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractActivityC0312i f1140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractActivityC0312i f1141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f1142g;
    public final S h;
    public final /* synthetic */ AbstractActivityC0312i i;

    public B(AbstractActivityC0312i abstractActivityC0312i) {
        this.i = abstractActivityC0312i;
        Handler handler = new Handler();
        this.h = new S();
        this.f1140e = abstractActivityC0312i;
        this.f1141f = abstractActivityC0312i;
        this.f1142g = handler;
    }

    @Override // U.t
    public final View P(int i) {
        return this.i.findViewById(i);
    }

    @Override // U.t
    public final boolean Q() {
        Window window = this.i.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // Y.W
    public final void a(S s2, AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
    }

    @Override // o0.InterfaceC0473d
    public final C.j b() {
        return (C.j) this.i.f1452e.f242c;
    }

    @Override // androidx.lifecycle.W
    public final androidx.lifecycle.V c() {
        return this.i.c();
    }

    @Override // androidx.lifecycle.InterfaceC0262t
    public final C0264v d() {
        return this.i.f2726s;
    }
}
