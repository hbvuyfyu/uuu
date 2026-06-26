package Y;

import L.C0182l;
import a.C0229e;
import a.InterfaceC0227c;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import androidx.lifecycle.C0264v;
import androidx.lifecycle.EnumC0258o;
import androidx.lifecycle.InterfaceC0262t;
import c.C0272e;
import c0.C0276a;
import com.camera.com.R;
import e0.C0282a;
import g.AbstractActivityC0312i;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class S {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public C0272e f1173A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public C0272e f1174B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public C0272e f1175C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public ArrayDeque f1176D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f1177E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f1178F;
    public boolean G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f1179H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f1180I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public ArrayList f1181J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public ArrayList f1182K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public ArrayList f1183L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public V f1184M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final D0.i f1185N;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1187b;
    public ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f1189e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a.v f1191g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f1194l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C.j f1195m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final CopyOnWriteArrayList f1196n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final F f1197o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final F f1198p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final F f1199q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final F f1200r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final J f1201s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1202t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public B f1203u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public U.t f1204v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public AbstractComponentCallbacksC0222x f1205w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public AbstractComponentCallbacksC0222x f1206x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final K f1207y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final T0.e f1208z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1186a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final U.v f1188c = new U.v(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final E f1190f = new E(this);
    public final I h = new I(0, this);
    public final AtomicInteger i = new AtomicInteger();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map f1192j = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map f1193k = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v12, types: [Y.F] */
    /* JADX WARN: Type inference failed for: r0v13, types: [Y.F] */
    /* JADX WARN: Type inference failed for: r0v14, types: [Y.F] */
    /* JADX WARN: Type inference failed for: r0v15, types: [Y.F] */
    public S() {
        final int i = 0;
        Collections.synchronizedMap(new HashMap());
        this.f1195m = new C.j(this);
        this.f1196n = new CopyOnWriteArrayList();
        this.f1197o = new K.a(this) { // from class: Y.F

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ S f1151b;

            {
                this.f1151b = this;
            }

            @Override // K.a
            public final void a(Object obj) {
                switch (i) {
                    case 0:
                        S s2 = this.f1151b;
                        if (s2.J()) {
                            s2.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        S s3 = this.f1151b;
                        if (s3.J() && num.intValue() == 80) {
                            s3.l(false);
                            break;
                        }
                        break;
                    case 2:
                        A.f fVar = (A.f) obj;
                        S s4 = this.f1151b;
                        if (s4.J()) {
                            boolean z2 = fVar.f193a;
                            s4.m(false);
                        }
                        break;
                    default:
                        A.p pVar = (A.p) obj;
                        S s5 = this.f1151b;
                        if (s5.J()) {
                            boolean z3 = pVar.f204a;
                            s5.r(false);
                        }
                        break;
                }
            }
        };
        final int i2 = 1;
        this.f1198p = new K.a(this) { // from class: Y.F

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ S f1151b;

            {
                this.f1151b = this;
            }

            @Override // K.a
            public final void a(Object obj) {
                switch (i2) {
                    case 0:
                        S s2 = this.f1151b;
                        if (s2.J()) {
                            s2.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        S s3 = this.f1151b;
                        if (s3.J() && num.intValue() == 80) {
                            s3.l(false);
                            break;
                        }
                        break;
                    case 2:
                        A.f fVar = (A.f) obj;
                        S s4 = this.f1151b;
                        if (s4.J()) {
                            boolean z2 = fVar.f193a;
                            s4.m(false);
                        }
                        break;
                    default:
                        A.p pVar = (A.p) obj;
                        S s5 = this.f1151b;
                        if (s5.J()) {
                            boolean z3 = pVar.f204a;
                            s5.r(false);
                        }
                        break;
                }
            }
        };
        final int i3 = 2;
        this.f1199q = new K.a(this) { // from class: Y.F

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ S f1151b;

            {
                this.f1151b = this;
            }

            @Override // K.a
            public final void a(Object obj) {
                switch (i3) {
                    case 0:
                        S s2 = this.f1151b;
                        if (s2.J()) {
                            s2.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        S s3 = this.f1151b;
                        if (s3.J() && num.intValue() == 80) {
                            s3.l(false);
                            break;
                        }
                        break;
                    case 2:
                        A.f fVar = (A.f) obj;
                        S s4 = this.f1151b;
                        if (s4.J()) {
                            boolean z2 = fVar.f193a;
                            s4.m(false);
                        }
                        break;
                    default:
                        A.p pVar = (A.p) obj;
                        S s5 = this.f1151b;
                        if (s5.J()) {
                            boolean z3 = pVar.f204a;
                            s5.r(false);
                        }
                        break;
                }
            }
        };
        final int i4 = 3;
        this.f1200r = new K.a(this) { // from class: Y.F

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ S f1151b;

            {
                this.f1151b = this;
            }

            @Override // K.a
            public final void a(Object obj) {
                switch (i4) {
                    case 0:
                        S s2 = this.f1151b;
                        if (s2.J()) {
                            s2.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        S s3 = this.f1151b;
                        if (s3.J() && num.intValue() == 80) {
                            s3.l(false);
                            break;
                        }
                        break;
                    case 2:
                        A.f fVar = (A.f) obj;
                        S s4 = this.f1151b;
                        if (s4.J()) {
                            boolean z2 = fVar.f193a;
                            s4.m(false);
                        }
                        break;
                    default:
                        A.p pVar = (A.p) obj;
                        S s5 = this.f1151b;
                        if (s5.J()) {
                            boolean z3 = pVar.f204a;
                            s5.r(false);
                        }
                        break;
                }
            }
        };
        this.f1201s = new J(this);
        this.f1202t = -1;
        this.f1207y = new K(this);
        this.f1208z = new T0.e(8);
        this.f1176D = new ArrayDeque();
        this.f1185N = new D0.i(6, this);
    }

    public static boolean H(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean I(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        abstractComponentCallbacksC0222x.getClass();
        boolean zI = false;
        for (AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x2 : abstractComponentCallbacksC0222x.f1381u.f1188c.g()) {
            if (abstractComponentCallbacksC0222x2 != null) {
                zI = I(abstractComponentCallbacksC0222x2);
            }
            if (zI) {
                return true;
            }
        }
        return false;
    }

    public static boolean K(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        if (abstractComponentCallbacksC0222x == null) {
            return true;
        }
        if (abstractComponentCallbacksC0222x.f1346C) {
            return abstractComponentCallbacksC0222x.f1379s == null || K(abstractComponentCallbacksC0222x.f1382v);
        }
        return false;
    }

    public static boolean L(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        if (abstractComponentCallbacksC0222x == null) {
            return true;
        }
        S s2 = abstractComponentCallbacksC0222x.f1379s;
        return abstractComponentCallbacksC0222x.equals(s2.f1206x) && L(s2.f1205w);
    }

    public static void b0(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        if (H(2)) {
            Log.v("FragmentManager", "show: " + abstractComponentCallbacksC0222x);
        }
        if (abstractComponentCallbacksC0222x.f1386z) {
            abstractComponentCallbacksC0222x.f1386z = false;
            abstractComponentCallbacksC0222x.f1352J = !abstractComponentCallbacksC0222x.f1352J;
        }
    }

    public final int A(String str, int i, boolean z2) {
        ArrayList arrayList = this.d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i < 0) {
            if (z2) {
                return 0;
            }
            return this.d.size() - 1;
        }
        int size = this.d.size() - 1;
        while (size >= 0) {
            C0200a c0200a = (C0200a) this.d.get(size);
            if ((str != null && str.equals(c0200a.i)) || (i >= 0 && i == c0200a.f1257s)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z2) {
            if (size == this.d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            C0200a c0200a2 = (C0200a) this.d.get(size - 1);
            if ((str == null || !str.equals(c0200a2.i)) && (i < 0 || i != c0200a2.f1257s)) {
                break;
            }
            size--;
        }
        return size;
    }

    public final AbstractComponentCallbacksC0222x B(int i) {
        U.v vVar = this.f1188c;
        ArrayList arrayList = (ArrayList) vVar.f972a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = (AbstractComponentCallbacksC0222x) arrayList.get(size);
            if (abstractComponentCallbacksC0222x != null && abstractComponentCallbacksC0222x.f1383w == i) {
                return abstractComponentCallbacksC0222x;
            }
        }
        for (Y y2 : ((HashMap) vVar.f973b).values()) {
            if (y2 != null) {
                AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x2 = y2.f1234c;
                if (abstractComponentCallbacksC0222x2.f1383w == i) {
                    return abstractComponentCallbacksC0222x2;
                }
            }
        }
        return null;
    }

    public final AbstractComponentCallbacksC0222x C(String str) {
        U.v vVar = this.f1188c;
        if (str != null) {
            ArrayList arrayList = (ArrayList) vVar.f972a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = (AbstractComponentCallbacksC0222x) arrayList.get(size);
                if (abstractComponentCallbacksC0222x != null && str.equals(abstractComponentCallbacksC0222x.f1385y)) {
                    return abstractComponentCallbacksC0222x;
                }
            }
        }
        if (str == null) {
            vVar.getClass();
            return null;
        }
        for (Y y2 : ((HashMap) vVar.f973b).values()) {
            if (y2 != null) {
                AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x2 = y2.f1234c;
                if (str.equals(abstractComponentCallbacksC0222x2.f1385y)) {
                    return abstractComponentCallbacksC0222x2;
                }
            }
        }
        return null;
    }

    public final ViewGroup D(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        ViewGroup viewGroup = abstractComponentCallbacksC0222x.f1348E;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (abstractComponentCallbacksC0222x.f1384x <= 0 || !this.f1204v.Q()) {
            return null;
        }
        View viewP = this.f1204v.P(abstractComponentCallbacksC0222x.f1384x);
        if (viewP instanceof ViewGroup) {
            return (ViewGroup) viewP;
        }
        return null;
    }

    public final K E() {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1205w;
        return abstractComponentCallbacksC0222x != null ? abstractComponentCallbacksC0222x.f1379s.E() : this.f1207y;
    }

    public final T0.e F() {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1205w;
        return abstractComponentCallbacksC0222x != null ? abstractComponentCallbacksC0222x.f1379s.F() : this.f1208z;
    }

    public final void G(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        if (H(2)) {
            Log.v("FragmentManager", "hide: " + abstractComponentCallbacksC0222x);
        }
        if (abstractComponentCallbacksC0222x.f1386z) {
            return;
        }
        abstractComponentCallbacksC0222x.f1386z = true;
        abstractComponentCallbacksC0222x.f1352J = true ^ abstractComponentCallbacksC0222x.f1352J;
        a0(abstractComponentCallbacksC0222x);
    }

    public final boolean J() {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1205w;
        if (abstractComponentCallbacksC0222x == null) {
            return true;
        }
        return abstractComponentCallbacksC0222x.f1380t != null && abstractComponentCallbacksC0222x.f1371k && abstractComponentCallbacksC0222x.k().J();
    }

    public final boolean M() {
        return this.f1178F || this.G;
    }

    public final void N(int i, boolean z2) {
        HashMap map;
        B b2;
        if (this.f1203u == null && i != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z2 || i != this.f1202t) {
            this.f1202t = i;
            U.v vVar = this.f1188c;
            Iterator it = ((ArrayList) vVar.f972a).iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                map = (HashMap) vVar.f973b;
                if (!zHasNext) {
                    break;
                }
                Y y2 = (Y) map.get(((AbstractComponentCallbacksC0222x) it.next()).f1367e);
                if (y2 != null) {
                    y2.k();
                }
            }
            for (Y y3 : map.values()) {
                if (y3 != null) {
                    y3.k();
                    AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = y3.f1234c;
                    if (abstractComponentCallbacksC0222x.f1372l && !abstractComponentCallbacksC0222x.p()) {
                        if (abstractComponentCallbacksC0222x.f1373m && !((HashMap) vVar.f974c).containsKey(abstractComponentCallbacksC0222x.f1367e)) {
                            vVar.n(y3.o(), abstractComponentCallbacksC0222x.f1367e);
                        }
                        vVar.k(y3);
                    }
                }
            }
            c0();
            if (this.f1177E && (b2 = this.f1203u) != null && this.f1202t == 7) {
                b2.i.invalidateOptionsMenu();
                this.f1177E = false;
            }
        }
    }

    public final void O() {
        if (this.f1203u == null) {
            return;
        }
        this.f1178F = false;
        this.G = false;
        this.f1184M.f1220g = false;
        for (AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x : this.f1188c.h()) {
            if (abstractComponentCallbacksC0222x != null) {
                abstractComponentCallbacksC0222x.f1381u.O();
            }
        }
    }

    public final boolean P() {
        return Q(-1, 0);
    }

    public final boolean Q(int i, int i2) {
        y(false);
        x(true);
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1206x;
        if (abstractComponentCallbacksC0222x != null && i < 0 && abstractComponentCallbacksC0222x.g().P()) {
            return true;
        }
        boolean zR = R(this.f1181J, this.f1182K, null, i, i2);
        if (zR) {
            this.f1187b = true;
            try {
                T(this.f1181J, this.f1182K);
            } finally {
                d();
            }
        }
        e0();
        if (this.f1180I) {
            this.f1180I = false;
            c0();
        }
        ((HashMap) this.f1188c.f973b).values().removeAll(Collections.singleton(null));
        return zR;
    }

    public final boolean R(ArrayList arrayList, ArrayList arrayList2, String str, int i, int i2) {
        int iA = A(str, i, (i2 & 1) != 0);
        if (iA < 0) {
            return false;
        }
        for (int size = this.d.size() - 1; size >= iA; size--) {
            arrayList.add((C0200a) this.d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void S(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        if (H(2)) {
            Log.v("FragmentManager", "remove: " + abstractComponentCallbacksC0222x + " nesting=" + abstractComponentCallbacksC0222x.f1378r);
        }
        boolean zP = abstractComponentCallbacksC0222x.p();
        if (abstractComponentCallbacksC0222x.f1344A && zP) {
            return;
        }
        U.v vVar = this.f1188c;
        synchronized (((ArrayList) vVar.f972a)) {
            ((ArrayList) vVar.f972a).remove(abstractComponentCallbacksC0222x);
        }
        abstractComponentCallbacksC0222x.f1371k = false;
        if (I(abstractComponentCallbacksC0222x)) {
            this.f1177E = true;
        }
        abstractComponentCallbacksC0222x.f1372l = true;
        a0(abstractComponentCallbacksC0222x);
    }

    public final void T(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((C0200a) arrayList.get(i)).f1254p) {
                if (i2 != i) {
                    z(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((C0200a) arrayList.get(i2)).f1254p) {
                        i2++;
                    }
                }
                z(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            z(arrayList, arrayList2, i2, size);
        }
    }

    public final void U(Bundle bundle) {
        C.j jVar;
        Y y2;
        Bundle bundle2;
        Bundle bundle3;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle3 = bundle.getBundle(str)) != null) {
                bundle3.setClassLoader(this.f1203u.f1141f.getClassLoader());
                this.f1193k.put(str.substring(7), bundle3);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle2 = bundle.getBundle(str2)) != null) {
                bundle2.setClassLoader(this.f1203u.f1141f.getClassLoader());
                map.put(str2.substring(9), bundle2);
            }
        }
        U.v vVar = this.f1188c;
        HashMap map2 = (HashMap) vVar.f974c;
        map2.clear();
        map2.putAll(map);
        T t2 = (T) bundle.getParcelable("state");
        if (t2 == null) {
            return;
        }
        HashMap map3 = (HashMap) vVar.f973b;
        map3.clear();
        Iterator it = t2.f1209a.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            jVar = this.f1195m;
            if (!zHasNext) {
                break;
            }
            Bundle bundleN = vVar.n(null, (String) it.next());
            if (bundleN != null) {
                AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = (AbstractComponentCallbacksC0222x) this.f1184M.f1216b.get(((X) bundleN.getParcelable("state")).f1222b);
                if (abstractComponentCallbacksC0222x != null) {
                    if (H(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + abstractComponentCallbacksC0222x);
                    }
                    y2 = new Y(jVar, vVar, abstractComponentCallbacksC0222x, bundleN);
                } else {
                    y2 = new Y(this.f1195m, this.f1188c, this.f1203u.f1141f.getClassLoader(), E(), bundleN);
                }
                AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x2 = y2.f1234c;
                abstractComponentCallbacksC0222x2.f1365b = bundleN;
                abstractComponentCallbacksC0222x2.f1379s = this;
                if (H(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + abstractComponentCallbacksC0222x2.f1367e + "): " + abstractComponentCallbacksC0222x2);
                }
                y2.m(this.f1203u.f1141f.getClassLoader());
                vVar.j(y2);
                y2.f1235e = this.f1202t;
            }
        }
        V v2 = this.f1184M;
        v2.getClass();
        for (AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x3 : new ArrayList(v2.f1216b.values())) {
            if (map3.get(abstractComponentCallbacksC0222x3.f1367e) == null) {
                if (H(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + abstractComponentCallbacksC0222x3 + " that was not found in the set of active Fragments " + t2.f1209a);
                }
                this.f1184M.f(abstractComponentCallbacksC0222x3);
                abstractComponentCallbacksC0222x3.f1379s = this;
                Y y3 = new Y(jVar, vVar, abstractComponentCallbacksC0222x3);
                y3.f1235e = 1;
                y3.k();
                abstractComponentCallbacksC0222x3.f1372l = true;
                y3.k();
            }
        }
        ArrayList<String> arrayList = t2.f1210b;
        ((ArrayList) vVar.f972a).clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222xC = vVar.c(str3);
                if (abstractComponentCallbacksC0222xC == null) {
                    throw new IllegalStateException(D.f.d("No instantiated fragment for (", str3, ")"));
                }
                if (H(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + abstractComponentCallbacksC0222xC);
                }
                vVar.a(abstractComponentCallbacksC0222xC);
            }
        }
        if (t2.f1211c != null) {
            this.d = new ArrayList(t2.f1211c.length);
            int i = 0;
            while (true) {
                C0201b[] c0201bArr = t2.f1211c;
                if (i >= c0201bArr.length) {
                    break;
                }
                C0201b c0201b = c0201bArr[i];
                c0201b.getClass();
                C0200a c0200a = new C0200a(this);
                c0201b.a(c0200a);
                c0200a.f1257s = c0201b.f1268g;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList2 = c0201b.f1264b;
                    if (i2 >= arrayList2.size()) {
                        break;
                    }
                    String str4 = (String) arrayList2.get(i2);
                    if (str4 != null) {
                        ((Z) c0200a.f1242a.get(i2)).f1237b = vVar.c(str4);
                    }
                    i2++;
                }
                c0200a.c(1);
                if (H(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i + " (index " + c0200a.f1257s + "): " + c0200a);
                    PrintWriter printWriter = new PrintWriter(new b0());
                    c0200a.f("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(c0200a);
                i++;
            }
        } else {
            this.d = null;
        }
        this.i.set(t2.d);
        String str5 = t2.f1212e;
        if (str5 != null) {
            AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222xC2 = vVar.c(str5);
            this.f1206x = abstractComponentCallbacksC0222xC2;
            q(abstractComponentCallbacksC0222xC2);
        }
        ArrayList arrayList3 = t2.f1213f;
        if (arrayList3 != null) {
            for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                this.f1192j.put((String) arrayList3.get(i3), (C0202c) t2.f1214g.get(i3));
            }
        }
        this.f1176D = new ArrayDeque(t2.h);
    }

    public final Bundle V() {
        int i;
        ArrayList arrayList;
        C0201b[] c0201bArr;
        int size;
        Bundle bundle = new Bundle();
        Iterator it = e().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C0210k c0210k = (C0210k) it.next();
            if (c0210k.f1307e) {
                if (H(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                c0210k.f1307e = false;
                c0210k.c();
            }
        }
        v();
        y(true);
        this.f1178F = true;
        this.f1184M.f1220g = true;
        U.v vVar = this.f1188c;
        vVar.getClass();
        HashMap map = (HashMap) vVar.f973b;
        ArrayList arrayList2 = new ArrayList(map.size());
        for (Y y2 : map.values()) {
            if (y2 != null) {
                AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = y2.f1234c;
                vVar.n(y2.o(), abstractComponentCallbacksC0222x.f1367e);
                arrayList2.add(abstractComponentCallbacksC0222x.f1367e);
                if (H(2)) {
                    Log.v("FragmentManager", "Saved state of " + abstractComponentCallbacksC0222x + ": " + abstractComponentCallbacksC0222x.f1365b);
                }
            }
        }
        HashMap map2 = (HashMap) this.f1188c.f974c;
        if (!map2.isEmpty()) {
            U.v vVar2 = this.f1188c;
            synchronized (((ArrayList) vVar2.f972a)) {
                try {
                    if (((ArrayList) vVar2.f972a).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) vVar2.f972a).size());
                        for (AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x2 : (ArrayList) vVar2.f972a) {
                            arrayList.add(abstractComponentCallbacksC0222x2.f1367e);
                            if (H(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + abstractComponentCallbacksC0222x2.f1367e + "): " + abstractComponentCallbacksC0222x2);
                            }
                        }
                    }
                } finally {
                }
            }
            ArrayList arrayList3 = this.d;
            if (arrayList3 == null || (size = arrayList3.size()) <= 0) {
                c0201bArr = null;
            } else {
                c0201bArr = new C0201b[size];
                for (i = 0; i < size; i++) {
                    c0201bArr[i] = new C0201b((C0200a) this.d.get(i));
                    if (H(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i + ": " + this.d.get(i));
                    }
                }
            }
            T t2 = new T();
            t2.f1212e = null;
            ArrayList arrayList4 = new ArrayList();
            t2.f1213f = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            t2.f1214g = arrayList5;
            t2.f1209a = arrayList2;
            t2.f1210b = arrayList;
            t2.f1211c = c0201bArr;
            t2.d = this.i.get();
            AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x3 = this.f1206x;
            if (abstractComponentCallbacksC0222x3 != null) {
                t2.f1212e = abstractComponentCallbacksC0222x3.f1367e;
            }
            arrayList4.addAll(this.f1192j.keySet());
            arrayList5.addAll(this.f1192j.values());
            t2.h = new ArrayList(this.f1176D);
            bundle.putParcelable("state", t2);
            for (String str : this.f1193k.keySet()) {
                bundle.putBundle("result_" + str, (Bundle) this.f1193k.get(str));
            }
            for (String str2 : map2.keySet()) {
                bundle.putBundle("fragment_" + str2, (Bundle) map2.get(str2));
            }
        } else if (H(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public final void W() {
        synchronized (this.f1186a) {
            try {
                if (this.f1186a.size() == 1) {
                    this.f1203u.f1142g.removeCallbacks(this.f1185N);
                    this.f1203u.f1142g.post(this.f1185N);
                    e0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void X(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x, boolean z2) {
        ViewGroup viewGroupD = D(abstractComponentCallbacksC0222x);
        if (viewGroupD == null || !(viewGroupD instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupD).setDrawDisappearingViewsLast(!z2);
    }

    public final void Y(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x, EnumC0258o enumC0258o) {
        if (abstractComponentCallbacksC0222x.equals(this.f1188c.c(abstractComponentCallbacksC0222x.f1367e)) && (abstractComponentCallbacksC0222x.f1380t == null || abstractComponentCallbacksC0222x.f1379s == this)) {
            abstractComponentCallbacksC0222x.f1355M = enumC0258o;
            return;
        }
        throw new IllegalArgumentException("Fragment " + abstractComponentCallbacksC0222x + " is not an active fragment of FragmentManager " + this);
    }

    public final void Z(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        if (abstractComponentCallbacksC0222x != null) {
            if (!abstractComponentCallbacksC0222x.equals(this.f1188c.c(abstractComponentCallbacksC0222x.f1367e)) || (abstractComponentCallbacksC0222x.f1380t != null && abstractComponentCallbacksC0222x.f1379s != this)) {
                throw new IllegalArgumentException("Fragment " + abstractComponentCallbacksC0222x + " is not an active fragment of FragmentManager " + this);
            }
        }
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x2 = this.f1206x;
        this.f1206x = abstractComponentCallbacksC0222x;
        q(abstractComponentCallbacksC0222x2);
        q(this.f1206x);
    }

    public final Y a(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        String str = abstractComponentCallbacksC0222x.f1354L;
        if (str != null) {
            Z.d.c(abstractComponentCallbacksC0222x, str);
        }
        if (H(2)) {
            Log.v("FragmentManager", "add: " + abstractComponentCallbacksC0222x);
        }
        Y yF = f(abstractComponentCallbacksC0222x);
        abstractComponentCallbacksC0222x.f1379s = this;
        U.v vVar = this.f1188c;
        vVar.j(yF);
        if (!abstractComponentCallbacksC0222x.f1344A) {
            vVar.a(abstractComponentCallbacksC0222x);
            abstractComponentCallbacksC0222x.f1372l = false;
            if (abstractComponentCallbacksC0222x.f1349F == null) {
                abstractComponentCallbacksC0222x.f1352J = false;
            }
            if (I(abstractComponentCallbacksC0222x)) {
                this.f1177E = true;
            }
        }
        return yF;
    }

    public final void a0(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        ViewGroup viewGroupD = D(abstractComponentCallbacksC0222x);
        if (viewGroupD != null) {
            C0219u c0219u = abstractComponentCallbacksC0222x.f1351I;
            if ((c0219u == null ? 0 : c0219u.f1338e) + (c0219u == null ? 0 : c0219u.d) + (c0219u == null ? 0 : c0219u.f1337c) + (c0219u == null ? 0 : c0219u.f1336b) > 0) {
                if (viewGroupD.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupD.setTag(R.id.visible_removing_fragment_view_tag, abstractComponentCallbacksC0222x);
                }
                AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x2 = (AbstractComponentCallbacksC0222x) viewGroupD.getTag(R.id.visible_removing_fragment_view_tag);
                C0219u c0219u2 = abstractComponentCallbacksC0222x.f1351I;
                boolean z2 = c0219u2 != null ? c0219u2.f1335a : false;
                if (abstractComponentCallbacksC0222x2.f1351I == null) {
                    return;
                }
                abstractComponentCallbacksC0222x2.f().f1335a = z2;
            }
        }
    }

    public final void b(B b2, U.t tVar, AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        String str;
        if (this.f1203u != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f1203u = b2;
        this.f1204v = tVar;
        this.f1205w = abstractComponentCallbacksC0222x;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f1196n;
        if (abstractComponentCallbacksC0222x != null) {
            copyOnWriteArrayList.add(new L(abstractComponentCallbacksC0222x));
        } else if (b2 != null) {
            copyOnWriteArrayList.add(b2);
        }
        if (this.f1205w != null) {
            e0();
        }
        if (b2 != null) {
            a.v vVarH = b2.i.h();
            this.f1191g = vVarH;
            InterfaceC0262t interfaceC0262t = abstractComponentCallbacksC0222x != null ? abstractComponentCallbacksC0222x : b2;
            vVarH.getClass();
            I i = this.h;
            q1.d.e(i, "onBackPressedCallback");
            C0264v c0264vD = interfaceC0262t.d();
            if (c0264vD.f1790c != EnumC0258o.f1780a) {
                i.f1157b.add(new a.s(vVarH, c0264vD, i));
                vVarH.c();
                i.f1158c = new a.u(0, vVarH);
            }
        }
        if (abstractComponentCallbacksC0222x != null) {
            V v2 = abstractComponentCallbacksC0222x.f1379s.f1184M;
            HashMap map = v2.f1217c;
            V v3 = (V) map.get(abstractComponentCallbacksC0222x.f1367e);
            if (v3 == null) {
                v3 = new V(v2.f1218e);
                map.put(abstractComponentCallbacksC0222x.f1367e, v3);
            }
            this.f1184M = v3;
        } else if (b2 != null) {
            androidx.lifecycle.V vC = b2.i.c();
            U u2 = V.h;
            q1.d.e(vC, "store");
            C0276a c0276a = C0276a.f1930b;
            q1.d.e(c0276a, "defaultCreationExtras");
            U.v vVar = new U.v(vC, u2, c0276a);
            q1.b bVarA = q1.i.a(V.class);
            String strS = U.t.s(bVarA);
            if (strS == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            this.f1184M = (V) vVar.i(bVarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strS));
        } else {
            this.f1184M = new V(false);
        }
        this.f1184M.f1220g = M();
        this.f1188c.d = this.f1184M;
        B b3 = this.f1203u;
        if (b3 != null && abstractComponentCallbacksC0222x == null) {
            C.j jVarB = b3.b();
            jVarB.I("android:support:fragments", new G(0, this));
            Bundle bundleB = jVarB.b("android:support:fragments");
            if (bundleB != null) {
                U(bundleB);
            }
        }
        B b4 = this.f1203u;
        if (b4 != null) {
            AbstractActivityC0312i abstractActivityC0312i = b4.i;
            if (abstractComponentCallbacksC0222x != null) {
                str = abstractComponentCallbacksC0222x.f1367e + ":";
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            String strC = D.f.c(str2, "StartActivityForResult");
            M m2 = new M(3);
            H h = new H(this, 1);
            C0229e c0229e = abstractActivityC0312i.f1455j;
            this.f1173A = c0229e.c(strC, m2, h);
            this.f1174B = c0229e.c(D.f.c(str2, "StartIntentSenderForResult"), new M(0), new H(this, 2));
            this.f1175C = c0229e.c(D.f.c(str2, "RequestPermissions"), new M(1), new H(this, 0));
        }
        B b5 = this.f1203u;
        if (b5 != null) {
            b5.i.f(this.f1197o);
        }
        B b6 = this.f1203u;
        if (b6 != null) {
            b6.i.f1457l.add(this.f1198p);
        }
        B b7 = this.f1203u;
        if (b7 != null) {
            b7.i.f1459n.add(this.f1199q);
        }
        B b8 = this.f1203u;
        if (b8 != null) {
            b8.i.f1460o.add(this.f1200r);
        }
        B b9 = this.f1203u;
        if (b9 == null || abstractComponentCallbacksC0222x != null) {
            return;
        }
        AbstractActivityC0312i abstractActivityC0312i2 = b9.i;
        J j2 = this.f1201s;
        C0182l c0182l = abstractActivityC0312i2.f1451c;
        ((CopyOnWriteArrayList) c0182l.f544c).add(j2);
        ((Runnable) c0182l.f543b).run();
    }

    public final void c(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        if (H(2)) {
            Log.v("FragmentManager", "attach: " + abstractComponentCallbacksC0222x);
        }
        if (abstractComponentCallbacksC0222x.f1344A) {
            abstractComponentCallbacksC0222x.f1344A = false;
            if (abstractComponentCallbacksC0222x.f1371k) {
                return;
            }
            this.f1188c.a(abstractComponentCallbacksC0222x);
            if (H(2)) {
                Log.v("FragmentManager", "add from attach: " + abstractComponentCallbacksC0222x);
            }
            if (I(abstractComponentCallbacksC0222x)) {
                this.f1177E = true;
            }
        }
    }

    public final void c0() {
        for (Y y2 : this.f1188c.f()) {
            AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = y2.f1234c;
            if (abstractComponentCallbacksC0222x.G) {
                if (this.f1187b) {
                    this.f1180I = true;
                } else {
                    abstractComponentCallbacksC0222x.G = false;
                    y2.k();
                }
            }
        }
    }

    public final void d() {
        this.f1187b = false;
        this.f1182K.clear();
        this.f1181J.clear();
    }

    public final void d0(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new b0());
        B b2 = this.f1203u;
        if (b2 == null) {
            try {
                u("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e2) {
                Log.e("FragmentManager", "Failed dumping state", e2);
                throw runtimeException;
            }
        }
        try {
            b2.i.dump("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e3) {
            Log.e("FragmentManager", "Failed dumping state", e3);
            throw runtimeException;
        }
    }

    public final HashSet e() {
        C0210k c0210k;
        HashSet hashSet = new HashSet();
        Iterator it = this.f1188c.f().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((Y) it.next()).f1234c.f1348E;
            if (viewGroup != null) {
                q1.d.e(F(), "factory");
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof C0210k) {
                    c0210k = (C0210k) tag;
                } else {
                    c0210k = new C0210k(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, c0210k);
                }
                hashSet.add(c0210k);
            }
        }
        return hashSet;
    }

    public final void e0() {
        synchronized (this.f1186a) {
            try {
                if (!this.f1186a.isEmpty()) {
                    this.h.a(true);
                    return;
                }
                I i = this.h;
                ArrayList arrayList = this.d;
                i.a((arrayList != null ? arrayList.size() : 0) > 0 && L(this.f1205w));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Y f(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        String str = abstractComponentCallbacksC0222x.f1367e;
        U.v vVar = this.f1188c;
        Y y2 = (Y) ((HashMap) vVar.f973b).get(str);
        if (y2 != null) {
            return y2;
        }
        Y y3 = new Y(this.f1195m, vVar, abstractComponentCallbacksC0222x);
        y3.m(this.f1203u.f1141f.getClassLoader());
        y3.f1235e = this.f1202t;
        return y3;
    }

    public final void g(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        if (H(2)) {
            Log.v("FragmentManager", "detach: " + abstractComponentCallbacksC0222x);
        }
        if (abstractComponentCallbacksC0222x.f1344A) {
            return;
        }
        abstractComponentCallbacksC0222x.f1344A = true;
        if (abstractComponentCallbacksC0222x.f1371k) {
            if (H(2)) {
                Log.v("FragmentManager", "remove from detach: " + abstractComponentCallbacksC0222x);
            }
            U.v vVar = this.f1188c;
            synchronized (((ArrayList) vVar.f972a)) {
                ((ArrayList) vVar.f972a).remove(abstractComponentCallbacksC0222x);
            }
            abstractComponentCallbacksC0222x.f1371k = false;
            if (I(abstractComponentCallbacksC0222x)) {
                this.f1177E = true;
            }
            a0(abstractComponentCallbacksC0222x);
        }
    }

    public final void h(boolean z2) {
        if (z2 && this.f1203u != null) {
            d0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x : this.f1188c.h()) {
            if (abstractComponentCallbacksC0222x != null) {
                abstractComponentCallbacksC0222x.f1347D = true;
                if (z2) {
                    abstractComponentCallbacksC0222x.f1381u.h(true);
                }
            }
        }
    }

    public final boolean i() {
        if (this.f1202t >= 1) {
            for (AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x : this.f1188c.h()) {
                if (abstractComponentCallbacksC0222x != null) {
                    if (!abstractComponentCallbacksC0222x.f1386z ? abstractComponentCallbacksC0222x.f1381u.i() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean j() {
        if (this.f1202t < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z2 = false;
        for (AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x : this.f1188c.h()) {
            if (abstractComponentCallbacksC0222x != null && K(abstractComponentCallbacksC0222x)) {
                if (!abstractComponentCallbacksC0222x.f1386z ? abstractComponentCallbacksC0222x.f1381u.j() : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(abstractComponentCallbacksC0222x);
                    z2 = true;
                }
            }
        }
        if (this.f1189e != null) {
            for (int i = 0; i < this.f1189e.size(); i++) {
                AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x2 = (AbstractComponentCallbacksC0222x) this.f1189e.get(i);
                if (arrayList == null || !arrayList.contains(abstractComponentCallbacksC0222x2)) {
                    abstractComponentCallbacksC0222x2.getClass();
                }
            }
        }
        this.f1189e = arrayList;
        return z2;
    }

    public final void k() {
        boolean zIsChangingConfigurations = true;
        this.f1179H = true;
        y(true);
        v();
        B b2 = this.f1203u;
        U.v vVar = this.f1188c;
        if (b2 != null) {
            zIsChangingConfigurations = ((V) vVar.d).f1219f;
        } else {
            AbstractActivityC0312i abstractActivityC0312i = b2.f1141f;
            if (abstractActivityC0312i != null) {
                zIsChangingConfigurations = true ^ abstractActivityC0312i.isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator it = this.f1192j.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((C0202c) it.next()).f1276a.iterator();
                while (it2.hasNext()) {
                    ((V) vVar.d).d((String) it2.next(), false);
                }
            }
        }
        t(-1);
        B b3 = this.f1203u;
        if (b3 != null) {
            AbstractActivityC0312i abstractActivityC0312i2 = b3.i;
            abstractActivityC0312i2.f1457l.remove(this.f1198p);
        }
        B b4 = this.f1203u;
        if (b4 != null) {
            AbstractActivityC0312i abstractActivityC0312i3 = b4.i;
            abstractActivityC0312i3.f1456k.remove(this.f1197o);
        }
        B b5 = this.f1203u;
        if (b5 != null) {
            AbstractActivityC0312i abstractActivityC0312i4 = b5.i;
            abstractActivityC0312i4.f1459n.remove(this.f1199q);
        }
        B b6 = this.f1203u;
        if (b6 != null) {
            AbstractActivityC0312i abstractActivityC0312i5 = b6.i;
            abstractActivityC0312i5.f1460o.remove(this.f1200r);
        }
        B b7 = this.f1203u;
        if (b7 != null && this.f1205w == null) {
            AbstractActivityC0312i abstractActivityC0312i6 = b7.i;
            J j2 = this.f1201s;
            C0182l c0182l = abstractActivityC0312i6.f1451c;
            ((CopyOnWriteArrayList) c0182l.f544c).remove(j2);
            if (((HashMap) c0182l.d).remove(j2) != null) {
                throw new ClassCastException();
            }
            ((Runnable) c0182l.f543b).run();
        }
        this.f1203u = null;
        this.f1204v = null;
        this.f1205w = null;
        if (this.f1191g != null) {
            Iterator it3 = this.h.f1157b.iterator();
            while (it3.hasNext()) {
                ((InterfaceC0227c) it3.next()).cancel();
            }
            this.f1191g = null;
        }
        C0272e c0272e = this.f1173A;
        if (c0272e != null) {
            c0272e.b();
            this.f1174B.b();
            this.f1175C.b();
        }
    }

    public final void l(boolean z2) {
        if (z2 && this.f1203u != null) {
            d0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x : this.f1188c.h()) {
            if (abstractComponentCallbacksC0222x != null) {
                abstractComponentCallbacksC0222x.f1347D = true;
                if (z2) {
                    abstractComponentCallbacksC0222x.f1381u.l(true);
                }
            }
        }
    }

    public final void m(boolean z2) {
        if (z2 && this.f1203u != null) {
            d0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x : this.f1188c.h()) {
            if (abstractComponentCallbacksC0222x != null && z2) {
                abstractComponentCallbacksC0222x.f1381u.m(true);
            }
        }
    }

    public final void n() {
        for (AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x : this.f1188c.g()) {
            if (abstractComponentCallbacksC0222x != null) {
                abstractComponentCallbacksC0222x.o();
                abstractComponentCallbacksC0222x.f1381u.n();
            }
        }
    }

    public final boolean o() {
        if (this.f1202t >= 1) {
            for (AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x : this.f1188c.h()) {
                if (abstractComponentCallbacksC0222x != null) {
                    if (!abstractComponentCallbacksC0222x.f1386z ? abstractComponentCallbacksC0222x.f1381u.o() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void p() {
        if (this.f1202t < 1) {
            return;
        }
        for (AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x : this.f1188c.h()) {
            if (abstractComponentCallbacksC0222x != null && !abstractComponentCallbacksC0222x.f1386z) {
                abstractComponentCallbacksC0222x.f1381u.p();
            }
        }
    }

    public final void q(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        if (abstractComponentCallbacksC0222x != null) {
            if (abstractComponentCallbacksC0222x.equals(this.f1188c.c(abstractComponentCallbacksC0222x.f1367e))) {
                abstractComponentCallbacksC0222x.f1379s.getClass();
                boolean zL = L(abstractComponentCallbacksC0222x);
                Boolean bool = abstractComponentCallbacksC0222x.f1370j;
                if (bool == null || bool.booleanValue() != zL) {
                    abstractComponentCallbacksC0222x.f1370j = Boolean.valueOf(zL);
                    S s2 = abstractComponentCallbacksC0222x.f1381u;
                    s2.e0();
                    s2.q(s2.f1206x);
                }
            }
        }
    }

    public final void r(boolean z2) {
        if (z2 && this.f1203u != null) {
            d0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x : this.f1188c.h()) {
            if (abstractComponentCallbacksC0222x != null && z2) {
                abstractComponentCallbacksC0222x.f1381u.r(true);
            }
        }
    }

    public final boolean s() {
        if (this.f1202t < 1) {
            return false;
        }
        boolean z2 = false;
        for (AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x : this.f1188c.h()) {
            if (abstractComponentCallbacksC0222x != null && K(abstractComponentCallbacksC0222x)) {
                if (!abstractComponentCallbacksC0222x.f1386z ? abstractComponentCallbacksC0222x.f1381u.s() : false) {
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void t(int i) {
        try {
            this.f1187b = true;
            for (Y y2 : ((HashMap) this.f1188c.f973b).values()) {
                if (y2 != null) {
                    y2.f1235e = i;
                }
            }
            N(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((C0210k) it.next()).e();
            }
            this.f1187b = false;
            y(true);
        } catch (Throwable th) {
            this.f1187b = false;
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1205w;
        if (abstractComponentCallbacksC0222x != null) {
            sb.append(abstractComponentCallbacksC0222x.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f1205w)));
            sb.append("}");
        } else {
            B b2 = this.f1203u;
            if (b2 != null) {
                sb.append(b2.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f1203u)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2;
        String strC = D.f.c(str, "    ");
        U.v vVar = this.f1188c;
        vVar.getClass();
        String str3 = str + "    ";
        HashMap map = (HashMap) vVar.f973b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (Y y2 : map.values()) {
                printWriter.print(str);
                if (y2 != null) {
                    AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = y2.f1234c;
                    printWriter.println(abstractComponentCallbacksC0222x);
                    abstractComponentCallbacksC0222x.getClass();
                    printWriter.print(str3);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(abstractComponentCallbacksC0222x.f1383w));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(abstractComponentCallbacksC0222x.f1384x));
                    printWriter.print(" mTag=");
                    printWriter.println(abstractComponentCallbacksC0222x.f1385y);
                    printWriter.print(str3);
                    printWriter.print("mState=");
                    printWriter.print(abstractComponentCallbacksC0222x.f1364a);
                    printWriter.print(" mWho=");
                    printWriter.print(abstractComponentCallbacksC0222x.f1367e);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(abstractComponentCallbacksC0222x.f1378r);
                    printWriter.print(str3);
                    printWriter.print("mAdded=");
                    printWriter.print(abstractComponentCallbacksC0222x.f1371k);
                    printWriter.print(" mRemoving=");
                    printWriter.print(abstractComponentCallbacksC0222x.f1372l);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(abstractComponentCallbacksC0222x.f1374n);
                    printWriter.print(" mInLayout=");
                    printWriter.println(abstractComponentCallbacksC0222x.f1375o);
                    printWriter.print(str3);
                    printWriter.print("mHidden=");
                    printWriter.print(abstractComponentCallbacksC0222x.f1386z);
                    printWriter.print(" mDetached=");
                    printWriter.print(abstractComponentCallbacksC0222x.f1344A);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(abstractComponentCallbacksC0222x.f1346C);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(false);
                    printWriter.print(str3);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(abstractComponentCallbacksC0222x.f1345B);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(abstractComponentCallbacksC0222x.f1350H);
                    if (abstractComponentCallbacksC0222x.f1379s != null) {
                        printWriter.print(str3);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(abstractComponentCallbacksC0222x.f1379s);
                    }
                    if (abstractComponentCallbacksC0222x.f1380t != null) {
                        printWriter.print(str3);
                        printWriter.print("mHost=");
                        printWriter.println(abstractComponentCallbacksC0222x.f1380t);
                    }
                    if (abstractComponentCallbacksC0222x.f1382v != null) {
                        printWriter.print(str3);
                        printWriter.print("mParentFragment=");
                        printWriter.println(abstractComponentCallbacksC0222x.f1382v);
                    }
                    if (abstractComponentCallbacksC0222x.f1368f != null) {
                        printWriter.print(str3);
                        printWriter.print("mArguments=");
                        printWriter.println(abstractComponentCallbacksC0222x.f1368f);
                    }
                    if (abstractComponentCallbacksC0222x.f1365b != null) {
                        printWriter.print(str3);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(abstractComponentCallbacksC0222x.f1365b);
                    }
                    if (abstractComponentCallbacksC0222x.f1366c != null) {
                        printWriter.print(str3);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(abstractComponentCallbacksC0222x.f1366c);
                    }
                    if (abstractComponentCallbacksC0222x.d != null) {
                        printWriter.print(str3);
                        printWriter.print("mSavedViewRegistryState=");
                        printWriter.println(abstractComponentCallbacksC0222x.d);
                    }
                    Object objC = abstractComponentCallbacksC0222x.f1369g;
                    if (objC == null) {
                        S s2 = abstractComponentCallbacksC0222x.f1379s;
                        objC = (s2 == null || (str2 = abstractComponentCallbacksC0222x.h) == null) ? null : s2.f1188c.c(str2);
                    }
                    if (objC != null) {
                        printWriter.print(str3);
                        printWriter.print("mTarget=");
                        printWriter.print(objC);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(abstractComponentCallbacksC0222x.i);
                    }
                    printWriter.print(str3);
                    printWriter.print("mPopDirection=");
                    C0219u c0219u = abstractComponentCallbacksC0222x.f1351I;
                    printWriter.println(c0219u == null ? false : c0219u.f1335a);
                    C0219u c0219u2 = abstractComponentCallbacksC0222x.f1351I;
                    if ((c0219u2 == null ? 0 : c0219u2.f1336b) != 0) {
                        printWriter.print(str3);
                        printWriter.print("getEnterAnim=");
                        C0219u c0219u3 = abstractComponentCallbacksC0222x.f1351I;
                        printWriter.println(c0219u3 == null ? 0 : c0219u3.f1336b);
                    }
                    C0219u c0219u4 = abstractComponentCallbacksC0222x.f1351I;
                    if ((c0219u4 == null ? 0 : c0219u4.f1337c) != 0) {
                        printWriter.print(str3);
                        printWriter.print("getExitAnim=");
                        C0219u c0219u5 = abstractComponentCallbacksC0222x.f1351I;
                        printWriter.println(c0219u5 == null ? 0 : c0219u5.f1337c);
                    }
                    C0219u c0219u6 = abstractComponentCallbacksC0222x.f1351I;
                    if ((c0219u6 == null ? 0 : c0219u6.d) != 0) {
                        printWriter.print(str3);
                        printWriter.print("getPopEnterAnim=");
                        C0219u c0219u7 = abstractComponentCallbacksC0222x.f1351I;
                        printWriter.println(c0219u7 == null ? 0 : c0219u7.d);
                    }
                    C0219u c0219u8 = abstractComponentCallbacksC0222x.f1351I;
                    if ((c0219u8 == null ? 0 : c0219u8.f1338e) != 0) {
                        printWriter.print(str3);
                        printWriter.print("getPopExitAnim=");
                        C0219u c0219u9 = abstractComponentCallbacksC0222x.f1351I;
                        printWriter.println(c0219u9 == null ? 0 : c0219u9.f1338e);
                    }
                    if (abstractComponentCallbacksC0222x.f1348E != null) {
                        printWriter.print(str3);
                        printWriter.print("mContainer=");
                        printWriter.println(abstractComponentCallbacksC0222x.f1348E);
                    }
                    if (abstractComponentCallbacksC0222x.f1349F != null) {
                        printWriter.print(str3);
                        printWriter.print("mView=");
                        printWriter.println(abstractComponentCallbacksC0222x.f1349F);
                    }
                    if (abstractComponentCallbacksC0222x.h() != null) {
                        androidx.lifecycle.V vC = abstractComponentCallbacksC0222x.c();
                        U u2 = C0282a.f2379c;
                        q1.d.e(vC, "store");
                        C0276a c0276a = C0276a.f1930b;
                        q1.d.e(c0276a, "defaultCreationExtras");
                        U.v vVar2 = new U.v(vC, u2, c0276a);
                        q1.b bVarA = q1.i.a(C0282a.class);
                        String strS = U.t.s(bVarA);
                        if (strS == null) {
                            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                        }
                        o.k kVar = ((C0282a) vVar2.i(bVarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strS))).f2380b;
                        if (kVar.e() > 0) {
                            printWriter.print(str3);
                            printWriter.println("Loaders:");
                            if (kVar.e() > 0) {
                                if (kVar.f(0) != null) {
                                    throw new ClassCastException();
                                }
                                printWriter.print(str3);
                                printWriter.print("  #");
                                printWriter.print(kVar.c(0));
                                printWriter.print(": ");
                                throw null;
                            }
                        }
                    }
                    printWriter.print(str3);
                    printWriter.println("Child " + abstractComponentCallbacksC0222x.f1381u + ":");
                    abstractComponentCallbacksC0222x.f1381u.u(D.f.c(str3, "  "), fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList arrayList = (ArrayList) vVar.f972a;
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size3; i++) {
                AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x2 = (AbstractComponentCallbacksC0222x) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(abstractComponentCallbacksC0222x2.toString());
            }
        }
        ArrayList arrayList2 = this.f1189e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size2; i2++) {
                AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x3 = (AbstractComponentCallbacksC0222x) this.f1189e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(abstractComponentCallbacksC0222x3.toString());
            }
        }
        ArrayList arrayList3 = this.d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size; i3++) {
                C0200a c0200a = (C0200a) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(c0200a.toString());
                c0200a.f(strC, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.i.get());
        synchronized (this.f1186a) {
            try {
                int size4 = this.f1186a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (O) this.f1186a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f1203u);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f1204v);
        if (this.f1205w != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f1205w);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f1202t);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f1178F);
        printWriter.print(" mStopped=");
        printWriter.print(this.G);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f1179H);
        if (this.f1177E) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f1177E);
        }
    }

    public final void v() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((C0210k) it.next()).e();
        }
    }

    public final void w(O o2, boolean z2) {
        if (!z2) {
            if (this.f1203u == null) {
                if (!this.f1179H) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (M()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f1186a) {
            try {
                if (this.f1203u == null) {
                    if (!z2) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f1186a.add(o2);
                    W();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x(boolean z2) {
        if (this.f1187b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f1203u == null) {
            if (!this.f1179H) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f1203u.f1142g.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z2 && M()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f1181J == null) {
            this.f1181J = new ArrayList();
            this.f1182K = new ArrayList();
        }
    }

    public final boolean y(boolean z2) {
        boolean zA;
        x(z2);
        boolean z3 = false;
        while (true) {
            ArrayList arrayList = this.f1181J;
            ArrayList arrayList2 = this.f1182K;
            synchronized (this.f1186a) {
                if (this.f1186a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size = this.f1186a.size();
                        zA = false;
                        for (int i = 0; i < size; i++) {
                            zA |= ((O) this.f1186a.get(i)).a(arrayList, arrayList2);
                        }
                    } finally {
                    }
                }
            }
            if (!zA) {
                break;
            }
            z3 = true;
            this.f1187b = true;
            try {
                T(this.f1181J, this.f1182K);
            } finally {
                d();
            }
        }
        e0();
        if (this.f1180I) {
            this.f1180I = false;
            c0();
        }
        ((HashMap) this.f1188c.f973b).values().removeAll(Collections.singleton(null));
        return z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0233 A[PHI: r13
  0x0233: PHI (r13v31 int) = (r13v30 int), (r13v32 int) binds: [B:106:0x0223, B:111:0x022f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x061a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0178  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void z(java.util.ArrayList r25, java.util.ArrayList r26, int r27, int r28) {
        /*
            Method dump skipped, instruction units count: 1970
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.S.z(java.util.ArrayList, java.util.ArrayList, int, int):void");
    }
}
