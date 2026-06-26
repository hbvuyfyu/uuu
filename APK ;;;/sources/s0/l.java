package s0;

import L.G;
import L.S;
import L.c0;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import l.AbstractC0437z;
import p.AbstractC0474a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l implements Cloneable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Animator[] f3804w = new Animator[0];

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f3805x = {2, 1, 3, 4};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Z0.f f3806y = new Z0.f();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final ThreadLocal f3807z = new ThreadLocal();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f3815k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f3816l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public j[] f3817m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3808a = getClass().getName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f3809b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f3810c = -1;
    public TimeInterpolator d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f3811e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f3812f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public U.v f3813g = new U.v(4);
    public U.v h = new U.v(4);
    public C0488a i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f3814j = f3805x;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f3818n = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Animator[] f3819o = f3804w;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3820p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3821q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3822r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public l f3823s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ArrayList f3824t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList f3825u = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Z0.f f3826v = f3806y;

    public static void b(U.v vVar, View view, s sVar) {
        ((o.f) vVar.f972a).put(view, sVar);
        int id = view.getId();
        if (id >= 0) {
            SparseArray sparseArray = (SparseArray) vVar.f973b;
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = S.f493a;
        String strK = G.k(view);
        if (strK != null) {
            o.f fVar = (o.f) vVar.d;
            if (fVar.containsKey(strK)) {
                fVar.put(strK, null);
            } else {
                fVar.put(strK, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                o.h hVar = (o.h) vVar.f974c;
                if (hVar.f3681a) {
                    int i = hVar.d;
                    long[] jArr = hVar.f3682b;
                    Object[] objArr = hVar.f3683c;
                    int i2 = 0;
                    for (int i3 = 0; i3 < i; i3++) {
                        Object obj = objArr[i3];
                        if (obj != o.i.f3684a) {
                            if (i3 != i2) {
                                jArr[i2] = jArr[i3];
                                objArr[i2] = obj;
                                objArr[i3] = null;
                            }
                            i2++;
                        }
                    }
                    hVar.f3681a = false;
                    hVar.d = i2;
                }
                if (AbstractC0474a.b(hVar.f3682b, hVar.d, itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    hVar.d(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) hVar.b(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    hVar.d(itemIdAtPosition, null);
                }
            }
        }
    }

    public static o.f p() {
        ThreadLocal threadLocal = f3807z;
        o.f fVar = (o.f) threadLocal.get();
        if (fVar != null) {
            return fVar;
        }
        o.f fVar2 = new o.f(0);
        threadLocal.set(fVar2);
        return fVar2;
    }

    public static boolean u(s sVar, s sVar2, String str) {
        Object obj = sVar.f3836a.get(str);
        Object obj2 = sVar2.f3836a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A(long j2) {
        this.f3810c = j2;
    }

    public void B(AbstractC0437z abstractC0437z) {
    }

    public void C(TimeInterpolator timeInterpolator) {
        this.d = timeInterpolator;
    }

    public void D(Z0.f fVar) {
        if (fVar == null) {
            this.f3826v = f3806y;
        } else {
            this.f3826v = fVar;
        }
    }

    public void E() {
    }

    public void F(long j2) {
        this.f3809b = j2;
    }

    public final void G() {
        if (this.f3820p == 0) {
            v(this, k.f3800a);
            this.f3822r = false;
        }
        this.f3820p++;
    }

    public String H(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.f3810c != -1) {
            sb.append("dur(");
            sb.append(this.f3810c);
            sb.append(") ");
        }
        if (this.f3809b != -1) {
            sb.append("dly(");
            sb.append(this.f3809b);
            sb.append(") ");
        }
        if (this.d != null) {
            sb.append("interp(");
            sb.append(this.d);
            sb.append(") ");
        }
        ArrayList arrayList = this.f3811e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f3812f;
        if (size > 0 || arrayList2.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i2));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public void a(j jVar) {
        if (this.f3824t == null) {
            this.f3824t = new ArrayList();
        }
        this.f3824t.add(jVar);
    }

    public void c() {
        ArrayList arrayList = this.f3818n;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f3819o);
        this.f3819o = f3804w;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.cancel();
        }
        this.f3819o = animatorArr;
        v(this, k.f3802c);
    }

    public abstract void d(s sVar);

    public final void e(View view, boolean z2) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            s sVar = new s(view);
            if (z2) {
                g(sVar);
            } else {
                d(sVar);
            }
            sVar.f3838c.add(this);
            f(sVar);
            if (z2) {
                b(this.f3813g, view, sVar);
            } else {
                b(this.h, view, sVar);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                e(viewGroup.getChildAt(i), z2);
            }
        }
    }

    public void f(s sVar) {
    }

    public abstract void g(s sVar);

    public final void h(ViewGroup viewGroup, boolean z2) {
        i(z2);
        ArrayList arrayList = this.f3811e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f3812f;
        if (size <= 0 && arrayList2.size() <= 0) {
            e(viewGroup, z2);
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i)).intValue());
            if (viewFindViewById != null) {
                s sVar = new s(viewFindViewById);
                if (z2) {
                    g(sVar);
                } else {
                    d(sVar);
                }
                sVar.f3838c.add(this);
                f(sVar);
                if (z2) {
                    b(this.f3813g, viewFindViewById, sVar);
                } else {
                    b(this.h, viewFindViewById, sVar);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            View view = (View) arrayList2.get(i2);
            s sVar2 = new s(view);
            if (z2) {
                g(sVar2);
            } else {
                d(sVar2);
            }
            sVar2.f3838c.add(this);
            f(sVar2);
            if (z2) {
                b(this.f3813g, view, sVar2);
            } else {
                b(this.h, view, sVar2);
            }
        }
    }

    public final void i(boolean z2) {
        if (z2) {
            ((o.f) this.f3813g.f972a).clear();
            ((SparseArray) this.f3813g.f973b).clear();
            ((o.h) this.f3813g.f974c).a();
        } else {
            ((o.f) this.h.f972a).clear();
            ((SparseArray) this.h.f973b).clear();
            ((o.h) this.h.f974c).a();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: j */
    public l clone() {
        try {
            l lVar = (l) super.clone();
            lVar.f3825u = new ArrayList();
            lVar.f3813g = new U.v(4);
            lVar.h = new U.v(4);
            lVar.f3815k = null;
            lVar.f3816l = null;
            lVar.f3823s = this;
            lVar.f3824t = null;
            return lVar;
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    public Animator k(ViewGroup viewGroup, s sVar, s sVar2) {
        return null;
    }

    public void l(ViewGroup viewGroup, U.v vVar, U.v vVar2, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        int i2;
        View view;
        s sVar;
        Animator animator;
        s sVar2;
        o.f fVarP = p();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        o().getClass();
        int i3 = 0;
        while (i3 < size) {
            s sVar3 = (s) arrayList.get(i3);
            s sVar4 = (s) arrayList2.get(i3);
            if (sVar3 != null && !sVar3.f3838c.contains(this)) {
                sVar3 = null;
            }
            if (sVar4 != null && !sVar4.f3838c.contains(this)) {
                sVar4 = null;
            }
            if ((sVar3 != null || sVar4 != null) && (sVar3 == null || sVar4 == null || s(sVar3, sVar4))) {
                Animator animatorK = k(viewGroup, sVar3, sVar4);
                if (animatorK != null) {
                    String str = this.f3808a;
                    if (sVar4 != null) {
                        String[] strArrQ = q();
                        view = sVar4.f3837b;
                        if (strArrQ != null && strArrQ.length > 0) {
                            sVar2 = new s(view);
                            s sVar5 = (s) ((o.f) vVar2.f972a).get(view);
                            i = size;
                            if (sVar5 != null) {
                                int i4 = 0;
                                while (i4 < strArrQ.length) {
                                    HashMap map = sVar2.f3836a;
                                    int i5 = i3;
                                    String str2 = strArrQ[i4];
                                    map.put(str2, sVar5.f3836a.get(str2));
                                    i4++;
                                    i3 = i5;
                                }
                            }
                            i2 = i3;
                            int i6 = fVarP.f3688c;
                            int i7 = 0;
                            while (true) {
                                if (i7 >= i6) {
                                    animator = animatorK;
                                    break;
                                }
                                i iVar = (i) fVarP.get((Animator) fVarP.f(i7));
                                if (iVar.f3797c != null && iVar.f3795a == view && iVar.f3796b.equals(str) && iVar.f3797c.equals(sVar2)) {
                                    animator = null;
                                    break;
                                }
                                i7++;
                            }
                        } else {
                            i = size;
                            i2 = i3;
                            animator = animatorK;
                            sVar2 = null;
                        }
                        animatorK = animator;
                        sVar = sVar2;
                    } else {
                        i = size;
                        i2 = i3;
                        view = sVar3.f3837b;
                        sVar = null;
                    }
                    if (animatorK != null) {
                        WindowId windowId = viewGroup.getWindowId();
                        i iVar2 = new i();
                        iVar2.f3795a = view;
                        iVar2.f3796b = str;
                        iVar2.f3797c = sVar;
                        iVar2.d = windowId;
                        iVar2.f3798e = this;
                        iVar2.f3799f = animatorK;
                        fVarP.put(animatorK, iVar2);
                        this.f3825u.add(animatorK);
                    }
                }
                i3 = i2 + 1;
                size = i;
            }
            i = size;
            i2 = i3;
            i3 = i2 + 1;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i8 = 0; i8 < sparseIntArray.size(); i8++) {
                i iVar3 = (i) fVarP.get((Animator) this.f3825u.get(sparseIntArray.keyAt(i8)));
                iVar3.f3799f.setStartDelay(iVar3.f3799f.getStartDelay() + (((long) sparseIntArray.valueAt(i8)) - Long.MAX_VALUE));
            }
        }
    }

    public final void m() {
        int i = this.f3820p - 1;
        this.f3820p = i;
        if (i == 0) {
            v(this, k.f3801b);
            for (int i2 = 0; i2 < ((o.h) this.f3813g.f974c).e(); i2++) {
                View view = (View) ((o.h) this.f3813g.f974c).f(i2);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i3 = 0; i3 < ((o.h) this.h.f974c).e(); i3++) {
                View view2 = (View) ((o.h) this.h.f974c).f(i3);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.f3822r = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x002c, code lost:
    
        if (r2 < 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002e, code lost:
    
        if (r6 == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0030, code lost:
    
        r4 = r4.f3816l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0033, code lost:
    
        r4 = r4.f3815k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003b, code lost:
    
        return (s0.s) r4.get(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003c, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final s0.s n(android.view.View r5, boolean r6) {
        /*
            r4 = this;
            s0.a r0 = r4.i
            if (r0 == 0) goto L9
            s0.s r4 = r0.n(r5, r6)
            return r4
        L9:
            if (r6 == 0) goto Le
            java.util.ArrayList r0 = r4.f3815k
            goto L10
        Le:
            java.util.ArrayList r0 = r4.f3816l
        L10:
            if (r0 != 0) goto L13
            goto L3c
        L13:
            int r1 = r0.size()
            r2 = 0
        L18:
            if (r2 >= r1) goto L2b
            java.lang.Object r3 = r0.get(r2)
            s0.s r3 = (s0.s) r3
            if (r3 != 0) goto L23
            goto L3c
        L23:
            android.view.View r3 = r3.f3837b
            if (r3 != r5) goto L28
            goto L2c
        L28:
            int r2 = r2 + 1
            goto L18
        L2b:
            r2 = -1
        L2c:
            if (r2 < 0) goto L3c
            if (r6 == 0) goto L33
            java.util.ArrayList r4 = r4.f3816l
            goto L35
        L33:
            java.util.ArrayList r4 = r4.f3815k
        L35:
            java.lang.Object r4 = r4.get(r2)
            s0.s r4 = (s0.s) r4
            return r4
        L3c:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.l.n(android.view.View, boolean):s0.s");
    }

    public final l o() {
        C0488a c0488a = this.i;
        return c0488a != null ? c0488a.o() : this;
    }

    public String[] q() {
        return null;
    }

    public final s r(View view, boolean z2) {
        C0488a c0488a = this.i;
        if (c0488a != null) {
            return c0488a.r(view, z2);
        }
        return (s) ((o.f) (z2 ? this.f3813g : this.h).f972a).get(view);
    }

    public boolean s(s sVar, s sVar2) {
        if (sVar != null && sVar2 != null) {
            String[] strArrQ = q();
            if (strArrQ != null) {
                for (String str : strArrQ) {
                    if (u(sVar, sVar2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = sVar.f3836a.keySet().iterator();
                while (it.hasNext()) {
                    if (u(sVar, sVar2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean t(View view) {
        int id = view.getId();
        ArrayList arrayList = this.f3811e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f3812f;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    public final String toString() {
        return H("");
    }

    public final void v(l lVar, k kVar) {
        l lVar2 = this.f3823s;
        if (lVar2 != null) {
            lVar2.v(lVar, kVar);
        }
        ArrayList arrayList = this.f3824t;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f3824t.size();
        j[] jVarArr = this.f3817m;
        if (jVarArr == null) {
            jVarArr = new j[size];
        }
        this.f3817m = null;
        j[] jVarArr2 = (j[]) this.f3824t.toArray(jVarArr);
        for (int i = 0; i < size; i++) {
            kVar.a(jVarArr2[i], lVar);
            jVarArr2[i] = null;
        }
        this.f3817m = jVarArr2;
    }

    public void w(ViewGroup viewGroup) {
        if (this.f3822r) {
            return;
        }
        ArrayList arrayList = this.f3818n;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f3819o);
        this.f3819o = f3804w;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.pause();
        }
        this.f3819o = animatorArr;
        v(this, k.d);
        this.f3821q = true;
    }

    public l x(j jVar) {
        l lVar;
        ArrayList arrayList = this.f3824t;
        if (arrayList != null) {
            if (!arrayList.remove(jVar) && (lVar = this.f3823s) != null) {
                lVar.x(jVar);
            }
            if (this.f3824t.size() == 0) {
                this.f3824t = null;
            }
        }
        return this;
    }

    public void y(View view) {
        if (this.f3821q) {
            if (!this.f3822r) {
                ArrayList arrayList = this.f3818n;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f3819o);
                this.f3819o = f3804w;
                for (int i = size - 1; i >= 0; i--) {
                    Animator animator = animatorArr[i];
                    animatorArr[i] = null;
                    animator.resume();
                }
                this.f3819o = animatorArr;
                v(this, k.f3803e);
            }
            this.f3821q = false;
        }
    }

    public void z() {
        G();
        o.f fVarP = p();
        for (Animator animator : this.f3825u) {
            if (fVarP.containsKey(animator)) {
                G();
                if (animator != null) {
                    animator.addListener(new c0(this, fVarP));
                    long j2 = this.f3810c;
                    if (j2 >= 0) {
                        animator.setDuration(j2);
                    }
                    long j3 = this.f3809b;
                    if (j3 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j3);
                    }
                    TimeInterpolator timeInterpolator = this.d;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new A0.a(4, this));
                    animator.start();
                }
            }
        }
        this.f3825u.clear();
        m();
    }
}
