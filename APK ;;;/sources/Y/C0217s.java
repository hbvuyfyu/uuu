package Y;

import android.view.View;

/* JADX INFO: renamed from: Y.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0217s extends U.t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractComponentCallbacksC0222x f1330e;

    public C0217s(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        this.f1330e = abstractComponentCallbacksC0222x;
    }

    @Override // U.t
    public final View P(int i) {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1330e;
        View view = abstractComponentCallbacksC0222x.f1349F;
        if (view != null) {
            return view.findViewById(i);
        }
        throw new IllegalStateException("Fragment " + abstractComponentCallbacksC0222x + " does not have a view");
    }

    @Override // U.t
    public final boolean Q() {
        return this.f1330e.f1349F != null;
    }
}
