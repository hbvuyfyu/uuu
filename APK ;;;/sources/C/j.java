package C;

import L.C0187q;
import L.E;
import L.S;
import L.Y;
import L.u0;
import U.A;
import U.v;
import U.y;
import U.z;
import Y.AbstractComponentCallbacksC0222x;
import android.animation.Animator;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.C0254k;
import androidx.lifecycle.EnumC0258o;
import g.AbstractActivityC0312i;
import g.B;
import g.C0310g;
import j.AbstractC0322a;
import j.C0326e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import k.MenuC0331B;
import l.AbstractC0437z;
import n0.F;
import n0.W;
import n0.c0;
import n0.f0;
import n0.g0;
import o0.InterfaceC0472c;
import o0.InterfaceC0473d;
import p0.C0475a;
import r.C0484d;
import r.C0486f;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements L.r, U.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f242c;

    public /* synthetic */ j(int i, boolean z2) {
        this.f240a = i;
    }

    public static int w(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            i3++;
            if (i3 == i2) {
                i4++;
                i3 = 0;
            } else if (i3 > i2) {
                i4++;
                i3 = 1;
            }
        }
        return i3 + 1 > i2 ? i4 + 1 : i4;
    }

    public void A(int i, int i2) {
        int[] iArr = (int[]) this.f241b;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        r(i3);
        int[] iArr2 = (int[]) this.f241b;
        System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
        int[] iArr3 = (int[]) this.f241b;
        Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
        ArrayList arrayList = (ArrayList) this.f242c;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            c0 c0Var = (c0) ((ArrayList) this.f242c).get(size);
            int i4 = c0Var.f3521a;
            if (i4 >= i) {
                if (i4 < i3) {
                    ((ArrayList) this.f242c).remove(size);
                } else {
                    c0Var.f3521a = i4 - i2;
                }
            }
        }
    }

    public void B(AbstractC0322a abstractC0322a) {
        v vVar = (v) this.f241b;
        ((ActionMode.Callback) vVar.f972a).onDestroyActionMode(vVar.e(abstractC0322a));
        B b2 = (B) this.f242c;
        if (b2.f2642w != null) {
            b2.f2631l.getDecorView().removeCallbacks(b2.f2643x);
        }
        if (b2.f2641v != null) {
            Y y2 = b2.f2644y;
            if (y2 != null) {
                y2.b();
            }
            Y yA = S.a(b2.f2641v);
            yA.a(0.0f);
            b2.f2644y = yA;
            yA.d(new g.s(2, this));
        }
        b2.f2640u = null;
        ViewGroup viewGroup = b2.f2598A;
        WeakHashMap weakHashMap = S.f493a;
        E.c(viewGroup);
        b2.H();
    }

    public boolean C(AbstractC0322a abstractC0322a, k.m mVar) {
        ViewGroup viewGroup = ((B) this.f242c).f2598A;
        WeakHashMap weakHashMap = S.f493a;
        E.c(viewGroup);
        v vVar = (v) this.f241b;
        C0326e c0326eE = vVar.e(abstractC0322a);
        o.j jVar = (o.j) vVar.d;
        Menu menuC0331B = (Menu) jVar.get(mVar);
        if (menuC0331B == null) {
            menuC0331B = new MenuC0331B((Context) vVar.f973b, mVar);
            jVar.put(mVar, menuC0331B);
        }
        return ((ActionMode.Callback) vVar.f972a).onPrepareActionMode(c0326eE, menuC0331B);
    }

    public void D(I.g gVar) {
        int i = gVar.f451b;
        Handler handler = (Handler) this.f242c;
        A0.c cVar = (A0.c) this.f241b;
        if (i != 0) {
            handler.post(new I.a(cVar, i, 0));
        } else {
            handler.post(new A0.d(cVar, 1, gVar.f450a));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:148:0x022f, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void E(android.content.Context r14, android.content.res.XmlResourceParser r15) {
        /*
            Method dump skipped, instruction units count: 670
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: C.j.E(android.content.Context, android.content.res.XmlResourceParser):void");
    }

    public void F(Bundle bundle) {
        C0475a c0475a = (C0475a) this.f241b;
        if (!c0475a.f3701e) {
            c0475a.a();
        }
        InterfaceC0473d interfaceC0473d = c0475a.f3698a;
        if (interfaceC0473d.d().f1790c.compareTo(EnumC0258o.d) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + interfaceC0473d.d().f1790c).toString());
        }
        if (c0475a.f3703g) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        Bundle bundle2 = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            Bundle bundle3 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            if (bundle3 == null) {
                AbstractC0437z.p("androidx.lifecycle.BundlableSavedStateRegistry.key");
                throw null;
            }
            bundle2 = bundle3;
        }
        c0475a.f3702f = bundle2;
        c0475a.f3703g = true;
    }

    public void G(Bundle bundle) {
        C0475a c0475a = (C0475a) this.f241b;
        Bundle bundleF = Z0.i.f((i1.d[]) Arrays.copyOf(new i1.d[0], 0));
        Bundle bundle2 = c0475a.f3702f;
        if (bundle2 != null) {
            bundleF.putAll(bundle2);
        }
        synchronized (c0475a.f3700c) {
            for (Map.Entry entry : c0475a.d.entrySet()) {
                AbstractC0437z.t(bundleF, (String) entry.getKey(), ((InterfaceC0472c) entry.getValue()).a());
            }
        }
        if (bundleF.isEmpty()) {
            return;
        }
        AbstractC0437z.t(bundle, "androidx.lifecycle.BundlableSavedStateRegistry.key", bundleF);
    }

    public C0187q H(W w2, int i) {
        g0 g0Var;
        C0187q c0187q;
        o.j jVar = (o.j) this.f241b;
        int iD = jVar.d(w2);
        if (iD >= 0 && (g0Var = (g0) jVar.i(iD)) != null) {
            int i2 = g0Var.f3559a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                g0Var.f3559a = i3;
                if (i == 4) {
                    c0187q = g0Var.f3560b;
                } else {
                    if (i != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    c0187q = g0Var.f3561c;
                }
                if ((i3 & 12) == 0) {
                    jVar.g(iD);
                    g0Var.f3559a = 0;
                    g0Var.f3560b = null;
                    g0Var.f3561c = null;
                    g0.d.c(g0Var);
                }
                return c0187q;
            }
        }
        return null;
    }

    public void I(String str, InterfaceC0472c interfaceC0472c) {
        q1.d.e(interfaceC0472c, "provider");
        C0475a c0475a = (C0475a) this.f241b;
        synchronized (c0475a.f3700c) {
            if (c0475a.d.containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            c0475a.d.put(str, interfaceC0472c);
        }
    }

    public void J(W w2) {
        g0 g0Var = (g0) ((o.j) this.f241b).get(w2);
        if (g0Var == null) {
            return;
        }
        g0Var.f3559a &= -2;
    }

    public void K(W w2) {
        o.h hVar = (o.h) this.f242c;
        int iE = hVar.e() - 1;
        while (true) {
            if (iE < 0) {
                break;
            }
            if (w2 == hVar.f(iE)) {
                Object[] objArr = hVar.f3683c;
                Object obj = objArr[iE];
                Object obj2 = o.i.f3684a;
                if (obj != obj2) {
                    objArr[iE] = obj2;
                    hVar.f3681a = true;
                }
            } else {
                iE--;
            }
        }
        g0 g0Var = (g0) ((o.j) this.f241b).remove(w2);
        if (g0Var != null) {
            g0Var.f3559a = 0;
            g0Var.f3560b = null;
            g0Var.f3561c = null;
            g0.d.c(g0Var);
        }
    }

    public void L() {
        if (!((C0475a) this.f241b).h) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        C0310g c0310g = (C0310g) this.f242c;
        if (c0310g == null) {
            c0310g = new C0310g(this);
        }
        this.f242c = c0310g;
        try {
            C0254k.class.getDeclaredConstructor(new Class[0]);
            C0310g c0310g2 = (C0310g) this.f242c;
            if (c0310g2 != null) {
                ((LinkedHashSet) c0310g2.f2723b).add(C0254k.class.getName());
            }
        } catch (NoSuchMethodException e2) {
            throw new IllegalArgumentException("Class " + C0254k.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
        }
    }

    public void a(W w2, C0187q c0187q) {
        o.j jVar = (o.j) this.f241b;
        g0 g0VarA = (g0) jVar.get(w2);
        if (g0VarA == null) {
            g0VarA = g0.a();
            jVar.put(w2, g0VarA);
        }
        g0VarA.f3561c = c0187q;
        g0VarA.f3559a |= 8;
    }

    public Bundle b(String str) {
        Bundle bundle;
        C0475a c0475a = (C0475a) this.f241b;
        if (!c0475a.f3703g) {
            throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
        }
        Bundle bundle2 = c0475a.f3702f;
        if (bundle2 == null) {
            return null;
        }
        if (bundle2.containsKey(str)) {
            bundle = bundle2.getBundle(str);
            if (bundle == null) {
                AbstractC0437z.p(str);
                throw null;
            }
        } else {
            bundle = null;
        }
        bundle2.remove(str);
        if (bundle2.isEmpty()) {
            c0475a.f3702f = null;
        }
        return bundle;
    }

    public void c(boolean z2) {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = ((Y.S) this.f242c).f1205w;
        if (abstractComponentCallbacksC0222x != null) {
            abstractComponentCallbacksC0222x.k().f1195m.c(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f241b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public void d(boolean z2) {
        Y.S s2 = (Y.S) this.f242c;
        AbstractActivityC0312i abstractActivityC0312i = s2.f1203u.f1141f;
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = s2.f1205w;
        if (abstractComponentCallbacksC0222x != null) {
            abstractComponentCallbacksC0222x.k().f1195m.d(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f241b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public void e(boolean z2) {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = ((Y.S) this.f242c).f1205w;
        if (abstractComponentCallbacksC0222x != null) {
            abstractComponentCallbacksC0222x.k().f1195m.e(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f241b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public void f(boolean z2) {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = ((Y.S) this.f242c).f1205w;
        if (abstractComponentCallbacksC0222x != null) {
            abstractComponentCallbacksC0222x.k().f1195m.f(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f241b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public void g(boolean z2) {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = ((Y.S) this.f242c).f1205w;
        if (abstractComponentCallbacksC0222x != null) {
            abstractComponentCallbacksC0222x.k().f1195m.g(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f241b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    @Override // U.p
    public Object h() {
        return (A) this.f241b;
    }

    public void i(boolean z2) {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = ((Y.S) this.f242c).f1205w;
        if (abstractComponentCallbacksC0222x != null) {
            abstractComponentCallbacksC0222x.k().f1195m.i(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f241b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public void j(boolean z2) {
        Y.S s2 = (Y.S) this.f242c;
        AbstractActivityC0312i abstractActivityC0312i = s2.f1203u.f1141f;
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = s2.f1205w;
        if (abstractComponentCallbacksC0222x != null) {
            abstractComponentCallbacksC0222x.k().f1195m.j(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f241b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public void k(boolean z2) {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = ((Y.S) this.f242c).f1205w;
        if (abstractComponentCallbacksC0222x != null) {
            abstractComponentCallbacksC0222x.k().f1195m.k(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f241b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public void l(boolean z2) {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = ((Y.S) this.f242c).f1205w;
        if (abstractComponentCallbacksC0222x != null) {
            abstractComponentCallbacksC0222x.k().f1195m.l(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f241b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public void m(boolean z2) {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = ((Y.S) this.f242c).f1205w;
        if (abstractComponentCallbacksC0222x != null) {
            abstractComponentCallbacksC0222x.k().f1195m.m(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f241b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public void n(boolean z2) {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = ((Y.S) this.f242c).f1205w;
        if (abstractComponentCallbacksC0222x != null) {
            abstractComponentCallbacksC0222x.k().f1195m.n(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f241b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public void o(boolean z2) {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = ((Y.S) this.f242c).f1205w;
        if (abstractComponentCallbacksC0222x != null) {
            abstractComponentCallbacksC0222x.k().f1195m.o(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f241b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public void p(boolean z2) {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = ((Y.S) this.f242c).f1205w;
        if (abstractComponentCallbacksC0222x != null) {
            abstractComponentCallbacksC0222x.k().f1195m.p(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f241b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public void q(boolean z2) {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = ((Y.S) this.f242c).f1205w;
        if (abstractComponentCallbacksC0222x != null) {
            abstractComponentCallbacksC0222x.k().f1195m.q(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f241b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public void r(int i) {
        int[] iArr = (int[]) this.f241b;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i, 10) + 1];
            this.f241b = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i >= iArr.length) {
            int length = iArr.length;
            while (length <= i) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.f241b = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.f241b;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    @Override // U.p
    public boolean s(CharSequence charSequence, int i, int i2, y yVar) {
        if ((yVar.f981c & 4) > 0) {
            return true;
        }
        if (((A) this.f241b) == null) {
            this.f241b = new A(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((T0.e) this.f242c).getClass();
        ((A) this.f241b).setSpan(new z(yVar), i, i2, 33);
        return true;
    }

    public View t(int i, int i2, int i3, int i4) {
        View viewU;
        F f2 = (F) this.f241b;
        int iD = f2.d();
        int iC = f2.c();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            switch (f2.f3431a) {
                case 0:
                    viewU = f2.f3432b.u(i);
                    break;
                default:
                    viewU = f2.f3432b.u(i);
                    break;
            }
            int iB = f2.b(viewU);
            int iA = f2.a(viewU);
            f0 f0Var = (f0) this.f242c;
            f0Var.f3551b = iD;
            f0Var.f3552c = iC;
            f0Var.d = iB;
            f0Var.f3553e = iA;
            if (i3 != 0) {
                f0Var.f3550a = i3;
                if (f0Var.a()) {
                    return viewU;
                }
            }
            if (i4 != 0) {
                f0Var.f3550a = i4;
                if (f0Var.a()) {
                    view = viewU;
                }
            }
            i += i5;
        }
        return view;
    }

    public String toString() {
        switch (this.f240a) {
            case 2:
                return "Bounds{lower=" + ((D.c) this.f241b) + " upper=" + ((D.c) this.f242c) + "}";
            case 16:
                String str = "[ ";
                if (((C0486f) this.f241b) != null) {
                    for (int i = 0; i < 9; i++) {
                        str = str + ((C0486f) this.f241b).h[i] + " ";
                    }
                }
                return str + "] " + ((C0486f) this.f241b);
            default:
                return super.toString();
        }
    }

    public InterfaceC0472c u() {
        InterfaceC0472c interfaceC0472c;
        C0475a c0475a = (C0475a) this.f241b;
        synchronized (c0475a.f3700c) {
            Iterator it = c0475a.d.entrySet().iterator();
            do {
                interfaceC0472c = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                InterfaceC0472c interfaceC0472c2 = (InterfaceC0472c) entry.getValue();
                if (q1.d.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    interfaceC0472c = interfaceC0472c2;
                }
            } while (interfaceC0472c == null);
        }
        return interfaceC0472c;
    }

    @Override // L.r
    public u0 v(View view, u0 u0Var) {
        M0.q qVar = new M0.q();
        M0.q qVar2 = (M0.q) this.f242c;
        qVar.f682a = qVar2.f682a;
        qVar.f683b = qVar2.f683b;
        qVar.f684c = qVar2.f684c;
        qVar.d = qVar2.d;
        return ((M0.p) this.f241b).a(view, u0Var, qVar);
    }

    public void x() {
        ((SparseIntArray) this.f241b).clear();
    }

    public boolean y(View view) {
        F f2 = (F) this.f241b;
        int iD = f2.d();
        int iC = f2.c();
        int iB = f2.b(view);
        int iA = f2.a(view);
        f0 f0Var = (f0) this.f242c;
        f0Var.f3551b = iD;
        f0Var.f3552c = iC;
        f0Var.d = iB;
        f0Var.f3553e = iA;
        f0Var.f3550a = 24579;
        return f0Var.a();
    }

    public void z(int i, int i2) {
        int[] iArr = (int[]) this.f241b;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        r(i3);
        int[] iArr2 = (int[]) this.f241b;
        System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
        Arrays.fill((int[]) this.f241b, i, i3, -1);
        ArrayList arrayList = (ArrayList) this.f242c;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            c0 c0Var = (c0) ((ArrayList) this.f242c).get(size);
            int i4 = c0Var.f3521a;
            if (i4 >= i) {
                c0Var.f3521a = i4 + i2;
            }
        }
    }

    public /* synthetic */ j(Object obj, int i, Object obj2) {
        this.f240a = i;
        this.f241b = obj;
        this.f242c = obj2;
    }

    public j(C0475a c0475a, int i) {
        this.f240a = i;
        switch (i) {
            case 15:
                this.f241b = c0475a;
                this.f242c = new j(c0475a, 14);
                break;
            default:
                this.f241b = c0475a;
                break;
        }
    }

    public j(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.f240a = 8;
        this.f241b = textView;
        this.f242c = textView2;
    }

    public j(C0484d c0484d) {
        this.f240a = 16;
        this.f242c = c0484d;
    }

    public j(Y.S s2) {
        this.f240a = 7;
        this.f241b = new CopyOnWriteArrayList();
        this.f242c = s2;
    }

    public j(F f2) {
        this.f240a = 12;
        this.f241b = f2;
        f0 f0Var = new f0();
        f0Var.f3550a = 0;
        this.f242c = f0Var;
    }

    public j(Animation animation) {
        this.f240a = 6;
        this.f241b = animation;
        this.f242c = null;
    }

    public j(Animator animator) {
        this.f240a = 6;
        this.f241b = null;
        this.f242c = animator;
    }

    public j(ArrayList arrayList, ArrayList arrayList2) {
        this.f240a = 0;
        int size = arrayList.size();
        this.f241b = new int[size];
        this.f242c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.f241b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.f242c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public j(int i, int i2) {
        this.f240a = 0;
        this.f241b = new int[]{i, i2};
        this.f242c = new float[]{0.0f, 1.0f};
    }

    public j(int i, int i2, int i3) {
        this.f240a = 0;
        this.f241b = new int[]{i, i2, i3};
        this.f242c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public j(EditText editText) {
        this.f240a = 5;
        this.f241b = editText;
        W.i iVar = new W.i(editText);
        this.f242c = iVar;
        editText.addTextChangedListener(iVar);
        if (W.a.f1000b == null) {
            synchronized (W.a.f999a) {
                try {
                    if (W.a.f1000b == null) {
                        W.a aVar = new W.a();
                        try {
                            W.a.f1001c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, W.a.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        W.a.f1000b = aVar;
                    }
                } finally {
                }
            }
        }
        editText.setEditableFactory(W.a.f1000b);
    }

    public j(int i) {
        this.f240a = i;
        switch (i) {
            case 13:
                this.f241b = new o.j(0);
                this.f242c = new o.h();
                break;
            default:
                this.f241b = new SparseIntArray();
                this.f242c = new SparseIntArray();
                break;
        }
    }

    public j(B b2, v vVar) {
        this.f240a = 9;
        this.f242c = b2;
        this.f241b = vVar;
    }
}
