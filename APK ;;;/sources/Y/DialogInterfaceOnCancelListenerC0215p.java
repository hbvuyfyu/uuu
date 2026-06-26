package Y;

import a.DialogC0235k;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.camera.com.R;
import g.AbstractActivityC0312i;

/* JADX INFO: renamed from: Y.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class DialogInterfaceOnCancelListenerC0215p extends AbstractComponentCallbacksC0222x implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Handler f1313W;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f1321f0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Dialog f1323h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f1324i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f1325j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f1326k0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final D0.i f1314X = new D0.i(4, this);

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final DialogInterfaceOnCancelListenerC0211l f1315Y = new DialogInterfaceOnCancelListenerC0211l(this);

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final DialogInterfaceOnDismissListenerC0212m f1316Z = new DialogInterfaceOnDismissListenerC0212m(this);

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f1317a0 = 0;
    public int b0 = 0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f1318c0 = true;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f1319d0 = true;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f1320e0 = -1;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final C0213n f1322g0 = new C0213n(this);

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f1327l0 = false;

    @Override // Y.AbstractComponentCallbacksC0222x
    public void A() {
        this.f1347D = true;
        Dialog dialog = this.f1323h0;
        if (dialog != null) {
            this.f1324i0 = false;
            dialog.show();
            View decorView = this.f1323h0.getWindow().getDecorView();
            q1.d.e(decorView, "<this>");
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public void B() {
        this.f1347D = true;
        Dialog dialog = this.f1323h0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public final void D(Bundle bundle) {
        Bundle bundle2;
        this.f1347D = true;
        if (this.f1323h0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f1323h0.onRestoreInstanceState(bundle2);
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public final void E(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.E(layoutInflater, viewGroup, bundle);
        if (this.f1349F != null || this.f1323h0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f1323h0.onRestoreInstanceState(bundle2);
    }

    public final void L(boolean z2, boolean z3) {
        if (this.f1325j0) {
            return;
        }
        this.f1325j0 = true;
        this.f1326k0 = false;
        Dialog dialog = this.f1323h0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f1323h0.dismiss();
            if (!z3) {
                if (Looper.myLooper() == this.f1313W.getLooper()) {
                    onDismiss(this.f1323h0);
                } else {
                    this.f1313W.post(this.f1314X);
                }
            }
        }
        this.f1324i0 = true;
        if (this.f1320e0 >= 0) {
            S sK = k();
            int i = this.f1320e0;
            if (i < 0) {
                throw new IllegalArgumentException(D.f.b("Bad id: ", i));
            }
            sK.w(new P(sK, null, i), z2);
            this.f1320e0 = -1;
            return;
        }
        C0200a c0200a = new C0200a(k());
        c0200a.f1254p = true;
        S s2 = this.f1379s;
        if (s2 != null && s2 != c0200a.f1255q) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
        }
        c0200a.b(new Z(3, this));
        if (z2) {
            c0200a.d(true);
        } else {
            c0200a.d(false);
        }
    }

    public Dialog M() {
        if (S.H(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new DialogC0235k(H(), this.b0);
    }

    public final Dialog N() {
        Dialog dialog = this.f1323h0;
        if (dialog != null) {
            return dialog;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public final U.t e() {
        return new C0214o(this, new C0217s(this));
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f1324i0) {
            return;
        }
        if (S.H(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        L(true, true);
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public final void q() {
        this.f1347D = true;
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public final void s(AbstractActivityC0312i abstractActivityC0312i) {
        Object obj;
        super.s(abstractActivityC0312i);
        androidx.lifecycle.A a2 = this.f1358P;
        a2.getClass();
        androidx.lifecycle.A.a("observeForever");
        C0213n c0213n = this.f1322g0;
        androidx.lifecycle.x xVar = new androidx.lifecycle.x(a2, c0213n);
        n.f fVar = a2.f1731b;
        n.c cVarA = fVar.a(c0213n);
        if (cVarA != null) {
            obj = cVarA.f3418b;
        } else {
            n.c cVar = new n.c(c0213n, xVar);
            fVar.d++;
            n.c cVar2 = fVar.f3424b;
            if (cVar2 == null) {
                fVar.f3423a = cVar;
                fVar.f3424b = cVar;
            } else {
                cVar2.f3419c = cVar;
                cVar.d = cVar2;
                fVar.f3424b = cVar;
            }
            obj = null;
        }
        androidx.lifecycle.z zVar = (androidx.lifecycle.z) obj;
        if (zVar instanceof androidx.lifecycle.y) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (zVar == null) {
            xVar.b(true);
        }
        if (this.f1326k0) {
            return;
        }
        this.f1325j0 = false;
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public void t(Bundle bundle) {
        super.t(bundle);
        this.f1313W = new Handler();
        this.f1319d0 = this.f1384x == 0;
        if (bundle != null) {
            this.f1317a0 = bundle.getInt("android:style", 0);
            this.b0 = bundle.getInt("android:theme", 0);
            this.f1318c0 = bundle.getBoolean("android:cancelable", true);
            this.f1319d0 = bundle.getBoolean("android:showsDialog", this.f1319d0);
            this.f1320e0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public final void v() {
        this.f1347D = true;
        Dialog dialog = this.f1323h0;
        if (dialog != null) {
            this.f1324i0 = true;
            dialog.setOnDismissListener(null);
            this.f1323h0.dismiss();
            if (!this.f1325j0) {
                onDismiss(this.f1323h0);
            }
            this.f1323h0 = null;
            this.f1327l0 = false;
        }
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public final void w() {
        this.f1347D = true;
        if (!this.f1326k0 && !this.f1325j0) {
            this.f1325j0 = true;
        }
        C0213n c0213n = this.f1322g0;
        androidx.lifecycle.A a2 = this.f1358P;
        a2.getClass();
        androidx.lifecycle.A.a("removeObserver");
        androidx.lifecycle.z zVar = (androidx.lifecycle.z) a2.f1731b.b(c0213n);
        if (zVar == null) {
            return;
        }
        zVar.c();
        zVar.b(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0046 A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:12:0x001a, B:14:0x0026, B:24:0x003e, B:26:0x0046, B:29:0x0050, B:20:0x0030, B:22:0x0036, B:23:0x003b, B:30:0x0068), top: B:49:0x001a }] */
    @Override // Y.AbstractComponentCallbacksC0222x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.LayoutInflater x(android.os.Bundle r8) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.DialogInterfaceOnCancelListenerC0215p.x(android.os.Bundle):android.view.LayoutInflater");
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public void z(Bundle bundle) {
        Dialog dialog = this.f1323h0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.f1317a0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.b0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z2 = this.f1318c0;
        if (!z2) {
            bundle.putBoolean("android:cancelable", z2);
        }
        boolean z3 = this.f1319d0;
        if (!z3) {
            bundle.putBoolean("android:showsDialog", z3);
        }
        int i3 = this.f1320e0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }
}
