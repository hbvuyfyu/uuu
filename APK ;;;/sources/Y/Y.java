package Y;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.os.EnvironmentCompat;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import androidx.lifecycle.C0264v;
import androidx.lifecycle.EnumC0257n;
import androidx.lifecycle.EnumC0258o;
import c0.C0276a;
import com.camera.com.R;
import e0.C0282a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import o0.C0470a;
import r.AbstractC0485e;

/* JADX INFO: loaded from: classes2.dex */
public final class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C.j f1232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U.v f1233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractComponentCallbacksC0222x f1234c;
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1235e = -1;

    public Y(C.j jVar, U.v vVar, AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        this.f1232a = jVar;
        this.f1233b = vVar;
        this.f1234c = abstractComponentCallbacksC0222x;
    }

    public final void a() {
        boolean zH = S.H(3);
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1234c;
        if (zH) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + abstractComponentCallbacksC0222x);
        }
        Bundle bundle = abstractComponentCallbacksC0222x.f1365b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        abstractComponentCallbacksC0222x.f1381u.O();
        abstractComponentCallbacksC0222x.f1364a = 3;
        abstractComponentCallbacksC0222x.f1347D = false;
        abstractComponentCallbacksC0222x.q();
        if (!abstractComponentCallbacksC0222x.f1347D) {
            throw new f0("Fragment " + abstractComponentCallbacksC0222x + " did not call through to super.onActivityCreated()");
        }
        if (S.H(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + abstractComponentCallbacksC0222x);
        }
        if (abstractComponentCallbacksC0222x.f1349F != null) {
            Bundle bundle2 = abstractComponentCallbacksC0222x.f1365b;
            Bundle bundle3 = bundle2 != null ? bundle2.getBundle("savedInstanceState") : null;
            SparseArray<Parcelable> sparseArray = abstractComponentCallbacksC0222x.f1366c;
            if (sparseArray != null) {
                abstractComponentCallbacksC0222x.f1349F.restoreHierarchyState(sparseArray);
                abstractComponentCallbacksC0222x.f1366c = null;
            }
            abstractComponentCallbacksC0222x.f1347D = false;
            abstractComponentCallbacksC0222x.D(bundle3);
            if (!abstractComponentCallbacksC0222x.f1347D) {
                throw new f0("Fragment " + abstractComponentCallbacksC0222x + " did not call through to super.onViewStateRestored()");
            }
            if (abstractComponentCallbacksC0222x.f1349F != null) {
                abstractComponentCallbacksC0222x.f1357O.e(EnumC0257n.ON_CREATE);
            }
        }
        abstractComponentCallbacksC0222x.f1365b = null;
        S s2 = abstractComponentCallbacksC0222x.f1381u;
        s2.f1178F = false;
        s2.G = false;
        s2.f1184M.f1220g = false;
        s2.t(4);
        this.f1232a.c(false);
    }

    public final void b() {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x;
        View view;
        View view2;
        int iIndexOfChild = -1;
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x2 = this.f1234c;
        View view3 = abstractComponentCallbacksC0222x2.f1348E;
        while (true) {
            abstractComponentCallbacksC0222x = null;
            if (view3 == null) {
                break;
            }
            Object tag = view3.getTag(R.id.fragment_container_view_tag);
            AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x3 = tag instanceof AbstractComponentCallbacksC0222x ? (AbstractComponentCallbacksC0222x) tag : null;
            if (abstractComponentCallbacksC0222x3 != null) {
                abstractComponentCallbacksC0222x = abstractComponentCallbacksC0222x3;
                break;
            } else {
                Object parent = view3.getParent();
                view3 = parent instanceof View ? (View) parent : null;
            }
        }
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x4 = abstractComponentCallbacksC0222x2.f1382v;
        if (abstractComponentCallbacksC0222x != null && !abstractComponentCallbacksC0222x.equals(abstractComponentCallbacksC0222x4)) {
            int i = abstractComponentCallbacksC0222x2.f1384x;
            Z.c cVar = Z.d.f1399a;
            Z.d.b(new Z.a(abstractComponentCallbacksC0222x2, "Attempting to nest fragment " + abstractComponentCallbacksC0222x2 + " within the view of parent fragment " + abstractComponentCallbacksC0222x + " via container with ID " + i + " without using parent's childFragmentManager"));
            Z.d.a(abstractComponentCallbacksC0222x2).getClass();
        }
        U.v vVar = this.f1233b;
        vVar.getClass();
        ViewGroup viewGroup = abstractComponentCallbacksC0222x2.f1348E;
        if (viewGroup != null) {
            ArrayList arrayList = (ArrayList) vVar.f972a;
            int iIndexOf = arrayList.indexOf(abstractComponentCallbacksC0222x2);
            int i2 = iIndexOf - 1;
            while (true) {
                if (i2 < 0) {
                    while (true) {
                        iIndexOf++;
                        if (iIndexOf >= arrayList.size()) {
                            break;
                        }
                        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x5 = (AbstractComponentCallbacksC0222x) arrayList.get(iIndexOf);
                        if (abstractComponentCallbacksC0222x5.f1348E == viewGroup && (view = abstractComponentCallbacksC0222x5.f1349F) != null) {
                            iIndexOfChild = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x6 = (AbstractComponentCallbacksC0222x) arrayList.get(i2);
                    if (abstractComponentCallbacksC0222x6.f1348E == viewGroup && (view2 = abstractComponentCallbacksC0222x6.f1349F) != null) {
                        iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i2--;
                }
            }
        }
        abstractComponentCallbacksC0222x2.f1348E.addView(abstractComponentCallbacksC0222x2.f1349F, iIndexOfChild);
    }

    public final void c() {
        boolean zH = S.H(3);
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1234c;
        if (zH) {
            Log.d("FragmentManager", "moveto ATTACHED: " + abstractComponentCallbacksC0222x);
        }
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x2 = abstractComponentCallbacksC0222x.f1369g;
        Y y2 = null;
        U.v vVar = this.f1233b;
        if (abstractComponentCallbacksC0222x2 != null) {
            Y y3 = (Y) ((HashMap) vVar.f973b).get(abstractComponentCallbacksC0222x2.f1367e);
            if (y3 == null) {
                throw new IllegalStateException("Fragment " + abstractComponentCallbacksC0222x + " declared target fragment " + abstractComponentCallbacksC0222x.f1369g + " that does not belong to this FragmentManager!");
            }
            abstractComponentCallbacksC0222x.h = abstractComponentCallbacksC0222x.f1369g.f1367e;
            abstractComponentCallbacksC0222x.f1369g = null;
            y2 = y3;
        } else {
            String str = abstractComponentCallbacksC0222x.h;
            if (str != null && (y2 = (Y) ((HashMap) vVar.f973b).get(str)) == null) {
                throw new IllegalStateException("Fragment " + abstractComponentCallbacksC0222x + " declared target fragment " + abstractComponentCallbacksC0222x.h + " that does not belong to this FragmentManager!");
            }
        }
        if (y2 != null) {
            y2.k();
        }
        S s2 = abstractComponentCallbacksC0222x.f1379s;
        abstractComponentCallbacksC0222x.f1380t = s2.f1203u;
        abstractComponentCallbacksC0222x.f1382v = s2.f1205w;
        C.j jVar = this.f1232a;
        jVar.j(false);
        ArrayList arrayList = abstractComponentCallbacksC0222x.f1362T;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC0221w) it.next()).a();
        }
        arrayList.clear();
        abstractComponentCallbacksC0222x.f1381u.b(abstractComponentCallbacksC0222x.f1380t, abstractComponentCallbacksC0222x.e(), abstractComponentCallbacksC0222x);
        abstractComponentCallbacksC0222x.f1364a = 0;
        abstractComponentCallbacksC0222x.f1347D = false;
        abstractComponentCallbacksC0222x.s(abstractComponentCallbacksC0222x.f1380t.f1141f);
        if (!abstractComponentCallbacksC0222x.f1347D) {
            throw new f0("Fragment " + abstractComponentCallbacksC0222x + " did not call through to super.onAttach()");
        }
        S s3 = abstractComponentCallbacksC0222x.f1379s;
        Iterator it2 = s3.f1196n.iterator();
        while (it2.hasNext()) {
            ((W) it2.next()).a(s3, abstractComponentCallbacksC0222x);
        }
        S s4 = abstractComponentCallbacksC0222x.f1381u;
        s4.f1178F = false;
        s4.G = false;
        s4.f1184M.f1220g = false;
        s4.t(0);
        jVar.d(false);
    }

    public final int d() {
        Object next;
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1234c;
        if (abstractComponentCallbacksC0222x.f1379s == null) {
            return abstractComponentCallbacksC0222x.f1364a;
        }
        int iMin = this.f1235e;
        int iOrdinal = abstractComponentCallbacksC0222x.f1355M.ordinal();
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (abstractComponentCallbacksC0222x.f1374n) {
            if (abstractComponentCallbacksC0222x.f1375o) {
                iMin = Math.max(this.f1235e, 2);
                View view = abstractComponentCallbacksC0222x.f1349F;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f1235e < 4 ? Math.min(iMin, abstractComponentCallbacksC0222x.f1364a) : Math.min(iMin, 1);
            }
        }
        if (!abstractComponentCallbacksC0222x.f1371k) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = abstractComponentCallbacksC0222x.f1348E;
        if (viewGroup != null) {
            C0210k c0210kF = C0210k.f(viewGroup, abstractComponentCallbacksC0222x.k());
            c0210kF.getClass();
            d0 d0VarD = c0210kF.d(abstractComponentCallbacksC0222x);
            int i = d0VarD != null ? d0VarD.f1284b : 0;
            Iterator it = c0210kF.f1306c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                d0 d0Var = (d0) next;
                if (q1.d.a(d0Var.f1285c, abstractComponentCallbacksC0222x) && !d0Var.f1287f) {
                    break;
                }
            }
            d0 d0Var2 = (d0) next;
            i = d0Var2 != null ? d0Var2.f1284b : 0;
            int i2 = i == 0 ? -1 : e0.f1292a[AbstractC0485e.a(i)];
            if (i2 != -1 && i2 != 1) {
                i = i;
            }
        }
        if (i == 2) {
            iMin = Math.min(iMin, 6);
        } else if (i == 3) {
            iMin = Math.max(iMin, 3);
        } else if (abstractComponentCallbacksC0222x.f1372l) {
            iMin = abstractComponentCallbacksC0222x.p() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (abstractComponentCallbacksC0222x.G && abstractComponentCallbacksC0222x.f1364a < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (S.H(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + abstractComponentCallbacksC0222x);
        }
        return iMin;
    }

    public final void e() {
        Bundle bundle;
        boolean zH = S.H(3);
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1234c;
        if (zH) {
            Log.d("FragmentManager", "moveto CREATED: " + abstractComponentCallbacksC0222x);
        }
        Bundle bundle2 = abstractComponentCallbacksC0222x.f1365b;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle("savedInstanceState") : null;
        if (abstractComponentCallbacksC0222x.f1353K) {
            abstractComponentCallbacksC0222x.f1364a = 1;
            Bundle bundle4 = abstractComponentCallbacksC0222x.f1365b;
            if (bundle4 == null || (bundle = bundle4.getBundle("childFragmentManager")) == null) {
                return;
            }
            abstractComponentCallbacksC0222x.f1381u.U(bundle);
            S s2 = abstractComponentCallbacksC0222x.f1381u;
            s2.f1178F = false;
            s2.G = false;
            s2.f1184M.f1220g = false;
            s2.t(1);
            return;
        }
        C.j jVar = this.f1232a;
        jVar.k(false);
        abstractComponentCallbacksC0222x.f1381u.O();
        abstractComponentCallbacksC0222x.f1364a = 1;
        abstractComponentCallbacksC0222x.f1347D = false;
        abstractComponentCallbacksC0222x.f1356N.a(new C0470a(1, abstractComponentCallbacksC0222x));
        abstractComponentCallbacksC0222x.t(bundle3);
        abstractComponentCallbacksC0222x.f1353K = true;
        if (abstractComponentCallbacksC0222x.f1347D) {
            abstractComponentCallbacksC0222x.f1356N.d(EnumC0257n.ON_CREATE);
            jVar.e(false);
        } else {
            throw new f0("Fragment " + abstractComponentCallbacksC0222x + " did not call through to super.onCreate()");
        }
    }

    public final void f() {
        String resourceName;
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1234c;
        if (abstractComponentCallbacksC0222x.f1374n) {
            return;
        }
        if (S.H(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + abstractComponentCallbacksC0222x);
        }
        Bundle bundle = abstractComponentCallbacksC0222x.f1365b;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterX = abstractComponentCallbacksC0222x.x(bundle2);
        ViewGroup viewGroup2 = abstractComponentCallbacksC0222x.f1348E;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = abstractComponentCallbacksC0222x.f1384x;
            if (i != 0) {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + abstractComponentCallbacksC0222x + " for a container view with no id");
                }
                viewGroup = (ViewGroup) abstractComponentCallbacksC0222x.f1379s.f1204v.P(i);
                if (viewGroup == null) {
                    if (!abstractComponentCallbacksC0222x.f1376p) {
                        try {
                            resourceName = abstractComponentCallbacksC0222x.H().getResources().getResourceName(abstractComponentCallbacksC0222x.f1384x);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = EnvironmentCompat.MEDIA_UNKNOWN;
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(abstractComponentCallbacksC0222x.f1384x) + " (" + resourceName + ") for fragment " + abstractComponentCallbacksC0222x);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    Z.c cVar = Z.d.f1399a;
                    Z.d.b(new Z.a(abstractComponentCallbacksC0222x, "Attempting to add fragment " + abstractComponentCallbacksC0222x + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    Z.d.a(abstractComponentCallbacksC0222x).getClass();
                }
            }
        }
        abstractComponentCallbacksC0222x.f1348E = viewGroup;
        abstractComponentCallbacksC0222x.E(layoutInflaterX, viewGroup, bundle2);
        if (abstractComponentCallbacksC0222x.f1349F != null) {
            if (S.H(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + abstractComponentCallbacksC0222x);
            }
            abstractComponentCallbacksC0222x.f1349F.setSaveFromParentEnabled(false);
            abstractComponentCallbacksC0222x.f1349F.setTag(R.id.fragment_container_view_tag, abstractComponentCallbacksC0222x);
            if (viewGroup != null) {
                b();
            }
            if (abstractComponentCallbacksC0222x.f1386z) {
                abstractComponentCallbacksC0222x.f1349F.setVisibility(8);
            }
            View view = abstractComponentCallbacksC0222x.f1349F;
            WeakHashMap weakHashMap = L.S.f493a;
            if (view.isAttachedToWindow()) {
                L.E.c(abstractComponentCallbacksC0222x.f1349F);
            } else {
                View view2 = abstractComponentCallbacksC0222x.f1349F;
                view2.addOnAttachStateChangeListener(new W0.n(1, view2));
            }
            Bundle bundle3 = abstractComponentCallbacksC0222x.f1365b;
            if (bundle3 != null) {
                bundle3.getBundle("savedInstanceState");
            }
            abstractComponentCallbacksC0222x.C(abstractComponentCallbacksC0222x.f1349F);
            abstractComponentCallbacksC0222x.f1381u.t(2);
            this.f1232a.p(false);
            int visibility = abstractComponentCallbacksC0222x.f1349F.getVisibility();
            abstractComponentCallbacksC0222x.f().f1341j = abstractComponentCallbacksC0222x.f1349F.getAlpha();
            if (abstractComponentCallbacksC0222x.f1348E != null && visibility == 0) {
                View viewFindFocus = abstractComponentCallbacksC0222x.f1349F.findFocus();
                if (viewFindFocus != null) {
                    abstractComponentCallbacksC0222x.f().f1342k = viewFindFocus;
                    if (S.H(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + abstractComponentCallbacksC0222x);
                    }
                }
                abstractComponentCallbacksC0222x.f1349F.setAlpha(0.0f);
            }
        }
        abstractComponentCallbacksC0222x.f1364a = 2;
    }

    public final void g() {
        boolean z2;
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222xC;
        boolean zH = S.H(3);
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1234c;
        if (zH) {
            Log.d("FragmentManager", "movefrom CREATED: " + abstractComponentCallbacksC0222x);
        }
        boolean z3 = abstractComponentCallbacksC0222x.f1372l && !abstractComponentCallbacksC0222x.p();
        U.v vVar = this.f1233b;
        if (z3 && !abstractComponentCallbacksC0222x.f1373m) {
            vVar.n(null, abstractComponentCallbacksC0222x.f1367e);
        }
        if (!z3) {
            V v2 = (V) vVar.d;
            if (!((v2.f1216b.containsKey(abstractComponentCallbacksC0222x.f1367e) && v2.f1218e) ? v2.f1219f : true)) {
                String str = abstractComponentCallbacksC0222x.h;
                if (str != null && (abstractComponentCallbacksC0222xC = vVar.c(str)) != null && abstractComponentCallbacksC0222xC.f1345B) {
                    abstractComponentCallbacksC0222x.f1369g = abstractComponentCallbacksC0222xC;
                }
                abstractComponentCallbacksC0222x.f1364a = 0;
                return;
            }
        }
        B b2 = abstractComponentCallbacksC0222x.f1380t;
        if (b2 != null) {
            z2 = ((V) vVar.d).f1219f;
        } else {
            z2 = b2.f1141f != null ? !r6.isChangingConfigurations() : true;
        }
        if ((z3 && !abstractComponentCallbacksC0222x.f1373m) || z2) {
            ((V) vVar.d).c(abstractComponentCallbacksC0222x, false);
        }
        abstractComponentCallbacksC0222x.f1381u.k();
        abstractComponentCallbacksC0222x.f1356N.d(EnumC0257n.ON_DESTROY);
        abstractComponentCallbacksC0222x.f1364a = 0;
        abstractComponentCallbacksC0222x.f1353K = false;
        abstractComponentCallbacksC0222x.f1347D = true;
        this.f1232a.f(false);
        for (Y y2 : vVar.f()) {
            if (y2 != null) {
                String str2 = abstractComponentCallbacksC0222x.f1367e;
                AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x2 = y2.f1234c;
                if (str2.equals(abstractComponentCallbacksC0222x2.h)) {
                    abstractComponentCallbacksC0222x2.f1369g = abstractComponentCallbacksC0222x;
                    abstractComponentCallbacksC0222x2.h = null;
                }
            }
        }
        String str3 = abstractComponentCallbacksC0222x.h;
        if (str3 != null) {
            abstractComponentCallbacksC0222x.f1369g = vVar.c(str3);
        }
        vVar.k(this);
    }

    public final void h() {
        View view;
        boolean zH = S.H(3);
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1234c;
        if (zH) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + abstractComponentCallbacksC0222x);
        }
        ViewGroup viewGroup = abstractComponentCallbacksC0222x.f1348E;
        if (viewGroup != null && (view = abstractComponentCallbacksC0222x.f1349F) != null) {
            viewGroup.removeView(view);
        }
        abstractComponentCallbacksC0222x.f1381u.t(1);
        if (abstractComponentCallbacksC0222x.f1349F != null) {
            a0 a0Var = abstractComponentCallbacksC0222x.f1357O;
            a0Var.f();
            if (a0Var.d.f1790c.compareTo(EnumC0258o.f1782c) >= 0) {
                abstractComponentCallbacksC0222x.f1357O.e(EnumC0257n.ON_DESTROY);
            }
        }
        abstractComponentCallbacksC0222x.f1364a = 1;
        abstractComponentCallbacksC0222x.f1347D = false;
        abstractComponentCallbacksC0222x.v();
        if (!abstractComponentCallbacksC0222x.f1347D) {
            throw new f0("Fragment " + abstractComponentCallbacksC0222x + " did not call through to super.onDestroyView()");
        }
        androidx.lifecycle.V vC = abstractComponentCallbacksC0222x.c();
        U u2 = C0282a.f2379c;
        q1.d.e(vC, "store");
        C0276a c0276a = C0276a.f1930b;
        q1.d.e(c0276a, "defaultCreationExtras");
        U.v vVar = new U.v(vC, u2, c0276a);
        q1.b bVarA = q1.i.a(C0282a.class);
        String strS = U.t.s(bVarA);
        if (strS == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        o.k kVar = ((C0282a) vVar.i(bVarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strS))).f2380b;
        if (kVar.e() > 0) {
            kVar.f(0).getClass();
            throw new ClassCastException();
        }
        abstractComponentCallbacksC0222x.f1377q = false;
        this.f1232a.q(false);
        abstractComponentCallbacksC0222x.f1348E = null;
        abstractComponentCallbacksC0222x.f1349F = null;
        abstractComponentCallbacksC0222x.f1357O = null;
        abstractComponentCallbacksC0222x.f1358P.e(null);
        abstractComponentCallbacksC0222x.f1375o = false;
    }

    public final void i() {
        boolean zH = S.H(3);
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1234c;
        if (zH) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + abstractComponentCallbacksC0222x);
        }
        abstractComponentCallbacksC0222x.f1364a = -1;
        abstractComponentCallbacksC0222x.f1347D = false;
        abstractComponentCallbacksC0222x.w();
        if (!abstractComponentCallbacksC0222x.f1347D) {
            throw new f0("Fragment " + abstractComponentCallbacksC0222x + " did not call through to super.onDetach()");
        }
        S s2 = abstractComponentCallbacksC0222x.f1381u;
        if (!s2.f1179H) {
            s2.k();
            abstractComponentCallbacksC0222x.f1381u = new S();
        }
        this.f1232a.g(false);
        abstractComponentCallbacksC0222x.f1364a = -1;
        abstractComponentCallbacksC0222x.f1380t = null;
        abstractComponentCallbacksC0222x.f1382v = null;
        abstractComponentCallbacksC0222x.f1379s = null;
        if (!abstractComponentCallbacksC0222x.f1372l || abstractComponentCallbacksC0222x.p()) {
            V v2 = (V) this.f1233b.d;
            if (!((v2.f1216b.containsKey(abstractComponentCallbacksC0222x.f1367e) && v2.f1218e) ? v2.f1219f : true)) {
                return;
            }
        }
        if (S.H(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + abstractComponentCallbacksC0222x);
        }
        abstractComponentCallbacksC0222x.n();
    }

    public final void j() {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1234c;
        if (abstractComponentCallbacksC0222x.f1374n && abstractComponentCallbacksC0222x.f1375o && !abstractComponentCallbacksC0222x.f1377q) {
            if (S.H(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + abstractComponentCallbacksC0222x);
            }
            Bundle bundle = abstractComponentCallbacksC0222x.f1365b;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            abstractComponentCallbacksC0222x.E(abstractComponentCallbacksC0222x.x(bundle2), null, bundle2);
            View view = abstractComponentCallbacksC0222x.f1349F;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                abstractComponentCallbacksC0222x.f1349F.setTag(R.id.fragment_container_view_tag, abstractComponentCallbacksC0222x);
                if (abstractComponentCallbacksC0222x.f1386z) {
                    abstractComponentCallbacksC0222x.f1349F.setVisibility(8);
                }
                Bundle bundle3 = abstractComponentCallbacksC0222x.f1365b;
                if (bundle3 != null) {
                    bundle3.getBundle("savedInstanceState");
                }
                abstractComponentCallbacksC0222x.C(abstractComponentCallbacksC0222x.f1349F);
                abstractComponentCallbacksC0222x.f1381u.t(2);
                this.f1232a.p(false);
                abstractComponentCallbacksC0222x.f1364a = 2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x0166, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k() {
        /*
            Method dump skipped, instruction units count: 598
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.Y.k():void");
    }

    public final void l() {
        boolean zH = S.H(3);
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1234c;
        if (zH) {
            Log.d("FragmentManager", "movefrom RESUMED: " + abstractComponentCallbacksC0222x);
        }
        abstractComponentCallbacksC0222x.f1381u.t(5);
        if (abstractComponentCallbacksC0222x.f1349F != null) {
            abstractComponentCallbacksC0222x.f1357O.e(EnumC0257n.ON_PAUSE);
        }
        abstractComponentCallbacksC0222x.f1356N.d(EnumC0257n.ON_PAUSE);
        abstractComponentCallbacksC0222x.f1364a = 6;
        abstractComponentCallbacksC0222x.f1347D = true;
        this.f1232a.i(false);
    }

    public final void m(ClassLoader classLoader) {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1234c;
        Bundle bundle = abstractComponentCallbacksC0222x.f1365b;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (abstractComponentCallbacksC0222x.f1365b.getBundle("savedInstanceState") == null) {
            abstractComponentCallbacksC0222x.f1365b.putBundle("savedInstanceState", new Bundle());
        }
        abstractComponentCallbacksC0222x.f1366c = abstractComponentCallbacksC0222x.f1365b.getSparseParcelableArray("viewState");
        abstractComponentCallbacksC0222x.d = abstractComponentCallbacksC0222x.f1365b.getBundle("viewRegistryState");
        X x2 = (X) abstractComponentCallbacksC0222x.f1365b.getParcelable("state");
        if (x2 != null) {
            abstractComponentCallbacksC0222x.h = x2.f1229l;
            abstractComponentCallbacksC0222x.i = x2.f1230m;
            abstractComponentCallbacksC0222x.f1350H = x2.f1231n;
        }
        if (abstractComponentCallbacksC0222x.f1350H) {
            return;
        }
        abstractComponentCallbacksC0222x.G = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n() {
        /*
            r7 = this;
            r0 = 3
            boolean r0 = Y.S.H(r0)
            java.lang.String r1 = "FragmentManager"
            Y.x r2 = r7.f1234c
            if (r0 == 0) goto L1c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "moveto RESUMED: "
            r0.<init>(r3)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r1, r0)
        L1c:
            Y.u r0 = r2.f1351I
            r3 = 0
            if (r0 != 0) goto L23
            r0 = r3
            goto L25
        L23:
            android.view.View r0 = r0.f1342k
        L25:
            if (r0 == 0) goto L7d
            android.view.View r4 = r2.f1349F
            if (r0 != r4) goto L2c
            goto L36
        L2c:
            android.view.ViewParent r4 = r0.getParent()
        L30:
            if (r4 == 0) goto L7d
            android.view.View r5 = r2.f1349F
            if (r4 != r5) goto L78
        L36:
            boolean r4 = r0.requestFocus()
            r5 = 2
            boolean r5 = Y.S.H(r5)
            if (r5 == 0) goto L7d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "requestFocus: Restoring focused view "
            r5.<init>(r6)
            r5.append(r0)
            java.lang.String r0 = " "
            r5.append(r0)
            if (r4 == 0) goto L55
            java.lang.String r0 = "succeeded"
            goto L57
        L55:
            java.lang.String r0 = "failed"
        L57:
            r5.append(r0)
            java.lang.String r0 = " on Fragment "
            r5.append(r0)
            r5.append(r2)
            java.lang.String r0 = " resulting in focused view "
            r5.append(r0)
            android.view.View r0 = r2.f1349F
            android.view.View r0 = r0.findFocus()
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            android.util.Log.v(r1, r0)
            goto L7d
        L78:
            android.view.ViewParent r4 = r4.getParent()
            goto L30
        L7d:
            Y.u r0 = r2.f()
            r0.f1342k = r3
            Y.S r0 = r2.f1381u
            r0.O()
            Y.S r0 = r2.f1381u
            r1 = 1
            r0.y(r1)
            r0 = 7
            r2.f1364a = r0
            r2.f1347D = r1
            androidx.lifecycle.v r1 = r2.f1356N
            androidx.lifecycle.n r4 = androidx.lifecycle.EnumC0257n.ON_RESUME
            r1.d(r4)
            android.view.View r1 = r2.f1349F
            if (r1 == 0) goto La5
            Y.a0 r1 = r2.f1357O
            androidx.lifecycle.v r1 = r1.d
            r1.d(r4)
        La5:
            Y.S r1 = r2.f1381u
            r4 = 0
            r1.f1178F = r4
            r1.G = r4
            Y.V r5 = r1.f1184M
            r5.f1220g = r4
            r1.t(r0)
            C.j r0 = r7.f1232a
            r0.l(r4)
            U.v r7 = r7.f1233b
            java.lang.String r0 = r2.f1367e
            r7.n(r3, r0)
            r2.f1365b = r3
            r2.f1366c = r3
            r2.d = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.Y.n():void");
    }

    public final Bundle o() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1234c;
        if (abstractComponentCallbacksC0222x.f1364a == -1 && (bundle = abstractComponentCallbacksC0222x.f1365b) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new X(abstractComponentCallbacksC0222x));
        if (abstractComponentCallbacksC0222x.f1364a > -1) {
            Bundle bundle3 = new Bundle();
            abstractComponentCallbacksC0222x.z(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f1232a.m(false);
            Bundle bundle4 = new Bundle();
            abstractComponentCallbacksC0222x.f1360R.G(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleV = abstractComponentCallbacksC0222x.f1381u.V();
            if (!bundleV.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleV);
            }
            if (abstractComponentCallbacksC0222x.f1349F != null) {
                p();
            }
            SparseArray<? extends Parcelable> sparseArray = abstractComponentCallbacksC0222x.f1366c;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = abstractComponentCallbacksC0222x.d;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = abstractComponentCallbacksC0222x.f1368f;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    public final void p() {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1234c;
        if (abstractComponentCallbacksC0222x.f1349F == null) {
            return;
        }
        if (S.H(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + abstractComponentCallbacksC0222x + " with view " + abstractComponentCallbacksC0222x.f1349F);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        abstractComponentCallbacksC0222x.f1349F.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            abstractComponentCallbacksC0222x.f1366c = sparseArray;
        }
        Bundle bundle = new Bundle();
        abstractComponentCallbacksC0222x.f1357O.f1262e.G(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        abstractComponentCallbacksC0222x.d = bundle;
    }

    public final void q() {
        boolean zH = S.H(3);
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1234c;
        if (zH) {
            Log.d("FragmentManager", "moveto STARTED: " + abstractComponentCallbacksC0222x);
        }
        abstractComponentCallbacksC0222x.f1381u.O();
        abstractComponentCallbacksC0222x.f1381u.y(true);
        abstractComponentCallbacksC0222x.f1364a = 5;
        abstractComponentCallbacksC0222x.f1347D = false;
        abstractComponentCallbacksC0222x.A();
        if (!abstractComponentCallbacksC0222x.f1347D) {
            throw new f0("Fragment " + abstractComponentCallbacksC0222x + " did not call through to super.onStart()");
        }
        C0264v c0264v = abstractComponentCallbacksC0222x.f1356N;
        EnumC0257n enumC0257n = EnumC0257n.ON_START;
        c0264v.d(enumC0257n);
        if (abstractComponentCallbacksC0222x.f1349F != null) {
            abstractComponentCallbacksC0222x.f1357O.d.d(enumC0257n);
        }
        S s2 = abstractComponentCallbacksC0222x.f1381u;
        s2.f1178F = false;
        s2.G = false;
        s2.f1184M.f1220g = false;
        s2.t(5);
        this.f1232a.n(false);
    }

    public final void r() {
        boolean zH = S.H(3);
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1234c;
        if (zH) {
            Log.d("FragmentManager", "movefrom STARTED: " + abstractComponentCallbacksC0222x);
        }
        S s2 = abstractComponentCallbacksC0222x.f1381u;
        s2.G = true;
        s2.f1184M.f1220g = true;
        s2.t(4);
        if (abstractComponentCallbacksC0222x.f1349F != null) {
            abstractComponentCallbacksC0222x.f1357O.e(EnumC0257n.ON_STOP);
        }
        abstractComponentCallbacksC0222x.f1356N.d(EnumC0257n.ON_STOP);
        abstractComponentCallbacksC0222x.f1364a = 4;
        abstractComponentCallbacksC0222x.f1347D = false;
        abstractComponentCallbacksC0222x.B();
        if (abstractComponentCallbacksC0222x.f1347D) {
            this.f1232a.o(false);
            return;
        }
        throw new f0("Fragment " + abstractComponentCallbacksC0222x + " did not call through to super.onStop()");
    }

    public Y(C.j jVar, U.v vVar, ClassLoader classLoader, K k2, Bundle bundle) {
        this.f1232a = jVar;
        this.f1233b = vVar;
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222xA = ((X) bundle.getParcelable("state")).a(k2);
        this.f1234c = abstractComponentCallbacksC0222xA;
        abstractComponentCallbacksC0222xA.f1365b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        abstractComponentCallbacksC0222xA.K(bundle2);
        if (S.H(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + abstractComponentCallbacksC0222xA);
        }
    }

    public Y(C.j jVar, U.v vVar, AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x, Bundle bundle) {
        this.f1232a = jVar;
        this.f1233b = vVar;
        this.f1234c = abstractComponentCallbacksC0222x;
        abstractComponentCallbacksC0222x.f1366c = null;
        abstractComponentCallbacksC0222x.d = null;
        abstractComponentCallbacksC0222x.f1378r = 0;
        abstractComponentCallbacksC0222x.f1375o = false;
        abstractComponentCallbacksC0222x.f1371k = false;
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x2 = abstractComponentCallbacksC0222x.f1369g;
        abstractComponentCallbacksC0222x.h = abstractComponentCallbacksC0222x2 != null ? abstractComponentCallbacksC0222x2.f1367e : null;
        abstractComponentCallbacksC0222x.f1369g = null;
        abstractComponentCallbacksC0222x.f1365b = bundle;
        abstractComponentCallbacksC0222x.f1368f = bundle.getBundle("arguments");
    }
}
