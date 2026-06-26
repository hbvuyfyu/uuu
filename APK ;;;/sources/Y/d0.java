package Y;

import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import r.AbstractC0485e;

/* JADX INFO: loaded from: classes2.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractComponentCallbacksC0222x f1285c;
    public final ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f1286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1288g;
    public final Y h;

    public d0(int i, int i2, Y y2, H.d dVar) {
        D.f.f("finalState", i);
        D.f.f("lifecycleImpact", i2);
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = y2.f1234c;
        q1.d.d(abstractComponentCallbacksC0222x, "fragmentStateManager.fragment");
        D.f.f("finalState", i);
        D.f.f("lifecycleImpact", i2);
        q1.d.e(abstractComponentCallbacksC0222x, "fragment");
        this.f1283a = i;
        this.f1284b = i2;
        this.f1285c = abstractComponentCallbacksC0222x;
        this.d = new ArrayList();
        this.f1286e = new LinkedHashSet();
        dVar.a(new Q.b(this));
        this.h = y2;
    }

    public final void a() {
        if (this.f1287f) {
            return;
        }
        this.f1287f = true;
        if (this.f1286e.isEmpty()) {
            b();
            return;
        }
        LinkedHashSet linkedHashSet = this.f1286e;
        q1.d.e(linkedHashSet, "<this>");
        for (H.d dVar : new LinkedHashSet(linkedHashSet)) {
            synchronized (dVar) {
                try {
                    if (!dVar.f366a) {
                        dVar.f366a = true;
                        dVar.f368c = true;
                        H.c cVar = dVar.f367b;
                        if (cVar != null) {
                            try {
                                cVar.a();
                            } catch (Throwable th) {
                                synchronized (dVar) {
                                    dVar.f368c = false;
                                    dVar.notifyAll();
                                    throw th;
                                }
                            }
                        }
                        synchronized (dVar) {
                            dVar.f368c = false;
                            dVar.notifyAll();
                        }
                    }
                } finally {
                }
            }
        }
    }

    public final void b() {
        if (!this.f1288g) {
            if (S.H(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f1288g = true;
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.h.k();
    }

    public final void c(int i, int i2) {
        D.f.f("finalState", i);
        D.f.f("lifecycleImpact", i2);
        int iA = AbstractC0485e.a(i2);
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1285c;
        if (iA == 0) {
            if (this.f1283a != 1) {
                if (S.H(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + abstractComponentCallbacksC0222x + " mFinalState = " + D.f.i(this.f1283a) + " -> " + D.f.i(i) + '.');
                }
                this.f1283a = i;
                return;
            }
            return;
        }
        if (iA == 1) {
            if (this.f1283a == 1) {
                if (S.H(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + abstractComponentCallbacksC0222x + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + D.f.h(this.f1284b) + " to ADDING.");
                }
                this.f1283a = 2;
                this.f1284b = 2;
                return;
            }
            return;
        }
        if (iA != 2) {
            return;
        }
        if (S.H(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + abstractComponentCallbacksC0222x + " mFinalState = " + D.f.i(this.f1283a) + " -> REMOVED. mLifecycleImpact  = " + D.f.h(this.f1284b) + " to REMOVING.");
        }
        this.f1283a = 1;
        this.f1284b = 3;
    }

    public final void d() {
        int i = this.f1284b;
        Y y2 = this.h;
        if (i != 2) {
            if (i == 3) {
                AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = y2.f1234c;
                q1.d.d(abstractComponentCallbacksC0222x, "fragmentStateManager.fragment");
                View viewI = abstractComponentCallbacksC0222x.I();
                if (S.H(2)) {
                    Log.v("FragmentManager", "Clearing focus " + viewI.findFocus() + " on view " + viewI + " for Fragment " + abstractComponentCallbacksC0222x);
                }
                viewI.clearFocus();
                return;
            }
            return;
        }
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x2 = y2.f1234c;
        q1.d.d(abstractComponentCallbacksC0222x2, "fragmentStateManager.fragment");
        View viewFindFocus = abstractComponentCallbacksC0222x2.f1349F.findFocus();
        if (viewFindFocus != null) {
            abstractComponentCallbacksC0222x2.f().f1342k = viewFindFocus;
            if (S.H(2)) {
                Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + abstractComponentCallbacksC0222x2);
            }
        }
        View viewI2 = this.f1285c.I();
        if (viewI2.getParent() == null) {
            y2.b();
            viewI2.setAlpha(0.0f);
        }
        if (viewI2.getAlpha() == 0.0f && viewI2.getVisibility() == 0) {
            viewI2.setVisibility(4);
        }
        C0219u c0219u = abstractComponentCallbacksC0222x2.f1351I;
        viewI2.setAlpha(c0219u == null ? 1.0f : c0219u.f1341j);
    }

    public final String toString() {
        StringBuilder sbE = D.f.e("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
        sbE.append(D.f.i(this.f1283a));
        sbE.append(" lifecycleImpact = ");
        sbE.append(D.f.h(this.f1284b));
        sbE.append(" fragment = ");
        sbE.append(this.f1285c);
        sbE.append('}');
        return sbE.toString();
    }
}
