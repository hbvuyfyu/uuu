package Y;

import android.content.Context;
import android.content.IntentFilter;
import android.view.MenuItem;
import android.view.View;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: Y.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0206g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f1295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1296b;

    public AbstractC0206g(Context context) {
        this.f1295a = context;
    }

    public void c() {
        g.y yVar = (g.y) this.f1295a;
        if (yVar != null) {
            try {
                ((g.B) this.f1296b).f2630k.unregisterReceiver(yVar);
            } catch (IllegalArgumentException unused) {
            }
            this.f1295a = null;
        }
    }

    public void d() {
        d0 d0Var = (d0) this.f1295a;
        H.d dVar = (H.d) this.f1296b;
        LinkedHashSet linkedHashSet = d0Var.f1286e;
        if (linkedHashSet.remove(dVar) && linkedHashSet.isEmpty()) {
            d0Var.b();
        }
    }

    public abstract IntentFilter e();

    public abstract int f();

    public MenuItem g(MenuItem menuItem) {
        if (!(menuItem instanceof F.a)) {
            return menuItem;
        }
        F.a aVar = (F.a) menuItem;
        if (((o.j) this.f1296b) == null) {
            this.f1296b = new o.j(0);
        }
        MenuItem menuItem2 = (MenuItem) ((o.j) this.f1296b).get(aVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        k.t tVar = new k.t((Context) this.f1295a, aVar);
        ((o.j) this.f1296b).put(aVar, tVar);
        return tVar;
    }

    public boolean h() {
        d0 d0Var = (d0) this.f1295a;
        View view = d0Var.f1285c.f1349F;
        q1.d.d(view, "operation.fragment.mView");
        int i = 4;
        if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
            int visibility = view.getVisibility();
            if (visibility == 0) {
                i = 2;
            } else if (visibility != 4) {
                if (visibility != 8) {
                    throw new IllegalArgumentException(D.f.b("Unknown visibility ", visibility));
                }
                i = 3;
            }
        }
        int i2 = d0Var.f1283a;
        if (i != i2) {
            return (i == 2 || i2 == 2) ? false : true;
        }
        return true;
    }

    public abstract void i();

    public void j() {
        c();
        IntentFilter intentFilterE = e();
        if (intentFilterE.countActions() == 0) {
            return;
        }
        if (((g.y) this.f1295a) == null) {
            this.f1295a = new g.y(this);
        }
        ((g.B) this.f1296b).f2630k.registerReceiver((g.y) this.f1295a, intentFilterE);
    }

    public AbstractC0206g(d0 d0Var, H.d dVar) {
        this.f1295a = d0Var;
        this.f1296b = dVar;
    }

    public AbstractC0206g(g.B b2) {
        this.f1296b = b2;
    }
}
