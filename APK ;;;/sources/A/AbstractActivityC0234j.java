package a;

import L.C0182l;
import L.InterfaceC0181k;
import Y.A;
import Y.C0223y;
import Y.J;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.support.v4.app.NotificationCompat;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.C0264v;
import androidx.lifecycle.EnumC0258o;
import androidx.lifecycle.F;
import androidx.lifecycle.H;
import androidx.lifecycle.InterfaceC0253j;
import androidx.lifecycle.InterfaceC0262t;
import androidx.lifecycle.L;
import androidx.lifecycle.S;
import androidx.lifecycle.V;
import androidx.lifecycle.W;
import b.C0266a;
import b.InterfaceC0267b;
import com.camera.com.R;
import g.AbstractActivityC0312i;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import l.AbstractC0437z;
import o0.C0470a;
import o0.InterfaceC0473d;
import p0.C0475a;

/* JADX INFO: renamed from: a.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractActivityC0234j extends Activity implements W, InterfaceC0253j, InterfaceC0473d, InterfaceC0262t, InterfaceC0181k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0264v f1449a = new C0264v(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0266a f1450b = new C0266a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0182l f1451c;
    public final C0264v d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C.j f1452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public V f1453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public v f1454g;
    public final ExecutorC0233i h;
    public final C0236l i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0229e f1455j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CopyOnWriteArrayList f1456k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CopyOnWriteArrayList f1457l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArrayList f1458m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final CopyOnWriteArrayList f1459n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final CopyOnWriteArrayList f1460o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1461p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1462q;

    public AbstractActivityC0234j() {
        AbstractActivityC0312i abstractActivityC0312i = (AbstractActivityC0312i) this;
        this.f1451c = new C0182l(new F0.b(9, abstractActivityC0312i));
        C0264v c0264v = new C0264v(this);
        this.d = c0264v;
        C0475a c0475a = new C0475a(this, new C0228d(4, this));
        C.j jVar = new C.j(c0475a, 15);
        this.f1452e = jVar;
        this.f1454g = null;
        ExecutorC0233i executorC0233i = new ExecutorC0233i(abstractActivityC0312i);
        this.h = executorC0233i;
        this.i = new C0236l(executorC0233i, new C0228d(0, abstractActivityC0312i));
        new AtomicInteger();
        this.f1455j = new C0229e(abstractActivityC0312i);
        this.f1456k = new CopyOnWriteArrayList();
        this.f1457l = new CopyOnWriteArrayList();
        this.f1458m = new CopyOnWriteArrayList();
        this.f1459n = new CopyOnWriteArrayList();
        this.f1460o = new CopyOnWriteArrayList();
        this.f1461p = false;
        this.f1462q = false;
        c0264v.a(new C0230f(abstractActivityC0312i, 0));
        c0264v.a(new C0230f(abstractActivityC0312i, 1));
        c0264v.a(new C0230f(abstractActivityC0312i, 2));
        c0475a.a();
        L.d(this);
        ((C.j) jVar.f242c).I("android:support:activity-result", new C0223y(abstractActivityC0312i, 1));
        g(new A(abstractActivityC0312i, 1));
    }

    @Override // androidx.lifecycle.InterfaceC0253j
    public final c0.e a() {
        c0.e eVar = new c0.e(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = eVar.f1931a;
        if (application != null) {
            linkedHashMap.put(S.f1762f, getApplication());
        }
        linkedHashMap.put(L.f1747a, this);
        linkedHashMap.put(L.f1748b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(L.f1749c, getIntent().getExtras());
        }
        return eVar;
    }

    @Override // o0.InterfaceC0473d
    public final C.j b() {
        return (C.j) this.f1452e.f242c;
    }

    @Override // androidx.lifecycle.W
    public final V c() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.f1453f == null) {
            C0232h c0232h = (C0232h) getLastNonConfigurationInstance();
            if (c0232h != null) {
                this.f1453f = c0232h.f1445a;
            }
            if (this.f1453f == null) {
                this.f1453f = new V();
            }
        }
        return this.f1453f;
    }

    @Override // androidx.lifecycle.InterfaceC0262t
    public final C0264v d() {
        return this.d;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        q1.d.e(keyEvent, NotificationCompat.CATEGORY_EVENT);
        q1.d.d(getWindow().getDecorView(), "window.decorView");
        WeakHashMap weakHashMap = L.S.f493a;
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        q1.d.e(keyEvent, NotificationCompat.CATEGORY_EVENT);
        q1.d.d(getWindow().getDecorView(), "window.decorView");
        WeakHashMap weakHashMap = L.S.f493a;
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    public final void f(K.a aVar) {
        this.f1456k.add(aVar);
    }

    public final void g(InterfaceC0267b interfaceC0267b) {
        C0266a c0266a = this.f1450b;
        c0266a.getClass();
        if (c0266a.f1914b != null) {
            interfaceC0267b.a();
        }
        c0266a.f1913a.add(interfaceC0267b);
    }

    public final v h() {
        if (this.f1454g == null) {
            this.f1454g = new v(new D0.i(8, this));
            this.d.a(new C0470a(2, this));
        }
        return this.f1454g;
    }

    public final void i() {
        View decorView = getWindow().getDecorView();
        q1.d.e(decorView, "<this>");
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        q1.d.e(decorView2, "<this>");
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        q1.d.e(decorView3, "<this>");
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        q1.d.e(decorView4, "<this>");
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        q1.d.e(decorView5, "<this>");
        decorView5.setTag(R.id.report_drawn, this);
    }

    public final void j(Bundle bundle) {
        super.onCreate(bundle);
        int i = H.f1742a;
        F.b(this);
    }

    public final void k(Bundle bundle) {
        q1.d.e(bundle, "outState");
        this.f1449a.g(EnumC0258o.f1782c);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.f1455j.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        h().a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.f1456k.iterator();
        while (it.hasNext()) {
            ((K.a) it.next()).a(configuration);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f1452e.F(bundle);
        C0266a c0266a = this.f1450b;
        c0266a.getClass();
        c0266a.f1914b = this;
        Iterator it = c0266a.f1913a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0267b) it.next()).a();
        }
        j(bundle);
        int i = H.f1742a;
        F.b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.f1451c.f544c).iterator();
        while (it.hasNext()) {
            ((J) it.next()).f1160a.j();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.f1451c.f544c).iterator();
            while (it.hasNext()) {
                if (((J) it.next()).f1160a.o()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z2) {
        if (this.f1461p) {
            return;
        }
        Iterator it = this.f1459n.iterator();
        while (it.hasNext()) {
            ((K.a) it.next()).a(new A.f(z2));
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.f1458m.iterator();
        while (it.hasNext()) {
            ((K.a) it.next()).a(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.f1451c.f544c).iterator();
        while (it.hasNext()) {
            ((J) it.next()).f1160a.p();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z2) {
        if (this.f1462q) {
            return;
        }
        Iterator it = this.f1460o.iterator();
        while (it.hasNext()) {
            ((K.a) it.next()).a(new A.p(z2));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.f1451c.f544c).iterator();
        while (it.hasNext()) {
            ((J) it.next()).f1160a.s();
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (this.f1455j.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C0232h c0232h;
        V v2 = this.f1453f;
        if (v2 == null && (c0232h = (C0232h) getLastNonConfigurationInstance()) != null) {
            v2 = c0232h.f1445a;
        }
        if (v2 == null) {
            return null;
        }
        C0232h c0232h2 = new C0232h();
        c0232h2.f1445a = v2;
        return c0232h2;
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        C0264v c0264v = this.d;
        if (c0264v != null) {
            c0264v.g(EnumC0258o.f1782c);
        }
        k(bundle);
        this.f1452e.G(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.f1457l.iterator();
        while (it.hasNext()) {
            ((K.a) it.next()).a(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (AbstractC0437z.n()) {
                Trace.beginSection("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            C0236l c0236l = this.i;
            synchronized (c0236l.f1466a) {
                try {
                    c0236l.f1467b = true;
                    Iterator it = c0236l.f1468c.iterator();
                    while (it.hasNext()) {
                        ((p1.a) it.next()).a();
                    }
                    c0236l.f1468c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        i();
        View decorView = getWindow().getDecorView();
        ExecutorC0233i executorC0233i = this.h;
        if (!executorC0233i.f1448c) {
            executorC0233i.f1448c = true;
            decorView.getViewTreeObserver().addOnDrawListener(executorC0233i);
        }
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z2, Configuration configuration) {
        this.f1461p = true;
        try {
            super.onMultiWindowModeChanged(z2, configuration);
            this.f1461p = false;
            for (K.a aVar : this.f1459n) {
                q1.d.e(configuration, "newConfig");
                aVar.a(new A.f(z2));
            }
        } catch (Throwable th) {
            this.f1461p = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z2, Configuration configuration) {
        this.f1462q = true;
        try {
            super.onPictureInPictureModeChanged(z2, configuration);
            this.f1462q = false;
            for (K.a aVar : this.f1460o) {
                q1.d.e(configuration, "newConfig");
                aVar.a(new A.p(z2));
            }
        } catch (Throwable th) {
            this.f1462q = false;
            throw th;
        }
    }
}
