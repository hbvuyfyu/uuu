package U;

import Y.AbstractComponentCallbacksC0222x;
import Y.S;
import Y.Y;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.lifecycle.C0264v;
import androidx.lifecycle.L;
import androidx.lifecycle.O;
import androidx.lifecycle.Q;
import androidx.lifecycle.T;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import c0.AbstractC0278c;
import j.AbstractC0322a;
import j.C0326e;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import k.MenuC0331B;
import l.AbstractC0437z;

/* JADX INFO: loaded from: classes2.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f974c;
    public Object d;

    public v(int i) {
        switch (i) {
            case 4:
                this.f972a = new o.f(0);
                this.f973b = new SparseArray();
                this.f974c = new o.h();
                this.d = new o.f(0);
                break;
            case 5:
                this.f972a = new K.b(10);
                this.f973b = new o.j(0);
                this.f974c = new ArrayList();
                this.d = new HashSet();
                break;
            default:
                this.f972a = new ArrayList();
                this.f973b = new HashMap();
                this.f974c = new HashMap();
                break;
        }
    }

    public void a(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        if (((ArrayList) this.f972a).contains(abstractComponentCallbacksC0222x)) {
            throw new IllegalStateException("Fragment already added: " + abstractComponentCallbacksC0222x);
        }
        synchronized (((ArrayList) this.f972a)) {
            ((ArrayList) this.f972a).add(abstractComponentCallbacksC0222x);
        }
        abstractComponentCallbacksC0222x.f1371k = true;
    }

    public void b(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((o.j) this.f973b).get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                b(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public AbstractComponentCallbacksC0222x c(String str) {
        Y y2 = (Y) ((HashMap) this.f973b).get(str);
        if (y2 != null) {
            return y2.f1234c;
        }
        return null;
    }

    public AbstractComponentCallbacksC0222x d(String str) {
        for (Y y2 : ((HashMap) this.f973b).values()) {
            if (y2 != null) {
                AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222xD = y2.f1234c;
                if (!str.equals(abstractComponentCallbacksC0222xD.f1367e)) {
                    abstractComponentCallbacksC0222xD = abstractComponentCallbacksC0222xD.f1381u.f1188c.d(str);
                }
                if (abstractComponentCallbacksC0222xD != null) {
                    return abstractComponentCallbacksC0222xD;
                }
            }
        }
        return null;
    }

    public C0326e e(AbstractC0322a abstractC0322a) {
        ArrayList arrayList = (ArrayList) this.f974c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C0326e c0326e = (C0326e) arrayList.get(i);
            if (c0326e != null && c0326e.f2885b == abstractC0322a) {
                return c0326e;
            }
        }
        C0326e c0326e2 = new C0326e((Context) this.f973b, abstractC0322a);
        arrayList.add(c0326e2);
        return c0326e2;
    }

    public ArrayList f() {
        ArrayList arrayList = new ArrayList();
        for (Y y2 : ((HashMap) this.f973b).values()) {
            if (y2 != null) {
                arrayList.add(y2);
            }
        }
        return arrayList;
    }

    public ArrayList g() {
        ArrayList arrayList = new ArrayList();
        for (Y y2 : ((HashMap) this.f973b).values()) {
            if (y2 != null) {
                arrayList.add(y2.f1234c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public List h() {
        ArrayList arrayList;
        if (((ArrayList) this.f972a).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.f972a)) {
            arrayList = new ArrayList((ArrayList) this.f972a);
        }
        return arrayList;
    }

    public Q i(q1.b bVar, String str) {
        Q q2;
        Q qE;
        q1.d.e(str, "key");
        synchronized (((T0.e) this.d)) {
            try {
                V v2 = (V) this.f972a;
                v2.getClass();
                q2 = (Q) v2.f1765a.get(str);
                if (bVar.c(q2)) {
                    T t2 = (T) this.f973b;
                    if (t2 instanceof O) {
                        O o2 = (O) t2;
                        q1.d.b(q2);
                        o2.getClass();
                        C0264v c0264v = o2.d;
                        if (c0264v != null) {
                            C.j jVar = o2.f1757e;
                            q1.d.b(jVar);
                            L.a(q2, jVar, c0264v);
                        }
                    }
                    q1.d.c(q2, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
                } else {
                    c0.e eVar = new c0.e((AbstractC0278c) this.f974c);
                    eVar.f1931a.put(U.f1763b, str);
                    T t3 = (T) this.f973b;
                    q1.d.e(t3, "factory");
                    try {
                        try {
                            qE = t3.m(bVar, eVar);
                        } catch (AbstractMethodError unused) {
                            qE = t3.r(AbstractC0437z.k(bVar), eVar);
                        }
                    } catch (AbstractMethodError unused2) {
                        qE = t3.e(AbstractC0437z.k(bVar));
                    }
                    q2 = qE;
                    V v3 = (V) this.f972a;
                    v3.getClass();
                    q1.d.e(q2, "viewModel");
                    Q q3 = (Q) v3.f1765a.put(str, q2);
                    if (q3 != null) {
                        q3.a();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return q2;
    }

    public void j(Y y2) {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = y2.f1234c;
        String str = abstractComponentCallbacksC0222x.f1367e;
        HashMap map = (HashMap) this.f973b;
        if (map.get(str) != null) {
            return;
        }
        map.put(abstractComponentCallbacksC0222x.f1367e, y2);
        if (S.H(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + abstractComponentCallbacksC0222x);
        }
    }

    public void k(Y y2) {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = y2.f1234c;
        if (abstractComponentCallbacksC0222x.f1345B) {
            ((Y.V) this.d).f(abstractComponentCallbacksC0222x);
        }
        HashMap map = (HashMap) this.f973b;
        if (map.get(abstractComponentCallbacksC0222x.f1367e) == y2 && ((Y) map.put(abstractComponentCallbacksC0222x.f1367e, null)) != null && S.H(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + abstractComponentCallbacksC0222x);
        }
    }

    public boolean l(AbstractC0322a abstractC0322a, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f972a).onActionItemClicked(e(abstractC0322a), new k.t((Context) this.f973b, (F.a) menuItem));
    }

    public boolean m(AbstractC0322a abstractC0322a, k.m mVar) {
        C0326e c0326eE = e(abstractC0322a);
        o.j jVar = (o.j) this.d;
        Menu menuC0331B = (Menu) jVar.get(mVar);
        if (menuC0331B == null) {
            menuC0331B = new MenuC0331B((Context) this.f973b, mVar);
            jVar.put(mVar, menuC0331B);
        }
        return ((ActionMode.Callback) this.f972a).onCreateActionMode(c0326eE, menuC0331B);
    }

    public Bundle n(Bundle bundle, String str) {
        HashMap map = (HashMap) this.f974c;
        return bundle != null ? (Bundle) map.put(str, bundle) : (Bundle) map.remove(str);
    }

    public v(V v2, T t2, AbstractC0278c abstractC0278c) {
        q1.d.e(v2, "store");
        q1.d.e(t2, "factory");
        q1.d.e(abstractC0278c, "defaultExtras");
        this.f972a = v2;
        this.f973b = t2;
        this.f974c = abstractC0278c;
        this.d = new T0.e(13);
    }

    public v(Typeface typeface, V.b bVar) {
        int i;
        int i2;
        int i3;
        int i4;
        this.d = typeface;
        this.f972a = bVar;
        this.f974c = new u(1024);
        int iA = bVar.a(6);
        if (iA != 0) {
            int i5 = iA + bVar.f486a;
            i = ((ByteBuffer) bVar.d).getInt(((ByteBuffer) bVar.d).getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.f973b = new char[i * 2];
        int iA2 = bVar.a(6);
        if (iA2 != 0) {
            int i6 = iA2 + bVar.f486a;
            i2 = ((ByteBuffer) bVar.d).getInt(((ByteBuffer) bVar.d).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            y yVar = new y(this, i7);
            V.a aVarB = yVar.b();
            int iA3 = aVarB.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) aVarB.d).getInt(iA3 + aVarB.f486a) : 0, (char[]) this.f973b, i7 * 2);
            V.a aVarB2 = yVar.b();
            int iA4 = aVarB2.a(16);
            if (iA4 != 0) {
                int i8 = iA4 + aVarB2.f486a;
                i3 = ((ByteBuffer) aVarB2.d).getInt(((ByteBuffer) aVarB2.d).getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            Z0.i.g("invalid metadata codepoint length", i3 > 0);
            V.a aVarB3 = yVar.b();
            int iA5 = aVarB3.a(16);
            if (iA5 != 0) {
                int i9 = iA5 + aVarB3.f486a;
                i4 = ((ByteBuffer) aVarB3.d).getInt(((ByteBuffer) aVarB3.d).getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            ((u) this.f974c).a(yVar, 0, i4 - 1);
        }
    }

    public v(Context context, ActionMode.Callback callback) {
        this.f973b = context;
        this.f972a = callback;
        this.f974c = new ArrayList();
        this.d = new o.j(0);
    }
}
