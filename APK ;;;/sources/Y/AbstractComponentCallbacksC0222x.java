package Y;

import a.C0228d;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.C0264v;
import androidx.lifecycle.EnumC0258o;
import androidx.lifecycle.InterfaceC0253j;
import androidx.lifecycle.InterfaceC0262t;
import c.InterfaceC0269b;
import com.camera.com.R;
import com.xiaomi.vlive.ui.controller.ControllerFragment;
import g.AbstractActivityC0312i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import o0.InterfaceC0473d;
import p0.C0475a;

/* JADX INFO: renamed from: Y.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractComponentCallbacksC0222x implements ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC0262t, androidx.lifecycle.W, InterfaceC0253j, InterfaceC0473d {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final Object f1343V = new Object();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f1344A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f1345B;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f1347D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public ViewGroup f1348E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public View f1349F;
    public boolean G;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public C0219u f1351I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f1352J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f1353K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f1354L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public EnumC0258o f1355M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public C0264v f1356N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public a0 f1357O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final androidx.lifecycle.A f1358P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public androidx.lifecycle.O f1359Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public C.j f1360R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final AtomicInteger f1361S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final ArrayList f1362T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final r f1363U;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f1365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SparseArray f1366c;
    public Bundle d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bundle f1368f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AbstractComponentCallbacksC0222x f1369g;
    public int i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1371k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1372l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1373m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1374n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1375o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1376p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1377q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1378r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public S f1379s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public B f1380t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public AbstractComponentCallbacksC0222x f1382v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1383w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1384x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f1385y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1386z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1364a = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1367e = UUID.randomUUID().toString();
    public String h = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Boolean f1370j = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public S f1381u = new S();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final boolean f1346C = true;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f1350H = true;

    public AbstractComponentCallbacksC0222x() {
        new D0.i(5, this);
        this.f1355M = EnumC0258o.f1783e;
        this.f1358P = new androidx.lifecycle.A();
        this.f1361S = new AtomicInteger();
        this.f1362T = new ArrayList();
        this.f1363U = new r(this);
        m();
    }

    public void A() {
        this.f1347D = true;
    }

    public void B() {
        this.f1347D = true;
    }

    public void C(View view) {
    }

    public void D(Bundle bundle) {
        this.f1347D = true;
    }

    public void E(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f1381u.O();
        this.f1377q = true;
        this.f1357O = new a0(this, c(), new F0.b(7, this));
        View viewU = u(layoutInflater, viewGroup);
        this.f1349F = viewU;
        if (viewU == null) {
            if (this.f1357O.d != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.f1357O = null;
            return;
        }
        this.f1357O.f();
        if (S.H(3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.f1349F + " for Fragment " + this);
        }
        View view = this.f1349F;
        a0 a0Var = this.f1357O;
        q1.d.e(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, a0Var);
        View view2 = this.f1349F;
        a0 a0Var2 = this.f1357O;
        q1.d.e(view2, "<this>");
        view2.setTag(R.id.view_tree_view_model_store_owner, a0Var2);
        View view3 = this.f1349F;
        a0 a0Var3 = this.f1357O;
        q1.d.e(view3, "<this>");
        view3.setTag(R.id.view_tree_saved_state_registry_owner, a0Var3);
        this.f1358P.e(this.f1357O);
    }

    public final C0216q F(U.t tVar, InterfaceC0269b interfaceC0269b) {
        ControllerFragment controllerFragment = (ControllerFragment) this;
        A0.c cVar = new A0.c(15, controllerFragment);
        if (this.f1364a > 1) {
            throw new IllegalStateException("Fragment " + this + " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate()).");
        }
        AtomicReference atomicReference = new AtomicReference();
        C0218t c0218t = new C0218t(controllerFragment, cVar, atomicReference, tVar, interfaceC0269b);
        if (this.f1364a >= 0) {
            c0218t.a();
        } else {
            this.f1362T.add(c0218t);
        }
        return new C0216q(atomicReference);
    }

    public final AbstractActivityC0312i G() {
        B b2 = this.f1380t;
        AbstractActivityC0312i abstractActivityC0312i = b2 == null ? null : b2.f1140e;
        if (abstractActivityC0312i != null) {
            return abstractActivityC0312i;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    public final Context H() {
        Context contextH = h();
        if (contextH != null) {
            return contextH;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    public final View I() {
        View view = this.f1349F;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    public final void J(int i, int i2, int i3, int i4) {
        if (this.f1351I == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        f().f1336b = i;
        f().f1337c = i2;
        f().d = i3;
        f().f1338e = i4;
    }

    public final void K(Bundle bundle) {
        S s2 = this.f1379s;
        if (s2 != null) {
            if (s2 == null ? false : s2.M()) {
                throw new IllegalStateException("Fragment already added and state has been saved");
            }
        }
        this.f1368f = bundle;
    }

    @Override // androidx.lifecycle.InterfaceC0253j
    public final c0.e a() {
        Application application;
        Context applicationContext = H().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && S.H(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + H().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        c0.e eVar = new c0.e(0);
        LinkedHashMap linkedHashMap = eVar.f1931a;
        if (application != null) {
            linkedHashMap.put(androidx.lifecycle.S.f1762f, application);
        }
        linkedHashMap.put(androidx.lifecycle.L.f1747a, this);
        linkedHashMap.put(androidx.lifecycle.L.f1748b, this);
        Bundle bundle = this.f1368f;
        if (bundle != null) {
            linkedHashMap.put(androidx.lifecycle.L.f1749c, bundle);
        }
        return eVar;
    }

    @Override // o0.InterfaceC0473d
    public final C.j b() {
        return (C.j) this.f1360R.f242c;
    }

    @Override // androidx.lifecycle.W
    public final androidx.lifecycle.V c() {
        if (this.f1379s == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (j() == 1) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap map = this.f1379s.f1184M.d;
        androidx.lifecycle.V v2 = (androidx.lifecycle.V) map.get(this.f1367e);
        if (v2 != null) {
            return v2;
        }
        androidx.lifecycle.V v3 = new androidx.lifecycle.V();
        map.put(this.f1367e, v3);
        return v3;
    }

    @Override // androidx.lifecycle.InterfaceC0262t
    public final C0264v d() {
        return this.f1356N;
    }

    public U.t e() {
        return new C0217s(this);
    }

    public final C0219u f() {
        if (this.f1351I == null) {
            C0219u c0219u = new C0219u();
            Object obj = f1343V;
            c0219u.f1340g = obj;
            c0219u.h = obj;
            c0219u.i = obj;
            c0219u.f1341j = 1.0f;
            c0219u.f1342k = null;
            this.f1351I = c0219u;
        }
        return this.f1351I;
    }

    public final S g() {
        if (this.f1380t != null) {
            return this.f1381u;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    public final Context h() {
        B b2 = this.f1380t;
        if (b2 == null) {
            return null;
        }
        return b2.f1141f;
    }

    public final androidx.lifecycle.T i() {
        Application application;
        if (this.f1379s == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.f1359Q == null) {
            Context applicationContext = H().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && S.H(3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + H().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.f1359Q = new androidx.lifecycle.O(application, this, this.f1368f);
        }
        return this.f1359Q;
    }

    public final int j() {
        EnumC0258o enumC0258o = this.f1355M;
        return (enumC0258o == EnumC0258o.f1781b || this.f1382v == null) ? enumC0258o.ordinal() : Math.min(enumC0258o.ordinal(), this.f1382v.j());
    }

    public final S k() {
        S s2 = this.f1379s;
        if (s2 != null) {
            return s2;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public final a0 l() {
        a0 a0Var = this.f1357O;
        if (a0Var != null) {
            return a0Var;
        }
        throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner for " + this + " when getView() is null i.e., before onCreateView() or after onDestroyView()");
    }

    public final void m() {
        this.f1356N = new C0264v(this);
        this.f1360R = new C.j(new C0475a(this, new C0228d(4, this)), 15);
        this.f1359Q = null;
        ArrayList arrayList = this.f1362T;
        r rVar = this.f1363U;
        if (arrayList.contains(rVar)) {
            return;
        }
        if (this.f1364a >= 0) {
            rVar.a();
        } else {
            arrayList.add(rVar);
        }
    }

    public final void n() {
        m();
        this.f1354L = this.f1367e;
        this.f1367e = UUID.randomUUID().toString();
        this.f1371k = false;
        this.f1372l = false;
        this.f1374n = false;
        this.f1375o = false;
        this.f1376p = false;
        this.f1378r = 0;
        this.f1379s = null;
        this.f1381u = new S();
        this.f1380t = null;
        this.f1383w = 0;
        this.f1384x = 0;
        this.f1385y = null;
        this.f1386z = false;
        this.f1344A = false;
    }

    public final boolean o() {
        if (this.f1386z) {
            return true;
        }
        S s2 = this.f1379s;
        if (s2 != null) {
            AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1382v;
            s2.getClass();
            if (abstractComponentCallbacksC0222x == null ? false : abstractComponentCallbacksC0222x.o()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.f1347D = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        G().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f1347D = true;
    }

    public final boolean p() {
        return this.f1378r > 0;
    }

    public void q() {
        this.f1347D = true;
    }

    public final void r(int i, int i2, Intent intent) {
        if (S.H(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void s(AbstractActivityC0312i abstractActivityC0312i) {
        this.f1347D = true;
        B b2 = this.f1380t;
        if ((b2 == null ? null : b2.f1140e) != null) {
            this.f1347D = true;
        }
    }

    public void t(Bundle bundle) {
        Bundle bundle2;
        this.f1347D = true;
        Bundle bundle3 = this.f1365b;
        if (bundle3 != null && (bundle2 = bundle3.getBundle("childFragmentManager")) != null) {
            this.f1381u.U(bundle2);
            S s2 = this.f1381u;
            s2.f1178F = false;
            s2.G = false;
            s2.f1184M.f1220g = false;
            s2.t(1);
        }
        S s3 = this.f1381u;
        if (s3.f1202t >= 1) {
            return;
        }
        s3.f1178F = false;
        s3.G = false;
        s3.f1184M.f1220g = false;
        s3.t(1);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.f1367e);
        if (this.f1383w != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f1383w));
        }
        if (this.f1385y != null) {
            sb.append(" tag=");
            sb.append(this.f1385y);
        }
        sb.append(")");
        return sb.toString();
    }

    public View u(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return null;
    }

    public void v() {
        this.f1347D = true;
    }

    public void w() {
        this.f1347D = true;
    }

    public LayoutInflater x(Bundle bundle) {
        B b2 = this.f1380t;
        if (b2 == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        AbstractActivityC0312i abstractActivityC0312i = b2.i;
        LayoutInflater layoutInflaterCloneInContext = abstractActivityC0312i.getLayoutInflater().cloneInContext(abstractActivityC0312i);
        layoutInflaterCloneInContext.setFactory2(this.f1381u.f1190f);
        return layoutInflaterCloneInContext;
    }

    public void y(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.f1347D = true;
        B b2 = this.f1380t;
        if ((b2 == null ? null : b2.f1140e) != null) {
            this.f1347D = true;
        }
    }

    public void z(Bundle bundle) {
    }
}
